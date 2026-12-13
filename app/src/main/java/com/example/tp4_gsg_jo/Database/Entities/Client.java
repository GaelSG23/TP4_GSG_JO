package com.example.tp4_gsg_jo.Database.Entities;

import com.j256.ormlite.field.DatabaseField;
import com.j256.ormlite.table.DatabaseTable;
@DatabaseTable( tableName = "T_Client" )

public class Client {
    @DatabaseField( columnName = "idClient", generatedId = true )
    private int idClient;
    @DatabaseField
    private String nom;
    @DatabaseField
    private String courriel;
    @DatabaseField
    private String mdp;
    @DatabaseField
    private String address;
    @DatabaseField
    private String tel;
    @DatabaseField
    private float points;

    public Client(String nom, String courriel, String mdp, String address, String tel, float points) {
        this.nom = nom;
        this.courriel = courriel;
        this.mdp = mdp;
        this.address = address;
        this.tel = tel;
        this.points = points;
    }

    public Client() {}

    public int getIdClient() {
        return idClient;
    }


    public void setIdClient(int idClient) {
        this.idClient = idClient;
    }
}
