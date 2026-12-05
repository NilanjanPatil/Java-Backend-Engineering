  package OOP;

  class book {
    public String GetABook(int cost) {
        if (cost >= 500)
            return "Book";
        else
            return "Nothing";
    }
}

  public class OOP_2 {
    public static void main(String[] args) {

        book b = new book();
        String str = b.GetABook(500);
        System.out.println(str);

    }
}
