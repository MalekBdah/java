public class Departement implements Comparable<Departement>{
    private int id ;
    private String nomDepartement;
    private int nombreEmployes;

    public Departement(int id, String nomDepartement, int nombreEmployes) {
        this.id = id;
        this.nomDepartement = nomDepartement;
        this.nombreEmployes = nombreEmployes;
    }

    public Departement() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNomDepartement() {
        return nomDepartement;
    }

    public void setNomDepartement(String nomDepartement) {
        this.nomDepartement = nomDepartement;
    }

    public int getNombreEmployes() {
        return nombreEmployes;
    }

    public void setNombreEmployes(int nombreEmployes) {
        this.nombreEmployes = nombreEmployes;
    }

    @Override
    public String toString() {
        return "Departement{" +
                "id=" + id +
                ", nomDepartement='" + nomDepartement + '\'' +
                ", nombreEmployes=" + nombreEmployes +
                '}';
    }

    @Override
    public boolean equals(Object o){
        if(o == this )return true ;
        if(o == null) return  false ;
        if(o instanceof  Departement d){
            return this.getId() == d.getId() && this.getNomDepartement().equals(d.getNomDepartement());
        }
        return  false ;
    }

    @Override
    public int hashCode(){
        return 9658*id+856/7+getNomDepartement().hashCode();
    }

    @Override
    public int compareTo(Departement o) {
        return this.id -o.id;
    }
}