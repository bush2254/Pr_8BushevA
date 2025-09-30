package Zadanie1;

import java.util.ArrayList;

public class Forest {
    private ArrayList<MountainHare> hares;

    private static String season;
    // объявите недостающие переменные и добавьте конструктор
    public Forest(ArrayList<MountainHare> hares){
        this.hares=hares;
    }
    // добавьте метод setSeason(String newSeason)
    static void setSeason(String newSeason){
        season = newSeason;

        if (newSeason.equals("зима")){
            MountainHare.color = "белый";
        }
        else{
            MountainHare.color = "серо-рыжий";
        }

    }


    public void printHares(){
        for(MountainHare hare : hares){
            System.out.println(hare);
        }
    }

}
