import java.util.Scanner;

public class Main {

    private static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {


        var optional = -1;
        do {
            System.out.println("***Sistema funcionando***");
            System.out.println("1 - Validar usuario");
            System.out.println("2 - cadastrar local");
            System.out.println("3 - cadastrar cpf");
            System.out.println("4 - cadastrar biometria");
            System.out.println("5 - cadastra nome");
            System.out.println("6 - cadastrar data de nascimento");
            System.out.println("0 - sair");
            optional = scanner.nextInt();
            scanner.nextLine();
            switch (optional) {

                case 1 -> forms.confirmarUser();

                case 2 -> forms.cadastrarLocal();

                case 3 -> forms.cadastrarCPF();

                case 4 -> forms.cadastrarBiometria();

                case 5 -> forms.cadastrarNome();

                case 6 -> forms.InserirDataDeNascimento();
                
            }
        } while(optional!=0);
    }

}