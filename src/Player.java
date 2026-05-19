
public class Player {
    int sum;
    int playerNumber;
    boolean isDealer;
    boolean isYou;
    int numOfCards = 2;
    public Card hand[] = new Card[52];
    boolean lost;
    String endMessage;
    String stoodMessage;
    int cardsTaken;



    public Player(int mname){
        playerNumber = mname;
        if(playerNumber == 3){
            isYou = true;
        }
    }

    public int sum(int numOfCards){
        int msum = 0;
        for(int x = 0; x < numOfCards+cardsTaken; x++){
            if(hand[x]!=null) { //this is such a cheat idk what the heck is wrong
                msum = msum + hand[x].pointValue;
            }
        }
        sum = msum;
        //System.out.println(playerNumber + " " + sum + " SUM");

        return(sum);
    }



}
