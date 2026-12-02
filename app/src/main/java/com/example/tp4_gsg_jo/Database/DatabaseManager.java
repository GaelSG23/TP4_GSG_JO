package com.example.tp4_gsg_jo.Database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.example.tp4_gsg_jo.Database.Entities.Pizza;
import com.example.tp4_gsg_jo.Database.Entities.Commande;
import com.example.tp4_gsg_jo.Database.Entities.Client;

import com.j256.ormlite.android.apptools.OrmLiteSqliteOpenHelper;
import com.j256.ormlite.dao.Dao;
import com.j256.ormlite.support.ConnectionSource;
import com.j256.ormlite.table.TableUtils;

public class DatabaseManager extends OrmLiteSqliteOpenHelper {
    private static final String DATABASE_NAME = "Pizzeria.db";
    private static final int DATABASE_VERSION = 1;

    public DatabaseManager(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase database, ConnectionSource connectionSource) {
        try {
            TableUtils.createTable(connectionSource, Pizza.class);
            TableUtils.createTable(connectionSource, Client.class);
            TableUtils.createTable(connectionSource, Commande.class);
            Log.i("DATABASE", " La Base de données est crée ");
        } catch (Exception exception) {
            Log.e("DATABASE", "La Base de données n’est pas crée", exception);
        }
    }

    @Override
    public void onUpgrade(SQLiteDatabase database, ConnectionSource connectionSource, int oldVersion, int newVersion) {
        try {
            TableUtils.dropTable( connectionSource, Pizza.class, true );
            TableUtils.dropTable( connectionSource, Client.class, true );
            TableUtils.dropTable( connectionSource, Commande.class, true );
            onCreate( database, connectionSource);
            Log.i( "DATABASE", "onUpgrade invoked" );
        } catch( Exception exception ) {
            Log.e( "DATABASE", "Can't upgrade Database", exception );
        }
    }

    //Ajouter les methodes necessaire pour gerer la bd
}
