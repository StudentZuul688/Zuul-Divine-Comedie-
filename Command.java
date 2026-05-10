 
/**
 * Classe Command - une commande du jeu d'aventure Zuul.
 *
 * @author GARNIER FEREC Antoine
 * @version 2026.02.19
 */
public class Command
{ 
    private String aCommandWord;
    private String aSecondWord;
    
    /**
     * constructeur naturel
     */
    public Command(final String pCommandWord, final String pSecondWord)
    {
        this.aCommandWord = pCommandWord;
        this.aSecondWord = pSecondWord;
    }//Command()
    
    /**
     * accesseur pour le premier mot 
     */
    public String getCommandWord(){
        return this.aCommandWord;
    }//getCommandWord()
    
    /**
     * accesseur pour le second mot
     */
    public String getSecondWord(){
        return this.aSecondWord;
    }//getSecondWord()
    
    /**
     * vérifie que il y a un second mot dans la commande
     */
    public boolean hasSecondWord(){
        return (this.aSecondWord != null);
    }//hasSecondWord()
    
    /**
     * renvoie true si il n'y pas de deuxieme mot dans la commande
     */
    public boolean isUnknown(){
        return (this.aCommandWord == null);
    }//isUnknown()
} // Command
