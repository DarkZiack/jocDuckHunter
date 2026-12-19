import java.util.Random;
import java.util.Scanner;

public class joc {

    static Random random = new Random();

    // Posicions de les figures
    static int jx, jy; // Jugador
    static int dx, dy; // Pollet (Duck)
    static int gx, gy; // Guineu
    static int sx, sy; // Sortida (X)

    static int amplada;
    static int alcada;

    public static void main(String[] args) {
        Scanner teclat = new Scanner(System.in);

        // 1. Demanar la mida del tauler
        amplada = demanarNumero(teclat, "Amplada (x) entre 20 i 40: ", 20, 40);
        alcada = demanarNumero(teclat, "Alçada (y) entre 10 i 20: ", 10, 20);

        // 2. Col·locar les figures aleatòriament (totes en cel·les diferents)
        colocarFigures();

        boolean polletSalvat = false;
        boolean acabat = false;

        System.out.println();
        System.out.println("Mou-te amb W (amunt), A (esquerra), S (avall), D (dreta).");
        System.out.println("Salva el pollet (D) abans que la guineu (G) i porta'l a la sortida (X).");

        while (!acabat) {
            dibuixarTauler();

            System.out.print("Moviment (W/A/S/D): ");
            String entrada = teclat.nextLine().trim().toUpperCase();
            if (entrada.length() == 0) {
                continue;
            }
            char tecla = entrada.charAt(0);

            int nouX = jx;
            int nouY = jy;
            if (tecla == 'W') {
                nouY--;
            } else if (tecla == 'S') {
                nouY++;
            } else if (tecla == 'A') {
                nouX--;
            } else if (tecla == 'D') {
                nouX++;
            } else {
                System.out.println("Tecla no vàlida.");
                continue;
            }


            if (nouX < 0 || nouX >= amplada || nouY < 0 || nouY >= alcada) {
                System.out.println("No pots sortir del tauler!");
                continue;
            }

            int abansX = jx;
            int abansY = jy;
            jx = nouX;
            jy = nouY;


            if (jx == gx && jy == gy) {
                dibuixarTauler();
                System.out.println("Has anat contra la guineu! HAS PERDUT.");
                break;
            }
            if (!polletSalvat && jx == dx && jy == dy) {
                polletSalvat = true;
                System.out.println("Has salvat el pollet! Ara porta'l a la X.");
            }
            if (polletSalvat) {
                dx = abansX;
                dy = abansY;
            }
            if (polletSalvat && jx == sx && jy == sy) {
                dibuixarTauler();
                System.out.println("Has portat el pollet a la sortida! HAS GUANYAT!");
                break;
            }

            int objectiuX;
            int objectiuY;
            if (polletSalvat) {
                objectiuX = jx;
                objectiuY = jy;
            } else {
                objectiuX = dx;
                objectiuY = dy;
            }
            moureGuineu(objectiuX, objectiuY);
            if (!polletSalvat && gx == dx && gy == dy) {
                dibuixarTauler();
                System.out.println("La guineu ha atrapat el pollet! HAS PERDUT.");
                acabat = true;
            } else if (gx == jx && gy == jy) {
                dibuixarTauler();
                System.out.println("La guineu t'ha atrapat! HAS PERDUT.");
                acabat = true;
            } else if (polletSalvat && gx == dx && gy == dy) {
                dibuixarTauler();
                System.out.println("La guineu ha atrapat el pollet! HAS PERDUT.");
                acabat = true;
            }
        }
        teclat.close();
    }

    static int demanarNumero(Scanner teclat, String missatge, int min, int max) {
        int numero = 0;
        boolean correcte = false;
        while (!correcte) {
            System.out.print(missatge);
            String linia = teclat.nextLine().trim();
            try {
                numero = Integer.parseInt(linia);
                if (numero >= min && numero <= max) {
                    correcte = true;
                } else {
                    System.out.println("Ha de ser entre " + min + " i " + max + ".");
                }
            } catch (NumberFormatException e) {
                System.out.println("Introdueix un número vàlid.");
            }
        }
        return numero;
    }

    static void colocarFigures() {
        jx = random.nextInt(amplada);
        jy = random.nextInt(alcada);
        do {
            dx = random.nextInt(amplada);
            dy = random.nextInt(alcada);
        } while (dx == jx && dy == jy);
        do {
            gx = random.nextInt(amplada);
            gy = random.nextInt(alcada);
        } while ((gx == jx && gy == jy) || (gx == dx && gy == dy));
        do {
            sx = random.nextInt(amplada);
            sy = random.nextInt(alcada);
        } while ((sx == jx && sy == jy) || (sx == dx && sy == dy) || (sx == gx && sy == gy));
    }
    static void moureGuineu(int objectiuX, int objectiuY) {
        int difX = objectiuX - gx;
        int difY = objectiuY - gy;
        if (Math.abs(difX) >= Math.abs(difY) && difX != 0) {
            if (difX > 0) {
                gx++;
            } else {
                gx--;
            }
        } else if (difY != 0) {
            if (difY > 0) {
                gy++;
            } else {
                gy--;
            }
        }
    }

    static void dibuixarTauler() {
        System.out.println();
        for (int y = 0; y < alcada; y++) {
            for (int x = 0; x < amplada; x++) {
                char c = '.';
                if (x == sx && y == sy) {
                    c = 'X';
                }
                if (x == dx && y == dy) {
                    c = 'D';
                }
                if (x == gx && y == gy) {
                    c = 'G';
                }
                if (x == jx && y == jy) {
                    c = 'J';
                }
                System.out.print(c + " ");
            }
            System.out.println();
        }
        System.out.println();
    }
}