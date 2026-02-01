import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<String> list = new ArrayList<>();

        while (true) {
            System.out.println();
            System.out.println("Выберите операцию:\n\n0. Выход из программы\n1. Добавить дело\n2. Показать дела\n3. Удалить дело по номеру\n4. Удалить дело по названию");
            System.out.print("Ваш выбор: ");

            int operationNumber = Integer.parseInt(scanner.nextLine());

            if (operationNumber == 0) {
                break;
            }

            if (operationNumber == 1) {
                System.out.print("Введите название задачи: ");

                String name = scanner.nextLine();
                list.add(name);

                System.out.println("Добавлено!");
            }

            if (operationNumber == 2) {
                printList(list);
            }

            if (operationNumber == 3) {
                ListIterator<String> listIterator = list.listIterator();

                System.out.print("Введите номер для удаления: ");
                String deleteInput = scanner.nextLine();
                int deleteInputIdx = Integer.parseInt(deleteInput) - 1;

                if (deleteInputIdx < 0 || deleteInputIdx >= list.size()) {
                    System.out.println("Индекс вне диапазона");
                } else {
                    for (int i = 0; i <= deleteInputIdx; i++) {
                        listIterator.next();
                    }

                    listIterator.remove();
                    System.out.println("Удалено!");
                }

                printList(list);
            }

            if (operationNumber == 4) {
                ListIterator<String> listIterator = list.listIterator();

                System.out.print("Введите задачу для удаления: ");
                String deleteInputEl = scanner.nextLine();

                while (listIterator.hasNext()) {
                    String currentEl = listIterator.next();
                    if (currentEl.equalsIgnoreCase(deleteInputEl)) {
                        listIterator.remove();
                        System.out.println("Удалено!");
                    }
                }

                printList(list);
            }
        }

        scanner.close();
    }

    public static void printList(List<String> list) {
        if (list.isEmpty()) {
            System.out.println("Список дел пуст.");
            return;
        }

        ListIterator<String> listIterator = list.listIterator();

        System.out.println("Ваш список дел:");

        while (listIterator.hasNext()) {
            int currentIdx = listIterator.nextIndex() + 1;
            String currentEl = listIterator.next();
            System.out.println(currentIdx + ". " + currentEl);
        }
    }
}
