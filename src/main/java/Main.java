import java.util.Scanner;
class Main{
  public static int lateFees=0;
    public static int lateFeesOwed(Rental rentals){
     latefees+=rentals.getLateFee(); 
    }
    public static void main(String[] args){
      Movie[] movielist=new Movie[5];
      movielist[0]=new Action("Die Hard","1245","PG","Joel Silver and Lawrence Gordon");
      movielist[1]=new Movie("A Beautiful Mind","1246","PG-13","Ron Howard","Thriller");
      movielist[2]=new Movie("Avatar","1247","PG","James cameron","Science Fiction");
      movielist[3]=new drama("Hamilton","1248","PG-13"," Walt Disney Pictures, 5000 Broadway Productions, RadicalMedia, Nevis");
      movielist[4]=new comedy("Oceans 11","1249","G","Steven Soderburgh");
      Rental[] rentals=new Rental[5];
      for(int i=0;i<5;i++){
        System.out.println("Name: "+movielist[i].getTitle()+" "+"ID: "+movielist[i].getIDnum()+" "+"Genre: "+movielist[i].getGenre()+" "+"Producer: "+movielist[i].getProducer()+" "+"MPAA Rating: "+movielist[i].getMPAArating());
      }
      //Movie theMovie, int theDaysLate,int thecustomerID, int theMovieID
      rentals[0]=new Rental(movielist[3],2,4560,1248);
      rentals[1]=new Rental(movielist[2],5,1239,1247);
      rentals[2]=new Rental(movielist[1],7,7311,1246);
      rentals[3]=new Rental(movielist[0],1,4567,1245);
      rentals[4]=new Rental(movielist[4],0,4566,1249);
      for(int i=0;i<5;i++){
        lateFeesOwed(rentals[i]);
      }
      System.out.println("Late Fees Owed: "+lateFees);
    }
}