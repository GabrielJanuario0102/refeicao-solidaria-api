package com.refeicaosolidaria.api.controller;

import com.refeicaosolidaria.api.domain.StatusSolicitacao;
import com.refeicaosolidaria.api.dto.*;
import com.refeicaosolidaria.api.service.SolicitacaoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/solicitacoes")
public class SolicitacaoController {
    private final SolicitacaoService service;
    public SolicitacaoController(SolicitacaoService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<SolicitacaoResposta> criar(@Valid @RequestBody SolicitacaoRequisicao entrada) {
        SolicitacaoResposta criado = service.criar(entrada);
        return ResponseEntity.created(URI.create("/api/solicitacoes/" + criado.id())).body(criado);
    }
    @GetMapping
    public List<SolicitacaoResposta> listar(@RequestParam(required = false) StatusSolicitacao status,
        @RequestParam(required = false) Long idInstituicao,
        @RequestParam(required = false) Long idDoacao,
        @RequestParam(required = false) Long idDoador) {
        return service.listar(status, idInstituicao, idDoacao, idDoador);
    }
    @GetMapping("/{id}")
    public SolicitacaoResposta buscar(@PathVariable Long id) { return service.buscar(id); }
    @PatchMapping("/{id}/aprovar")
    public SolicitacaoResposta aprovar(@PathVariable Long id, @Valid @RequestBody AcaoDoadorRequisicao dados) {
        return service.aprovar(id, dados.idDoador());
    }
    @PatchMapping("/{id}/recusar")
    public SolicitacaoResposta recusar(@PathVariable Long id, @Valid @RequestBody AcaoDoadorRequisicao dados) {
        return service.recusar(id, dados.idDoador(), dados.motivo());
    }
    @PatchMapping("/{id}/cancelar")
    public SolicitacaoResposta cancelar(@PathVariable Long id, @Valid @RequestBody AcaoInstituicaoRequisicao dados) {
        return service.cancelar(id, dados.idInstituicao(), dados.motivo());
    }
}
