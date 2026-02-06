package es.abelramirez;

import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.UnknownHostException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        final String HOST = "localhost";
        final int PORT =6004;

        System.setProperty("javax.net.ssl.trustStore", "ssl/client_truststore.jks");

        System.setProperty("javax.net.ssl.trustStorePassword", "123456");
        try{
            SSLSocketFactory sf = (SSLSocketFactory) SSLSocketFactory.getDefault();
            try(SSLSocket cliente = (SSLSocket) sf.createSocket(HOST,PORT)) {
                System.out.println("Contaxto al servidor Iniciando Handshake");
                cliente.startHandshake();
                DataOutputStream flujoSalida = new DataOutputStream(cliente.getOutputStream());
                DataInputStream flujoEntrada = new DataInputStream(cliente.getInputStream());

                String mensajeEnvio = "Mensaje secreto enviado por SSL";
                flujoSalida.writeUTF(mensajeEnvio);
                String respuesta = flujoEntrada.readUTF();
                System.out.println("Respuesta recibida: "+respuesta);
            } catch (UnknownHostException e) {
                throw new RuntimeException(e);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }
}