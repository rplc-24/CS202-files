public class Cubone extends Pokemon {

    public Cubone(String n) {
        super(n, 50);
        setImage("cubone.png");
    }

    @Override
    public String getGreeting() {
        return "I wear a skull on my head. It's cool, really.";
    }
}
