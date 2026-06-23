public class Main {
    public static void main(String[] args) {
        System.out.println("=== Лабораторна робота 1.5 - Варіант 1 (3 рівень) ===");
        System.out.println("Виконала: Світлана Єна\n");

        BinarySearchTree tree = new BinarySearchTree();

        // Дані
        tree.insert(new Student("Іванов", "Андрій", "ІП", 3, "контракт"));
        tree.insert(new Student("Петренко", "Олена", "ІП", 2, "бюджет"));
        tree.insert(new Student("Сидоренко", "Максим", "ІП", 3, "контракт"));
        tree.insert(new Student("Коваленко", "Марія", "ІП", 1, "бюджет"));
        tree.insert(new Student("Шевченко", "Дмитро", "ІП", 3, "контракт"));
        tree.insert(new Student("Бондаренко", "Анна", "ІП", 3, "бюджет"));
        tree.insert(new Student("Мельник", "Сергій", "ІП", 3, "контракт"));
        tree.insert(new Student("Ткаченко", "Ірина", "ІП", 3, "контракт"));
        tree.insert(new Student("Кравченко", "Олексій", "ІП", 3, "контракт"));

        System.out.println("1. Вміст BST-дерева (Inorder обхід):");
        tree.inorder();

        System.out.println("\n2. Виконання завдання (підрахунок контрактників на 3 курсі):");
        tree.countContractThirdYear();

        System.out.println("\n=== Лабораторна робота 1.5 виконана успішно (3 рівень) ===");
    }
}