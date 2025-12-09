public class Bulbasaur extends Pokemon {

    public Bulbasaur(String n) {
        super(n, 45);
        setImage("bulbasaur.png");
    }

    @Override
    public String getGreeting() {
        return "I look like a toad with an onion on its back.";
    }

}






