package players;

import java.util.Random;

public class Ludoman extends Hero{
    Random random = new Random();
    public Ludoman(int health, int damage, String name, SuperAbility ability) {
        super(health, damage, name, SuperAbility.GAMBLING);
    }

    @Override
    public void applySuperPower(Boss boss, Hero[] heroes) {
        int dice_1 = (int) ((Math.random()*6)+1);
        int dice_2 = (int) ((Math.random()*6)+1);
        System.out.println("DICE 1: "+dice_1);
        System.out.println("DICE 2: "+dice_2);
        int unluck = dice_1 + dice_2;
        int luck = dice_1 * dice_2;

        if (dice_1 ==dice_2){
            boss.setHealth(boss.getHealth() - (luck));
            System.out.println(this.getName() + " hits " + boss.getName() + " to " + luck);
        }else {

            Hero victim = null;
            while (victim == null) {
                int index = random.nextInt(heroes.length);
                if (heroes[index] != this && heroes[index].getHealth() > 0) {
                    victim = heroes[index];
                }
            }

            victim.setHealth(victim.getHealth() - unluck);
            System.out.println(this.getName() + " hits " + victim.getName() + " to " + unluck);
        }
    }
}