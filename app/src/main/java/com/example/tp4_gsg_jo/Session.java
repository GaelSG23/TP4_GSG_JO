package com.example.tp4_gsg_jo;

import android.content.Context;
import android.content.SharedPreferences;

public class Session {

    private static final String PREFS   = "session";
    private static final String KEY_ID  = "client_id";
    private static SharedPreferences prefs(Context c) {
        return c.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }

    // Call after a successful login
    public static void connecter(Context c, int id) {
        prefs(c).edit()
                .putInt(KEY_ID, id)
                .apply();
    }

    public static boolean estConnecte(Context c) {
        return getId(c) != -1;
    }

    public static int getId(Context c) {
        return prefs(c).getInt(KEY_ID, -1);
    }

    public static void deconnecter(Context c) {
        prefs(c).edit().clear().apply();
    }
}