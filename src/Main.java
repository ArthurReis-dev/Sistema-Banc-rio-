import java.util.Scanner;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;


public class Main {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);
        Conta Conta1 = new Conta();

        boolean rodando = true; //Até então isso vai fazer meu codigo ficar rodando
        int resp_1 = 0; //Resposta da primeira parte do codigo para criar ou entrar em uma conta

        String Nome_UV;
        int Senha_UV;
        int Confirm_Senha;
        int Saldo_UV;

        do {
            System.out.println("|------ Banco Reis ------|");

            System.out.println("Escolha uma opção: ");
            System.out.println("1- Criar conta");
            System.out.println("2- Entrar em uma conta");
            System.out.println("9- Sair");

            System.out.print("Digite uma opção: ");
            resp_1 = scanner.nextInt();
            scanner.nextLine();

            try {
                FileWriter escritor = new FileWriter("Contas.txt", true);

                if (resp_1 == 1) {
                    System.out.println("|------ Crie Sua Conta ------|");

                    System.out.print("Insira o nome de usuario: ");
                    Nome_UV = scanner.nextLine();
                    Conta1.Nome_U = Nome_UV;

                    System.out.print("Insira uma senha númerica: ");
                    Confirm_Senha = scanner.nextInt();

                    System.out.print("Confirme a senha: ");
                    Senha_UV = scanner.nextInt();
                    scanner.nextLine();

                    if (Senha_UV == Confirm_Senha){

                        System.out.println("Conta criada com sucesso!");

                        Conta1.Senha_U = Senha_UV;

                        escritor.write("Conta: " + Nome_UV + "\n");
                        escritor.write("Senha: " + Senha_UV + "\n");
                        escritor.write("----------------------------------\n\n");

                        escritor.close();
                    }
                    else {
                        System.out.println("As senhas precisam ser exatamente iguais!");
                        break;
                    }

                }
            }catch (IOException e){
                System.out.println("Erro ao criar conta!");
            }

            if (resp_1 == 9){
                rodando = false;
                System.out.println("Sessão encerrada");
            }

        }while (rodando == true);

    }
}