import com.aluno.entity.Aluno;
public class Main {
    public static void main(String[] args) {
        Aluno boby = new Aluno("Boby", 19, "Masculino", new double[] {5.5, 9.5, 10, 8.5});

        boby.imprimeDados();
    }
}