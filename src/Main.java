import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //Declarar variaveis

        Scanner scanner = new Scanner(System.in);
        int saldo = 100;
        int aposta;
        int payout;
        String[] fileira;
        String jogarNovamente;

        //Mensagem de boas vindas

        System.out.println("---------------------------");
        System.out.println("Bem vindo!!");
        System.out.println("Simbolos: 🔔 🍒 🍉 ⭐ 🍋 ");
        System.out.println("---------------------------");

        //Jogar se saldo > 0
        while (saldo > 0) {
            System.out.println("Saldo atual: R$" + saldo);
            System.out.print("Digite o valor da sua aposta: ");
            aposta = scanner.nextInt();
            scanner.nextLine();

            if (aposta > saldo) {
                System.out.println("Saldo Insuficiente!");
                continue;
            } else if (aposta <= 0) {
                System.out.println("O valor da aposta tem que ser maior que zero!");
                continue;
            } else {
                saldo -= aposta;
            }

            System.out.println("Girando...");
            fileira = girarRoleta();
            printFileira(fileira);
            payout = fazerPayout(fileira, aposta);

            if (payout > 0) {
                System.out.println("Voce ganhou R$" + payout);
                saldo += payout;
            } else {
                System.out.println("Voce perdeu :(");
            }

            System.out.print("Voce quer jogar novamente?(S/N): ");
            jogarNovamente = scanner.nextLine().toUpperCase();

            if(!jogarNovamente.equals("S")){
                break;
            }
        }
        System.out.println("--------------------------------------------");
        System.out.println("Jogo encerrado! Seu saldo final é: R$" + saldo);
        System.out.println("--------------------------------------------");


        scanner.close();
    }

    static String[] girarRoleta() {

        String[] simbolos = {"🔔", "🍒", "🍉", "⭐", "🍋"};
        String[] fileira = new String[3];
        Random random = new Random();

        for (int i = 0; i < 3; i++) {
            fileira[i] = simbolos[random.nextInt(simbolos.length)];
        }
        return fileira;
    }

    static void printFileira(String[] fileira) {
        System.out.println("----------------");
        System.out.println(" " + String.join(" | ", fileira));
        System.out.println("----------------");
    }

    static int fazerPayout(String[] fileira, int aposta) {

        if (fileira[0].equals(fileira[1]) && fileira[1].equals(fileira[2])) {
            return switch (fileira[0]) {
                case "🍒" -> aposta * 3;
                case "🍉" -> aposta * 4;
                case "🍋" -> aposta * 5;
                case "⭐" -> aposta * 10;
                case "🔔" -> aposta * 15;
                default -> 0;
            };
        } else if (fileira[0].equals(fileira[1])) {
            return switch (fileira[0]) {
                case "🍒" -> aposta * 2;
                case "🍉" -> aposta * 3;
                case "🍋" -> aposta * 4;
                case "⭐" -> aposta * 6;
                case "🔔" -> aposta * 8;
                default -> 0;
            };
        } else if (fileira[1].equals(fileira[2])) {
            return switch (fileira[1]) {
                case "🍒" -> aposta * 2;
                case "🍉" -> aposta * 3;
                case "🍋" -> aposta * 4;
                case "⭐" -> aposta * 6;
                case "🔔" -> aposta * 8;
                default -> 0;
            };
        }
        return 0;
    }
}