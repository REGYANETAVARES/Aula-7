package br.regyane.GestaoAlunos2026.controller;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import br.regyane.GestaoAlunos2026.exceptions.AcessoNaoAutorizadoException;
import br.regyane.GestaoAlunos2026.exceptions.RequisicaoInvalidaException;

@RestController
public class TesteExcecoesController {

    @RequestMapping("/teste/int/{v1}")
    public char internalServerError(@PathVariable(value = "v1") char v1) throws Exception {
        if (v1 == 'e')
            throw new Exception("Mensagem: Internal Server Error");
        return v1;
    }

    @RequestMapping("/teste/bad/{v1}")
    public char badRequest(@PathVariable(value = "v1") char v1) throws Exception {
        if (v1 == 'e')
            throw new RequisicaoInvalidaException("Mensagem: Requisição inválida");
        return v1;
    }

    @RequestMapping("/teste/nao/{v1}")
    public char unauthorized(@PathVariable(value = "v1") char v1) throws Exception {
        if (v1 == 'e')
            throw new AcessoNaoAutorizadoException("Mensagem: Acesso não autorizado");
        return v1;
    }
}