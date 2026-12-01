package esercizi;
public class E {

    // esercizio 5: Devi contare quante volte appare ogni parola nella lista!
    // (esempio: "java", "python", "java", "go", "python", "java")

    public void counter(String array[]) {
        int counter = 0;
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array.length; j++) {
                if (array[j].equals(array[i])) {
                    counter++;
                }
                if (j == array.length) {
                    System.out.println("la parola " + array[i] + "è contenuta " + counter + " volte");

                }

            }
        }

    }// end counter

}// end class
