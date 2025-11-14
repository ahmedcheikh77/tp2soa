package serveur;

import javax.xml.ws.Endpoint;

import service.Calculatrice;

public class ServeurJWS {
    public static void main(String[] args) {
        String url = "http://localhost:8080/WS/Calculatrice";
        Endpoint.publish(url, new Calculatrice());
        System.out.println("Service publié sur : " + url);
    }
}
