public class App {
    public static void main(String[] args) throws Exception {
        try {
            double nota1  = Double.parseDouble(System.console().readLine("Introduzca la primera nota: "));
            double nota2  = Double.parseDouble(System.console().readLine("Introduzca la segunda nota: "));
            double nota3  = Double.parseDouble(System.console().readLine("Introduzca la tercera nota: "));
            double media = (nota1+nota2+nota3)/3;
            System.out.printf("La su nota media es de: %.2f%n", media);
            
        } catch (NumberFormatException e) {
            System.err.println("Introduzca un número porfavor.");
            System.err.println(e);
        } catch (Exception e) {
            System.err.println("Un error inesperado ha ocurrido.");
            System.err.println(e);
        }
    }
}
