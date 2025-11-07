package app;
import model.*;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        Processamento dao = new Processamento();

        Cliente novo = new Cliente("João Silva", "12345678900", "joao@email.com",
                                   "Rua das Flores, 45", "26000-000");
        dao.inserir(novo);

        List<Cliente> clientes = dao.listar();
        for (Cliente c : clientes) {
            System.out.println(c);
        }

        if (!clientes.isEmpty()) {
            Cliente c = clientes.get(0);
            c.setNome("João Souza");
            dao.atualizar(c);
        }

        if (!clientes.isEmpty()) {
            dao.excluir(clientes.get(0).getId());
        }
    }
}
