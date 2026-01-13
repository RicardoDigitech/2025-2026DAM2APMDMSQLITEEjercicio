package ricardosornosa.a2025_2026dam2apmdmsqliteejercicio;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.j256.ormlite.dao.Dao;

import java.sql.SQLException;
import java.util.ArrayList;

import ricardosornosa.a2025_2026dam2apmdmsqliteejercicio.databinding.ActivityMainBinding;
import ricardosornosa.a2025_2026dam2apmdmsqliteejercicio.helpers.AlumnoHelper;
import ricardosornosa.a2025_2026dam2apmdmsqliteejercicio.models.AlumnoModel;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    private ArrayList<AlumnoModel> alumnoList;
    private AlumnoHelper helper;
    private Dao<AlumnoModel, Integer> alumnoDao;

    private AlumnoModel alumnoActivo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        alumnoList = new ArrayList<>();

        helper = new AlumnoHelper(MainActivity.this);
        try {
            alumnoDao = helper.getAlumnoDao();
            alumnoList.addAll(alumnoDao.queryForAll());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        binding.btnInsertarMain.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nombre = binding.txtNombreMain.getText().toString();
                String apellidos = binding.txtApellidosMain.getText().toString();
                double nota1 = Double.parseDouble(
                        binding.txtNota1Main.getText().toString());
                double nota2 = Double.parseDouble(
                        binding.txtNota2Main.getText().toString());
                double nota3 = Double.parseDouble(
                        binding.txtNota3Main.getText().toString());

                AlumnoModel a = new AlumnoModel(nombre, apellidos, nota1, nota2, nota3);

                try {
                    alumnoDao.create(a);
                    int id = alumnoDao.extractId(a);
                    a.setId(id);
                    alumnoList.add(a);
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }
        });

        binding.btnConsultarMain.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int posicion = Integer.parseInt(
                        binding.txtPosicionMain.getText().toString());

//                // DE LA LISTA
//                for (int i = 0; i < alumnoList.size(); i++) {
//                    if (alumnoList.get(i).getId() == posicion) {
//                        AlumnoModel a = alumnoList.get(i);
//                        binding.txtNombreMain.setText(a.getNombre());
//                        binding.txtApellidosMain.setText(a.getApellidos());
//                        binding.txtNota1Main.setText(String.valueOf(a.getNota1()));
//                        binding.txtNota2Main.setText(String.valueOf(a.getNota2()));
//                        binding.txtNota3Main.setText(String.valueOf(a.getNota3()));
//                        break;
//                    }
//                }

                // DE LA BASE DE DATOS
                try {
                    AlumnoModel a = alumnoDao.queryForId(posicion);
                    binding.txtNombreMain.setText(a.getNombre());
                    binding.txtApellidosMain.setText(a.getApellidos());
                    binding.txtNota1Main.setText(String.valueOf(a.getNota1()));
                    binding.txtNota2Main.setText(String.valueOf(a.getNota2()));
                    binding.txtNota3Main.setText(String.valueOf(a.getNota3()));
                    alumnoActivo = a;
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                } catch (Exception eGeneral) {
                    Toast.makeText(MainActivity.this, eGeneral.getMessage(), Toast.LENGTH_SHORT).show();
                }
            }
        });

        binding.btnModificarMain.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nombre = binding.txtNombreMain.getText().toString();
                String apellidos = binding.txtApellidosMain.getText().toString();
                double nota1 = Double.parseDouble(
                        binding.txtNota1Main.getText().toString());
                double nota2 = Double.parseDouble(
                        binding.txtNota2Main.getText().toString());
                double nota3 = Double.parseDouble(
                        binding.txtNota3Main.getText().toString());

                alumnoActivo.setNombre(nombre);
                alumnoActivo.setApellidos(apellidos);
                alumnoActivo.setNota1(nota1);
                alumnoActivo.setNota2(nota2);
                alumnoActivo.setNota3(nota3);
                alumnoActivo.actualizarNotaFinal();

                try {
                    alumnoDao.update(alumnoActivo);

                    alumnoList.clear();
                    alumnoList.addAll(alumnoDao.queryForAll());
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }
        });

        binding.btnEliminarMain.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    alumnoDao.deleteById(alumnoActivo.getId());

                    alumnoList.clear();
                    alumnoList.addAll(alumnoDao.queryForAll());
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }
        });
    }
}