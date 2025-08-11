import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner en = new Scanner(System.in);

        System.out.print("Digite o valor da sua hora: R$ ");
        double valorHora = en.nextDouble();

        System.out.print("Digite a quantidade de horas trabalhadas no mês: ");
        int horas = en.nextInt();

        double salarioBruto = valorHora * horas;

        double descontoIR;
        if (salarioBruto <= 900) {
            descontoIR = 0;
        } else if (salarioBruto <= 1500) {
            descontoIR = salarioBruto * 0.05;
        } else if (salarioBruto <= 2500) {
            descontoIR = salarioBruto * 0.10;
        } else {
            descontoIR = salarioBruto * 0.20;
        }

        double descontoINSS = salarioBruto * 0.10;

        double descontoSindicato = salarioBruto * 0.03;

        double fgts = salarioBruto * 0.11;

        double totalDescontos = descontoIR + descontoINSS + descontoSindicato;

        double salarioLiquido = salarioBruto - totalDescontos;

        System.out.println("\nSalário Bruto: (" + valorHora + " * " + horas + ") : R$ " + String.format("%.2f", salarioBruto));
        System.out.println("(-) IR (" + ((descontoIR > 0) ? (int)((descontoIR / salarioBruto)*100) : 0) + "%) : R$ " + String.format("%.2f", descontoIR));
        System.out.println("(-) INSS (10%) : R$ " + String.format("%.2f", descontoINSS));
        System.out.println("(-) Sindicato (3%) : R$ " + String.format("%.2f", descontoSindicato));
        System.out.println("FGTS (11%) : R$ " + String.format("%.2f", fgts));
        System.out.println("Total de descontos : R$ " + String.format("%.2f", totalDescontos));
        System.out.println("Salário Liquido : R$ " + String.format("%.2f", salarioLiquido));
    }
}
