import java.util.Scanner;
class Main{
    public static void main(String[] args){
      String [ ] [ ] countries = { { "Jamaica", "St. Vincent", "Grenada", "St. Lucia", "Argentina" },{ "India", "China" , "Brazil", "St. Martin", "Tobago"}, {"Colombia", "Barbados", " Martinique",  "Guyana", "Chile"}};
      //for each loop
      for(String []row: countries){
        for(String country: row){
           System.out.println(country+" ");
        }
        System.out.println();
      }
      //for loop row major order
      System.out.println("row major order");
      for(int i = 0; i < countries.length; i++){
        for(int j = 0; j < countries[i].length; j++){
          System.out.println(countries[i][j]+" ");
        } 
        System.out.println();
      }
      //for loop column major order
      System.out.println("Column Major Order");
      int maxCols = 0;
      for (String[] row : countries) {
          if (row.length > maxCols) maxCols = row.length;
      }
      for(int j = 0; j < maxCols; j++){
        for(int i = 0; i < countries.length; i++){
          if (j < countries[i].length) {
            System.out.println(countries[i][j]+" ");
          }
        }
        System.out.println();
    }
      System.out.println("Countries that start with St.");
      for(int i = 0; i < countries.length; i++){
          for(int j = 0; j < countries[i].length; j++){
            if(countries[i][j].trim().startsWith("St.")){
            System.out.println(countries[i][j]+" ");
          }
          }
      }
      Scanner scan=new Scanner(System.in);
      System.out.println("Enter the initial letter of the country you want to search for");
      String initletter=scan.nextLine();
      int foundcountries=0;
      System.out.println("Countries that start with "+initletter);
      for(int i = 0; i < countries.length; i++){
        for(int j = 0; j < countries[i].length; j++){
          if(countries[i][j].trim().startsWith(initletter)){
          System.out.println(countries[i][j]+" ");
            foundcountries++;
        } 
        }
      }
      if(foundcountries==0){
        System.out.println("No countries found with the initial letter "+initletter);
      }
}
}