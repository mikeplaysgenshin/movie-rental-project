public class comedy extends Movie{
    public comedy(String theTitle, int theIDnum, String theMPAArating,String theProducer){
      super(theTitle, theIDnum, theMPAArating,theProducer,"comedy");
    }
  @Override
  public double calculateLateFees(int days){
    return 2.5*days;
  }
}