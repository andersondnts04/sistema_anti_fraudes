import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class forms {

    private static final BeneficiarioPS beneficiarioPS = new BeneficiarioPS();

    static Scanner scanner = new Scanner(System.in);

    public static void cadastrarNome(){
        System.out.println("digite o nome");

        var nome = scanner.nextLine();

        if(nome!=null && !nome.isEmpty()){
            beneficiarioPS.setName(nome);
        }else{
            System.out.println("nome invalido");
        }
    }

    public static void cadastrarBiometria(){
        System.out.println("digite 1 para cadastrar biometria");

        var bio = scanner.nextInt();
        scanner.nextLine();

        if (bio == 1){
            beneficiarioPS.setRealBiometria(true);
        }else{
            beneficiarioPS.setRealBiometria(false);
        }

    }

    public static void confirmarUser(){

        System.out.println("digite seu local: ");
        var from = scanner.nextLine();
        System.out.println("digite cpf ");
        var cpf = scanner.nextLine();
        if (beneficiarioPS.getCpf().equals(cpf) && beneficiarioPS.getFrom().equals(from) && beneficiarioPS.getRealBiometria()==true) {
            System.out.println("Usuario validado nome: "+beneficiarioPS.getName()+", cpf: "+ beneficiarioPS.getCpf()+", local: "+beneficiarioPS.getFrom()+", ativo: "+beneficiarioPS.getUserActive()+", idade: "+beneficiarioPS.getIdade());
        } else {
            System.out.println("Alerta de possível fraude");
        }
    }

    public static void cadastrarLocal(){

        System.out.println("digite o seu local");
        var from =  scanner.nextLine();
        beneficiarioPS.setFrom(from);
        System.out.println("cadastrado"+beneficiarioPS.getFrom());
    }


    public static void cadastrarCPF() {

        System.out.println("digite o cpf: ");
        var cpf = scanner.nextLine();

        if (cpf != null && cpf.length() == 11 && !cpf.isEmpty()) {
            beneficiarioPS.setCpf(cpf);
            System.out.println("aqui esta o seu cpf " + cpf + "cadastrado com sucesso");
            beneficiarioPS.setUserActive(true);
        } else {
            System.out.println("por favor digite um cpf");
        }

    }

    public static void InserirDataDeNascimento(){
        System.out.println("digite a data de nascimento: ");
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        String texto = scanner.nextLine();
        LocalDate data = LocalDate.parse(texto, formatter);


        if(data != null){
            beneficiarioPS.setDataDeNascimento(data);
            System.out.println("sua idade é "+beneficiarioPS.getIdade()+" anos");
        }else{
            System.out.println("erro ao inserir");
        }
    }
}
