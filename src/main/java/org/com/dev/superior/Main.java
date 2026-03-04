package org.com.dev.superior;

import javax.xml.stream.Location;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        double salario, prestacaoServicos, ganhoCapital, gastosMedicos, gastosEducacionais;
        double impostoSalario, impostoServico, impostoCapital, impostoBrutoTotal;
        Scanner scanner = new Scanner(System.in);
        System.out.print("Renda anual com salário: ");
        salario = scanner.nextDouble();
        System.out.print("Renda anual com prestação de serviço: ");
        prestacaoServicos = scanner.nextDouble();
        System.out.print("Renda anual com ganho de capital: ");
        ganhoCapital = scanner.nextDouble();
        System.out.print("Gastos médicos: ");
        gastosMedicos = scanner.nextDouble();
        System.out.print("Gastos educacionais: ");
        gastosEducacionais = scanner.nextDouble();
        impostoSalario = calculaImpostoSalario(salario);
        impostoServico = calculaImpostoServico(prestacaoServicos);
        impostoCapital = calculaImpostoCapital(ganhoCapital);
        impostoBrutoTotal = impostoSalario + impostoServico + impostoCapital;
        double maximoDedutivel = impostoBrutoTotal * 0.30;
        double gastosDedutiveis = gastosMedicos + gastosEducacionais;
        double abatimento = calculaAbaterImposto(gastosDedutiveis, impostoBrutoTotal);
        double impostoDevido = impostoBrutoTotal - abatimento;

        System.out.println("\nRELATÓRIO DE IMPOSTO DE RENDA \n");
        System.out.println("CONSOLIDADO DE RENDA");
        System.out.printf("Imposto sobre salário: %.2f  \n", impostoSalario);
        System.out.printf("Imposto sobre serviços: %.2f  \n", impostoServico);
        System.out.printf("Imposto sobre ganho de capital: %.2f \n", impostoCapital);
        System.out.println("\nDEDUÇÕES:");
        System.out.printf("Máximo dedutível: %.2f \n",maximoDedutivel);
        System.out.printf("Gastos dedutíveis: %.2f \n",gastosDedutiveis);
        System.out.println("\nRESUMO:");
        System.out.printf("Imposto bruto total: %.2f  \n", impostoBrutoTotal);
        System.out.printf("Abatimento: %.2f \n", abatimento);
        System.out.printf("Imposto devido: %.2f \n",impostoDevido);

    }
    private static double calculaImpostoSalario(double salarioAnual){
        double imposto = 0.0, salario;
        salario = salarioAnual / 12;
        if(salario >= 5000) {
            imposto = salarioAnual * 0.2;
        }
        if(salario >= 3000 && salario < 5000){
            imposto = salarioAnual * 0.1;
        }
        return imposto;
    }

    private static double calculaImpostoServico(double prestacaoServico){
        double imposto = 0.0;
        if(prestacaoServico > 0) {
            imposto = prestacaoServico * 0.15;
        }
        return imposto;
    }

    private static double calculaImpostoCapital(double ganhoCapital){
        double imposto = 0.0;
        if(ganhoCapital > 0) {
            imposto = ganhoCapital * 0.2;
        }
        return imposto;
    }

    private static double calculaAbaterImposto(double gastosDedutiveis,double impostoBrutoTotal){
        double maximoDedutivel = impostoBrutoTotal * 0.30;
        return Math.min(gastosDedutiveis, maximoDedutivel);
    }

}