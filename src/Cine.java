import java.util.LinkedList;
import java.util.Queue;

public class Cine {
    private Queue<Cliente> ListadoCliente;

    public Cine(){
        ListadoCliente=new LinkedList<Cliente>();
    }

    public void encolar (Cliente cliente){
        ListadoCliente.add(cliente);
    }

    public Cliente desencolar()throws Exception{
        if(ListadoCliente.isEmpty()) {
            throw new Exception("No hay clientes en este momento");
        }
        return ListadoCliente.poll();
    }

    @Override
    public String toString() {
        StringBuilder acum=new StringBuilder();
        for(Cliente dato:ListadoCliente){
            acum.append(dato.toString());
        }
        return "Lista de Clientes:" + "\n" +acum.toString();
    }

    public Queue<Cliente> getListadoClientes() {
        return ListadoCliente;
    }
}
