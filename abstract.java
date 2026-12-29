import java.util.*;

abstract class Plan {
    abstract void online();
}

class Imp extends Plan {
    void online() {
        System.out.println("new mobile");
    }
}

class testt {
    public static void main(String args[]) {
        Imp abc = new Imp();
        abc.online();
    }
}