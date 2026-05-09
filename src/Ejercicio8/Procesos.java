package Ejercicio8;

public class Procesos {
    public static int AsignaGrado(int ausencias, int defectuosos, int producidos) {
        boolean condicion1, condicion2, condicion3;
        condicion1 = VerificaAusencias(ausencias);
        condicion2 = VerificaDefectuosos(defectuosos);
        condicion3 = VerificaProducidos(producidos);
        if (!condicion1 && !condicion2 && !condicion3)
            return 5;
        if (condicion1 && !condicion2 && !condicion3)
            return 7;
        if (!condicion1 && condicion2 && !condicion3)
            return 8;
        if (!condicion1 && !condicion2 && condicion3)
            return 9;
        if (condicion1 && condicion2 && !condicion3)
            return 12;
        if (condicion1 && !condicion2 && condicion3)
            return 13;
        if (!condicion1 && condicion2 && condicion3)
            return 15;
        if (condicion1 && condicion2 && condicion3)
            return 20;
        return 0;
    }

    private static boolean VerificaAusencias(int ausencias) {
        return ausencias <= 3;
    }

    private static boolean VerificaDefectuosos(int defectuosos) {
        return defectuosos < 300;
    }

    private static boolean VerificaProducidos(int producidos) {
        return producidos > 10000;
    }
}
