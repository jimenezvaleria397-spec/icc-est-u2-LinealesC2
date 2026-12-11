package lineales;

import java.util.Stack;

import models.Person;

public class StackEjemplos {

    public StackEjemplos() {
        runEjemplo1();
        runEjemplo2();
        runEjemplo3();
        runEjemplo4();
    }

    private void runEjemplo1() {
        System.out.println("====== e1 - Stack con arreglo ======");
        int[] stack = new int[5];
        int size = 0;
        // size ++ le suma 1 y luego lo asigna a size, es decir, size = size + 1
        stack[size++] = 10;
        stack[size++] = 20;
        stack[size++] = 30;
        // Peek sirve para ver el elemento que está en la cima de la pila sin sacarlo
        System.out.println("Top -> Peek: " + stack[size - 1]);
        // Pop sirve para sacar el elemento que está en la cima de la pila y lo saca
        // -- size le resta 1 y luego lo asigna a size, es decir, size = size - 1
        int value = stack[--size];
        System.out.println("Saque -> " + value);
        System.out.println("new Top -> " + stack[size - 1]);
        System.out.println("Tamaño -> " + size);
        // Este sout me imprime la refencia de memoria del arreglo, no el tamaño del
        // arreglo
        System.out.println("Tamaño -> " + stack.length);
    }

    private void runEjemplo2() {
        System.out.println("====== e2 - Stack ======");
        // es una clase genérica que permite almacenar elementos de cualquier tipo de
        // dato
        Stack<Integer> stack = new Stack<>();
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);
        System.out.println("Tamaño -> " + stack.size());
        System.out.println("Tope\t " + stack.peek());
        System.out.println("Tamaño\t " + stack.size());
        System.out.println("Tope\t " + stack.pop());
        System.out.println("Tamaño\t " + stack.size());
        System.out.println("Pila\t " + stack);

    }
    private void runEjemplo3(){
        System.out.println("====== e3 - Stack con objetos ======");
        Stack<Person> stack = new Stack<>();
        stack.push(new Person(1, "Juan", 20));
        stack.push(new Person(2, "Maria", 22));
        stack.push(new Person(3, "Ana", 24));
        stack.push(new Person(4, "Pedro", 25));
        stack.push(new Person(5, "Juan", 30));
        System.out.println("Pila\t " + stack);
        System.out.println("--- e3 --- p2 ---");
        Person p = stack.pop();
        stack.pop();
        System.out.println(stack.pop());
        Person p2 = stack.peek();
        stack.push(p);
        System.out.println("Tamaño\t " + stack.size());

    }
    private void runEjemplo4(){
        System.out.println("====== e4 - validador ======");
        //(a+b) -> true
        //(a+b} -> false
        //[a+b} -> false
        //{(a) + (a+b)} -> true
        // Final vacia regrea true y si no regresa false
        //for + if
        String c = "{(a) + (a+b)}";
        Stack<Character> s = new Stack<>();
        for(int i = 0 ; i < c.length(); i++){
            char x = c.charAt(i);
            if(x == '(' || x == '[' || x == '{'){
                s.push(x);
            }
            if(x == ')' || x == ']' || x == '}'){
                char u = s.pop();
                if((x == ')' && u != '(')|| 
                (x == ']' && u != '[') ||
                (x == '}' && u != '{')){
                System.out.println(false);
                return;
                }
            }

        }
        System.out.println(s.isEmpty());
    
            
}

}
