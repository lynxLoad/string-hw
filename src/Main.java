public class Main {
    public static void main(String[] args) {

        // Задание 1
        taskBorder(1, true);

        String firstName = "Ivan";
        String middleName = "Ivanovich";
        String lastName = "Ivanov";
        String fullName = lastName + " " + firstName + " " + middleName;

        System.out.println("Ф. И. О. сотрудника — " + fullName);

        // Задание 2
        taskBorder(2, false);

        String fullNameUpper = fullName.toUpperCase();
        System.out.println("Ф. И. О. сотрудника для заполнения отчета — " + fullNameUpper);

        // Задание 3
        taskBorder(3, false);

        fullName = "Иванов Семён Семёнович";
        String fullNameWithE = fullName.replace("ё", "е");

        System.out.println("Данные Ф. И. О. сотрудника — " + fullNameWithE);
    }

    public static void taskBorder(int taskNum, boolean isStart) {
        if (isStart == false) {
            System.out.println("-------------------------------");
        }

        System.out.println("ЗАДАЧА " + taskNum);
    }
}