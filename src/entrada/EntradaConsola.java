package entrada;

import java.util.Scanner;

public class EntradaConsola implements Entrada {
    Scanner sc;

    public EntradaConsola() {
        sc = new Scanner(System.in);
    }

    @Override
    public String capturarDato() {
        return sc.next();
    }
}
