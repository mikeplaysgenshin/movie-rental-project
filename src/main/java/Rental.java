public class Rental{
  private String Genre;
  private Movie movie;
  private int daysLate;
  private int customerID;
  private String MovieID;
  public Rental(Movie theMovie, int theDaysLate,int thecustomerID, String theMovieID){
    movie = theMovie;
    daysLate = theDaysLate;
    customerID = thecustomerID;
    MovieID = theMovieID;
    Genre = theMovie.getGenre();
  }
  public Movie getMovie(){
    return movie;
  }
  public int getDaysLate(){
    return daysLate;
  }
  public void setMovie(Movie theMovie){
    movie = theMovie;
  }
  public void setDaysLate(int theDaysLate){
    daysLate = theDaysLate;
  }
  public double getLateFee(){
    return movie.calculateLateFees(daysLate);
  }
}
