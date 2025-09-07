package ifmt.cba;

import ifmt.cba.servico.ServicoCalculadoraImpl;
import jakarta.xml.ws.Endpoint;

public class App {
    public static void main(String[] args) {
        ServicoCalculadoraImpl calculadoraImpl = new ServicoCalculadoraImpl();
        Endpoint.publish("http://localhost:8083/servico/calculadora", calculadoraImpl);
        System.out.println("Serviço publicado com sucesso em http://localhost:8083/servico/calculadora?wsdl");
    }
}
