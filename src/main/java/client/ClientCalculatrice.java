package client;

import java.net.URL;

import javax.xml.namespace.QName;
import javax.xml.ws.Service;

import service.ICalculatrice;

public class ClientCalculatrice {
    public static void main(String[] args) throws Exception {
        // WSDL URL - adjust if your server runs on a different host/port
        URL wsdlURL = new URL("http://localhost:8080/WS/Calculatrice?wsdl");

        // QName arguments: (targetNamespace, serviceName) - default from JAX-WS usually is the package name reversed + service
        // We'll inspect the WSDL for exact values if needed; common default here:
        QName svcName = new QName("http://service/", "CalculatriceService");
        QName portName = new QName("http://service/", "CalculatricePort");

        Service service = Service.create(wsdlURL, svcName);

        ICalculatrice calc = service.getPort(portName, ICalculatrice.class);

        double result = calc.somme(10, 20);
        System.out.println("Résultat de la somme = " + result);
    }
}
