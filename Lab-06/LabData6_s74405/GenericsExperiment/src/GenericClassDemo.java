/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

// Name : NOR AISYAH SYAFIQAH BINTI MOHD ZAHIB
// Program: SMSK with KMA
// Course : CSF3104
// Lab : 4
// Date : 1/12

public class GenericClassDemo {
    public static void main(String[] args) {
        MyGenericClass<String, Integer> myGC =
                new MyGenericClass<>("Final", 2019);
        myGC.print();
    }
}
