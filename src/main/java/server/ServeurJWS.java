package server;

import jakarta.xml.ws.Endpoint;
import service.Calculatrice;

public class ServeurJWS {
    public static void main(String[] args) {
        String url = "http://localhost:8080/calculatrice";

        // Publication du service web
        Endpoint.publish(url, new Calculatrice());

        System.out.println("Service web publié avec succès à l'adresse : " + url);
        System.out.println("WSDL disponible à : " + url + "?wsdl");
    }
}