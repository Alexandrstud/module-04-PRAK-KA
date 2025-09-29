package prak_4_web;

import java.util.Scanner;
public class main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Выберите тип файла (1 - отчет, 2 - резюме, 3 - письмо):");
        int choice = scanner.nextInt();

        DocumentCreater documentC;
        switch (choice) {
            case 1:
                documentC = new ReportCreater();
                break;
            case 2:
                documentC = new Resumecreater();
                break;
            case 3:
                documentC = new LetterCreater();
                break;
            default:
                System.out.println("Тип файла не распознан.");
                return;
        }
        Document document = documentC.CreateDocument();
        document.Open();
    }
}