package OOP;

sealed interface Grandfather permits Grandmother {

}

sealed interface Grandmother extends Grandfather permits Uncle {

}

sealed interface Uncle extends Grandmother permits Aunty  {

}

non-sealed interface Aunty extends Uncle {

}

public class OOP_114 {
    public static void main(String[] args) {

    }
}
