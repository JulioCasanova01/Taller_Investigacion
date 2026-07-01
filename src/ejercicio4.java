package src;

public class ejercicio4 {
     public static void main(String[] args){
        //Forma tradicional (con if repetido):
        int dia = 6;
        if (dia == 6 || dia == 7) {
            System.out.println("Fin de semana");
        }
        //Forma abreviada (switch con fall-through):
        switch (dia) {
            case 6:
            case 7:
                System.out.println("Fin de semana");
                break;
            default:
                System.out.println("Día laboral");
        }

    }
}
