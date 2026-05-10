import java.util.Scanner;
import java.util.StringTokenizer;
/**
 * This class is part of the "World of Zuul" application. 
 * "World of the Divine Comedie" is a very simple, text based adventure game.  
 * 
 * This parser reads user input and tries to interpret it as an "Adventure"
 * command. Every time it is called it reads a line from the terminal and
 * tries to interpret the line as a two word command. It returns the command
 * as an object of class Command.
 *
 * The parser has a set of known command words. It checks user input against
 * the known commands, and if the input is not one of the known commands, it
 * returns a command object that is marked as an unknown command.
 * 
 * @author  Michael Kolling and David J. Barnes + D.Bureau + A.GARNIER FEREC 
 * @version 2008.03.30 + 2013.09.15 + 2026.02.19
 */
public class Parser 
{
    private CommandWords aValidCW;  // (voir la classe CommandWords)
    private Scanner      aReader;   // permettra de lire les commandes au clavier

    /**
     * Constructeur par defaut qui cree les 2 objets prevus pour les attributs
     */
    public Parser() 
    {
        this.aValidCW = new CommandWords();
        this.aReader  = new Scanner( System.in );
        // System.in designe le clavier, comme System.out designe l'ecran
    } // Parser()

    /**
     * @return The next command from the user.
     */
    public Command getCommand( final String pInputLine ) 
    {
        String vWord1;
        String vWord2;

        StringTokenizer tokenizer = new StringTokenizer( pInputLine );

        if ( tokenizer.hasMoreTokens() )
            vWord1 = tokenizer.nextToken();      // get first word
        else
            vWord1 = null;

        if ( tokenizer.hasMoreTokens() )
            vWord2 = tokenizer.nextToken();      // get second word
        else
            vWord2 = null;

        // note: we just ignore the rest of the input line.

        // Now check whether this word is known. If so, create a command
        // with it. If not, create a "null" command (for unknown command).

        if ( this.aValidCW.isCommand( vWord1 ) )
            return new Command( vWord1, vWord2 );
        else
            return new Command( null, vWord2 );
    } // getCommand(.)
    
    /**
     * affiche un string contenant toutes les commandes valides
     */
    public String showCommands()
    {
            return (this.aValidCW.showAll());
    }//showCommands();
    
    public Command getCommandFromString(String pInput)
    {
        String vWord1 = null;
        String vWord2 = null;

        Scanner vTokenizer = new Scanner(pInput);

        if (vTokenizer.hasNext()) {
            vWord1 = vTokenizer.next();

            if (vTokenizer.hasNext()) {
                vWord2 = vTokenizer.next();
            }
        }

        if (this.aValidCW.isCommand(vWord1)) {
            return new Command(vWord1, vWord2);
        }
        else {
            return new Command(null, null);
        }
    }
    
    /**
     * Returns a String with valid command words.
     */
    public String getCommandString() // was showCommands()
    {
        return this.aValidCW.showAll();
    } // getCommandString()
} // Parser
