package school.sptech.exemplo_teste.service;

public class CalculadoraService {

        public double somar(Double a, Double b){
            if (a == null || b == null){
                throw new IllegalArgumentException("passa o certo ai");
            }
            return a + b;
        }

}
