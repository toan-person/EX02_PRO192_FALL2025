/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ex02;
public class Cat extends Pet {
    public Cat() {
        super();
    }

    public Cat(String name, int age, double weight) {
        super(name, age, weight);
    }
    public String speak() {
        return "Cat is meowing"; 
    }
    public void chaseMouse(){
        System.out.println("Cat is chasing a mouse!");
    }


    
    
    
    
}
