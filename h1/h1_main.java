package h1;

public class h1_main {
    public static void main(String[] args) {
        double guthaben = 3300;
        double monEingang = 0;
        int rating = 0;
        boolean warnhinweis=false, negativ;
        if (guthaben < 0) {
            negativ =true;
            if (Math.abs(monEingang) >= Math.abs(guthaben)) {
                rating = rating + 1;

            }
            else if (Math.abs(monEingang) < Math.abs(guthaben)) {
                rating = rating - 1;
                if(rating<0){
                    warnhinweis=true;
                }
            }
            
        } else if (guthaben > 0) {
            rating = rating + 3;
            warnhinweis=false;

        } else {

            rating = rating + 2;

        }
    
        System.out.println("Das Rating ist " + rating);
        System.out.println("Das Konto sollte Beobachtet werden: " +warnhinweis);
    }
}
