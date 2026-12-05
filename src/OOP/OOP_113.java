package OOP;
// sealed/non-sealed class

sealed class Father permits Mother {

}

 sealed class Mother extends Father permits Daughter {

}

non-sealed class Son extends Daughter{

}

 sealed class Daughter extends Mother permits Son {

}

public class OOP_113 {
    public static void main(String[] args) {

    }
}
