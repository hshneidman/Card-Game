public class Card {
    int pointValue;
    int numberInSuit;
    int suitNum;
    String suit;
    String name;

    public Card(int mnum){

        name = (mnum)%13+1 + "";
        numberInSuit = (mnum)%13+1;
        pointValue = (mnum)%13+1;

        if(pointValue > 10){
            pointValue = 10;

        }
        if (mnum/13 == 0) {
            suit = "Clubs";
            suitNum=0;
        }
        if (mnum/13 == 1) {
            suit = "Diamonds";
            suitNum=1;
        }
        if (mnum/13 == 2) {
            suit = "Hearts";
            suitNum=2;
        }
        if (mnum/13 == 3) {
            suit = "Spades";
            suitNum = 3;
        }


        if (numberInSuit == 1) {
            name = "Ace";
        }
        if (numberInSuit == 11) {
            name = "Jack";
        }
        if (numberInSuit == 12) {
            name = "Queen";
        }
        if (numberInSuit == 13) {
            name = "King";
        }

    }
    public String printInfo(boolean print){
        String x = "The " + name + " of " + suit + " has a value of " + pointValue;
        if(print==true){
            System.out.println(x);
        }
        return x;
    }

}
