import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double temperatura;
        int ventilador;

        System.out.print("Digite a temperatura da estufa:");
        temperatura = sc.nextDouble();

        System.out.print("O ventilador respondeu? (1-Sim / 2-Nao):");
        ventilador = sc.nextInt();

        Estufa estufa = new Estufa(temperatura);
        Ventilador vent = new Ventilador(ventilador);

        try {

            if (estufa.getTemperatura() > 100 || estufa.getTemperatura() < -50) {
                throw new LeituraInconsistenteException();
            }

            System.out.println("Temperatura atual: " + estufa.getTemperatura() + "C");

            if (estufa.getTemperatura() > 30) {

                System.out.println("Ligando ventilador");

                if (vent.getResposta() == 2) {
                    throw new FalhaException();
                }

                System.out.println("Ventilador ligado");

            } else if (estufa.getTemperatura() < 15) {

                System.out.println("Ligando aquecedor");
                System.out.println("Aquecedor ligado");

            } else {

                System.out.println("Temperatura estavel");
            }

        } catch (LeituraInconsistenteException e) {

            System.out.println(e.getMessage());

        } catch (FalhaException e) {

            System.out.println(e.getMessage());

        } finally {

            System.out.println("Log atualizado");
        }

        sc.close();
    }
}