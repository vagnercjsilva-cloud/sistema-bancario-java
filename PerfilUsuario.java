package PrimeiroProjeto;

import java.util.ArrayList;
import java.util.List;

public class PerfilUsuario {

    public static void main(String[] args) {
        
        // 1. CRIANDO A GAVETA (A Lista)
        List<Usuario> listaUsuarios = new ArrayList<>();
        
        // 2. CRIANDO O SEU USUÁRIO (Agora em UMA única linha usando o Construtor!)
        Usuario meuUsuario = new Usuario("Vagner Carriel", 43, "Arquiteto de Software");
        listaUsuarios.add(meuUsuario);
        
        // 3. CRIANDO O USUÁRIO JOVEM (Também em UMA única linha!)
        Usuario usuarioJovem = new Usuario("Pedro Estagiário", 16, "Aprender Java");
        listaUsuarios.add(usuarioJovem);
        
        // Criando o Admin (Ele pede a chave de segurança no final!)
        Administrador admin = new Administrador("Chefe", 50, "Gerenciar Sistema", "SENHA-MESTRA-123");
        
        // Repare que a lista de Usuários aceita o Admin, porque todo Admin TAMBÉM É um Usuário (Polimorfismo!)
        listaUsuarios.add(admin);
        
        // 4. IMPRIMINDO TODO MUNDO QUE ESTÁ NA GAVETA
        System.out.println("=== LISTA DE USUÁRIOS NO SISTEMA ===");
        
        for (Usuario u : listaUsuarios) {
            System.out.print("Nome: " + u.getNome() + " | Idade: " + u.getIdade() + " anos -> ");
            
            // Usando a Regra de Negócio que você acabou de criar!
            if (u.verificarMaioridade() == true) {
                System.out.println("ACESSO LIBERADO ✅");
            } else {
                System.out.println("ACESSO BLOQUEADO ❌ (Menor de idade)");
            }
        }
}
    
}