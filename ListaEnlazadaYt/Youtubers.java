public class Youtubers { //Método modelo para poner los atributos de cada youtuber
    public String nombre;
    public long suscriptores;  // los pongo public para que se vean visibles en el nodo
    public int videos;
    public long totalVistas;
    public String descripcion;
    public Youtubers(String nombre,long suscriptores, int videos, long totalVistas, String descripcion){
        this.nombre = nombre;
        this.suscriptores = suscriptores;
        this.videos = videos;
        this.totalVistas = totalVistas;
        this.descripcion = descripcion;
    }
    public String toString(){
        return "Nombre: " + nombre + "\nSuscriptores: " + suscriptores 
        + "\nVideos: " + videos + "\nTotal de Vistas: " + totalVistas + "\nDescripción: " + descripcion + "\n";
        
    }

    
}
