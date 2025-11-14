import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.TreeSet;

public class DepartementHashSet implements IDepartement<Departement>{
    HashSet<Departement> departements = new HashSet<>();
    @Override
    public void ajouterDepartement(Departement departement) {
        departements.add(departement);
    }

    @Override
    public boolean rechercherDepartement(String nomDepartment) {
        for(Departement d : departements){
            if(d.getNomDepartement().equals(nomDepartment)){
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean rechercherDepartement(Departement departement) {
        return departements.contains(departement);
    }

    @Override
    public void supprimerDepartement(Departement departement) {
        departements.remove(departement);
    }

    @Override
    public void afficherDepartements() {
        System.out.println(departements);
    }

    @Override
    public void trierDepartementsParId() {
        TreeSet<Departement> departementTreeSet = new TreeSet<>(departements);
        System.out.println(departementTreeSet);
    }

    @Override
    public void trierDepartementParNomEtNombreEmployes() {
        ArrayList<Departement> departementArrayList = new ArrayList<>(departements);
        Collections.sort(departementArrayList,new SortByNom().thenComparing(new SortByNombreEmployes()));
        System.out.println(departementArrayList);
    }
}