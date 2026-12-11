package champollion;

import java.time.LocalDate;

public class Intervention {

    private LocalDate debut;
    private int duree;
    private boolean annulee;
    private int heureDebut;
    private UE ue;
    private TypeIntervention type;

    public Intervention (LocalDate debut,int duree,boolean annulee,int heureDebut, UE ue , TypeIntervention type){
        this.debut = debut;
        this.duree = duree;
        this.annulee = annulee;
        this.heureDebut = heureDebut;
        this.ue = ue;
        this.type = type;
    }

    public LocalDate getDebut(){
        return debut;
    }

    public int getDuree(){
        return duree;
    }

    public boolean getAnnulee(){
        return annulee;
    }

    public int getHeureDebut(){
        return heureDebut;
    }

    public UE getUe() {
        return ue;
    }

    public TypeIntervention getType() {
        return type;
    }
}
