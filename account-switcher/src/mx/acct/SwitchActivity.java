package mx.acct;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.content.ComponentName;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Process;
import android.widget.Toast;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

/**
 * Cambia entre 2 perfiles (cuentas) guardando/restaurando los datos locales de la app.
 * Corre en el proceso ":switch" para poder cerrar el proceso principal de la app.
 */
public class SwitchActivity extends Activity {
    private static final String[] DIRS = {"shared_prefs", "databases", "files", "app_flutter", "app_webview", "no_backup"};
    private static final String PKG = "com.citymarket.nuevaapp";
    private static final String MAIN = "com.vinneren.lacomer.MainActivity";

    private File root() {
        return getFilesDir().getParentFile();
    }

    private File marker() {
        return new File(root(), "acct_active");
    }

    private File store(int n) {
        return new File(root(), "acct_profiles/" + n);
    }

    private int active() {
        try {
            byte[] b = new byte[8];
            FileInputStream in = new FileInputStream(marker());
            int len = in.read(b);
            in.close();
            return Integer.parseInt(new String(b, 0, len).trim());
        } catch (Exception e) {
            return 1;
        }
    }

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        int target = 0;
        try {
            String t = getIntent().getStringExtra("profile");
            if (t != null) target = Integer.parseInt(t.trim());
        } catch (Exception e) {
            target = getIntent().getIntExtra("profile", 0);
        }
        if (target == 1 || target == 2) {
            doSwitch(target);
            return;
        }
        final int cur = active();
        String[] items = {"Cuenta 1" + (cur == 1 ? "  (activa)" : ""), "Cuenta 2" + (cur == 2 ? "  (activa)" : "")};
        new AlertDialog.Builder(this)
                .setTitle("City Market - elegir cuenta")
                .setItems(items, new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface d, int which) {
                        doSwitch(which + 1);
                    }
                })
                .setOnCancelListener(new DialogInterface.OnCancelListener() {
                    public void onCancel(DialogInterface d) {
                        finish();
                    }
                })
                .show();
    }

    private boolean mainRunning() {
        ActivityManager am = (ActivityManager) getSystemService(ACTIVITY_SERVICE);
        List<ActivityManager.RunningAppProcessInfo> l = am.getRunningAppProcesses();
        if (l == null) return false;
        for (ActivityManager.RunningAppProcessInfo p : l) {
            if (PKG.equals(p.processName)) return true;
        }
        return false;
    }

    private void doSwitch(final int target) {
        final int cur = active();
        if (target != cur) {
            new Thread(new Runnable() {
                public void run() {
                    try {
                        ActivityManager am = (ActivityManager) getSystemService(ACTIVITY_SERVICE);
                        for (int i = 0; i < 30 && mainRunning(); i++) {
                            am.killBackgroundProcesses(PKG);
                            Thread.sleep(200);
                        }
                        if (mainRunning()) {
                            toast("La app sigue abierta: cierrala desde recientes y reintenta");
                            finishOnUi();
                            return;
                        }
                        save(cur);
                        restore(target);
                        FileWriter w = new FileWriter(marker());
                        w.write(String.valueOf(target));
                        w.close();
                    } catch (Exception e) {
                        toast("Error: " + e);
                        finishOnUi();
                        return;
                    }
                    launch();
                }
            }).start();
        } else {
            launch();
        }
    }

    private void toast(final String s) {
        runOnUiThread(new Runnable() {
            public void run() {
                Toast.makeText(SwitchActivity.this, s, Toast.LENGTH_LONG).show();
            }
        });
    }

    private void finishOnUi() {
        runOnUiThread(new Runnable() {
            public void run() {
                finish();
            }
        });
    }

    private void launch() {
        Intent i = new Intent(Intent.ACTION_MAIN);
        i.addCategory(Intent.CATEGORY_LAUNCHER);
        i.setComponent(new ComponentName(PKG, MAIN));
        i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(i);
        finishOnUi();
    }

    /** Guarda los datos actuales en el perfil n. */
    private void save(int n) throws IOException {
        File dst = store(n);
        deleteRec(dst);
        dst.mkdirs();
        for (String d : DIRS) {
            File s = new File(root(), d);
            if (s.exists()) copyRec(s, new File(dst, d));
        }
    }

    /** Reemplaza los datos actuales por los del perfil n (o vacios si es nuevo). */
    private void restore(int n) throws IOException {
        for (String d : DIRS) deleteRec(new File(root(), d));
        File src = store(n);
        if (!src.exists()) return;
        for (String d : DIRS) {
            File s = new File(src, d);
            if (s.exists()) copyRec(s, new File(root(), d));
        }
    }

    private static void deleteRec(File f) {
        if (!f.exists()) return;
        File[] k = f.listFiles();
        if (k != null) for (File c : k) deleteRec(c);
        f.delete();
    }

    private static void copyRec(File s, File d) throws IOException {
        if (s.isDirectory()) {
            d.mkdirs();
            File[] k = s.listFiles();
            if (k != null) for (File c : k) copyRec(c, new File(d, c.getName()));
        } else {
            d.getParentFile().mkdirs();
            FileInputStream in = new FileInputStream(s);
            FileOutputStream out = new FileOutputStream(d);
            byte[] buf = new byte[65536];
            int r;
            while ((r = in.read(buf)) > 0) out.write(buf, 0, r);
            in.close();
            out.close();
        }
    }
}
