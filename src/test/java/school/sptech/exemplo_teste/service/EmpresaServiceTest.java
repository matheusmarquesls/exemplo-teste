package school.sptech.exemplo_teste.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import school.sptech.exemplo_teste.entity.Empresa;
import school.sptech.exemplo_teste.exception.EntidadeConflitoException;
import school.sptech.exemplo_teste.exception.EntidadeNaoEncontradaException;
import school.sptech.exemplo_teste.repository.EmpresaRepository;

import java.util.Collections;
import java.util.List;
import java.util.Optional;


import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmpresaServiceTest {

    /*
    * todo
    *  listagem - 2 cenários
    * */

    // protagonista...
    @InjectMocks
    private EmpresaService service;
    @Mock
    private EmpresaRepository repository;


    @Test
    @DisplayName("Listagem quando acionado com empresas cadastradas, dever retornar empresa")
    void listagemQuandoAcionadoComEmpresaCadastradasDeveRetornar(){

        //BDD - BEHAVIOR
        /*

        * Given - config
        * when - quando(comportamento)
        * then - act - invocamos a funçao ou metodo
        * assert - Checagem
        *
        * */

        //given
        List<Empresa> empresas = List.of(
                new Empresa(1L, "ARCOS DOURADOS", "MC DONALDS", "1111111111"
        ),
                new Empresa(2L, "ARME CORP", "ACME", "22222222222222")
    );

        //When
        when(repository.findAll()).thenReturn(empresas);


        //then
        List<Empresa> resultado = service.listagem();


        // Assert
        assertFalse(resultado.isEmpty());
        assertEquals(empresas,resultado);
        assertEquals(2, resultado.size());

    }
        @Test
        @DisplayName("Listagem quando acionado, e não houver empresas, dever retornar a lista vazia")
        void listagmeQuandoAcionadoComTabelaVaziaDeveRetornarListaVazia(){

        // Given

        // When
         when(repository.findAll()).thenReturn(Collections.emptyList());

        // then
        List<Empresa> resultado = service.listagem();

        // assert

            assertTrue(resultado.isEmpty());

        }

        @Test
        @DisplayName("buscar por id, quando acionado com id valido, deve retornar empresa")
        void buscarPorIdQuandoAcionadoComIdValidoDeveRetornarEmpresa(){


            // Given
            Empresa teste = new Empresa(1L, "testa a", "teste a", "teste a");
            // When

            when(repository.findById(anyLong())).thenReturn(
                    Optional.of(teste)
            );

            // then
            Empresa empresa = service.bucarPorId(45L);



            // assert
            assertEquals(teste.getNomeFantasia(), empresa.getNomeFantasia());


        }

        @Test
        @DisplayName("buscar por id quando acionado nao existe e dever retornar entidade nao encontrada")
        void buscarPorIdQuandoAcionadoComIdInvalidoDeveLancarEntidadeNaoEncotradaException(){

            // When
            when(repository.findById(anyLong())).thenReturn(
                Optional.empty()
            );

            // then
           EntidadeNaoEncontradaException exception =
                   assertThrows(EntidadeNaoEncontradaException.class,() -> service.bucarPorId(42L));


        }

            @Test
            @DisplayName("")
            void removerPorIdQuandoAcionadoComIdValidoDeveRemoverEmpresa(){

                // When
                when(repository.existsById(anyLong())).thenReturn(true);
                doNothing().when(repository).deleteById(anyLong());


                // then
                service.removerPorId(45L);

                // assert
                verify(repository,times(1)).existsById(anyLong());
                verify(repository,times(1)).deleteById(anyLong());

            }

            @Test
            @DisplayName("")
            void EmpresaNaoExiste(){


                // When

                when(repository.findById(anyLong())).thenReturn(
                        Optional.empty()
                );

                // then
                EntidadeNaoEncontradaException exception =
                        assertThrows(EntidadeNaoEncontradaException.class,() -> service.bucarPorId(42L));


            }


}/// /// /// ///