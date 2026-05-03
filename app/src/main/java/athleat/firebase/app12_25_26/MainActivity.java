package athleat.firebase.app12_25_26;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class MainActivity extends AppCompatActivity {

    private TextInputEditText inputName, inputAddress, inputPhone, inputPostalCode;
    private RadioGroup colorRadioGroup;
    private RadioButton radioRed, radioGreen, radioBlue, radioYellow;
    private MaterialButton btnSave, btnReset;
    private TextView previewName, previewAddress, previewPhone, previewPostalCode, previewColor;
    private android.widget.LinearLayout previewPanel;
    
    private PreferencesManager preferencesManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Inicializar PreferencesManager
        preferencesManager = new PreferencesManager(this);

        // Obtener referencias de los elementos UI
        initializeViews();

        // Cargar datos guardados
        loadSavedData();

        // Configurar listeners
        setupListeners();
    }

    private void initializeViews() {
        inputName = findViewById(R.id.inputName);
        inputAddress = findViewById(R.id.inputAddress);
        inputPhone = findViewById(R.id.inputPhone);
        inputPostalCode = findViewById(R.id.inputPostalCode);
        
        colorRadioGroup = findViewById(R.id.colorRadioGroup);
        radioRed = findViewById(R.id.radioRed);
        radioGreen = findViewById(R.id.radioGreen);
        radioBlue = findViewById(R.id.radioBlue);
        radioYellow = findViewById(R.id.radioYellow);
        
        btnSave = findViewById(R.id.btnSave);
        btnReset = findViewById(R.id.btnReset);
        
        previewName = findViewById(R.id.previewName);
        previewAddress = findViewById(R.id.previewAddress);
        previewPhone = findViewById(R.id.previewPhone);
        previewPostalCode = findViewById(R.id.previewPostalCode);
        previewColor = findViewById(R.id.previewColor);
        previewPanel = findViewById(R.id.previewPanel);
    }

    private void loadSavedData() {
        String savedName = preferencesManager.getName();
        String savedAddress = preferencesManager.getAddress();
        String savedPhone = preferencesManager.getPhone();
        String savedPostalCode = preferencesManager.getPostalCode();
        String savedColor = preferencesManager.getColor();

        // Cargar en los campos de entrada
        if (!savedName.isEmpty()) {
            inputName.setText(savedName);
            inputAddress.setText(savedAddress);
            inputPhone.setText(savedPhone);
            inputPostalCode.setText(savedPostalCode);

            // Seleccionar el color guardado
            switch (savedColor) {
                case "red":
                    radioRed.setChecked(true);
                    break;
                case "green":
                    radioGreen.setChecked(true);
                    break;
                case "blue":
                    radioBlue.setChecked(true);
                    break;
                case "yellow":
                    radioYellow.setChecked(true);
                    break;
            }

            // Actualizar vista previa
            updatePreview(savedName, savedAddress, savedPhone, savedPostalCode, savedColor);
        } else {
            radioRed.setChecked(true);
        }
    }

    private void setupListeners() {
        btnSave.setOnClickListener(v -> saveData());
        btnReset.setOnClickListener(v -> resetData());

        // Listener para cambios en el RadioGroup
        colorRadioGroup.setOnCheckedChangeListener((group, checkedId) -> {
            updatePreview(
                    inputName.getText().toString(),
                    inputAddress.getText().toString(),
                    inputPhone.getText().toString(),
                    inputPostalCode.getText().toString(),
                    getSelectedColor()
            );
        });
    }

    private void saveData() {
        String name = inputName.getText().toString().trim();
        String address = inputAddress.getText().toString().trim();
        String phone = inputPhone.getText().toString().trim();
        String postalCode = inputPostalCode.getText().toString().trim();
        String color = getSelectedColor();

        if (name.isEmpty() || address.isEmpty() || phone.isEmpty() || postalCode.isEmpty()) {
            Toast.makeText(this, "Por favor, complete todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        preferencesManager.saveData(name, address, phone, postalCode, color);
        
        updatePreview(name, address, phone, postalCode, color);
        
        Toast.makeText(this, R.string.msg_saved, Toast.LENGTH_SHORT).show();
    }

    private void resetData() {
        preferencesManager.clearAllData();
        
        inputName.setText("");
        inputAddress.setText("");
        inputPhone.setText("");
        inputPostalCode.setText("");
        radioRed.setChecked(true);
        
        previewName.setText(R.string.preview_no_data);
        previewAddress.setText("");
        previewPhone.setText("");
        previewPostalCode.setText("");
        previewColor.setText("");
        previewPanel.setBackgroundColor(getResources().getColor(android.R.color.white));
        
        Toast.makeText(this, R.string.msg_reset, Toast.LENGTH_SHORT).show();
    }

    private void updatePreview(String name, String address, String phone, String postalCode, String color) {
        if (name.isEmpty()) {
            previewName.setText(R.string.preview_no_data);
            previewAddress.setText("");
            previewPhone.setText("");
            previewPostalCode.setText("");
            previewColor.setText("");
        } else {
            previewName.setText(String.format(getString(R.string.preview_name), name));
            previewAddress.setText(String.format(getString(R.string.preview_address), address));
            previewPhone.setText(String.format(getString(R.string.preview_phone), phone));
            previewPostalCode.setText(String.format(getString(R.string.preview_postal_code), postalCode));
            previewColor.setText(String.format(getString(R.string.preview_color), translateColor(color)));
        }

        // Cambiar color de fondo del panel de vista previa
        int backgroundColor = getColorBackground(color);
        previewPanel.setBackgroundColor(backgroundColor);
    }

    private String getSelectedColor() {
        int selectedId = colorRadioGroup.getCheckedRadioButtonId();
        
        if (selectedId == R.id.radioRed) {
            return "red";
        } else if (selectedId == R.id.radioGreen) {
            return "green";
        } else if (selectedId == R.id.radioBlue) {
            return "blue";
        } else if (selectedId == R.id.radioYellow) {
            return "yellow";
        }
        
        return "red";
    }

    private int getColorBackground(String color) {
        switch (color) {
            case "red":
                return 0xFFFFCDD2; // Rojo claro
            case "green":
                return 0xFFC8E6C9; // Verde claro
            case "blue":
                return 0xFFBBDEFB; // Azul claro
            case "yellow":
                return 0xFFFFF9C4; // Amarillo claro
            default:
                return 0xFFFFFFFF; // Blanco
        }
    }

    private String translateColor(String color) {
        switch (color) {
            case "red":
                return getString(R.string.color_red);
            case "green":
                return getString(R.string.color_green);
            case "blue":
                return getString(R.string.color_blue);
            case "yellow":
                return getString(R.string.color_yellow);
            default:
                return color;
        }
    }
}