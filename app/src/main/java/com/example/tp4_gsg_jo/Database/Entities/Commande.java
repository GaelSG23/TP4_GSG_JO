package com.example.tp4_gsg_jo.Database.Entities;

import com.j256.ormlite.field.DatabaseField;
import com.j256.ormlite.table.DatabaseTable;

import java.util.Date;

@DatabaseTable( tableName = "T_Commande" )

public class Commande {
    @DatabaseField( columnName = "idClient", generatedId = true )
    private int idClient;
    @DatabaseField
    private String sorte;
    @DatabaseField
    private String nomClient;
    @DatabaseField
    private String montant;
    @DatabaseField
    private Date date;
}
