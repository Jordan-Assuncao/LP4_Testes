import java.util.Scanner;

public class Imc { 

    private float peso;
    private float altura;
    private String sexo;

    public Imc(float peso, float altura, String sexo) {
        this.peso = peso;
        this.altura = altura;
        this.sexo = sexo;
    }

    private void verificarValores() {
        if (this.altura == 0) {
            throw new IllegalArgumentException("Altura nao pode ser zero");
        }
        if (this.peso <= 0) {
            throw new IllegalArgumentException("Peso nao pode ser menor ou igual a zero");
        }
        if (!(this.sexo.equals("F") || this.sexo.equals("M"))) {
            throw new IllegalArgumentException("Sexo inválido");
        }
    }

    public String calcularIMC() {
        verificarValores();
        float imc = this.peso / (this.altura * this.altura);

        if (this.sexo.equals("F")) {
            if (imc < 19.1) return "Abaixo do peso";
            else if (imc < 25.8) return "Peso normal";
            else if (imc < 27.3) return "Marginalmente acima do peso";
            else if (imc < 32.3) return "Acima do peso ideal";
            else return "Obeso";
        } else {
            if (imc < 20.7) return "Abaixo do peso";
            else if (imc < 26.4) return "Peso normal";
            else if (imc < 27.8) return "Marginalmente acima do peso";
            else if (imc < 31.1) return "Acima do peso ideal";
            else return "Obeso";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o peso (kg): ");
        float peso = sc.nextFloat();

        System.out.print("Digite a altura (m): ");
        float altura = sc.nextFloat();

        System.out.print("Digite o sexo (M/F): ");
        String sexo = sc.next().toUpperCase();

        Imc pessoa = new Imc(peso, altura, sexo);

        String resultado = pessoa.calcularIMC();
        System.out.println("Resultado: " + resultado);

        sc.close();
    }
}