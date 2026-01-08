public class Main {
    public static void main(String[] args) {
        Array numbers = new Array(5);
        numbers.insert(10);
        numbers.insert(20);
        numbers.insert(30);
        numbers.insert(40);
        System.err.println(numbers.indexOf(20));
        // numbers.removeAt(2);
        // numbers.indexOf(2);
        numbers.print();
    }
}