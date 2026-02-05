import java.util.Scanner;
class Main{
    public static void main(String[] args){
      String [ ] [ ] countries = { { "Jamaica", "St. Vincent", "Grenada", "St. Lucia", "Argentina" },{ "India", "China" , "Brazil", "St. Martin", "Tobago"}, {"Colombia", "Barbados", " Martinique",  "Guyana", "Chile"}};
      //for each loop
      for(String []row: countries){
        for(String country: row){
           System.out.print(country+" ");
        }
        System.out.println();
      }
      //for loop row major order
      System.out.println("row major order");
      for(int i = 0; i < 3; i++){
        for(int j = 0; j < 5; j++){
          System.out.print(countries[j][i]+" ");
        } 
        System.out.println();
      }
      //for loop conlumn major order
      System.out.println("Column Major Order");
      for(int j = 0; j < 5; j++){
        for(int i = 0; i < 5; i++){
          System.out.print(countries[j][i]+" ");
        }
        System.out.println();
    }
      System.out.println("Countries that start with St.");
      for(int j = 0; j < 5; j++){
          for(int i = 0; i < 5; i++){
            if(countries[j][i].startsWith("St.")){
            System.out.println(countries[j][i]+" ");
          }
          }
         System.out.println();
      }
      Scanner scan=new Scanner(System.in);
      System.out.println("Enter the initial letter of the country you want to search for");
      String initletter=scan.nextLine();
      int foundcountries=0;
      System.out.println("Countries that start with "+initletter);
      for(int i = 0; i < 3; i++){
        for(int j = 0; j < 5; j++){
          if(countries[j][i].startsWith(initletter)){
          System.out.print(countries[j][i]+" ");
            foundcountries++;
        } 
        }
        System.out.println();
      }
      if(foundcountries==0){
        System.out.println("No countries found with the initial letter "+initletter);
      }
}
}