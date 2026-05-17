public class Aluno{

    private String nome;
    private double matematica, portugues, geografia, historia, ciencia;

    //Construtor Vazio
    public Aluno(){

    }

    //Construtor passando os Parâmetros
    public Aluno(String nome, double matematica, double portugues, double geografia, double historia, double ciencia){

        this.nome = nome;
        this.matematica = matematica;
        this.portugues = portugues;
        this.geografia = geografia;
        this.historia = historia;
        this.ciencia = ciencia;
    }

    //Metodos Getters e Setters
    public String getNome(){
        return nome;
    }

    public void setNome(String nome){
        this.nome = nome;
    }

    public double getMatematica(){
        return matematica;
    }

    public void setMatematica(double matematica){
        this.matematica = matematica;
    }

    public double getPortugues(){
        return portugues;
    }

    public void setPortugues(double portugues){
        this.portugues = portugues;
    }

    public double getGeografia(){
        return geografia;
    }

    public void setGeografia(double geografia){
        this.geografia = geografia;
    }

    public double getHistoria(){
        return historia;
    }

    public void setHistoria(double historia){
        this.historia = historia;
    }

    public double getCiencia(){
        return ciencia;
    }

    public void setCiencia(double ciencia){
        this.ciencia = ciencia;
    }

    //Metodo para calcular a média do aluno
    public double calcularMedia(){
        return (matematica + portugues + geografia + historia + ciencia) / 5;
    }

    //Metodo para verificar se o aluno foi aprovado ou reprovado
    public String verificarAprovacao() {
        double media = calcularMedia();
        
        boolean aprovadoEmTodas = (matematica >= 6.0 && portugues >= 6.0 && 
                                   geografia >= 6.0 && historia >= 6.0 && ciencia >= 6.0);
        
        if (aprovadoEmTodas) {
            return "Aprovado";
        } else if (media >= 6.0) {
            return "Recuperação"; 
        } else {
            return "Reprovado";
        }
    }
}