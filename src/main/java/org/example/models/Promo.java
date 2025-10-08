package org.example.models;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Promo {
    private Date dateDebut;
    private Date dateFin;
    private double pourcentage;

    public Promo(Date dateDebut, Date dateFin, double pourcentage) {
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.pourcentage = pourcentage;
    }

    @Override
    public String toString() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        return "Promo : ["
                + sdf.format(dateDebut) + " -> "
                + sdf.format(dateFin) + ", "
                + pourcentage + "%]";
    }

    // Getters and setters
    public Date getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(Date dateDebut) {
        this.dateDebut = dateDebut;
    }

    public Date getDateFin() {
        return dateFin;
    }

    public void setDateFin(Date dateFin) {
        this.dateFin = dateFin;
    }

    public double getPourcentage() {
        return pourcentage;
    }

    public void setPourcentage(double pourcentage) {
        this.pourcentage = pourcentage;
    }
}
