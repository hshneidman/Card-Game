import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.image.BufferStrategy;
import java.awt.image.BufferedImage;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main implements KeyListener {
    int Timer;
    boolean hitWorks = true;
    boolean otherPlayersGoNow;
    boolean dealerCanShowNow;
    public JFrame frame;
    public Canvas canvas;
    public JPanel panel;
    public BufferStrategy bufferStrategy;

    boolean aiplayersgo;
    boolean gameWonLost;
    boolean playerstood;
    public Player people[];
    public Card deck[];
    public Card hold;

    public int dealerNum;
    public int yournumberofcards = 2;
    public int cardsTaken = 0;
    public int dealerCardsTaken = 0;
    final int WIDTH = 1000;
    final int HEIGHT = 700;
    int myPlayer = 0;
    int playerTurn = 0;
    public Image spriteSheet;


    public static void main(String[] args) {
        Main x = new Main();
    }


    public Main(){
        spriteSheet = Toolkit.getDefaultToolkit().getImage("Playing Cards-Sheet.png");

        setUpGraphics();

        people = new Player[4];
        for(int x = 0; x < people.length; x ++){
            people[x] = new Player(x);
        }
        pickDealer();
        deck = new Card[52];
        for(int x = 0; x < 52; x++) {
            deck[x] = new Card(x);
        }
        int[] test = new int[4];
        for(int x = 0; x<test.length; x++){
            test[x] = x;
        }
        shuffle();
        printCard();
        System.out.println();

        for(int x = 0; x < people.length; x++){
            fillPlayer(x);
            System.out.println();
        }

        while(true){
            //System.out.println(myPlayer);
            render();
            pause(1);
            checkOver21(false);
            /*for(int x = 0; x < 4; x++) {
                System.out.println(x + " " + people[x].sum);
                System.out.println(gameWonLost);
            }*/
            pause(1);

        }
    }
    public void pickDealer(){
        dealerNum = 2;
        people[(dealerNum)].isDealer = true;
    }

    public void checkWinner(){

        for(int x = 0; x < people.length; x++) {

            if(people[x].lost==false||aiplayersgo == true) {
                if (people[dealerNum].sum(people[dealerNum].numOfCards) > people[x].sum(people[x].numOfCards)) {
                    System.out.println("You lose");
                    people[x].endMessage = "You lose";
                } else if (people[dealerNum].sum(people[dealerNum].numOfCards) == people[x].sum(people[x].numOfCards)) {
                    System.out.println("Draw" + x);
                    people[x].endMessage = "You drew";

                } else {
                    System.out.println("You win");
                    people[x].endMessage = "You win";

                }

            }
        }
        if(myPlayer==people.length-1){
            hitWorks = false;
        }

    }

    public void render(){
        Graphics2D g = (Graphics2D) bufferStrategy.getDrawGraphics();
        g.clearRect(0, 0, WIDTH, HEIGHT);
        Color border = new Color(50,130,70);
        g.setColor(border);
        g.fillRect(0,0,1000,800);
        Color inner = new Color(50,100,50);
        g.setColor(inner);
        g.fillRect(100,100,800,500);

        g.setColor(Color.yellow);
        g.fillRect(20,40,220,40);
        for(int x = 0; x < 3; x++) {
            g.fillRect(10, 170+200*x, 30, 30);
        }
        g.setColor(Color.cyan);
        g.fillRect(410,10,100,30);

        g.setColor(Color.black);

        g.drawString("H to hit, S to stand after your turn",40,60);
        g.drawString("Dealer",430,30);
        g.drawString("You",13,190);
        for(int x = 0; x<2;x++){
            g.drawString("AI"+(x+1),13,390+200*x);
        }
        g.setColor(Color.white);

        for(int x = 0; x<people[myPlayer].cardsTaken+2; x++){
            //g.drawString(people[dealerNum].hand[0].printInfo(false),100,100);
            for(int y = 0; y< people.length; y++){
                if(y!=dealerNum && people[y].hand[x] != null) {
                    //g.drawString(people[y].hand[x].printInfo(false), (250 * y)+30, 400 + 50 * x);
                    if(y==dealerNum+1){
                        g.drawImage(spriteSheet, (50) + x * 60, 200*(y-1)+100, 120 + (50) + x * 60, 200 + (100+200*(y-1)), (people[y].hand[x].numberInSuit - 1) * 57, people[y].hand[x].suitNum * 90, (people[y].hand[x].numberInSuit - 1) * 57 + 57, people[y].hand[x].suitNum * 90 + 90, null);
                        //System.out.println(y);
                    }
                    else {
                        g.drawImage(spriteSheet, (50) + x * 60, 200*y+100, 120 + (50) + x * 60, 200 + (100+200*y), (people[y].hand[x].numberInSuit - 1) * 57, people[y].hand[x].suitNum * 90, (people[y].hand[x].numberInSuit - 1) * 57 + 57, people[y].hand[x].suitNum * 90 + 90, null);
                    }
                }
            }
        }

        if((playerstood==true||aiplayersgo==true)&&(dealerCanShowNow == true)) {
            //System.out.println("MEEEEE");
            //g.drawString(people[dealerNum].hand[0].printInfo(false),100,100);
            //g.drawString(people[dealerNum].hand[1].printInfo(false),100,150);
            g.drawImage(spriteSheet, 400, 50, 400+120, 50+200, (people[dealerNum].hand[0].numberInSuit-1)*57, people[dealerNum].hand[0].suitNum*90, (people[dealerNum].hand[0].numberInSuit-1)*57+57, people[dealerNum].hand[0].suitNum*90+90, null);
            //g.drawImage(spriteSheet, 500, 50, 500+120, 50+200, (people[dealerNum].hand[1].numberInSuit-1)*57, people[dealerNum].hand[1].suitNum*90, (people[dealerNum].hand[1].numberInSuit-1)*57+57, people[dealerNum].hand[1].suitNum*90+90, null);
            //grabImageFromSpriteSheet(people[dealerNum].hand[1].suit,people[dealerNum].hand[1].numberInSuit,100,150);


            for(int x = 0; x<dealerCardsTaken+people[myPlayer].cardsTaken+1; x++) {
                if(people[dealerNum].hand[x + 1] != null ){
                    //g.drawString(people[dealerNum].hand[x + 2].printInfo(false), 100, 200 + 50 * x);
                    pause(100);

                    g.drawImage(spriteSheet, x*100+500, 50, 120+500+100*x, 200+50, (people[dealerNum].hand[x+1].numberInSuit-1)*57, people[dealerNum].hand[x+1].suitNum*90, (people[dealerNum].hand[x+1].numberInSuit-1)*57+57, people[dealerNum].hand[x+1].suitNum*90+90, null);

                    //grabImageFromSpriteSheet(people[dealerNum].hand[x + 2].suit,people[dealerNum].hand[x + 2].numberInSuit,100, 200 + 50 * x);
                }else{

                }
            }
        }else{
            //g.drawString("???",100,150);
            g.drawImage(spriteSheet, 400, 50, 400+120, 50+200, (people[dealerNum].hand[0].numberInSuit-1)*57, people[dealerNum].hand[0].suitNum*90, (people[dealerNum].hand[0].numberInSuit-1)*57+57, people[dealerNum].hand[0].suitNum*90+90, null);
            //g.drawImage(spriteSheet, 500, 50, 500+120, 50+200, (people[dealerNum].hand[1].numberInSuit-1)*57, people[dealerNum].hand[1].suitNum*90, (people[dealerNum].hand[1].numberInSuit-1)*57+57, people[dealerNum].hand[1].suitNum*90+90, null)
            //System.out.println("hey");
        }
        for(int y = 0; y< people.length; y++) {
            for(int x = 0; x<people[y].cardsTaken+2; x++){
                if (y != dealerNum && people[y].hand[x] != null) {
                    //g.drawString(people[y].hand[x].printInfo(false), (250 * y)+30, 400 + 50 * x);
                    if (y == dealerNum + 1) {
                        g.drawImage(spriteSheet, (50) + x * 60, 200 * (y - 1) + 100, 120 + (50) + x * 60, 200 + (100 + 200 * (y - 1)), (people[y].hand[x].numberInSuit - 1) * 57, people[y].hand[x].suitNum * 90, (people[y].hand[x].numberInSuit - 1) * 57 + 57, people[y].hand[x].suitNum * 90 + 90, null);
                        //System.out.println(y);
                    } else {
                        g.drawImage(spriteSheet, (50) + x * 60, 200 * y + 100, 120 + (50) + x * 60, 200 + (100 + 200 * y), (people[y].hand[x].numberInSuit - 1) * 57, people[y].hand[x].suitNum * 90, (people[y].hand[x].numberInSuit - 1) * 57 + 57, people[y].hand[x].suitNum * 90 + 90, null);
                    }
                }
            }
        }


        for(int x = 0; x < people.length; x++) {
            if (people[x].endMessage != null && x!=dealerNum) {
                if(x==dealerNum+1) {
                    g.drawString(people[x].endMessage, 700, (100 * (x-1)) + 400);
                }else{
                    g.drawString(people[x].endMessage, 700, (100 * x) + 400);

                }
            }
        }



        //grabImageFromSpriteSheet("Clubs",5);
        g.dispose();
        bufferStrategy.show();

    }



    public Graphics2D grabImageFromSpriteSheet(String suit, int numberInSuit, int x, int y){
        Graphics2D g = (Graphics2D) bufferStrategy.getDrawGraphics();

        int sx1;
        int sy1;
        if(suit == "Clubs"){
            sy1 = 0;

        } else if (suit == "Hearts") {
            sy1 = 270;

        }else if (suit == "Spades"){
            sy1 = 180;

        }else{
            sy1 = 90;
        }
        sx1 = (numberInSuit-1)*57;

        return g;
//        g.dispose();
//        bufferStrategy.show();


    }



    public void pause(int time) {
        Timer += 1;
        try {
            Thread.sleep(time);
        } catch (InterruptedException e) {
        }
    }


    public void checkOver21(boolean ai){
        //System.out.println("CheckOver21");
        for(int x = 0; x < people.length; x ++) {
            if(x!=dealerNum) {
                if (people[x].sum(people[x].numOfCards) > 21) {
                    System.out.println("You lose ff");
                    people[x].endMessage = "You lose";
                    people[x].lost = true;
                    /*if(!donethis) {
                        myPlayer +=1;
                        donethis = true;
                    }*/
                    //System.out.println(x);

                } else if (people[dealerNum].sum(people[dealerNum].numOfCards) > 21) {
                    System.out.println("The dealer, player " + dealerNum + ", lost");
                    people[x].endMessage = "The dealer, player " + dealerNum + ", lost";
                    people[x].lost = true;

                }
            }
        }
        //myPlayer += 1;

    }

    public void fillPlayer(int playernumber){ //playernumber changes
        int numCardsPerPlayer = 2;
        for (int x = 0; x < numCardsPerPlayer; x++) {
            people[playernumber].hand[x] = deck[(playernumber * numCardsPerPlayer) + x];
            if(playernumber == dealerNum) {
                System.out.println("Dealer:");
                people[playernumber].hand[x].printInfo(true);
            }
            if(people[playernumber].isYou == true) {
                System.out.println("You:");
                people[playernumber].hand[x].printInfo(true);
            }
        }

    }
    public void stand(){
        if(myPlayer>=people.length-1) {
            dealerCanShowNow=true;
            //System.out.println("this shouldn't happen" + myPlayer);

            if (people[dealerNum].sum(people[dealerNum].numOfCards) <= 16) { //stand doesn't actually do anything to the player. all this code is for what happens to the dealer after the player stands
                System.out.println("Dealer got:");
                addCard(dealerNum);
            } else {
                System.out.println("The dealer stood");
                gameWonLost = true;
            }
            checkOver21(true);

            checkWinner();
            playerstood = true;

        }else{
            //System.out.println("good"+ myPlayer);
            System.out.println(people[myPlayer].playerNumber + " stood");
            myPlayer +=1;
            if(myPlayer == dealerNum){
                myPlayer+=1;
            }
        }

    }

    public void addCard(int playerNum) {
        //System.out.println("hitworks" + myPlayer);
        if(hitWorks == true) {
            //System.out.println("himmm");

            if (playerNum == myPlayer && people[myPlayer].lost == false || playerNum == dealerNum) {
                //System.out.println("ITS WORKINGGGGGGGGGGGGGGGGGGGG" + myPlayer);
                if (playerNum == myPlayer) {
                    people[myPlayer].cardsTaken += 1;
                    //people[myPlayer].cardsTaken += 1;
                    //System.out.println("card is added" + myPlayer);
                } else {
                    dealerCardsTaken += 1;
                }
                int x = people[0].cardsTaken+people[1].cardsTaken+people[3].cardsTaken;
                people[playerNum].hand[people[playerNum].numOfCards] = deck[7 + x + dealerCardsTaken];
                people[playerNum].hand[people[playerNum].numOfCards].printInfo(true);

                //System.out.println(7 + people[myPlayer].cardsTaken + dealerCardsTaken);
                people[playerNum].numOfCards += 1;
                //System.out.println("WORKS TILL HERE");
                if (playerNum == dealerNum) {
                    //pause(1000);

                    if (people[dealerNum].sum(people[dealerNum].numOfCards) <= 16) { //stand doesn't actually do anything to the player. all this code is for what happens to the dealer after the player stands
                        System.out.println("Dealer got:");
                        addCard(dealerNum);
                        //pause(1000);
                    }
                }
                checkOver21(false);
                //people[playerNum].sum(people[playerNum].numOfCards); THIS IS NOT WORKING WTH


            } else {
                if(aiplayersgo){

                }else{
               // System.out.println("WHYYYYY");
                if (myPlayer == dealerNum) {
                    myPlayer += 1;
                }
                if (myPlayer >= 4) {
                   // System.out.println("WHAT THE FREAK IS HAPPENING");
                    myPlayer = 3;

                    stand();

                }
                if(hitWorks == true) {
                    addCard(myPlayer);
                }
                people[myPlayer].numOfCards += 1;
                }
            }
        }
    }

    public void shuffle(){
        for(int x = 0; x<52; x++) {
            int y = (int)(52*Math.random());
            hold = deck[x];
            deck[x] = deck[y];
            deck[y] = hold;
        }
    }
    private void setUpGraphics() { //private = only "main" can use it
        frame = new JFrame("Application Template"); //creates outer game window displaying the name "app template"

         panel = (JPanel) frame.getContentPane(); //makes the inside of the frame a "content pane" so you can add things to it, makes it a type "panel"
        //the fact that its a panel object doesn't really mean anything for this code, but panels are more versatile than containers (which is what the frame is) and it has better built in methods for painting so its just a good idea generally when drawing
        panel.setPreferredSize(new Dimension(WIDTH, HEIGHT)); //sets the width and height of the panel
        panel.setLayout(null); //makes it so you manually assign images and stuff locations with coordinates instead of having intellij do it for you

        canvas = new Canvas(); // creates a canvas where things can be drawn manually
        canvas.setBounds(0, 0, WIDTH, HEIGHT); //sets width and height to be the same as the panel and frame
        canvas.setIgnoreRepaint(true); //makes it so intellij doesn't automatically repaint everything after each frame - we do this manually in render
        canvas.setFocusable(true); //lets the canvas receive keyboard input
        canvas.addKeyListener(this); //sees the current "main" object as the thing that will be sensing if keys are pressed - the methods in main like "keyReleased" etc


        panel.add(canvas); //puts the canvas in the panel so the canvas appears in the window
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //makes the program end when you close the window
        frame.pack(); //makes the frame fit the panel size
        frame.setResizable(false); //the user cant resize the game window
        frame.setVisible(true); //the frame shows up on screen

        canvas.createBufferStrategy(2); //creates two "bufferstrategy" variables
        //they are basically little screens that it draws each frame on, then swapping them instantly, to prevent flickering
        //bc there are 2 buffer strategies, one is in front and one is behind (hidden)
        //When a tick pauses, it draws the entire next frame on the hidden buffer strategy before swapping them instantly
        //instead of drawing it on screen where the user can see it incomplete for a microsec
        bufferStrategy = canvas.getBufferStrategy(); //names the variables "bufferstrategy" to be used later in render
        canvas.requestFocusInWindow(); //keyboard focuses on the canvas right away - lowkey doesn't seem to do much?
        System.out.println("DONE graphic setup");
    }

    public void aiPlayers(){
        System.out.println("1z");

        //myPlayer+=1;
        //System.out.println(gameWonLost+"gameWonLost");
        if(!gameWonLost&&myPlayer!=dealerNum) {
            System.out.println("2z");
            aiplayersgo = true;
            //System.out.println(myPlayer);

            pause(1000);
            if (myPlayer != 0 && myPlayer != dealerNum) {
                System.out.println("3z");

                System.out.println(myPlayer);
                if (people[myPlayer].sum > 16) {
                    //myPlayer+=1;
                    stand();
                    System.out.println(myPlayer + "standing for some reason");
                    //myPlayer-=1;

                    aiPlayers();

                } else if(people[myPlayer].sum <= 16){
                    addCard(myPlayer);
                    
                    aiPlayers();
                }

            }



        }else{
            checkOver21(true);
            checkWinner();
        }

    }


    public void printCard(){
        for(int x = 0; x<52; x++) {
            deck[x].printInfo(true);
        }

    }


    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {
        if(e.getKeyCode() == 83 && aiplayersgo==false){
            System.out.println("hey2");
            stand();
            otherPlayersGoNow = true;
            //System.out.println(myPlayer);
            //myPlayer+=1;
            aiPlayers();

        }
        if(e.getKeyCode() == 72&& myPlayer == 0){
            System.out.println("bah");
            if(hitWorks == true) {
                addCard(myPlayer);

            }else{
                people[3].endMessage = "Stand to continue";
                //System.out.println("hey");
            }
        }
        if(e.getKeyCode() == 32&& myPlayer == 0){
            //System.out.println(people[myPlayer].sum(people[myPlayer].numOfCards));

        }
    }

    @Override
    public void keyReleased(KeyEvent e) {

    }



}