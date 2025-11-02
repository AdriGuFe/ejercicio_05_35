public class App {
    public static void main(String[] args) throws Exception {
        try {
            System.out.print("Por favor, introduzca la altura de la X: ");
            int altura = Integer.parseInt(System.console().readLine());
            if (altura < 3 || altura % 2 == 0) {
                System.out.println("Datos incorrectos. Debe introducir una altura impar mayor o igual a 3");
            } else {
                for (int i = 0; i < altura; i++) {
                    for (int j = 0; j < altura; j++) {
                        if ((j == i) || (j == altura - i - 1)) {
                            System.out.print("*");
                        } else {
                            System.out.print(" ");
                        }
                    }
                    System.out.println();
                }
            }
        } catch (NumberFormatException e) {
            System.out.println("Error, entrada no válida");
        } catch (Exception e) {
            System.out.println("Error, inesperado");
        }

    }
}
