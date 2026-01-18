import java.time.LocalDate;
import java.time.Period;
import java.util.Date;

public class BeneficiarioPS {

    private String cpf;
    private boolean userActive;
    private boolean RealBiometria;
    private String from;
    private String name;
    private LocalDate dataDeNascimento;


    public int getIdade(){
        if(dataDeNascimento == null){
            throw new IllegalStateException("Data de nascimento não foi definida.");
        }else{
            return Period.between(dataDeNascimento, LocalDate.now()).getYears();
        }
    }

    public void setDataDeNascimento(LocalDate dataDeNascimento){
        this.dataDeNascimento = dataDeNascimento;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getFrom() {
        return from;
    }

    public void setFrom(String from) {
        this.from = from;
    }

    public boolean getRealBiometria() {
        return RealBiometria;
    }

    public void setRealBiometria(boolean RealBiometria) {
        this.RealBiometria = RealBiometria;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public boolean getUserActive() {
        return userActive;
    }

    public void setUserActive(boolean userActive) {
        this.userActive = userActive;
    }
}
