package gestao_certificados.service;

import gestao_certificados.model.Pessoa;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class PessoaService {

    private final Map<UUID, Pessoa> pessoas = new HashMap<>();

    public Pessoa criarPessoa(Pessoa pessoa){
        pessoa.setId(UUID.randomUUID());
        pessoas.put(pessoa.getId(), pessoa);
        return pessoa;
    }

    public List<Pessoa> listarPessoas(){
        return new ArrayList<>(pessoas.values());
    }

    public Pessoa buscarPessoa(UUID id){
        Pessoa pessoa = pessoas.get(id);
        if (pessoa == null){
            throw new RuntimeException("Pessoa não encontrada!");
        }
        return pessoa;
    }


}
