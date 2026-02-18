package org.example;

import java.util.Random;

// Клас Прямокутник (за аналогією до класу Rhombus з презентації)
class Rectangle {

    Dot A, B, C, D;
    double P; // Ключ (Периметр)
    double S; // Площа

    public Rectangle() {
        createRectangle();
        // Перевірка на правильність фігури з такими координатами
        while (!check()) {
            createRectangle();
        }
        P = perimetr();
        S = area();
    }

    public void createRectangle() {
        // Формування прямокутника з використанням програмного генератору
        A = new Dot();
        B = new Dot();

        // Будуємо перпендикулярні вектори для утворення прямого кута
        double dx = B.X - A.X;
        double dy = B.Y - A.Y;

        Random rand = new Random();
        double scale = rand.nextDouble() * 2 + 0.5; // випадковий коефіцієнт для іншої сторони

        C = new Dot(B.X - dy * scale, B.Y + dx * scale);
        D = new Dot(A.X - dy * scale, A.Y + dx * scale);
    }

    public boolean check() {
        double AB = sideLength(A, B);
        double BC = sideLength(B, C);
        double CD = sideLength(C, D);
        double AD = sideLength(A, D);

        double d1 = sideLength(A, C);
        double d2 = sideLength(B, D);

        // Перевірка: протилежні сторони рівні та діагоналі рівні (з урахуванням похибки double)
        return (
            Math.abs(AB - CD) < 0.001 &&
            Math.abs(BC - AD) < 0.001 &&
            Math.abs(d1 - d2) < 0.001 &&
            AB > 0 &&
            BC > 0
        );
    }

    private double sideLength(Dot start, Dot end) {
        return Math.sqrt(
            Math.pow((start.X - end.X), 2) + Math.pow((start.Y - end.Y), 2)
        );
    }

    public double area() {
        return sideLength(A, B) * sideLength(B, C);
    }

    public double perimetr() {
        return 2 * (sideLength(A, B) + sideLength(B, C));
    }

    // Для наочності роботи програми слід форматувати дані
    @Override
    public String toString() {
        return String.format(
            "A(%.2f;%.2f), B(%.2f;%.2f), C(%.2f;%.2f), D(%.2f;%.2f) | P(Key) = %.2f | Area = %.2f",
            A.X,
            A.Y,
            B.X,
            B.Y,
            C.X,
            C.Y,
            D.X,
            D.Y,
            P,
            S
        );
    }
}
