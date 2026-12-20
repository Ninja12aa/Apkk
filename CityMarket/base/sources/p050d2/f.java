package p050d2;

import android.content.Context;
import android.content.Intent;
import io.flutter.plugin.common.PluginRegistry;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import p227o5.C3128e;
import p227o5.C3129f;

/* JADX INFO: compiled from: GeolocationManager.java */
/* JADX INFO: loaded from: classes.dex */
public class f implements PluginRegistry.ActivityResultListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static f f26406b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CopyOnWriteArrayList f26407a = new CopyOnWriteArrayList();

    private f() {
    }

    public static h a(Context context, boolean z10, k kVar) {
        if (z10) {
            return new i(context, kVar);
        }
        try {
            if (C3128e.f33900e.c(context, C3129f.f33902a) == 0) {
                return new e(context, kVar);
            }
        } catch (NoClassDefFoundError unused) {
        }
        return new i(context, kVar);
    }

    public static synchronized f b() {
        try {
            if (f26406b == null) {
                f26406b = new f();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f26406b;
    }

    @Override // io.flutter.plugin.common.PluginRegistry.ActivityResultListener
    public final boolean onActivityResult(int i10, int i11, Intent intent) {
        Iterator it = this.f26407a.iterator();
        while (it.hasNext()) {
            if (((h) it.next()).c(i10, i11)) {
                return true;
            }
        }
        return false;
    }
}
