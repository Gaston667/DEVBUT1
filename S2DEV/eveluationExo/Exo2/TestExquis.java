public class TestExquis {
    public static void main(String[] args) {
        String[] phrase =new  String[10];

        phrase[0] = "Je mange une pomme.";
        phrase[1] = "Elle regarde la télévision.";
        phrase[2] = "Nous lisons un livre.";
        phrase[3] = "Tu as fini tes devoirs ?";
        phrase[4] = "Ils prennent le train.";
        phrase[5] = "Il porte une valise.";
        phrase[6] = "J'écoute la musique.";
        phrase[7] = "On ouvre la porte.";
        phrase[8] = "Elle coupe le gâteau.";
        phrase[9] = "Tu cherches ton téléphone ?";

        Exquis cinqPhrase =new Exquis(phrase);

        for (int i = 0; i < 5; i++) {
            System.out.println(cinqPhrase);
        }

    }
}
