package br.puc.bd.app;

import br.puc.bd.dao.ItemDAO;
import br.puc.bd.model.Item;
import java.util.List;
import java.util.Scanner;

public class Principal {
	
	 private static final Scanner in = new Scanner(System.in);
	 private static final ItemDAO dao = new ItemDAO();

	public static void main(String[] args) {
		
		boolean run = true;
        while (run) {
            menu();
            int op = lerInt("Escolha: ");
            if (op == 1) listar();
            else if (op == 2) inserir();
            else if (op == 3) excluir();
            else if (op == 4) atualizar();
            else if (op == 5) buscar();
            else if (op == 0) { System.out.println("Saindo..."); run = false; } // sem break
            else System.out.println("Opção inválida.");
        }
        in.close();
    }

    private static void menu() {
        System.out.println("\n1 Listar  2 Inserir  3 Excluir  4 Atualizar  5 Buscar por ID  0 Sair");
    }
    private static int lerInt(String m){
        System.out.print(m);
        while(!in.hasNextInt()){ System.out.print("Número: "); in.next(); }
        int v=in.nextInt(); in.nextLine(); return v;
    }
    private static String ler(String m){ System.out.print(m); return in.nextLine(); }

    private static void listar(){
        List<Item> l=dao.listar();
        if(l.isEmpty()) System.out.println("Nenhum item.");
        else l.forEach(System.out::println);
    }
    private static void inserir(){
        String n=ler("Nome: ");
        String c=ler("Categoria: ");
        String d=ler("Descricao: ");
        int id=dao.inserir(new Item(n,c,d));
        System.out.println("Inserido id="+id);
    }
    private static void excluir(){
        int id=lerInt("ID: ");
        System.out.println(dao.excluir(id)?"Excluído.":"Não encontrado.");
    }
    private static void atualizar(){
        int id=lerInt("ID: ");
        Item a=dao.buscarPorId(id);
        if(a==null){ System.out.println("Não encontrado."); return; }
        String n=ler("Nome ["+a.getNome()+"]: "); if(n.isBlank()) n=a.getNome();
        String c=ler("Categoria ["+a.getCategoria()+"]: "); if(c.isBlank()) c=a.getCategoria();
        String d=ler("Descricao ["+a.getDescricao()+"]: "); if(d.isBlank()) d=a.getDescricao();
        System.out.println(dao.atualizar(new Item(id,n,c,d))?"Atualizado.":"Falha.");
    }
    private static void buscar(){
        int id=lerInt("ID: ");
        Item i=dao.buscarPorId(id);
        System.out.println(i==null?"Não encontrado.":i);
    }

	}

}
