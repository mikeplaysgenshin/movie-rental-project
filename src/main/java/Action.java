public class Action extends Movie{
  public Action(String theTitle, String theIDnum, String theMPAArating,String theProducer){
    super(theTitle, theIDnum, theMPAArating,theProducer,"Action");
  }
  @Override
  public double calculateLateFees(int days){
    return 3.0*days;
  }
  @Override
  public String getGenre(){
    return "Action";
  }
}
