package champollion;
import java.util.ArrayList;
import java.util.List;
/**
 * Un enseignant est caractérisé par les informations suivantes : son nom, son adresse email, et son service prévu,
 * et son emploi du temps.
 */
public class Enseignant extends Personne {

    // TODO : rajouter les autres méthodes présentes dans le diagramme UML
    private List<ServicePrevu> servicePrevus;
    private List<Intervention> interventions;
    public Enseignant(String nom, String email) {
        super(nom, email);
        this.servicePrevus = new ArrayList<>();
        this.interventions = new ArrayList<>();
    }

    /**
     * Calcule le nombre total d'heures prévues pour cet enseignant en "heures équivalent TD" Pour le calcul : 1 heure
     * de cours magistral vaut 1,5 h "équivalent TD" 1 heure de TD vaut 1h "équivalent TD" 1 heure de TP vaut 0,75h
     * "équivalent TD"
     *
     * @return le nombre total d'heures "équivalent TD" prévues pour cet enseignant, arrondi à l'entier le plus proche
     *
     */
    public int heuresPrevues() {
        // TODO: Implémenter cette méthode
        double nbrHeureTotal = 0;

        for (ServicePrevu s : servicePrevus ){
            nbrHeureTotal += s.getVolumeCM() * 1.5;
            nbrHeureTotal += s.getVolumeTD();
            nbrHeureTotal += s.getVolumeTP() * 0.75;
        }

        return (int) Math.round(nbrHeureTotal);
    }

    /**
     * Calcule le nombre total d'heures prévues pour cet enseignant dans l'UE spécifiée en "heures équivalent TD" Pour
     * le calcul : 1 heure de cours magistral vaut 1,5 h "équivalent TD" 1 heure de TD vaut 1h "équivalent TD" 1 heure
     * de TP vaut 0,75h "équivalent TD"
     *
     * @param ue l'UE concernée
     * @return le nombre total d'heures "équivalent TD" prévues pour cet enseignant, arrondi à l'entier le plus proche
     *
     */
    public int heuresPrevuesPourUE(UE ue) {
        // TODO: Implémenter cette méthode
        double nbrHeureTotal = 0;

        for (ServicePrevu s : servicePrevus ){
            if(s.getUe().equals(ue)){

            nbrHeureTotal += s.getVolumeCM() * 1.5;
            nbrHeureTotal += s.getVolumeTD();
            nbrHeureTotal += s.getVolumeTP() * 0.75;
            }
        }

        return (int) Math.round(nbrHeureTotal);
    }

    /**
     * Ajoute un enseignement au service prévu pour cet enseignant
     *
     * @param ue l'UE concernée
     * @param volumeCM le volume d'heures de cours magistral
     * @param volumeTD le volume d'heures de TD
     * @param volumeTP le volume d'heures de TP
     */
    public void ajouteEnseignement(UE ue, int volumeCM, int volumeTD, int volumeTP) {
        // TODO: Implémenter cette méthode
        servicePrevus.add(new ServicePrevu(ue, volumeCM, volumeTD, volumeTP));
    }

    public boolean estEnSousService(){
        return heuresPrevues() < 192;
    }

    public int resteAPlanifier(UE ue, TypeIntervention type) {
        int volumePrevu = 0;
        int volumePlanifie = 0;

        for (ServicePrevu s : servicePrevus) {
            if (s.getUe().equals(ue)) {
                switch (type) {
                    case CM:
                        volumePrevu += s.getVolumeCM();
                        break;
                    case TD:
                        volumePrevu += s.getVolumeTD();
                        break;
                    case TP:
                        volumePrevu += s.getVolumeTP();
                        break;
                }
            }
        }

        for (Intervention i : interventions) {
            if (!i.getAnnulee()
                    && i.getUe().equals(ue)
                    && i.getType() == type) {

                volumePlanifie += i.getDuree();
            }
        }

        return volumePrevu - volumePlanifie;
    }

    public void ajouteIntervention(Intervention intervention) {

        if (intervention.getDuree() >
                resteAPlanifier(
                        intervention.getUe(),
                        intervention.getType())) {

            throw new IllegalArgumentException(
                    "Volume prévu dépassé");
        }

        interventions.add(intervention);
    }
}
