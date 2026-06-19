package br.regyane.GestaoAlunos2026.services;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Logger;
import org.springframework.stereotype.Service;
import br.regyane.GestaoAlunos2026.model.Aluno;

@Service
public class AlunoService {

    private final AtomicLong counter = new AtomicLong();
    private Logger logger = Logger.getLogger(AlunoService.class.getName());

    public Aluno buscarPorId(String id) {
        logger.info("Procurando aluno pelo ID!!!");
        return mockAluno((int) counter.incrementAndGet());
    }

    public List<Aluno> buscarTodas() {
        logger.info("Buscando lista de alunos");
        List<Aluno> alunos = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            alunos.add(mockAluno(i));
        }
        return alunos;
    }

    public Aluno criar(Aluno aluno) {
        logger.info("Criando novo aluno na base de dados");
        return aluno;
    }

    public Aluno atualizar(Aluno aluno) {
        logger.info("Atualizando aluno na base de dados");
        return aluno;
    }

    public void deletar(String id) {
        logger.info("Removendo aluno na base de dados, ID: " + id);
    }

    private Aluno mockAluno(int i) {
        Aluno aluno = new Aluno();
        aluno.setId(counter.incrementAndGet());
        aluno.setNome("Nome MOCK " + i);
        aluno.setSobrenome("Sobrenome MOCK " + i);
        aluno.setEndereco("Endereço MOCK " + i);
        aluno.setCpf("000.000.000-0" + i);
        aluno.setNumeroMatricula("2026" + i);
        aluno.setCurso("Curso MOCK " + i);
        aluno.setPeriodo("Período MOCK " + i);
        return aluno;
    }
}