public class Movie{
  private String MPAArating;
  private String IDnum;
  private String title; 
  private String Producer;
  private String Genre;
  public Movie(String theTitle, String theIDnum, String theMPAArating,String theProducer,String theGenre){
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
  public String getIDnum(){
    return IDnum;
  }
  public String getMPAArating(){
    return MPAArating;
  }
  public void setTitle(String theTitle){
    title = theTitle;
  }
  public void setIDnum(String theIDnum){
    IDnum = theIDnum;
  }
  public void setMPAArating(String theMPAArating){
    MPAArating = theMPAArating;
  }
  @Override
  public boolean equals(Object obj){
    if(!(obj instanceof Movie)) return false;
    Movie movie = (Movie) obj;
    return IDnum.equals(movie.getIDnum());
  }
  public double calculateLateFees(int days){
    return 2.0*days;
  }
}
