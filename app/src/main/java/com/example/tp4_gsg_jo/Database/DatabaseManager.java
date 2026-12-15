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
import com.j256.ormlite.misc.TransactionManager;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DatabaseManager extends OrmLiteSqliteOpenHelper {
    private static final String DATABASE_NAME = "Pizzeria.db";
    private static final int DATABASE_VERSION = 1;

    private static final String TAG = "DATABASE";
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
    public Client findClientById(int idClient) {
        try {
            Dao<Client, Integer> dao = getDao(Client.class);
            return dao.queryForId(idClient);
        } catch (Exception exception) {
            Log.e(TAG, "Impossible de charger le profil du client.", exception);
            return null;
        }
    }
    public boolean updateClient(Client client) {
        try {
            Dao<Client, Integer> dao = getDao(Client.class);
            return dao.update(client) > 0;
        } catch (Exception exception) {
            Log.e(TAG, "Impossible de modifier le client.", exception);
            return false;
        }
    }

    public List<Pizza> getAllPizzas() {
        try {
            Dao<Pizza, Integer> dao = getDao(Pizza.class);
            return dao.queryForAll();
        } catch (Exception exception) {
            Log.e(TAG, "Impossible de charger les produits.", exception);
            return new ArrayList<>();
        }
    }
    public void initialiserCataloguePizzas() {
        try {
            Dao<Pizza, Integer> dao = getDao(Pizza.class);

            if (dao.countOf() > 0) {
                return;
            }

            ajouterVariantes(dao, "Pizza au fromage", 3.50f, 3.85f, 4.55f);
            ajouterVariantes(dao, "Pizza pepperoni", 5.00f, 6.60f, 7.50f);
            ajouterVariantes(dao,"Pizza Margherita" , 5.50f, 6.50f, 7.50f);
            ajouterVariantes(dao, "Pizza Mexicaine", 4.00f, 5.00f, 6.00f);

            Log.i(TAG, "Catalogue de démonstration initialisé.");
        } catch (Exception exception) {
            Log.e(TAG, "Impossible d'initialiser le catalogue.", exception);
        }
    }
    private void ajouterVariantes(Dao<Pizza, Integer> dao,
                                  String nom, float petit,
                                  float moyen, float large) throws SQLException {
        dao.create(new Pizza(nom, "Petit", petit));
        dao.create(new Pizza(nom, "Moyen", moyen));
        dao.create(new Pizza(nom, "Large", large));
    }

    public boolean enregistrerCommandeEtPoints(
            Commande commande,
            int idClient,
            float nouveauSoldePoints) {

        try {
            Client client = findClientById(idClient);
            enregistrerCommande(commande);
            mettreAJourPoints(client, nouveauSoldePoints);
            return true;
        } catch (Exception exception) {
            Log.e(
                    TAG,
                    "Erreur lors de l'enregistrement de la commande.",
                    exception
            );
            return false;
        }
    }
    private void enregistrerCommande(Commande commande) throws SQLException {
        Dao<Commande, Integer> commandesDao = getDao(Commande.class);
        commandesDao.create(commande);
    }

    private void mettreAJourPoints(Client client, float nouveauSoldePoints) throws SQLException {
        Dao<Client, Integer> clientsDao = getDao(Client.class);
        client.setPoints(nouveauSoldePoints);
        int resultat = clientsDao.update(client);

        if (resultat == 0) {
            throw new SQLException("Impossible de mettre à jour les points.");
        }
    }
}






