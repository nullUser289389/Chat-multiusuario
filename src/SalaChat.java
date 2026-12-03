import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

public class SalaChat {

    List<PrintWriter> clientes = new ArrayList<PrintWriter>();


    public synchronized void entrar(PrintWriter salida){
        clientes.add(salida);
    }


    public synchronized void salir(PrintWriter salida){
        clientes.remove(salida);
    }


    public synchronized void difundir(String mensaje, PrintWriter emisor){
        for(PrintWriter salida : clientes){
            if(salida != emisor){
                salida.println(mensaje);
            }
        }
    }
}
