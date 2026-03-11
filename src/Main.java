//У магазині при покупці товару на суму від S1 грн діє знижка p1% та p2%, –
// при покупці на суму від S2 грн (S1 < S2). На покупки сумою до S1 знижка не поширюється.
// Скласти програму, яка для заданих значень S1, S2, p1 та p2, за введеною з клавіатури
// вартістю покупки розраховує суму до сплати з урахуванням знижки.
void main() {
    Scanner scanner = new Scanner(System.in);
    int s1 = 500;
    int s2 = 1000;
    double p1 = 0.25;
    double p2 = 0.5;
    double price;

    System.out.println("Введіть суму:");
    double s = scanner.nextDouble();

    if (s < s1) {
        price = s;
        System.out.printf("Вартість покупки = %.2f", price);
    } else if (s >= s1 && s < s2) {
        price = s - (s * p1);
        System.out.printf("Вартість покупки = %.2f", price);
    } else {
        price = s - (s * p2);
        System.out.printf("Вартість покупки = %.2f", price);
    }

    scanner.close();
}
