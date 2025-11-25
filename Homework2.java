// Initial Java Project | Kristopher Michael J Nanna 

import java.util.Scanner;

public class Homework2

{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Introduction
        System.out.println("Welcome to Minecraft Adventure!");
        System.out.println("Type your answers exactly as shown in the choices.");
        System.out.println();

        // FIRST DECISION: where to go
        System.out.println("You spawn in a new Minecraft world. Where will you go first?");
        System.out.println("Options: forest / cave / village");
        String choice1 = sc.nextLine();

        // --------------------------
        // FOREST PATH
        // --------------------------
        if (choice1.equalsIgnoreCase("forest")) {
            System.out.println("You walk into a dark forest. What do you do?");
            System.out.println("Options: fight / build");
            String forestChoice = sc.nextLine();

            if (forestChoice.equalsIgnoreCase("fight")) {
                System.out.println("How strong is your sword? Enter a number between 1 and 10:");
                int sword = sc.nextInt();
                sc.nextLine(); // clear extra enter key

                System.out.println("Do you have a shield? yes / no");
                String shield = sc.nextLine();

                if (sword >= 8 && shield.equalsIgnoreCase("yes")) {
                    System.out.println("You defeat the mobs and become the forest champion!");
                    System.out.println("Ending: Forest Champion");
                } else {
                    System.out.println("You fought bravely but were defeated...");
                    System.out.println("Ending: Fallen Hero");
                }

            } else if (forestChoice.equalsIgnoreCase("build")) {
                System.out.println("Where will you build your shelter? tree / ground");
                String buildLocation = sc.nextLine();

                System.out.println("How many logs will you use?");
                int logs = sc.nextInt();
                sc.nextLine();

                if (buildLocation.equalsIgnoreCase("tree") && logs >= 10) {
                    System.out.println("Your treehouse is safe and secure!");
                    System.out.println("Ending: Elevated Survivalist");
                } else {
                    System.out.println("Your shelter was too weak and a creeper blew it up!");
                    System.out.println("Ending: Destroyed Base");
                }

            } else {
                System.out.println("You wander aimlessly until night falls and zombies get you!");
                System.out.println("Ending: Lost Wanderer");
            }
        }

        // --------------------------
        // CAVE PATH
        // --------------------------
        else if (choice1.equalsIgnoreCase("cave")) {
            System.out.println("You enter a dark cave. How many torches do you bring? (0-10)");
            int torches = sc.nextInt();
            sc.nextLine();

            if (torches == 0) {
                System.out.println("You can't see and fall into a ravine.");
                System.out.println("Ending: Lost in Darkness");
            } else {
                System.out.println("Two tunnels appear. Choose: left / right");
                String tunnel = sc.nextLine();

                if (tunnel.equalsIgnoreCase("left")) {
                    System.out.println("You find treasure guarded by a skeleton!");
                    System.out.println("Do you open the chest or sneak away? open / sneak");
                    String action = sc.nextLine();

                    if (action.equalsIgnoreCase("open")) {
                        System.out.println("You defeat the skeleton and claim treasure!");
                        System.out.println("Ending: Treasure Hunter");
                    } else {
                        System.out.println("You sneak away safely, but empty-handed.");
                        System.out.println("Ending: Cautious Miner");
                    }

                } else {
                    System.out.println("You try to cross a lava river but fall in!");
                    System.out.println("Ending: Lava Bath");
                }
            }
        }

        // --------------------------
        // VILLAGE PATH
        // --------------------------
        else if (choice1.equalsIgnoreCase("village")) {
            System.out.println("You arrive at a village. A villager asks for help rebuilding their house.");
            System.out.println("Do you help them or ignore them? help / ignore");
            String villageChoice = sc.nextLine();

            if (villageChoice.equalsIgnoreCase("help")) {
                System.out.println("The villagers thank you and offer 3 chests. Pick one: 1 / 2 / 3");
                int chest = sc.nextInt();
                sc.nextLine();

                if (chest == 1) {
                    System.out.println("You find enchanted armor!");
                    System.out.println("Ending: Beloved Hero");
                } else {
                    System.out.println("The chest explodes! You barely escape!");
                    System.out.println("Ending: Explosive Surprise");
                }

            } else {
                System.out.println("The villagers are upset and chase you out!");
                System.out.println("Ending: Banished Outcast");
            }
        }

        // --------------------------
        // INVALID STARTING CHOICE
        // --------------------------
        else {
            System.out.println("You stand around doing nothing and starve to death.");
            System.out.println("Ending: Aimless Drifter");
        }

        System.out.println();
        System.out.println("Thanks for playing Minecraft Adventure!");
        sc.close();
    }
}