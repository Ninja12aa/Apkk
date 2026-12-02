package O2;

import H.C0105v0;
import H.InterfaceC0103u0;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import java.util.Arrays;
import java.util.HashSet;
import q.InterfaceC1555a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class F0 implements InterfaceC1555a {
    public static C0105v0 a(Context context, Bundle bundle) {
        boolean z3 = bundle.getBoolean("androidx.camera.core.quirks.DEFAULT_QUIRK_ENABLED", true);
        String[] b6 = b(context, bundle, "androidx.camera.core.quirks.FORCE_ENABLED");
        String[] b7 = b(context, bundle, "androidx.camera.core.quirks.FORCE_DISABLED");
        E1.x.a("QuirkSettingsLoader", "Loaded quirk settings from metadata:");
        E1.x.a("QuirkSettingsLoader", "  KEY_DEFAULT_QUIRK_ENABLED = " + z3);
        E1.x.a("QuirkSettingsLoader", "  KEY_QUIRK_FORCE_ENABLED = " + Arrays.toString(b6));
        E1.x.a("QuirkSettingsLoader", "  KEY_QUIRK_FORCE_DISABLED = " + Arrays.toString(b7));
        return new C0105v0(z3, new HashSet(c(b6)), new HashSet(c(b7)));
    }

    public static String[] b(Context context, Bundle bundle, String str) {
        if (!bundle.containsKey(str)) {
            return new String[0];
        }
        int i6 = bundle.getInt(str, -1);
        if (i6 == -1) {
            E1.x.m("QuirkSettingsLoader", "Resource ID not found for key: ".concat(str));
            return new String[0];
        }
        try {
            return context.getResources().getStringArray(i6);
        } catch (Resources.NotFoundException e5) {
            E1.x.n("QuirkSettingsLoader", "Quirk class names resource not found: " + i6, e5);
            return new String[0];
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0047 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static HashSet c(String[] strArr) {
        Class<?> cls;
        HashSet hashSet = new HashSet();
        for (String str : strArr) {
            try {
                cls = Class.forName(str);
            } catch (ClassNotFoundException e5) {
                E1.x.n("QuirkSettingsLoader", "Class not found: " + str, e5);
            }
            if (!InterfaceC0103u0.class.isAssignableFrom(cls)) {
                E1.x.m("QuirkSettingsLoader", str + " does not implement the Quirk interface.");
                cls = null;
                if (cls == null) {
                }
            } else {
                if (cls == null) {
                    hashSet.add(cls);
                }
            }
        }
        return hashSet;
    }
}
