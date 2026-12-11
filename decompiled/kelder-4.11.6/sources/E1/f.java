package E1;

import android.content.Context;
import android.content.Intent;
import io.flutter.plugin.common.PluginRegistry;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public final class f implements PluginRegistry.ActivityResultListener {

    /* renamed from: T, reason: collision with root package name */
    public static f f1267T;

    /* renamed from: S, reason: collision with root package name */
    public final CopyOnWriteArrayList f1268S = new CopyOnWriteArrayList();

    public static h a(Context context, boolean z2, j jVar) {
        if (z2) {
            return new i(context, jVar);
        }
        try {
            if (C2.f.f819e.c(context, C2.g.f821a) == 0) {
                return new e(context, jVar);
            }
        } catch (NoClassDefFoundError unused) {
        }
        return new i(context, jVar);
    }

    @Override // io.flutter.plugin.common.PluginRegistry.ActivityResultListener
    public final boolean onActivityResult(int i5, int i6, Intent intent) {
        Iterator it = this.f1268S.iterator();
        while (it.hasNext()) {
            if (((h) it.next()).a(i5, i6)) {
                return true;
            }
        }
        return false;
    }
}
