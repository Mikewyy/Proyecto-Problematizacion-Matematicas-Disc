//Mike S
package logica;

import java.util.Scanner;
public class OperadoreLogicos {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);//Guardar datos

        int opc;
        boolean salir = false;

        while(!salir){
            try {
                System.out.printf("""
                --- PROYECTO DE PROBLEMATIZACIÓN ---
                1. -p o -(r y -p)
                2. (-p o s) y (-s o-q)
                3. Salir
                Escoja una opcion:\s""");
                opc = Integer.parseInt(entrada.nextLine());

                switch (opc) {
                    case 1 -> opcion1(entrada);
                    case 2 -> opcion2(entrada);
                    case 3 -> {
                        System.out.println("Gracias por usar nuestro sistema.");
                        salir = true;
                    }
                    default -> System.out.println("Opcion invalida: " + opc);
                }

            } catch (Exception e) {
                System.out.println("Ocurrio un error: " + e.getMessage());
            }
        }
    }

    public static void opcion1(Scanner entrada){
        System.out.println("Expresion escogida: -p o -(r y -p)");
        System.out.print("Ingrese el valor de verdad de P (V/F): ");
        String p0 = entrada.nextLine(); //Guardamos el primer carácter

        System.out.print("Ingrese el valor de verdad de R (V/F): ");
        String r0 = entrada.nextLine();
        boolean p1=false;
        boolean r1=false;
        boolean valorFinal=false;
        //Si el usuario escribe "V" se asigna true, si escribe "F" se asigna false
        p1 = (p0.equals("V") ? true : false);
        r1 = (r0.equals("V") ? true : false);

        valorFinal=(r1 && !p1 ? true : false);
        System.out.printf("""
                \nPaso 1: r y -p
                Resultado: %s\n\n""",valorFinal);

        System.out.printf("""
                Paso 2: -(r y -p)
                Resultado: %s\n\n""",!valorFinal);

        valorFinal = (!p1 || !valorFinal ? true : false);
        System.out.printf("""
                Paso 3: -p o -(r y -p)
                Resultado: %s\n\n""",valorFinal);
    }

    public static void opcion2(Scanner entrada){
        System.out.println("Expresion escogida: (-p o s) y (-s o-q)");
        System.out.print("Ingrese el valor de verdad de P (V/F): ");
        String p0 = entrada.nextLine(); //Guardamos el primer carácter

        System.out.print("Ingrese el valor de verdad de S (V/F): ");
        String s0 = entrada.nextLine();

        System.out.print("Ingrese el valor de verdad de Q (V/F): ");
        String q0 = entrada.nextLine();

        boolean p1=false;
        boolean s1=false;
        boolean q1=false;
        boolean pOs = false;
        boolean sOq = false;
        boolean valorFinal=false;

        //Si el usuario escribe "V" se asigna true, si escribe "F" se asigna false
        p1 = (p0.equals("V") ? true : false);
        s1 = (s0.equals("V") ? true : false);
        q1 = (q0.equals("V") ? true : false);

        pOs = (!p1 || s1 ? true : false);
        System.out.printf("""
                \n- Paso 1: (-p o s)
                Resultado: %s\n\n""",pOs);

        sOq = (!s1 || !q1 ? true : false);
        System.out.printf("""
                \n- Paso 2: (-s o -q)
                Resultado: %s\n\n""",sOq);

        valorFinal = (pOs && sOq ? true : false);
        System.out.printf("""
                \n- Paso 3: (-p o s) y (-s o-q)
                Resultado: %s\n\n""",sOq);

    }
}