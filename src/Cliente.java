import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class Cliente {
    void main(){

        try(
            Scanner teclado = new Scanner(System.in);
            Socket socket = new Socket("localhost", 5000);
            BufferedReader lector = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter escritor = new PrintWriter(socket.getOutputStream(),true)
        ){

            Thread hiloLector = new Thread(()->{
                String mensajeServer;
                while( (mensajeServer = lector.readLine()) != null ){
                    if(mensajeServer.isEmpty()){
                        continue;
                    }else{
                        System.out.println(mensajeServer);
                    }
                }
            });

            Thread hiloEscritor = new Thread(()->{

            });

            while(true){

            }

        }catch (IOException ioException){
            System.out.println(ioException.getMessage());
        }

    }
}
