/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

// Name: NOR AISYAH SYAFIQAH BINTI MOHD ZAHIB 
// PROGRAM: SMSK(KMA)
// COURSE: CSF3104
// LAB: CSF3104
// DATE: 17/11/25

public class PhoneBook {
    int id;
    String name;
    String phoneNumber;

    public PhoneBook(int id, String name, String phoneNumber) {
        this.id = id;
        this.name = name;
        this.phoneNumber = phoneNumber;
    }

    public String toString() {
        return id + ": " + name + " - " + phoneNumber;
    }
}
