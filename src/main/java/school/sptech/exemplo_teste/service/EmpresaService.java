package school.sptech.exemplo_teste.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import school.sptech.exemplo_teste.entity.Empresa;
import school.sptech.exemplo_teste.exception.EntidadeNaoEncontradaException;
import school.sptech.exemplo_teste.repository.EmpresaRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service // Componente do Spring (Gerenciado por ele)
@RequiredArgsConstructor

public class EmpresaService {

    private final EmpresaRepository repository;


    public List<Empresa> listagem(){
      List<Empresa> all = repository.findAll();

//        return new ArrayList<>();
        return all;
    }

    public Empresa bucarPorId(long id){

      return   repository.findById(id).orElseThrow(
                ()-> new EntidadeNaoEncontradaException("Empresa %d nao encontrada".formatted(id))
        );

    }

    public void  removerPorId(long id){

        if (!repository.existsById(id)){
            throw new EntidadeNaoEncontradaException("empresa nao existe");
        }
        repository.deleteById(id);



    }
}
