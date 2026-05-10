import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
/**
 *  This class is part of the "World of Zuul" application. 
 *  "World of Zuul" is a very simple, text based adventure game.
 * 
 *  This class creates all rooms, creates the parser and starts
 *  the game.  It also evaluates and executes the commands that 
 *  the parser returns.
 * 
 * @author  Michael Kolling and David J. Barnes
 * @version 1.0 (Jan 2003) DB edited (2019)
 */
public class GameEngine
{
   private Parser aParser;
   private Player aPlayer;
   private UserInterface aGui;
   private Room aStartRoom;
   private Room aEndRoom;
   /**
    * Constructor for objects of class GameEngine
    */
   public GameEngine()
   {
        this.aParser = new Parser();
        this.createRooms();
        this.aPlayer = new Player(this.aStartRoom);
   }

   public void setGUI( final UserInterface pUserInterface )
   {
        this.aGui = pUserInterface;
        this.printWelcome();
        
        this.aGui.showImage(this.aPlayer.getCurrentRoom().getImageName());
        this.aGui.println(this.aPlayer.getCurrentRoom().getLongDescription());
   }

    /**
     * Print out the opening message for the player.
     */
    private void printWelcome(){
       this.aGui.println("Welcome to the World of The Divine Comedie");
       this.aGui.println("Type 'help' if you need help.");
       this.aGui.println("");
       this.aGui.println("You are in the first circle of Hell, the Limbo");
       this.aGui.println("You have to go to the last circle of Hell by yourself to try to live again");
       this.aGui.println("Exits: north south west"); 
   }

    /**
     * Create all the rooms and link their exits together.
     */
    private void createRooms()
   {
       Room vLimbo = new Room("In the limbo, the first circle of Hell","limbes.jpg");
       Room vSevenBridges = new Room("In front of seven bridges","sept.jpg");
       Room vCastle = new Room("In front of a Castle","chateau.jpg");
       Room vLust = new Room("In the second circle of Hell, the Lust","lust.jpg");
       Room vGreediness = new Room("In the third circle of Hell, the Greediness","cerbere.jpg");
       Room vBanquetHall = new Room("In a Banuet hall with a lot of people eating","festin.jpg");
       Room vAvarice = new Room("In the fourth circle of Hell","avarice.jpg");
       Room vSquanderersShelters = new Room("In a Squanderers'shelters with people who spend their money like it's nothing","depense.jpg");
       Room vCampOfTheMiserly = new Room("In the Camp of the miserly with people who avoid spending their money","radin.jpg");
       Room vAnger = new Room("In the fifth circle of Hell, the Anger, it's a river, the Styx","colere.jpg");
       Room vHeresy = new Room("In the sixth circle of Hell, the Heresy","heresie.jpg");
       Room vEpicuresShelter = new Room("In the Epicure’s shelter","epicure.jpg");
       Room vHangmansTree = new Room("In front of the Hangman’s tree","pendu.jpg");
       Room vViolence = new Room("In the Seventh circle of Hell, the Violence","violence.jpg");
       Room vCityOfConvicts = new Room("In the City of convicts","cite.jpg");
       Room vTrickery = new Room("In the eighth circle of Hell, the Trickery","tromperie.jpg");
       Room vUlyssesHorse = new Room("In front of Ulysse’s Horse","cheval.jpg");
       Room vBetrayal = new Room("In the ninth and last circle of Hell, the Betrayal","trahison.jpg"); 
       
       vLimbo.setExit("north",vSevenBridges);
       vLimbo.setExit("south",vLust);
       vLimbo.setExit("west",vCastle);
       vSevenBridges.setExit("south",vLimbo);
       vCastle.setExit("east",vLimbo);
       vLust.setExit("north",vLimbo);
       vLust.setExit("down",vGreediness);
       vGreediness.setExit("west",vBanquetHall);
       vGreediness.setExit("east",vAvarice);
       vBanquetHall.setExit("east",vGreediness);
       vAvarice.setExit("north",vSquanderersShelters);
       vAvarice.setExit("south",vAnger);
       vAvarice.setExit("west",vGreediness);
       vAvarice.setExit("east",vCampOfTheMiserly);
       vSquanderersShelters.setExit("south",vAvarice);
       vCampOfTheMiserly.setExit("west",vAvarice);
       vAnger.setExit("north",vAvarice);
       vAnger.setExit("east",vHeresy);
       vHeresy.setExit("south",vEpicuresShelter);
       vHeresy.setExit("west",vAnger);
       vHeresy.setExit("east",vViolence);
       vEpicuresShelter.setExit("north",vHeresy);
       vEpicuresShelter.setExit("east",vHangmansTree);
       vHangmansTree.setExit("north",vViolence);
       vHangmansTree.setExit("west",vEpicuresShelter);
       vViolence.setExit("north",vCityOfConvicts);
       vViolence.setExit("south",vHangmansTree);
       vViolence.setExit("west",vHeresy);
       vViolence.setExit("east",vTrickery);
       vCityOfConvicts.setExit("south",vViolence);
       vTrickery.setExit("west",vViolence);
       vTrickery.setExit("down",vBetrayal);
       vTrickery.setExit("east",vUlyssesHorse);
       vUlyssesHorse.setExit("west",vTrickery);
       
       
       Item book = new Item("Book", "Your book", "Even if you are dead, do you remember that you were an author?",1);
       Item flute = new Item("Flute", "A flute who look like it's magic","can be used to make every monster fall asleep", 1);
       Item parchment = new Item("Parchment", "A parchment with ancient writting","keep it close to you, it's something really important", 1);
       Item coin = new Item("Gold-Coin", "A Gold Coin given by an unknown man","Everyone will accept this gold coin", 1);
       Item scoin = new Item("Silver-Coin", "An old coin", "it seams very useless", 1);
       Item key = new Item("Key", "A key","Don't you know what is a key", 1);
       Item cookie = new Item("Cookie", "A Magic Cookie", "A magical cookie that increases your carrying capacity", 1); 
       Beamer vBeamer = new Beamer("beamer","A strange teleportation device","A magical device able to teleport you",2);
       
       
       vLimbo.addItem(book);
       vSevenBridges.addItem(flute);
       vCastle.addItem(parchment);
       vSquanderersShelters.addItem(coin);
       vSquanderersShelters.addItem(scoin);
       vCityOfConvicts.addItem(key);
       vBanquetHall.addItem(cookie);
       vHangmansTree.addItem(vBeamer);
       
       vViolence.setEastLocked(true);
       
       this.aStartRoom = vLimbo;
       this.aPlayer = new Player(vLimbo);
       this.aEndRoom = vBetrayal;
   }//createRooms()

   private void look()
    {
        this.aGui.println(this.aPlayer.getCurrentRoom().getLongDescription());
    }   
   
    /**
     * Given a command, process (that is: execute) the command.
     * If this command ends the game, true is returned, otherwise false is
     * returned.
     */
    public void interpretCommand( final String pCommandLine ) 
    {
        this.aGui.println( "> " + pCommandLine );
        Command vCommand = this.aParser.getCommand( pCommandLine );

        if ( vCommand.isUnknown() ) {
            this.aGui.println( "I don't know what you mean..." );
            return;
        }

        String vCommandWord = vCommand.getCommandWord();
        if ( vCommandWord.equals( "help" ) )
            this.printHelp();
        else if ( vCommandWord.equals( "go" ) )
            this.goRoom( vCommand );
        else if ( vCommandWord.equals( "look" ) ){
            this.look();
        }
        else if ( vCommandWord.equals( "quit" ) ) {
            if ( vCommand.hasSecondWord() )
                this.aGui.println( "Quit what?" );
            else
                this.endGame();
        }
        else if ( vCommandWord.equals("test") ){
            this.test(vCommand);
        }
        else if(vCommandWord.equals("take")){
            this.take(vCommand);
        }
        
        else if(vCommandWord.equals("drop")){
            this.drop(vCommand);
        }
        else if(vCommandWord.equals("inventory")){
            this.inventory();
        }
        else if(vCommandWord.equals("inspect"))
        {
            this.inspect(vCommand);
        }
        else if(vCommandWord.equals("eat"))
        {
            this.eat(vCommand);
        }
        else if(vCommandWord.equals("charge"))
        {
            this.charge(vCommand);
        }

        else if(vCommandWord.equals("fire"))
        {
            this.fire(vCommand);
        }
        else if(vCommandWord.equals("use"))
        {
            this.use(vCommand);
        }
    }

    // implementations of user commands:

   /**
   * Print out some help information.
   * Here we print some stupid, cryptic message and a list of the 
   * command words.
   */
   private void printHelp(){
       this.aGui.println("Your command words are:");
       this.aGui.println(this.aParser.showCommands());
   }//printHelp()

   /** 
     * Try to go to one direction. If there is an exit, enter the new
     * room, otherwise print an error message.
     */
   private void goRoom( final Command pCommand ) 
   {
        if ( ! pCommand.hasSecondWord() ) {
            // if there is no second word, we don't know where to go...
            this.aGui.println( "Go where?" );
            return;
        }

        String vDirection = pCommand.getSecondWord();

        // Try to leave current room.
        Room vNextRoom = this.aPlayer.getCurrentRoom().getExit( vDirection );

        if ( vNextRoom == null ){
            this.aGui.println( "There is no door!" );
        }
        else if(vDirection.equals("east") && this.aPlayer.getCurrentRoom().isEastLocked())
        {
            this.aGui.println("The door is locked.");
            return;
        }
        else {
            this.aPlayer.setCurrentRoom(vNextRoom);
            this.aGui.println( this.aPlayer.getCurrentRoom().getLongDescription() );
            if ( this.aPlayer.getCurrentRoom().getImageName() != null ){
                this.aGui.showImage( this.aPlayer.getCurrentRoom().getImageName() );
            }
            this.aPlayer.decreaseMoves();
            this.aGui.println("Your soul is leaving your body, you have to be fatser. Moves left : " + this.aPlayer.getMovesLeft());
            if(!this.aPlayer.hasMovesLeft())
            {
                this.aGui.println("You are trapped forever in Hell...");
                this.endGame();
                return;
            }
            if(vDirection.equals("down"))
            {
                this.aGui.println("The trapdoor closes behind you. There is no way back...");
            }
        }
        
        
   }

   
       private void test(Command pCommand)
   {
        if (!pCommand.hasSecondWord()) {
            this.aGui.println("Test what?");
            return;
        }

        String vFileName = pCommand.getSecondWord();

        try {
            Scanner vFileScanner = new Scanner(new File(vFileName));

            while (vFileScanner.hasNextLine()) {
                String vCommandLine = vFileScanner.nextLine();

                this.interpretCommand(vCommandLine);
            }

            vFileScanner.close();
        }
        catch (FileNotFoundException pE) {
            this.aGui.println("File not found.");
        }
    }
   

   private void inventory()
   {
       this.aGui.println(this.aPlayer.getInventoryString());
   }   
   
   private void take(Command pCommand)
   {
        if(!pCommand.hasSecondWord())
        {
            this.aGui.println("Take what?");
            return;
        }

        String vItemName = pCommand.getSecondWord();

        Item vItem = this.aPlayer.getCurrentRoom().getItem(vItemName);

        if(vItem == null)
        {
            this.aGui.println("This item is not here.");
            return;
        }

        int vNewWeight = this.aPlayer.getTotalValue() + vItem.getValue();

        if(vNewWeight > this.aPlayer.getMaxValue())
        {
            this.aGui.println("This item is too heavy.");
            return;
        }

        this.aPlayer.addItem(vItem);

        this.aPlayer.getCurrentRoom().removeItem(vItem.getName());

        this.aGui.println("You take the " + vItem.getName());
   }
   
   private void drop(Command pCommand)
   {
        if(!pCommand.hasSecondWord())
        {
            this.aGui.println("Drop what?");
            return;
        }

        String vItemName = pCommand.getSecondWord();

        Item vItem = this.aPlayer.getItem(vItemName);

        if(vItem == null)
        {
            this.aGui.println("You don't have this item.");
            return;
        }

        this.aPlayer.removeItem(vItem.getName());

        this.aPlayer.getCurrentRoom().addItem(vItem);

        this.aGui.println("You dropped the " + vItem.getName());
    }
   
   private void inspect(Command pCommand)
   {
        if(!pCommand.hasSecondWord())
        {
            this.aGui.println("Inspect what?");
            return;
        }

        String vItemName = pCommand.getSecondWord();

        Item vItem = this.aPlayer.getItem(vItemName);

        if(vItem == null)
        {
            this.aGui.println("You don't have this item.");
            return;
        }

        this.aGui.println(vItem.getLongDescription());
   }
   
   private void eat(Command pCommand)
   {
        if(!pCommand.hasSecondWord())
        {
            this.aGui.println("Eat what?");
            return;
        }

        String vItemName = pCommand.getSecondWord();

        Item vItem = this.aPlayer.getItem(vItemName);

        if(vItem == null)
        {
            this.aGui.println("You don't have this item.");
            return;
        }
        
        if(vItem.getName().equalsIgnoreCase("cookie"))
        {
            this.aPlayer.addMoves(5);

            this.aPlayer.removeItem(vItem.getName());

            this.aGui.println("You ate the magic cookie! You can now move more, a part of your soul was restaured");
            this.aGui.println("Moves left : " + this.aPlayer.getMovesLeft());
            return;
        }
   }
  
   private void charge(Command pCommand)
   {
        Item vItem = this.aPlayer.getItem("beamer");

        if(vItem == null)
        {
            this.aGui.println("You don't have a beamer.");
            return;
        }

        Beamer vBeamer = (Beamer)vItem;

        vBeamer.charge(this.aPlayer.getCurrentRoom());

        this.aGui.println("Beamer charged.");
   }
   
   private void fire(Command pCommand)
   {
        Item vItem = this.aPlayer.getItem("beamer");

        if(vItem == null)
        {
            this.aGui.println("You don't have a beamer.");
            return;
        }

        Beamer vBeamer = (Beamer)vItem;

        if(!vBeamer.isCharged())
        {
            this.aGui.println("The beamer is not charged.");
            return;
        }

        this.aPlayer.setCurrentRoom(
        vBeamer.getChargedRoom());

        this.aGui.println(
        this.aPlayer.getCurrentRoom().getLongDescription());

        if(this.aPlayer.getCurrentRoom().getImageName() != null)
        {
            this.aGui.showImage(
            this.aPlayer.getCurrentRoom().getImageName());
        }

        vBeamer.clearCharge();
   }
   
   private void use(Command pCommand)
   {
       if(!pCommand.hasSecondWord())
        {
            this.aGui.println("Use what?");
            return;
        }

        String vItemName = pCommand.getSecondWord();

        Item vItem = this.aPlayer.getItem(vItemName);

       if(vItem == null)
       {
            this.aGui.println("You don't have this item.");
            return;
       }
    
       if(vItemName.equalsIgnoreCase("key"))
       {
            if(this.aPlayer.getCurrentRoom().isEastLocked())
            {
                this.aPlayer.getCurrentRoom().setEastLocked(false);
                this.aGui.println("You unlocked the door.");
            }
            else
            {
                this.aGui.println("Nothing to unlock here.");
            }
            return;
       }
       if(vItemName.equalsIgnoreCase("parchment"))
       {
            if(this.aPlayer.getCurrentRoom() == this.aEndRoom)
            {
                this.aGui.println("The parchment glows...");
                this.aGui.println("You escaped Hell!");
                this.endGame();
            }
            else
            {
                this.aGui.println("Nothing happens.");
            }
            return;
       }
   }
   
   private void endGame()
   {
       this.aGui.println( "Thank you for playing.  Good bye." );
       this.aGui.enable( false );
   }

}
