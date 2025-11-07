package h3;

public class h3_main {
   public static void main(String[] args) {
      int max = 5;
      int fix = 2;
      int wartend = 12;
      boolean istVoll = false;

      int freiePlaetze = max - fix;

      int anzahlZuweisungen = 0;

      if (freiePlaetze > 0 && wartend > 0) {
         anzahlZuweisungen = Math.min(freiePlaetze, wartend);
      }

      fix = fix + anzahlZuweisungen;
      wartend = wartend - anzahlZuweisungen;

      istVoll = (fix >= max);

      
        System.out.println(wartend);
        System.out.println(fix);
        System.out.println(istVoll);
   }
}