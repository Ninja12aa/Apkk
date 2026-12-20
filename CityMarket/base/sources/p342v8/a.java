package p342v8;

import android.content.Context;
import android.content.SharedPreferences;
import com.huawei.hms.support.log.HMSLog;
import java.io.File;
import java.lang.reflect.Constructor;

/* JADX INFO: compiled from: PushPreferences.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f36693a;

    public a(Context context, String str) {
        File file;
        if (context == null) {
            throw new NullPointerException("context is null!");
        }
        Context contextCreateDeviceProtectedStorageContext = context.createDeviceProtectedStorageContext();
        SharedPreferences sharedPreferences = contextCreateDeviceProtectedStorageContext.getSharedPreferences("move_to_de_records", 0);
        if (sharedPreferences.getBoolean(str, false)) {
            context = contextCreateDeviceProtectedStorageContext;
        } else if (contextCreateDeviceProtectedStorageContext.moveSharedPreferencesFrom(context, str)) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putBoolean(str, true);
            editorEdit.apply();
            context = contextCreateDeviceProtectedStorageContext;
        }
        SharedPreferences sharedPreferences2 = null;
        try {
            file = new File(context.getDataDir() + "/shared_prefs", str + ".xml");
            file = file.exists() ? file : null;
        } catch (Exception e10) {
            p246p8.a.k(e10, new StringBuilder("get failed error."), "PushPreferences");
        }
        if (file != null) {
            try {
                Constructor<?> declaredConstructor = Class.forName("android.app.SharedPreferencesImpl").getDeclaredConstructor(File.class, Integer.TYPE);
                declaredConstructor.setAccessible(true);
                sharedPreferences2 = (SharedPreferences) declaredConstructor.newInstance(file, 0);
            } catch (Exception e11) {
                p246p8.a.k(e11, new StringBuilder("get SharedPreferences error."), "PushPreferences");
            }
        }
        this.f36693a = sharedPreferences2;
        if (sharedPreferences2 == null) {
            HMSLog.w("PushPreferences", "get new sharedPreferences failed,start to get from context. ");
            this.f36693a = context.getSharedPreferences(str, 0);
        }
    }

    public final boolean a(String str) {
        SharedPreferences sharedPreferences = this.f36693a;
        return sharedPreferences != null && sharedPreferences.getBoolean(str, false);
    }

    public final String b(String str) {
        SharedPreferences sharedPreferences = this.f36693a;
        return sharedPreferences != null ? sharedPreferences.getString(str, "") : "";
    }

    public final void c(String str) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences sharedPreferences = this.f36693a;
        if (sharedPreferences == null || !sharedPreferences.contains(str) || (editorEdit = sharedPreferences.edit()) == null) {
            return;
        }
        editorEdit.remove(str).commit();
    }

    public final boolean d(String str, String str2) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences sharedPreferences = this.f36693a;
        if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null) {
            return false;
        }
        return editorEdit.putString(str, str2).commit();
    }
}
