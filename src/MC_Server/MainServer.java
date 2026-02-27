package MC_Server;

import java.net.ServerSocket;
//classe main server
public class MainServer{
    public static void main (String[] args){
        Server server = new Server(25565);
        server.attendi();
        server.leggi();
        server.scrivi();
        int i=0;
        while( i < 2) {
            server.leggi();
            server.scrivi();
            i++;
        }
    }
}