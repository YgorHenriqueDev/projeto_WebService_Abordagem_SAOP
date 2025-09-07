package ifmt.cba.servico;

import jakarta.jws.WebService;

@WebService(endpointInterface = "ifmt.cba.servico.ServicoCalculadora")
public class ServicoCalculadoraImpl implements ServicoCalculadora {

    @Override
    public double somar(double valor1, double valor2) {
        return valor1 + valor2;
    }

    @Override
    public double subtrair(double valor1, double valor2) {
        return valor1 - valor2;
    }

    @Override
    public double multiplicar(double valor1, double valor2) {
        return valor1 * valor2;
    }

    @Override
    public double dividir(double valor1, double valor2) {
        return valor1 / valor2;
    }
}
