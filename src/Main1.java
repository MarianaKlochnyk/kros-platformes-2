void main() {
    Scanner scanner = new Scanner(System.in);
    System.out.println("Введіть значення a:");
    double a = scanner.nextDouble();
    System.out.println("Введіть значення b:");
    double b = scanner.nextDouble();
    System.out.println("Введіть значення c:");
    double c = scanner.nextDouble();

    if (a == 0 && b == 0) {
        System.out.printf("Немає розв'язків");
        return;
    }

    double d = (c * a) * (c * a) + 4 * c * b;

    if (d < 0) {
        System.out.println("Немає розв'язків");
        return;
    }

    double x1 = (c * a + Math.sqrt(((c * a) * (c * a)) + 4 * c * b)) / 2;
    double x2 = (c * a - Math.sqrt(((c * a) * (c * a)) + 4 * c * b)) / 2;

    if (x1 > x2) {
        System.out.println("(-∞;" + String.format("%.2f", x2) + "]" + "[" + String.format("%.2f", x1) + ";+∞)");
        return;
    }
    if (x2 > x1) {
        System.out.println("(-∞;" + String.format("%.2f", x1) + "]" + "[" + String.format("%.2f", x2) + ";+∞)");
        return;
    }

    scanner.close();
}