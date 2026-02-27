package MC_Client;
// classe main client
public class MainClient {
    public static void main(String[] args){
        Client client = new Client("ACHILLE");
        client.connetti("localhost", 25565);
        //client.scrivi();
        int i=0;
        while( i < 2) {
            client.scrivi();
            client.leggi();
            i++;
        }
    }
}
