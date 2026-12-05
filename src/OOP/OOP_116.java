package OOP;

record NilanjanPatil (String character, int UniqueIdentityNumber) {

  public NilanjanPatil {

        if (UniqueIdentityNumber != 22)
            throw new IllegalArgumentException("Wrong Unique Identity Number..!!");

    }
}

public class OOP_116 {
    public static void main(String[] args) {

        NilanjanPatil personality = new NilanjanPatil("Straightforward-Bold-Tough", 22);

        System.out.println(personality);

    }
}
