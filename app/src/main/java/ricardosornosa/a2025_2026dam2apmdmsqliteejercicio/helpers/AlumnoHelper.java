package ricardosornosa.a2025_2026dam2apmdmsqliteejercicio.helpers;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;

import com.j256.ormlite.android.apptools.OrmLiteSqliteOpenHelper;
import com.j256.ormlite.dao.Dao;
import com.j256.ormlite.support.ConnectionSource;
import com.j256.ormlite.table.TableUtils;

import java.sql.SQLException;

import ricardosornosa.a2025_2026dam2apmdmsqliteejercicio.models.AlumnoModel;
import ricardosornosa.a2025_2026dam2apmdmsqliteejercicio.settings.Configuracion;

public class AlumnoHelper extends OrmLiteSqliteOpenHelper {

    private Dao<AlumnoModel, Integer> alumnoDao;

    public AlumnoHelper(Context context) {
        super(context, Configuracion.DB_NAME, null, Configuracion.DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase database, ConnectionSource connectionSource) {
        try {
            TableUtils.createTable(connectionSource, AlumnoModel.class);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void onUpgrade(SQLiteDatabase database, ConnectionSource connectionSource, int oldVersion, int newVersion) {
    }

    public Dao<AlumnoModel, Integer> getAlumnoDao() throws SQLException {
        if (alumnoDao == null) {
            alumnoDao = getDao(AlumnoModel.class);
        }
        return alumnoDao;
    }
}
