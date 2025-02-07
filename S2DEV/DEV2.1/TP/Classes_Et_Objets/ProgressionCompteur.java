public class ProgressionCompteur {

  // attribut
  private int compte;

  //On creer un costructeur
  public ProgressionCompteur(){
    this.compte = 0;
  }

  // methode
  public void plusUn() {
    this.compte++;
  }
  // autre methode
  public String toString() {
    return Integer.toBinaryString(this.compte);
  }
}

// Pour son teste faut vois dans la classe Testclasse