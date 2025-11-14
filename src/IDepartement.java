public interface IDepartement<T>{
    void ajouterDepartement(T t );
    boolean rechercherDepartement(String nomDepartment);
    boolean rechercherDepartement(T t );
    void supprimerDepartement(T t);
    void afficherDepartements();
    void trierDepartementsParId();
    void trierDepartementParNomEtNombreEmployes();
}