public class App {
    public static void main(String[] args) throws Exception {
        boolean correcto = false;
        long numero = 0;
        while(!correcto){
            try{
                numero = Long.parseLong(System.console().readLine("Por favor, introduzca un número entero positivo: "));
                correcto = (numero < 0 )?false:true;
                if (!correcto)
                System.out.println("Introduzca un número positivo y entero por favor.");
            } catch (NumberFormatException ex){
                System.out.println("Introduzca un número valido.");
            } catch (Exception e){
                System.out.println("Ha ocurrido un error inesperado");
            }
        }
        long aux = numero *10 +1;
        long volteado = 0;
        int contImp = 0;
        int contPar = 0;
        while (aux > 0){
            volteado = (volteado*10)+(aux % 10);
            aux /=10;
        }
        while (volteado > 1){
            aux = (aux * 10)+(volteado % 10);
            int n = (int)(volteado % 10);
            if (n % 2 != 0)
                contImp++;
            else if (n % 2 == 0)
                contPar++;
            volteado /=10;
        }
        System.out.println("El "+numero+" contiene "+contPar+" dígitos pares y "+contImp+" dígitos impares.");
    }
}
