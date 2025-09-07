package ifmt.cba.servico;

import jakarta.jws.WebMethod;
import jakarta.jws.WebService;
import jakarta.jws.soap.SOAPBinding;
import jakarta.jws.soap.SOAPBinding.Style;

@WebService
@SOAPBinding(style = Style.RPC)
public interface ServicoCalculadora {

    @WebMethod
    double somar(double valor1, double valor2);

    @WebMethod
    double subtrair(double valor1, double valor2);

    @WebMethod
    double multiplicar(double valor1, double valor2);

    @WebMethod
    double dividir(double valor1, double valor2);
}
