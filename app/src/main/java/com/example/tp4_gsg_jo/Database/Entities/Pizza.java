package com.example.tp4_gsg_jo.Database.Entities;
import com.j256.ormlite.field.DatabaseField;
import com.j256.ormlite.table.DatabaseTable;
@DatabaseTable( tableName = "T_Pizza" )
public class Pizza {
    @DatabaseField( columnName = "idPizza", generatedId = true )
    private int idPizza;
    @DatabaseField
    private String sorte;
    @DatabaseField
    private String type;
    @DatabaseField
    private float prix;

    public Pizza(int idPizza, String sorte, String type, float prix) {
        this.sorte = sorte;
        this.type = type;
        this.prix = prix;
    }
    public Pizza() {}

}
