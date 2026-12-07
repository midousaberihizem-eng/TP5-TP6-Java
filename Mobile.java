package heritage;

public class Mobile extends AppareilInformatique {
    private double appareilPhotoArriere;
    private double appareilPhotoFrontal;
    private int nbSim;
    private long capaciteBatterie;

    public Mobile(int id, String nom, String reference, double prix,
                  double resolutionEcran, String processeur, long ram,
                  SystemeExploitation systemeExploitation,
                  double appareilPhotoArriere, double appareilPhotoFrontal,
                  int nbSim, long capaciteBatterie) {
        super(id, nom, reference, prix, resolutionEcran, processeur, ram, systemeExploitation);
        this.appareilPhotoArriere = appareilPhotoArriere;
        this.appareilPhotoFrontal = appareilPhotoFrontal;
        this.nbSim = nbSim;
        this.capaciteBatterie = capaciteBatterie;
    }

    public double getAppareilPhotoArriere() { return appareilPhotoArriere; }
    public void setAppareilPhotoArriere(double v) { appareilPhotoArriere = v; }
    public double getAppareilPhotoFrontal() { return appareilPhotoFrontal; }
    public void setAppareilPhotoFrontal(double v) { appareilPhotoFrontal = v; }
    public int getNbSim() { return nbSim; }
    public void setNbSim(int nbSim) { this.nbSim = nbSim; }
    public long getCapaciteBatterie() { return capaciteBatterie; }
    public void setCapaciteBatterie(long capaciteBatterie) { this.capaciteBatterie = capaciteBatterie; }

    @Override
    public int garantirAppareil() { return getPrix() > 1000 ? 2 : 1; }

    @Override
    public String toString() {
        return super.toString() + ", caméra arrière : " + appareilPhotoArriere
                + ", caméra frontale : " + appareilPhotoFrontal + ", SIM : " + nbSim
                + ", batterie : " + capaciteBatterie + ", garantie : " + garantirAppareil() + " an(s)";
    }
}
