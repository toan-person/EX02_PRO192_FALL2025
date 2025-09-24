/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ex02;

/**
 *
 * @author Admin
 */
public class Dog extends Pet {
    public Dog() {
        super();
    }

    public Dog(String name, int age, double weight) {
        super(name, age, weight);
    }
    public String speak() {
        return "Dog is barking";
    }
    public void fetchBall() {
        System.out.println("Dog is fetching the ball!");
    }
    
}
