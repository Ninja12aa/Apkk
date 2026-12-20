package O;

import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.IBinder;
import java.util.Arrays;
import java.util.HashSet;

/* JADX INFO: compiled from: QuirkSettingsLoader.java */
/* JADX INFO: loaded from: classes.dex */
public class h0 implements p301t.a<Context, f0> {

    /* JADX INFO: compiled from: QuirkSettingsLoader.java */
    public static class a extends Service {
        private a() {
        }

        @Override // android.app.Service
        public final IBinder onBind(Intent intent) {
            throw new UnsupportedOperationException();
        }
    }

    public static f0 a(Context context, Bundle bundle) {
        boolean z10 = bundle.getBoolean("androidx.camera.core.quirks.DEFAULT_QUIRK_ENABLED", true);
        String[] strArrB = b(context, "androidx.camera.core.quirks.FORCE_ENABLED", bundle);
        String[] strArrB2 = b(context, "androidx.camera.core.quirks.FORCE_DISABLED", bundle);
        androidx.camera.core.h0.a("QuirkSettingsLoader", "Loaded quirk settings from metadata:");
        androidx.camera.core.h0.a("QuirkSettingsLoader", "  KEY_DEFAULT_QUIRK_ENABLED = " + z10);
        androidx.camera.core.h0.a("QuirkSettingsLoader", "  KEY_QUIRK_FORCE_ENABLED = " + Arrays.toString(strArrB));
        androidx.camera.core.h0.a("QuirkSettingsLoader", "  KEY_QUIRK_FORCE_DISABLED = " + Arrays.toString(strArrB2));
        f0.b bVar = new f0.b();
        bVar.f5349a = z10;
        bVar.f5350b = new HashSet(c(strArrB));
        HashSet hashSet = new HashSet(c(strArrB2));
        bVar.f5351c = hashSet;
        return new f0(bVar.f5349a, bVar.f5350b, hashSet);
    }

    public static String[] b(Context context, String str, Bundle bundle) {
        if (!bundle.containsKey(str)) {
            return new String[0];
        }
        int i10 = bundle.getInt(str, -1);
        if (i10 == -1) {
            androidx.camera.core.h0.f("QuirkSettingsLoader", "Resource ID not found for key: ".concat(str));
            return new String[0];
        }
        try {
            return context.getResources().getStringArray(i10);
        } catch (Resources.NotFoundException e10) {
            androidx.camera.core.h0.g("QuirkSettingsLoader", "Quirk class names resource not found: " + i10, e10);
            return new String[0];
        }
    }

    public static HashSet c(String[] strArr) {
        Class<?> cls;
        HashSet hashSet = new HashSet();
        for (String str : strArr) {
            try {
                cls = Class.forName(str);
                if (!e0.class.isAssignableFrom(cls)) {
                    androidx.camera.core.h0.f("QuirkSettingsLoader", str + " does not implement the Quirk interface.");
                    cls = null;
                }
            } catch (ClassNotFoundException e10) {
                androidx.camera.core.h0.g("QuirkSettingsLoader", "Class not found: " + str, e10);
            }
            if (cls != null) {
                hashSet.add(cls);
            }
        }
        return hashSet;
    }

    @Override // p301t.a
    public final Object apply(Object obj) {
        Context context = (Context) obj;
        f0 f0VarA = null;
        try {
            Bundle bundle = context.getPackageManager().getServiceInfo(new ComponentName(context, (Class<?>) a.class), 640).metaData;
            if (bundle == null) {
                androidx.camera.core.h0.f("QuirkSettingsLoader", "No metadata in MetadataHolderService.");
            } else {
                f0VarA = a(context, bundle);
            }
        } catch (PackageManager.NameNotFoundException unused) {
            androidx.camera.core.h0.a("QuirkSettingsLoader", "QuirkSettings$MetadataHolderService is not found.");
        }
        return f0VarA;
    }
}
