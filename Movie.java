public class Movie{
  private String MPAArating;
  private int IDnum;
  private String title; 
  private String Producer;
  private String Genre;
  public Movie(String theTitle, int theIDnum, String theMPAArating,String theProducer,String theGenre){
    title = theTitle;
    IDnum = theIDnum;
    MPAArating = theMPAArating;
    Producer = theProducer;
    Genre = theGenre;
  }
  public String getGenre(){
    return Genre;
  }
  public void setGenre(String theGenre){
    Genre = theGenre;
  }
  public String getProducer(){
    return Producer;
  }
  public void setProducer(String theProducer){
    Producer = theProducer;
  }
  public String getTitle(){
    return title;
  }
  public int getIDnum(){
    return IDnum;
  }
  public String getMPAArating(){
    return MPAArating;
  }
  public void setTitle(String theTitle){
    title = theTitle;
  }
  public void setIDnum(int theIDnum){
    IDnum = theIDnum;
  }
  public void setMPAArating(String theMPAArating){
    MPAArating = theMPAArating;
  }
  @Override
  public boolean equals(Movie movie){
    return (IDnum==movie.getIDnum());
  }
  public double calculateLateFees(int days){
    return 2.0*days;
  }
}