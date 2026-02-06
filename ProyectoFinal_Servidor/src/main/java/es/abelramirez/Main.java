package es.abelramirez;

import javax.net.ssl.SSLServerSocket;
import javax.net.ssl.SSLServerSocketFactory;
import javax.net.ssl.SSLSocket;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        final int PUERTO =6004;

        System.setProperty("javax.net.ssl.keyStore", "ssl/server_keystore.jks");
        System.setProperty("javax.net.ssl.keyStorePassword", "123456");
        try{
            SSLServerSocketFactory ssf = (SSLServerSocketFactory) SSLServerSocketFactory.getDefault();
            try(SSLServerSocket servidor = (SSLServerSocket) ssf.createServerSocket(PUERTO)){
                System.out.println("Servidor SSL iniciado. Esperando conexion");
                try(SSLSocket clienteConectado=(SSLSocket) servidor.accept()){
                    System.out.println("Cliente SSL conectado");

                    DataInputStream flujoEntrada = new DataInputStream((clienteConectado.getInputStream()));
                    DataOutputStream flujoSalida = new DataOutputStream(clienteConectado.getOutputStream());
                    flujoSalida.writeUTF("Respuesta SSL OK");
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }
}