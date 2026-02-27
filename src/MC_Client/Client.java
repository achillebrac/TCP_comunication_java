package MC_Client;

import java.io.*;
import java.net.Socket;
// classe client
public class Client {
    private String nome;
    private String colore;
    private Socket socket;

    public Client(String nome){
        this.nome = nome;
    }

    public int connetti (String nomeServer, int portaServer){
        try {
            socket = new Socket(nomeServer, portaServer);
            System.out.println("Client " +nome+ ": client connesso");
        } catch (IOException e) {
            System.err.println("OiBho");
        }
        return 1;
    }

    public Client(String nome, String colore){

    }
    public void scrivi(){
        try {
            OutputStream outputStream =socket.getOutputStream();
            PrintWriter printWriter = new PrintWriter(outputStream);
            printWriter.print("ciao\n");
            printWriter.flush();
        } catch (IOException e) {

        }
    }
    public void leggi(){
        try {
            InputStream inputStream = socket.getInputStream();
            BufferedReader br = new BufferedReader(new InputStreamReader((inputStream)));
            String testo = br.readLine();
            System.out.println(testo);
        } catch (IOException e) {

        }

    }
}
