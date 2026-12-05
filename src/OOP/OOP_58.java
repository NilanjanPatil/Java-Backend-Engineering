  package OOP;
  // Enumeration

  enum Week {

      Monday, Tuesday, Wednesday, Thursday, Friday, Saturday, Sunday;
  }


  public class OOP_58 {
    public static void main(String[] args) {

        Week w = Week.Saturday;
        System.out.println(w);

        System.out.println("---------------");

        w = Week.Tuesday;
        System.out.println(w.ordinal());

        System.out.println("---------------");

        System.out.println(w.getClass().getSuperclass());

        System.out.println("---------------");

        Week [] ww = Week.values();

        for (Week we : ww) {
            System.out.println(we);
        }

        System.out.println("---------------");

        for (Week we : ww) {
            System.out.println(we + ":" + we.ordinal());
        }

        System.out.println("---------------");

       Week wk = Week.Friday;
       if (wk == Week.Monday)
           System.out.println("Today's Menu:- Pav Bhaji");

       else if (wk == Week.Tuesday) {
           System.out.println("Today's Menu:- Dal Fry");

       } else if (wk == Week.Wednesday) {
           System.out.println("Today's Menu:- Chicken Biryani");

       } else if (wk == Week.Thursday) {
           System.out.println("Today's Menu:- Khir");

       } else if (wk == Week.Friday) {
           System.out.println("Today's Menu:- Anda Bhurji");

       } else if (wk == Week.Saturday) {
           System.out.println("Today's Menu:- Chole-Bhature");

       } else
           System.out.println("Today's Menu:- Mutton Curry");

        System.out.println("---------------");

        switch (wk) {
            case Monday:
                System.out.println("Only Veg");
                break;

            case Tuesday:
                System.out.println("Veg + Non-Veg");
                break;

            case Wednesday:
                System.out.println("Only Non-Veg");
                break;

            case Thursday:
                System.out.println("Fasting");
                break;

            case Friday:
                System.out.println("Only Fruits");
                break;

            case Saturday:
                System.out.println("Only Fruits + Dry-Fruits");
                break;

            default:
                System.out.println("Heavy Non-Veg");
                break;
        }
        System.out.println("---------------");







    }
}
