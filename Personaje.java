class Personaje {
    String name;
    Personaje(String name){
        this.name = name;
    }
    void sayHello(){
        System.out.printf(name);
    }

}
class Guerrero extends Personaje{
    int power;
    Guerrero(String name,
             int power){
        super(name);
        this.power = power;
    }
    void showPower(){
        sayHello();
        System.out.println(" y su poder es " + name +
                "--" + power);
    }
}
class Paladin extends Guerrero implements Magico{
    int fe;
    Paladin(String name,
            int power,
            int fe){
        super(name, power);
        this.fe = fe;
    }
    void theWholeProfile(){
        sayHello();
        showPower();
        System.out.println("fe " +
                fe + "/t");
    }
    public void cast_spell(){
        System.out.println("Hechizo del Paladin\t"
        + name);


    }

}
class ElementoAgua implements Magico{
    String intensity;

    ElementoAgua(String intensity){
        this.intensity = intensity;
    }

    public void cast_spell() {
        System.out.println("Intensidad del " +
                "Hechizo de " +
                "Elemento Agua INTRUSO " +
                intensity);

    }
}
