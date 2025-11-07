package h2;

public class h2_main {
    public static void main(String[] args) {
        int jahr = 25;
        boolean schalt = false;
      if (jahr % 4 ==0){
        schalt=true;
      }
        else{
         System.out.println("Kein Schaltjahr");
        }
        System.out.println(schalt);
      }
    }

