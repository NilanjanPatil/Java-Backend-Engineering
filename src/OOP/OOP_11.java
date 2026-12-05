  package OOP;

  // Encapsulation
  class Movie
  {
      private String genre;
      private String name;
      private double rating;

      public Movie(String genre, String name, double rating) // Parameterized Constructor
      {
          this.genre = genre;
          this.name = name;
          this.rating = rating;
      }

      public String getGenre() {
          return genre;
      }

      public String getName() {
          return name;
      }

      public double getRating() {
          return rating;
      }
  }

  public class OOP_11 {
    public static void main(String[] args) {

        Movie obj = new Movie("Action", "Sholay", 5.0);



        System.out.println("Genre:- " + obj.getGenre() + " | " + "Name:- " + obj.getName() + " | " + "Rating:- " + obj.getRating());

    }
}
