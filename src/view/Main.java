package src.view;

import java.util.List;
import java.util.Scanner;
import src.model.Pet;
import src.dao.PetDAO;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PetDAO petDAO = new PetDAO();
        int opcao = 0;

        while (opcao != 3) {
            System.out.println("\n=== SISTEMA DA CLÍNICA VETERINÁRIA ===");
            System.out.println("1 - Cadastrar Novo Pet");
            System.out.println("2 - Listar Pets");
            System.out.println("3 - Sair");
            System.out.print("Escolha uma opção: ");

            if (scanner.hasNextInt()) {
                opcao = scanner.nextInt();
                scanner.nextLine();
            } else {
                System.out.println("Digite apenas números!");
                scanner.nextLine();
                continue;
            }

            switch (opcao) {
                case 1:
                    try {
                        Pet pet = new Pet();

                        System.out.print("Nome do Pet: ");
                        pet.setNome(scanner.nextLine());

                        System.out.print("Espécie: ");
                        pet.setEspecie(scanner.nextLine());

                        System.out.print("Idade: ");
                        pet.setIdade(Integer.parseInt(scanner.nextLine()));

                        System.out.print("ID do Tutor (digite 1 para o Tutor Padrão): ");
                        pet.setIdTutor(Integer.parseInt(scanner.nextLine()));

                        petDAO.salvar(pet);
                    } catch (NumberFormatException e) {
                        System.out.println("Erro: Idade e ID do Tutor devem ser números inteiros. Tente novamente.");
                    }
                    break;

                case 2:
                    System.out.println("\n--- Lista de Pets Cadastrados ---");
                    List<Pet> lista = petDAO.listarTodos();

                    if (lista.isEmpty()) {
                        System.out.println("Nenhum pet cadastrado.");
                    } else {
                        for (Pet p : lista) {
                            System.out.println("ID: " + p.getId()
                                    + " | Nome: " + p.getNome()
                                    + " | Espécie: " + p.getEspecie()
                                    + " | Idade: " + p.getIdade() + " anos"
                                    + " | ID Tutor: " + p.getIdTutor());
                        }
                    }
                    break;

                case 3:
                    System.out.println("Saindo do sistema...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        }

        scanner.close();
    }
}