package com.umg.agenda.model;

public class Contacto {
    private int id;
    private String nombre;
    private String telefono;
    private String direccion;
    private String sangre;
    private String alergias;

    public Contacto() {}

    public Contacto(int id, String nombre, String telefono,
                    String direccion, String sangre, String alergias) {
        this.id = id; this.nombre = nombre; this.telefono = telefono;
        this.direccion = direccion; this.sangre = sangre; this.alergias = alergias;
    }

    public Contacto(String nombre, String telefono,
                    String direccion, String sangre, String alergias) {
        this(0, nombre, telefono, direccion, sangre, alergias);
    }

    public int getId() { return id; }                   public void setId(int id){ this.id=id; }
    public String getNombre(){ return nombre; }         public void setNombre(String v){ nombre=v; }
    public String getTelefono(){ return telefono; }     public void setTelefono(String v){ telefono=v; }
    public String getDireccion(){ return direccion; }   public void setDireccion(String v){ direccion=v; }
    public String getSangre(){ return sangre; }         public void setSangre(String v){ sangre=v; }
    public String getAlergias(){ return alergias; }     public void setAlergias(String v){ alergias=v; }

    // === ALIAS para compatibilidad con el UI ===
    public String getTipoSangre() { return sangre; }
    public void setTipoSangre(String v) { this.sangre = v; }
}
