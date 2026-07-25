import java.util.Stack;

public class HolaMundo {
     void main() {

        Stack<String> miPila = new Stack<>();

        miPila.push("Hola");
        miPila.push("Mundo");
        miPila.push("Programación II");

        System.out.println(miPila.peek());

        System.out.println(miPila.pop());

        System.out.println(miPila.pop());

        System.out.println(miPila.pop());

    }
}