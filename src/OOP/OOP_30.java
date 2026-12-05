  package OOP;
  // Access Modifiers


  // 4 Access Modifiers In Java

  // 1. Public - Accessible From Anywhere. (any package, any class).
  // 2. Protected - Accessible in Same Package + in Child Class Of Other Package (via inheritance).
  // 3. Default - (no keyword) Accessible Only In Same Package. No Access From Other Package.
  // 4. Private - Accessible Only Inside The Same Class. (most strict).

  public class OOP_30 {

    public int a = 1;     // public: open to all.
    protected int b = 2; // protected: package + child class.
    int c = 3;          // default: package only.
    private int d = 4; // private: class only.

    public static void main(String[] args) {
      OOP_30 obj = new OOP_30();

      // All 4 Are Accessible Here Because we Are Inside The Same Class.
      System.out.println(obj.a);
      System.out.println(obj.b);
      System.out.println(obj.c);
      System.out.println(obj.d);
    }
  }

  // Key Rule For Class: A Public Class Must Be In A File With The Same Name.
  // Example: public class Demo_9 Must Be Inside Demo_9.java.
  // Non-public class Cannot Be Accessible From Another Package, Even If Its Field Is public.
