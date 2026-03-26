import java.util.ArrayList;
import java.util.List;

class Main{
    public static void main(String[] args){

        Contenedor<Paladin> data1 =
                new Contenedor<>(new Paladin(
                        "Lancelot",
                        88,
                        100
                ));

        Contenedor<Paladin> data2 =
                new Contenedor<>(new Paladin(
                        "Bedivere",
                        94,
                        70
                ));

        Contenedor<ElementoAgua> data3 =
                new Contenedor<>(new ElementoAgua(
                        "80%"));

        List<Contenedor<? extends Magico>> data4 =
                new ArrayList<>();

        data4.add(data1);
        data4.add(data2);
        data4.add(data3);

        for (Contenedor<? extends Magico> c : data4){
            c.getObject().cast_spell();
        }

        physicalTraining(data1);
        physicalTraining(data2);

        showProfile(data1);
        showProfile(data2);

        performMagic(data1);
        performMagic(data2);
        performMagic(data3);


    }

    static void performMagic(Contenedor<? extends Magico> c){
        c.object.cast_spell();

    }
    static void physicalTraining(Contenedor<? extends Guerrero> c){
        c.getObject().showPower();

        System.out.println("" +
                "Se mostro la fuerza del physicalTraining de " +
                c.getObject().name);

    }
    static void showProfile(Contenedor<? extends Paladin> c){
        c.getObject().theWholeProfile();
    }
}