import br.com.aula.impacta.javaprogrammer.*;

public class Executando {
    public static void main(String[] args) {
//        OperacaoAritimetica operacao = new Soma();
//
//        double result =  operacao.execute(15.8, 8.3);
//        System.out.println(result);
//
//        OperacaoAritimetica operacao2 = (x,y) -> x-y;
//        double result2 = operacao2.execute(15.8, 8.3);
//
//        System.out.println(result2);
//
//        ExemploFuncional1 funcao = (n, i, s) -> System.out.println(
//                "Parabéns " + n.toUpperCase() +
//                " pelos seus " + i +
//                " anos de vida. Seu novo salário é: " + s);
//        funcao.exibeDados("Manuel", 45, 5500.15);

//        ExemploFuncional3 funcao1 = d -> Math.sqrt(d);

//        double result = funcao.(144);
//        System.out.println("Resultado: " + result);

//        ExemploFuncional1 = (n, i, s) ->{
//            String nomeMaiusculo =  n.toUpperCase();
//            if (i < 18){
//                System.out.println("O Funcionário não pode ser menor de idade! ");
//            }else {
//                System.out.println("O Funcionário " + nomeMaiusculo + " recebe salário " + s);
//            }
//        };
//        funcao.exibeDados("Eduardo", 27, 10000.15);

//        ExemploFuncional4 funcao2 = val ->{
//            double temp = val * 4;
//            return temp;
//        };
//        System.out.println(funcao2.quadruplo(8));

//        OperacaoAritimetica funcao3 = FinanciaUtils::calcularJuros;
//        System.out.println("Valor final: " + funcao3.execute(1200.0, 8.3));

         Produto produto = new Produto("Sapato social ", 42);

         OperacaoAritimetica funcao = produto::aumentarPreco;

        System.out.println("Valor Final: " + funcao.execute(65.5, 8.5));
    }
}
