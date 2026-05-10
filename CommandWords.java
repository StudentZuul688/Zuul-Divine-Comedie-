 /**
 * This class is part of the "World of Zuul" application. 
 * "World of Divine Comedie " is a very simple, text based adventure game.  
 * 
 * This class holds an enumeration table of all command words known to the game.
 * It is used to recognise commands as they are typed in.
 *
 * @author  Michael Kolling and David J. Barnes + D.Bureau + A.GARNIER FEREC 
 * @version 2008.03.30 + 2019.09.25 + 2026.02.19
 */
public class CommandWords
{
    // a constant array that will hold all valid command words
    private final String[] aValidCommands = { "go", "help", "quit", "look", "eat", "back", "test", "take", "drop", "inventory", "inspect", "use", "fire", "charge" };

    /**
     * Check whether a given String is a valid command word. 
     * @return true if a given string is a valid command,
     * false if it isn't.
     */
    public boolean isCommand( final String pString )
    {
        for ( int vI=0; vI<this.aValidCommands.length; vI++ ) {
            if ( this.aValidCommands[vI].equals( pString ) )
                return true;
        } // for
        // if we get here, the string was not found in the commands :
        return false;
    } // isCommand()
    
    /**
     * Obtient toutes les commandes possibles.
     * @return un string contenant toutes les commandes
     */
    public String showAll(){
        String vList = "";
        for(String i : aValidCommands)//parcours la liste de String
        {
            vList += i + ", ";
        }//for
        return (vList);
    }//showAll()
} // CommandWords
