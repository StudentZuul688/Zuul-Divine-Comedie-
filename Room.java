import java.util.HashMap;
import java.util.Set;
import java.util.ArrayList;
/**
 * Classe Room - un lieu du jeu d'aventure Zuul.
 *
 * @author GARNIER FEREC Antoine 
 * @version 2026.02.19
 */
public class Room
{
    
    private String aDescription;
    private HashMap<String, Room> aExit;
    private ItemList aItems;
    private String aImageName;
    private boolean aEastLocked;
    /**
     * constructeur naturel
     */
    public Room(final String pDescription, String pImageName)
    {
       this.aDescription = pDescription;
       this.aExit = new HashMap<String, Room>();
       this.aItems = new ItemList();
       this.aImageName = pImageName;
       this.aEastLocked = false;
    }//Room()
    
    public String getImageName()
    {
        return this.aImageName;
    }
    
    public String getItemString()
    {
        return this.aItems.getItemString();
    }
    
    
    
    /**
     * accesseur de la description
     */
    public String getDescription()
    {
        return this.aDescription;
    }//getDescription()
    
    /**
     * initialise une sortie en fonction de la direction et de la pièce avoisinante.
     */
    public void setExit(final String pDirection, final Room pVoisin)
    {
        this.aExit.put(pDirection, pVoisin);
    }//setExit()
    
    /**
     * récupère l'attribut de Room en fonction de la direction indiqué?.
     */
    public Room getExit(final String pDirection)
    {
        return this.aExit.get(pDirection);
    }//getExit()
    
    /**
     * renvoie un string contenant toutes les sorties possibles de la salle dans laquelle le personnage est.
     */
    public String getExitString()
    {
        String finalString = "Exits : ";
        Set <String> vTabKeys = this.aExit.keySet();
        for ( String i : vTabKeys)//parcours le Set de key
        {
            finalString+= i + ", ";
        }//for
        return finalString;
    }//getExitString()
    
    /**
     * Renvoie un string contenant la description de la pièce dans laquelle le joueur se trouve
     */
    public String getLongDescription()
    {
        return ("You are " + this.aDescription + ".\n" + this.getExitString()) + this.getItemString();
    }//getLongDescription()
    
    public void addItem(Item pItem)
    {
        this.aItems.addItem(pItem);
    }
    
    public Item getItem(String pName)
    {
        return this.aItems.getItem(pName);
    }
    
    public Item removeItem(String pName)
    {
        return this.aItems.removeItem(pName);
    }
    
    public void setEastLocked(boolean pLocked)
    {
        this.aEastLocked = pLocked;
    }

    public boolean isEastLocked()
    {
        return this.aEastLocked;
    }
}// Room
