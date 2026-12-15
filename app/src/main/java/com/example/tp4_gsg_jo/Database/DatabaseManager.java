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

    public Client findClientByEmailAndPassword( String email, String motDePasse ) {
        try {
            Dao<Client, Integer> dao = getDao( Client.class );
            Client user = dao.queryBuilder()
                    .where()
                    .eq( "courriel", email )
                    .and()
                    .eq( "mdp", motDePasse )
                    .queryForFirst();
            Log.i( "DATABASE", "Recherche user par email/password" );
            return user; // null if not found
        } catch( Exception exception ) {
            Log.e( "DATABASE", "Impossible de trouver le client dans la base de données", exception );
            return null;
        }
    }
    public boolean emailExists(String email) {
        try {
            Dao<Client, Integer> dao = getDao(Client.class);
            return dao.queryBuilder().where().eq("courriel", email).countOf() > 0;
        } catch (Exception exception) {
            Log.e("DATABASE", "Erreur vérification email", exception);
            return false;
        }
    }

    public boolean insertUser(Client user) {
        try {
            Dao<Client, Integer> dao = getDao(Client.class);
            dao.create(user);
            Log.i("DATABASE", "Insertion User");
            return true;
        } catch (Exception exception) {
            Log.e("DATABASE", "Impossible d'insérer le user dans la base de données", exception);
            return false;
        }
    }
}






