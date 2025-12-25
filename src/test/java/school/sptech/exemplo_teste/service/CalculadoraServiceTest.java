package school.sptech.exemplo_teste.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculadoraServiceTest {

    // dado os numero 2 e 2 deve retorna 4 BDD / Behavior - Triple A´s
    @Test
    @DisplayName("Somar Quando acionado com valores 2 e 2 dever retorna 4")
    void somarQuandoAcionandoComValoresValidosDeveRetornarCorretamente(){


        // A Arrange- define tudo que é necessario para o meu teste

        var input1 = 2.0;
        var input2 = 2.0;
        var resultadoEsperado = 4.0;
        CalculadoraService service = new CalculadoraService();

        // Act
        double resposta = service.somar(input1, input2);

        //Assert
        assertEquals(resultadoEsperado, resposta);

        // v sucesso
        // x falha
        // ! erro no codigo



    }
    @Test
    @DisplayName("Somar Quando acionado com valores 10 e 10 dever retorna 20")
    void somarQuandoAcionandoComValoresValidosDeveRetornarCorretamente2(){


        // A Arrange- define tudo que é necessario para o meu teste

        var input1 = 10.0;
        var input2 = 10.0;
        var resultadoEsperado = 20.0;
        CalculadoraService service = new CalculadoraService();

        // Act
        double resposta = service.somar(input1, input2);

        //Assert
        assertEquals(resultadoEsperado, resposta);

        // v sucesso
        // x falha
        // ! erro no codigo

    }
    @Test
    @DisplayName("Somar  quando acionado com algum valor nulo dever lançar ilegalArgumentException")
    void somarQuandoAcionadoComAlgumValorNuloDeveLancarIlegalArgumentException(){


        // Arrange
        var input1 = 2.0;
        Double input2 = null;
        var mensagemEsperada = "passa certo ai";


        CalculadoraService service = new CalculadoraService();

        //Act | Assert
       // double somar = service.somar(input1,input2);

        IllegalArgumentException illegalArgumentException =
                assertThrows(IllegalArgumentException.class,()->service.somar(input1,input2));

        assertEquals(mensagemEsperada, illegalArgumentException.getMessage());

    }


}