//Construa um projeto chamado AulaDatas, uma classe chamada Principal, dentro um método main e um método estático calcularIdade com a seguinte assinatura.

	//public static void calcularIdade(int dia, int mes, int ano)

	//O método deve receber a data de nascimento de uma pessoa e calcular sua idade atual.
	//Requisitos:
	//Exibir a idade em anos, meses e dias
	//Validar se a data informada é válida
	//Considerar corretamente meses com diferentes quantidades de dias
	//Utilizar as classes estudadas em aula





package pack1;

import java.time.LocalDate;
import java.time.Period;

public class Principal {

    public static void main(String[] args) {
        calcularIdade(11, 9, 2000);
    }

    public static void calcularIdade(int dia, int mes, int ano) {

        try {

            LocalDate dataNasc = LocalDate.of(ano, mes, dia);

            LocalDate dataAtual = LocalDate.now();

            Period periodo = Period.between(dataNasc, dataAtual);

            int anos = periodo.getYears();
            int meses = periodo.getMonths();
            int dias = periodo.getDays();

            System.out.println("Idade: " + anos + " ano(s), " 
                    + meses + " mes(es) e " 
            		+ dias + " dia(s).");

        } catch (Exception e) {

            System.out.println("Data inválida! Verifique os valores informados.");

        }

    }
}