import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Process> processes = new ArrayList<>();
        List<String> processNames = new ArrayList<>();
        List<Long> processPids = new ArrayList<>();
        System.out.println("Запуск 3 процессов:");
        for (int i = 0; i < 3; i++) {
            System.out.print("Введите имя процесса (notepad, winver, mspaint): ");
            String name = scanner.nextLine();
            try {
                Process process = Runtime.getRuntime().exec(name);
                processes.add(process);
                processNames.add(name);
                processPids.add(process.pid());
                System.out.println(name + " запущен (PID: " + process.pid() + ")");
            } catch (IOException e) {
                System.out.println("Ошибка запуска: " + name);
                i--;
            }
        }
        for (int i = 0; i < processes.size(); i++) {
            Process process = processes.get(i);
            System.out.print("Завершить " + processNames.get(i) + "? (д/н): ");
            String answer = scanner.nextLine().toLowerCase();
            if (answer.equals("д")) {
                try {
                    process.destroy();
                    if (process.isAlive()) {
                        process.destroyForcibly();
                    }
                    System.out.println(processNames.get(i) + " завершен");
                } catch (Exception e) {
                    System.out.println("Не удалось завершить " + processNames.get(i));
                }
            } else {
                System.out.println(processNames.get(i) + " оставлен запущенным");
            }
        }
        System.out.println("\n=== Список всех PID запущенных приложений ===");
        if (processPids.isEmpty()) {
            System.out.println("Не было запущено ни одного процесса");
        } else {
            for (int i = 0; i < processPids.size(); i++) {
                System.out.println((i + 1) + ". " + processNames.get(i) + " - PID: " + processPids.get(i));
            }
        }
    }
}