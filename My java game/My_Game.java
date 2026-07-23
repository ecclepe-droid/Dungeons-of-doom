import java.util.Scanner; // reads keyboard
/**
 * Write a description of class My_Game here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class My_Game
{
    /**
     * Constructor for objects of class My_Game
     */
    public My_Game()
    {
        boolean restart = true;
            while (restart == true){
            
            System.out.println("""
            -
            -
            -
            -
            -
            -
            -
            -
            -
            -
            -
            -
            -
            -
            -
            -
              $$$$$$$$  $$    $$  $$$$$$$$        $$$$$$$   $$    $$  $$    $$   $$$$$$   $$$$$$$$   $$$$$$   $$    $$   $$$$$$
                 $$     $$    $$  $$              $$    $$  $$    $$  $$$   $$  $$    $$  $$        $$    $$  $$$   $$  $$   $$
                 $$     $$    $$  $$              $$    $$  $$    $$  $$$$  $$  $$        $$        $$    $$  $$$$  $$  $$    
                 $$     $$$$$$$$  $$$$$           $$    $$  $$    $$  $$ $$ $$  $$  $$$$  $$$$$     $$    $$  $$ $$ $$   $$$$$$
                 $$     $$    $$  $$              $$    $$  $$    $$  $$  $$$$  $$    $$  $$        $$    $$  $$  $$$$        $$
                 $$     $$    $$  $$              $$    $$  $$    $$  $$   $$$  $$    $$  $$        $$    $$  $$   $$$  $$    $$
                 $$     $$    $$  $$$$$$$$        $$$$$$$    $$$$$$   $$    $$   $$$$$$   $$$$$$$$   $$$$$$   $$    $$   $$$$$$ 
                                                                                                                        
                         
                                       $$$$$$   $$$$$$$$        $$$$$$$    $$$$$$    $$$$$$   $$       $$                       
                                      $$    $$  $$              $$    $$  $$    $$  $$    $$  $$$     $$$                       
                                      $$    $$  $$              $$    $$  $$    $$  $$    $$  $$$$   $$$$                       
                                      $$    $$  $$$$$           $$    $$  $$    $$  $$    $$  $$ $$ $$ $$                       
                                      $$    $$  $$              $$    $$  $$    $$  $$    $$  $$  $$$  $$                       
                                      $$    $$  $$              $$    $$  $$    $$  $$    $$  $$   $   $$                       
                                       $$$$$$   $$              $$$$$$$    $$$$$$    $$$$$$   $$       $$                       
            -
            -                          
            -                          
            -                          
            -                          
            -                          
            -
            -                          
            -                          
            -                          
            -                          
            -                          
            -                                                             
            -                          
            -                          
            -                          
            -                          
            -                                                                                                                                                                                                                                                                               
            -                          
            -                          
            -                                                                                                           
            -                                                                           """);
            System.out.println("Pick your class:");
            System.out.println("1 - Fighter");
            System.out.println("2 - Ranger");
            System.out.println("3 - Knight");
            System.out.println("4 - Mage");
            
            boolean done = false;
            boolean dead = false;
            String playerClass = null;
            
            final String[] ITEMS = new String[5];
            String room;
            // Choosing the player's class and items.
            playerClass = CharacterSelection(ITEMS);
            done = false;
            System.out.println("You chose to be a " + playerClass);
            System.out.println("""
                                -
                                The adventure begins...
                                -
                                -
                                -
                                You wake up in a cell with bars and a locked door.
                                The floor is made of concrete and there are a few cracks in the ground.
                                There is a paperclip on the floor and you still have some belongings
                                you find a lockpick on the ground and open the cell door and walk out into the Hallway
                                -
            """);
            // the hallway.
            Hallway();
            
            done = false;
            System.out.println("Restart?");
            System.out.println("yes - 1");
            System.out.println("no - 2");
            while (done == false){
                Scanner options = new Scanner(System.in);
                if (options.hasNextInt()){
                    switch(options.nextInt()){
                        case 1:
                            restart = true;
                            done = true;
                        break;
                        
                        case 2:
                            restart = false;
                            done = true;
                        break;
                    }
                }
                else{
                    System.out.println("Type 1 for yes or 2 for no");
                }
            }
        }
    }
    public String CharacterSelection(String[] items) {
        boolean done = false;    
        while (done == false){
                Scanner classChoice = new Scanner(System.in);
                if (classChoice.hasNextInt())
                    switch( classChoice.nextInt()){
                        case 1:
                        done = true;
                        items[0] = "longsword";
                        items[1] = "chain mail";
                        items[2] = "small shield";
                        System.out.println("You rummage through your bag, and find");
                        System.out.println("a " + items[0] + ", a " + items[1] + " and a " + items[2]);
                        return "Fighter";
                        
                        case 2:
                        done = true;
                        items[0] = "bow";
                        items[1] = "studded leather armor";
                        items[2] = "quiver";
                        System.out.println("You rummage through your bag, and find");
                        System.out.println("a " + items[0] + ", a " + items[1] + " and a " + items[2]);
                        return "Ranger";
                        
                        case 3:
                        done = true;
                        items[0] = "longsword";
                        items[1] = "plate mail";
                        items[2] = "plumed helmet";
                        System.out.println("You rummage through your bag, and find");
                        System.out.println("a " + items[0] + ", a " + items[1] + " and a " + items[2]);
                        return "Knight";
                        
                        case 4:
                        done = true;
                        items[0] = "wand";
                        items[1] = "robe";
                        items[2] = "spellbook";
                        System.out.println("You rummage through your bag, and find");
                        System.out.println("a " + items[0] + ", a " + items[1] + " and a " + items[2]);
                        return "Mage";
                    
                        default:
                        System.out.println("-");
                        System.out.println("pick a number from 1 to 4");
                        break;
                    }
                else{
                System.out.println("Type a number not letters!?");
                }    
            }
            return "INVALID CHARACTER. SOMETHING WENT WRONG";
    }
    private void Hallway(String room, boolean done){
        System.out.println("""
                            You walk into the hallway and you see three rooms and a dark corridor ahead of you
                            
                            1 - Dark coridoor
                            2 - Gaurds room
                            3 - Parkour course
                            4 - Boiler room
                            """);
        while (done == false){
            Scanner roomChoice = new Scanner(System.in);
            if (roomChoice.hasNextInt())
                switch (roomChoice.nextInt()){
                    case 1:
                        room = "Dark coridoor";
                        done = true;
                        break;
                    case 2:
                        room = "Gaurds room";
                        done = true;
                        break;
                    case 3:
                        room = "Parkour course";
                        done = true;
                        break;
                    case 4:
                        room = "Boiler room";
                        done = true;
                        break;
                    default:
                        System.out.println("pick a number from 1 to 4");
                        break;
                }
            else{
                System.out.println("Type a number not letters!?");
            }
        }
    }
    private void DarkCoridoor(String room, boolean done, String classChoice){
        System.out.println("""
                            You enter the dark corridor...
                            The concrete floor is as cold as ice.
                            You wish you had shoes, you think yo can see some in the corner,
                            but your not sure if it’s just an illusion or not
                            
                            1 – investigate the shoes                      
                            2 – keep going down the corridor                       
                            3 – go back the the Hallway                       
                            """);
        while (done == false){
            Scanner roomChoice = new Scanner(System.in);
            if (roomChoice.hasNextInt())
                switch (roomChoice.nextInt()){
                    case 1:
                        if (classChoice == "Ranger"){
                            System.out.println("""
                                                You cearfully inspect the shoes, 
                                                with your good eyesight you see a giant spider there
                                                and quickly shoot it with your bow
                                                """);
                        }else{
                            System.out.println("You move closer to get a better look, ");
                            System.out.println(" but as you aproch the shoes,");
                            System.out.println("a spider jumps at you and claws at your face");
                        }
                        break;
                        
                    case 2:
                        if (classChoice == "Fighter"){
                            System.out.println("""
                                                You ignore the shoes, but 
                                                with your fighting reflexes you sense a giant spider 
                                                and quickly dodge it as it jumps at you
                                                """);
                        }else{
                            System.out.println("You move closer to get a better look, ");
                            System.out.println(" but as you aproch the shoes,");
                            System.out.println("a spider jumps at you and claws at your face");
                        }
                        break;
                        
                    case 3:
                        
                        break;
                                        }
            else{
                System.out.println("Type a number not letters!?");
            }
        }
    }
    private void GaurdsRoom(String room, boolean done){
        while (done == false){
            Scanner roomChoice = new Scanner(System.in);
            if (roomChoice.hasNextInt())
                switch (roomChoice.nextInt()){
                    case 1:
                                        }
            else{
                System.out.println("Type a number not letters!?");
            }
        }
    }
    private void ParkourCourse(String room, boolean done){
        System.out.println("""
                            before you stands several platforms spanning across a sea of lava
                            one of the platforms is made out of wet tiles with moss slowly starting
                            to grow on them But they are slowly deforming in strange patterns
                            the second platform is made out of straw on top of a plastic board that
                            is placed on top of a obsidian pillar, The third platform made of wood,
                            but it's slowly burning while the metal post it's on is melting into the lava,
                            and it's almost fully sunken.
                            On the other side is a large chest spilling with coins and jewles
                            try to get to the other side by using the platforms.
                            
                            1 – wet mossy deforming tiles
                            2 – straw on plastic with an obsidian pillar
                            3 – wooden platform with metal post
                            4 – go back to the Hallway
                            """);
        while (done == false){
            Scanner roomChoice = new Scanner(System.in);
            if (roomChoice.hasNextInt())
                switch (roomChoice.nextInt()){
                    case 1:
                        
                        break;
                        
                    case 2:
                        
                        break;
                        
                    case 3:
                        
                        break;
                        
                    case 4:
                        System.out.println("You walk back to the hallway");
                        break;
                                        }
            else{
                System.out.println("Type a number not letters!?");
            }
        }
    }
        private void BoilerRoom(String room, boolean done){
        System.out.println("""
                            You open the creaky door and walk into the boiler room
                            There is a Copper tank in from of you that looks rusted,                
                            and has a glass strip in the middle, so                        
                            that you can see how much water is in the tank it's about half full                        
                            and there is a leaking pipe leading to the next room on the right,                       
                            you see a deep puddle in front of the door that leads to the kitchen                       
                            on the left is the assembly hall where the prisoners used to eat
                            """);
        while (done == false){
            Scanner roomChoice = new Scanner(System.in);
            if (roomChoice.hasNextInt())
                switch (roomChoice.nextInt()){
                    case 1:
                                        }
            else{
                System.out.println("Type a number not letters!?");
            }
        }
    }
}
