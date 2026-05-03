package athleat.firebase.app12_25_26;

import android.content.Context;
import android.content.SharedPreferences;

public class PreferencesManager {
    private static final String PREF_NAME = "app_preferences";
    private static final String KEY_NAME = "name";
    private static final String KEY_ADDRESS = "address";
    private static final String KEY_PHONE = "phone";
    private static final String KEY_POSTAL_CODE = "postal_code";
    private static final String KEY_COLOR = "color";

    private SharedPreferences prefs;

    public PreferencesManager(Context context) {
        this.prefs = context.getApplicationContext()
                .getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    // Guardar datos
    public void saveData(String name, String address, String phone, String postalCode, String color) {
        SharedPreferences.Editor editor = prefs.edit();
        editor.putString(KEY_NAME, name);
        editor.putString(KEY_ADDRESS, address);
        editor.putString(KEY_PHONE, phone);
        editor.putString(KEY_POSTAL_CODE, postalCode);
        editor.putString(KEY_COLOR, color);
        editor.apply();
    }

    // Obtener nombre
    public String getName() {
        return prefs.getString(KEY_NAME, "");
    }

    // Obtener dirección
    public String getAddress() {
        return prefs.getString(KEY_ADDRESS, "");
    }

    // Obtener teléfono
    public String getPhone() {
        return prefs.getString(KEY_PHONE, "");
    }

    // Obtener código postal
    public String getPostalCode() {
        return prefs.getString(KEY_POSTAL_CODE, "");
    }

    // Obtener color
    public String getColor() {
        return prefs.getString(KEY_COLOR, "red");
    }

    // Resetear todos los datos
    public void clearAllData() {
        SharedPreferences.Editor editor = prefs.edit();
        editor.clear();
        editor.apply();
    }
}

