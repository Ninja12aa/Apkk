package l3;

import android.content.res.AssetManager;
import android.database.sqlite.SQLiteDatabase;
import com.genexus.android.core.base.synchronization.SynchronizationAlarmReceiver;
import com.genexus.android.websockets.WebSocketClient;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.medallia.digital.mobilesdk.o2;
import e3.z;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;
import java.util.Locale;
import org.apache.commons.io.FileUtils;
import org.sqldroid.SQLDroidDriver;
import u3.g0;
import u3.q;
import y3.d0;

/* loaded from: classes.dex */
public abstract class l {

    public interface a {
        void a();

        void b(boolean z10, boolean z11);
    }

    public static boolean a(File file) {
        if (SQLDroidDriver.getCurrentConnection() == null) {
            return true;
        }
        try {
            g0.f34465j.b("Closing found connection to DB : " + file.getAbsolutePath());
            SQLDroidDriver.getCurrentConnection().close();
            SQLDroidDriver.setCurrentConnection(null);
            return true;
        } catch (SQLException e10) {
            g0.f34465j.b("exception closing connection, reason: " + e10.getMessage());
            return false;
        }
    }

    private static boolean b(z zVar, File file) {
        boolean z10;
        q qVar;
        String str;
        InputStream r10 = b2.a.f5233a.r(zVar.getName() + "_sqlite", "raw");
        String replace = g0.f34456a.get().e().toLowerCase(Locale.US).replace(".", "_");
        if (r10 == null) {
            r10 = b2.a.f5233a.r(replace + "_sqlite", "raw");
        }
        if (r10 == null) {
            return false;
        }
        g0.f34465j.b("Close current connection to DB : " + file.getAbsolutePath());
        if (SQLDroidDriver.getCurrentConnection() != null) {
            a(file);
            if (SQLiteDatabase.deleteDatabase(file)) {
                qVar = g0.f34465j;
                str = "Delete old database files ";
            } else {
                qVar = g0.f34465j;
                str = "Delete old database files failed ";
            }
            qVar.b(str);
            g0.f34456a.get().A0(h2.b.w(h2.e.c()));
            z10 = true;
        } else {
            z10 = false;
        }
        g0.f34465j.b("Copy file with data database from raw to: " + file.getAbsolutePath());
        try {
            FileUtils.copyInputStreamToFile(r10, file);
        } catch (IOException e10) {
            g0.f34465j.w(e10);
        }
        File file2 = new File(b2.a.f5233a.l());
        InputStream r11 = b2.a.f5233a.r(replace + "_hashes", "raw");
        if (r11 != null) {
            g0.f34465j.b("Copy file with checksum database from raw to: " + file2.getAbsolutePath());
            try {
                FileUtils.copyInputStreamToFile(r11, file2);
            } catch (IOException e11) {
                g0.f34465j.w(e11);
            }
            g0.f34474s.f(g0.f34474s.r(g0.f34474s.q()));
            AssetManager assets = g0.f34456a.i().getAssets();
            try {
                for (String str2 : assets.list("blobs")) {
                    FileUtils.copyInputStreamToFile(assets.open("blobs/" + str2), new File(b2.a.f5233a.t() + o2.f23978c + str2));
                }
            } catch (IOException e12) {
                g0.f34465j.t("createSyncDatabase", "cannot get assets files " + e12.getMessage());
            }
        }
        if (z10) {
            g0.f34465j.b("begin connection to DB at startup : " + file.getAbsolutePath());
            g0.f34474s.i(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
        }
        return true;
    }

    private static boolean[] c(z zVar, File file) {
        boolean z10;
        if (b(zVar, file)) {
            g0.f34465j.b("End Copy file with database from raw : " + file.getAbsolutePath());
            z10 = false;
        } else {
            g0.f34465j.b("Running reor to create database in: " + file.getAbsolutePath());
            h2.z i10 = v4.d.i();
            if (i10 != null) {
                i10.c();
                g0.f34465j.b("Creating event table in database : " + file.getAbsolutePath());
                g0.f34474s.t(false);
            } else {
                if (g0.f34456a.getDefinition().z()) {
                    g0.f34465j.c("Database creation failed: could not find Reorganization programs");
                    return new boolean[]{true, true};
                }
                g0.f34465j.b("Creating only event table in database : " + file.getAbsolutePath());
                g0.f34474s.t(true);
            }
            z10 = true;
        }
        h2.c.b().k(false);
        return new boolean[]{z10, false};
    }

    public static boolean d(z zVar) {
        r3.f fVar;
        File file = new File(b2.a.f5233a.n());
        u3.c a10 = g0.f34470o.a();
        String j10 = h2.b.o().h().j();
        String string = a10.getString("reor_ver_stamp");
        String y10 = zVar.y();
        String string2 = a10.getString("reor_md5_hash");
        g0.f34465j.b("Reor Time Stamp: " + j10 + " DB Time Stamp: " + string);
        g0.f34465j.b("Reor MD5 Hash: " + y10 + " DB MD5 Hash: " + string2);
        if (!file.exists() || (g0.f34473r.i(y10) && !y10.equalsIgnoreCase(string2))) {
            g0.f34465j.b("Create database in: " + file.getAbsolutePath());
            g0.f34465j.b("Reor Time Stamp: " + j10 + " DB Time Stamp: " + string);
            g0.f34465j.b("Reor MD5 Hash: " + y10 + " DB MD5 Hash: " + string2);
            if (file.exists()) {
                g0.f34465j.b("Creating new database, create backup of old database: " + file.getAbsolutePath() + ".backup");
                try {
                    FileUtils.copyFile(file, new File(file.getAbsolutePath() + ".backup"));
                } catch (IOException e10) {
                    g0.f34465j.f("Error backing up database.", e10);
                }
                fVar = g0.f34474s.i(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED);
            } else {
                fVar = null;
            }
            boolean[] c10 = c(zVar, file);
            boolean z10 = c10[0];
            if (c10[1]) {
                return false;
            }
            if (fVar != null && z10) {
                zVar.A0(h2.b.w(h2.e.c()));
            }
            if (fVar != null && fVar.size() > 0) {
                g0.f34465j.b("Restore previous pending events to new db");
                g0.f34474s.s(fVar);
            }
            a10.setString("reor_ver_stamp", j10);
            a10.setString("reor_md5_hash", y10);
            if (z10) {
                g0.f34465j.b("clean existing hashes after db create ");
                g0.f34474s.a();
            }
            g0.f34465j.b("set last sync time to empty after db create or copy ");
            g0.f34474s.n(0L);
        } else if (file.exists()) {
            g0.f34465j.b("Check PendingEvents table in database : " + file.getAbsolutePath());
            try {
                g0.f34474s.i(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
            } catch (Exception unused) {
            }
            try {
                v4.k.a();
                PreparedStatement prepareStatement = SQLDroidDriver.getCurrentConnection().prepareStatement("PRAGMA table_info(GXPendingEvent)");
                g0.f34465j.b("Check PendingEvents Table atts.");
                ResultSet executeQuery = prepareStatement.executeQuery();
                boolean z11 = false;
                while (executeQuery.next() && !(z11 = executeQuery.getString(AppMeasurementSdk.ConditionalUserProperty.NAME).equalsIgnoreCase("PendingEventFiles"))) {
                }
                prepareStatement.close();
                if (!z11) {
                    g0.f34465j.b("Add PendingEventFiles to PendingEvents Table.");
                    PreparedStatement prepareStatement2 = SQLDroidDriver.getCurrentConnection().prepareStatement("ALTER TABLE [GXPendingEvent] ADD COLUMN [PendingEventFiles] TEXT NOT NULL DEFAULT ''");
                    prepareStatement2.execute();
                    prepareStatement2.close();
                    v4.k.b();
                }
            } catch (SQLException unused2) {
            } catch (Throwable th) {
                v4.k.c();
                throw th;
            }
            v4.k.c();
        }
        g0.f34465j.b("Using database : " + file.getAbsolutePath());
        return true;
    }

    public static boolean e(z zVar) {
        if (zVar.z()) {
            return true;
        }
        return zVar.N() && !g0.f34473r.i(zVar.O());
    }

    public static boolean f(z zVar) {
        long M = zVar.M();
        long time = new Date().getTime();
        long d10 = g0.f34474s.d();
        if (d10 == 0 || time - d10 >= M * 1000) {
            return true;
        }
        if (zVar.a0()) {
            g0.f34465j.b("MinTimeBetweenSync time not happened yet.");
        }
        return false;
    }

    public static void g(z zVar) {
        File file = new File(b2.a.f5233a.n());
        String h10 = d0.h(b2.a.f5233a.t());
        String h11 = d0.h(b2.a.f5233a.l());
        String h12 = d0.h(b2.a.f5233a.d());
        boolean[] c10 = c(zVar, file);
        boolean z10 = c10[0];
        boolean z11 = c10[1];
        if (!z10 || z11) {
            d0.i(h10);
            d0.i(h11);
            d0.i(h12);
        } else {
            g0.f34474s.m(h11, h12);
            g0.f34474s.c(h10);
            zVar.A0(h2.b.w(h2.e.c()));
        }
    }

    public static void h(z zVar, a aVar) {
        boolean f10 = f(zVar);
        boolean e10 = e(zVar);
        if (zVar.a0() && e10 && f10) {
            aVar.a();
            g0.f34465j.b("callSynchronizer (Sync.Receive) from Application load ");
            int g10 = g0.f34474s.g(true, false);
            if (g10 == 52) {
                if (b(zVar, new File(b2.a.f5233a.n()))) {
                    g0.f34465j.b("Synchronizer failed , retry with app initial data.");
                    g10 = g0.f34474s.g(true, false);
                } else {
                    g0.f34465j.b("Synchronizer failed , retry without local tables hashes.");
                    g10 = g0.f34474s.g(false, false);
                }
            }
            aVar.b(g10 != 0, true);
        }
        if (zVar.a0() && zVar.N()) {
            new SynchronizationAlarmReceiver().b(g0.f34456a.i());
            g0.f34465j.b("set sync alarm after elapsed time");
        }
    }
}
