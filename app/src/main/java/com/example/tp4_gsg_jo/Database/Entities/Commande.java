package com.example.tp4_gsg_jo.Database.Entities;

import com.j256.ormlite.field.DatabaseField;
import com.j256.ormlite.table.DatabaseTable;

import java.util.Date;

@DatabaseTable( tableName = "T_Commande" )

public class Commande {
    @DatabaseField(columnName = "idCommande", generatedId = true)
    private int idCommande;

    @DatabaseField
    private int idClient;

    @DatabaseField
    private String nomClient;

    // Summary of the products and quantities included in this order.
    @DatabaseField
    private String contenu;

    @DatabaseField
    private float montant;

    @DatabaseField
    private Date date;

    public Commande() {
    }
    public Commande(int idClient, String nomClient, String contenu,
                    float montant, Date date) {
        this.idClient = idClient;
        this.nomClient = nomClient;
        this.contenu = contenu;
        this.montant = montant;
        this.date = date;
    }

}
