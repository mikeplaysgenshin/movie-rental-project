public class drama extends Movie{
  public drama(String theTitle, String theIDnum, String theMPAArating,String theProducer){
   super(theTitle, theIDnum,theMPAArating,theProducer,"drama");
  }
  @Override
  public double calculateLateFees(int days){
    return 2.0*days;
  }
}
