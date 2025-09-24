/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ex02;
public class Main {
    public static void main(String[] args) {
        Dog dog1 = new Dog();
        System.out.println(dog1.speak());
        dog1.fetchBall();

        Cat cat1 = new Cat("Kitty", 2, 3.5);
        System.out.println(cat1.speak());
        cat1.chaseMouse();
        
    }
    
}
