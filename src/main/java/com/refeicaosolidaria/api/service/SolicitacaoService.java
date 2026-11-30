package com.refeicaosolidaria.api.service;

import com.refeicaosolidaria.api.domain.*;
import com.refeicaosolidaria.api.dto.*;
import com.refeicaosolidaria.api.exception.RecursoNaoEncontradoException;
import com.refeicaosolidaria.api.exception.RegraNegocioException;
import com.refeicaosolidaria.api.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.time.LocalDateTime;
import java.util.Objects;

@Service
public class SolicitacaoService {
    private final SolicitacaoRepository solicitacoes;
    private final DoacaoRepository doacoes;
    private final UsuarioRepository usuarios;

    public SolicitacaoService(SolicitacaoRepository solicitacoes,
                             DoacaoRepository doacoes, UsuarioRepository usuarios) {
        this.solicitacoes = solicitacoes;
        this.doacoes = doacoes;
        this.usuarios = usuarios;
    }

    @Transactional
    public SolicitacaoResposta criar(SolicitacaoRequisicao entrada) {
        if (entrada == null || entrada.idInstituicao() == null || entrada.idDoacao() == null
            || entrada.quantidadeSolicitada() == null || entrada.quantidadeSolicitada() <= 0) {
            throw new RegraNegocioException("Informe a instituição, a doação e uma quantidade positiva.");
        }
        Usuario instituicao = usuarios.findById(entrada.idInstituicao())
            .orElseThrow(() -> new RecursoNaoEncontradoException("Instituição não encontrada."));
        if (instituicao.getTipo() != TipoUsuario.INSTITUICAO) {
            throw new RegraNegocioException("O solicitante deve ter perfil de instituição.");
        }
        Doacao doacao = doacoes.findById(entrada.idDoacao())
            .orElseThrow(() -> new RecursoNaoEncontradoException("Doação não encontrada."));
        verificarDisponivel(doacao, entrada.quantidadeSolicitada());
        boolean duplicada = solicitacoes.findByInstituicao_Id(entrada.idInstituicao()).stream()
            .anyMatch(s -> Objects.equals(s.getDoacao().getId(), doacao.getId())
                && s.getStatus() == StatusSolicitacao.PENDENTE);
        if (duplicada) throw new RegraNegocioException("Já existe pedido pendente desta instituição para a doação.");

        Solicitacao pedido = new Solicitacao();
        pedido.setDoacao(doacao);
        pedido.setInstituicao(instituicao);
        pedido.setQuantidadeSolicitada(entrada.quantidadeSolicitada());
        pedido.setStatus(StatusSolicitacao.PENDENTE);
        pedido.aoCriar();
        return SolicitacaoResposta.de(solicitacoes.save(pedido));
    }

    @Transactional(readOnly = true)
    public List<SolicitacaoResposta> listar(StatusSolicitacao status, Long idInstituicao,
                                           Long idDoacao, Long idDoador) {
        return solicitacoes.findAll().stream()
            .filter(s -> status == null || s.getStatus() == status)
            .filter(s -> idInstituicao == null || idInstituicao.equals(s.getInstituicao().getId()))
            .filter(s -> idDoacao == null || idDoacao.equals(s.getDoacao().getId()))
            .filter(s -> idDoador == null || idDoador.equals(s.getDoacao().getDoador().getId()))
            .map(SolicitacaoResposta::de).toList();
    }

    @Transactional(readOnly = true)
    public SolicitacaoResposta buscar(Long id) { return SolicitacaoResposta.de(obter(id)); }

    @Transactional
    public SolicitacaoResposta aprovar(Long id, Long idDoador) {
        Solicitacao pedido = bloquearPedido(id);
        exigirPendente(pedido);
        if (idDoador == null || !idDoador.equals(pedido.getDoacao().getDoador().getId())) {
            throw new RegraNegocioException("Somente o doador da publicação pode aprovar.");
        }
        Doacao doacao = doacoes.bloquearPorId(pedido.getDoacao().getId())
            .orElseThrow(() -> new RecursoNaoEncontradoException("Doação não encontrada."));
        verificarDisponivel(doacao, pedido.getQuantidadeSolicitada());
        int saldo = doacao.getQuantidadeDisponivel() - pedido.getQuantidadeSolicitada();
        doacao.setQuantidadeDisponivel(saldo);
        doacao.setStatus(saldo == 0 ? StatusDoacao.TOTALMENTE_RESERVADA
                                    : StatusDoacao.PARCIALMENTE_RESERVADA);
        pedido.setStatus(StatusSolicitacao.APROVADA);
        doacoes.save(doacao);
        return SolicitacaoResposta.de(solicitacoes.save(pedido));
    }

    @Transactional
    public SolicitacaoResposta recusar(Long id, Long idDoador, String motivo) {
        Solicitacao pedido = bloquearPedido(id);
        exigirPendente(pedido);
        if (idDoador == null || !idDoador.equals(pedido.getDoacao().getDoador().getId())) {
            throw new RegraNegocioException("Somente o doador da publicação pode recusar.");
        }
        pedido.setStatus(StatusSolicitacao.RECUSADA);
        pedido.setMotivoCancelamento(motivo == null ? null : motivo.trim());
        return SolicitacaoResposta.de(solicitacoes.save(pedido));
    }

    @Transactional
    public SolicitacaoResposta cancelar(Long id, Long idInstituicao, String motivo) {
        Solicitacao pedido = bloquearPedido(id);
        exigirPendente(pedido);
        if (idInstituicao == null || !idInstituicao.equals(pedido.getInstituicao().getId())) {
            throw new RegraNegocioException("Somente a instituição solicitante pode cancelar.");
        }
        if (motivo == null || motivo.isBlank()) {
            throw new RegraNegocioException("Informe o motivo do cancelamento.");
        }
        pedido.setStatus(StatusSolicitacao.CANCELADA);
        pedido.setMotivoCancelamento(motivo.trim());
        return SolicitacaoResposta.de(solicitacoes.save(pedido));
    }

    private Solicitacao bloquearPedido(Long id) {
        return solicitacoes.bloquearPorId(id)
            .orElseThrow(() -> new RecursoNaoEncontradoException("Solicitação não encontrada: " + id));
    }
    private Solicitacao obter(Long id) {
        return solicitacoes.findById(id)
            .orElseThrow(() -> new RecursoNaoEncontradoException("Solicitação não encontrada: " + id));
    }
    private static void exigirPendente(Solicitacao pedido) {
        if (pedido.getStatus() != StatusSolicitacao.PENDENTE) {
            throw new RegraNegocioException("Apenas solicitações pendentes permitem esta ação.");
        }
    }
    private static void verificarDisponivel(Doacao doacao, int quantidade) {
        LocalDateTime agora = LocalDateTime.now();
        if (doacao.getValidadeConsumo() == null || !doacao.getValidadeConsumo().isAfter(agora)
                || doacao.getHorarioLimiteRetirada() == null || !doacao.getHorarioLimiteRetirada().isAfter(agora)) {
            throw new RegraNegocioException("O prazo da doação já terminou.");
        }
        if ((doacao.getStatus() != StatusDoacao.DISPONIVEL
              && doacao.getStatus() != StatusDoacao.PARCIALMENTE_RESERVADA)
            || doacao.getQuantidadeDisponivel() == null
            || doacao.getQuantidadeDisponivel() <= 0
            || quantidade <= 0 || quantidade > doacao.getQuantidadeDisponivel()) {
            throw new RegraNegocioException("Doação indisponível ou quantidade superior ao saldo.");
        }
    }
}
