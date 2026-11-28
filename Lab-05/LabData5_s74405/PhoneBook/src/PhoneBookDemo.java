/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

// Name: NOR AISYAH SYAFIQAH BINTI MOHD ZAHIB 
// PROGRAM: SMSK(KMA)
// COURSE: CSF3104
// LAB: CSF3104
// DATE: 17/11/25

import java.util.Deque;
import java.util.ArrayDeque;
import java.util.Scanner;

public class PhoneBookDemo {

    public static void main(String[] args) {
        Deque<PhoneBook> phoneBookDeque = new ArrayDeque<>();

        phoneBookDeque.offer(new PhoneBook(1, "Pendaftar UMT", "096684342"));
        phoneBookDeque.offer(new PhoneBook(2, "Jabatan Pengurusan Akademi UMT", "096684219"));
        phoneBookDeque.offer(new PhoneBook(3, "Fakulti Teknologi Kejuruteraan Kelautan dan Informatik", "096683220"));

        System.out.println("-- PhoneBook Records --");
        for (PhoneBook record : phoneBookDeque) {
            System.out.println(record);
        }

        Scanner scanner = new Scanner(System.in);
        System.out.print("\nEnter name to search: ");
        String input = scanner.nextLine();

        String foundNumber = searchPhoneNumber(phoneBookDeque, input);

        if (foundNumber != null) {
            System.out.println("Phone number: " + foundNumber);
        } else {
            System.out.println("Record not found.");
        }

        scanner.close();
    }

    public static String searchPhoneNumber(Deque<PhoneBook> phoneBookDeque, String keyword) {
        for (PhoneBook record : phoneBookDeque) {
            if (record.name.toLowerCase().contains(keyword.toLowerCase())) {
                return record.phoneNumber;
            }
        }
        return null;
    }
}
