// =======================================
// ЛАБОРАТОРНАЯ РАБОТА №5
// Введение в классы (Java)
// =======================================



// ---------- ЗАДАНИЕ 1 ----------
class SymbolClass {
    private char symbol;

    public void setSymbol(char s) {
        symbol = s;
    }

    public int getSymbolCode() {
        return (int) symbol;
    }

    public void printInfo() {
        System.out.println("Символ: " + symbol + ", код: " + (int) symbol);
    }
}



// ---------- ЗАДАНИЕ 2 ----------
class CharRange {
    char a;
    char b;

    public void printRange() {
        char start = a < b ? a : b;
        char end = a < b ? b : a;

        for (char c = start; c <= end; c++) {
            System.out.print(c + " ");
        }
        System.out.println();
    }
}



// ---------- ЗАДАНИЕ 3 ----------
class IntPair {
    int x;
    int y;

    IntPair() {
        x = 0;
        y = 0;
    }

    IntPair(int a) {
        x = a;
        y = 0;
    }

    IntPair(int a, int b) {
        x = a;
        y = b;
    }
}



// ---------- ЗАДАНИЕ 4 ----------
class MixedField {
    char ch;
    int num;

    MixedField(int n, char c) {
        num = n;
        ch = c;
    }

    MixedField(double d) {
        int intPart = (int) d;
        int fracPart = (int) ((d - intPart) * 100);
        ch = (char) intPart;
        num = fracPart;
    }
}



// ---------- ЗАДАНИЕ 5 ----------
class LimitedInt {
    private int value;

    LimitedInt() {
        value = 0;
    }

    LimitedInt(int v) {
        setValue(v);
    }

    public void setValue() {
        value = 0;
    }

    public void setValue(int v) {
        value = v > 100 ? 100 : v;
    }

    public int getValue() {
        return value;
    }
}



// ---------- ЗАДАНИЕ 6 ----------
class MinMax {
    private int min;
    private int max;

    MinMax() {
        min = 0;
        max = 0;
    }

    MinMax(int a, int b) {
        min = Math.min(a, b);
        max = Math.max(a, b);
    }

    public void setValues(int a) {
        min = Math.min(min, a);
        max = Math.max(max, a);
    }

    public void setValues(int a, int b) {
        setValues(a);
        setValues(b);
    }

    public void printValues() {
        System.out.println("min = " + min + ", max = " + max);
    }
}



// ---------- ЗАДАНИЕ 7 (TIMUS) ----------
// Timus-коды ЗАКОММЕНТИРОВАНЫ ПРАВИЛЬНО
// НЕ РЕДАКТИРУЙ /* и */



/*
// ===== TIMUS 1585 — Penguins =====
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();

        int emperor = 0;
        int little = 0;
        int macaroni = 0;

        for (int i = 0; i < n; i++) {
            String s = sc.nextLine();
            if (s.equals("Emperor Penguin")) emperor++;
            else if (s.equals("Little Penguin")) little++;
            else macaroni++;
        }

        if (emperor >= little && emperor >= macaroni)
            System.out.println("Emperor Penguin");
        else if (little >= emperor && little >= macaroni)
            System.out.println("Little Penguin");
        else
            System.out.println("Macaroni Penguin");
    }
}
*/



/*
// ===== TIMUS 1313 — Some Words about Sport =====
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] a = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        for (int k = 0; k < n; k++) {
            for (int i = k, j = 0; i >= 0; i--, j++) {
                System.out.print(a[i][j] + " ");
            }
        }

        for (int k = 1; k < n; k++) {
            for (int i = n - 1, j = k; j < n; i--, j++) {
                System.out.print(a[i][j] + " ");
            }
        }
    }
}
*/



// ---------- MAIN ДЛЯ ПРОВЕРКИ ----------
public class Main {
    public static void main(String[] args) {

        SymbolClass s = new SymbolClass();
        s.setSymbol('A');
        s.printInfo();

        CharRange r = new CharRange();
        r.a = 'A';
        r.b = 'D';
        r.printRange();

        IntPair p = new IntPair(5, 10);
        System.out.println(p.x + " " + p.y);

        MixedField m = new MixedField(65.12);
        System.out.println(m.ch + " " + m.num);

        LimitedInt l = new LimitedInt(150);
        System.out.println(l.getValue());

        MinMax mm = new MinMax(3, 7);
        mm.setValues(1, 10);
        mm.printValues();
    }
}