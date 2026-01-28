package usermanager;

import java.util.ArrayList;
import java.util.List;

public class UserCRUD {

    private final List<User> users = new ArrayList<>();

    // Create
    public void create(User user) {
        if (findById(user.getId()) != null) {
            System.out.println("❌ Já existe usuário com esse ID.");
            return;
        }
        users.add(user);
        System.out.println("✅ Usuário criado com sucesso!");
    }

    // List All
    public void listAll() {
        if (users.isEmpty()) {
            System.out.println("📭 Nenhum usuário cadastrado.");
            return;
        }
        System.out.println("📋 Usuários cadastrados:");
        users.forEach(System.out::println);
    }

    // Find By ID
    public User findById(int id) {
        for (User u : users) {
            if (u.getId() == id) {
                return u;
            }
        }
        return null;
    }

    // Update
    public void update(int id, String name, String email) {
        User user = findById(id);
        if (user == null) {
            System.out.println("❌ Usuário não encontrado.");
            return;
        }
        user.setName(name);
        user.setEmail(email);
        System.out.println("✅ Usuário atualizado com sucesso.");
    }

    // Delete
    public void delete(int id) {
        User user = findById(id);
        if (user == null) {
            System.out.println("❌ Usuário não encontrado.");
            return;
        }
        users.remove(user);
        System.out.println("🗑️ Usuário removido.");
    }
}