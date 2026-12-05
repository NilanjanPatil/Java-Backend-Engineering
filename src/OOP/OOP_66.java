  package OOP;

  @FunctionalInterface
  interface Add{
       int add(int i, int j);
  }


  public class OOP_66 {
      public static void main(String[] args) {
          Add obj = new Add() {
              @Override
              public int add(int i, int j) {
                  return i + j;
              }
          };

          int result = obj.add(5, 7);
          System.out.println(result);

      }

  }
