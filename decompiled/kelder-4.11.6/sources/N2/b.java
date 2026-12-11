package N2;

import H0.l;
import android.content.Context;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: b, reason: collision with root package name */
    public static final b f2751b;

    /* renamed from: a, reason: collision with root package name */
    public l f2752a;

    static {
        b bVar = new b();
        bVar.f2752a = null;
        f2751b = bVar;
    }

    public static l a(Context context) {
        l lVar;
        b bVar = f2751b;
        synchronized (bVar) {
            try {
                if (bVar.f2752a == null) {
                    if (context.getApplicationContext() != null) {
                        context = context.getApplicationContext();
                    }
                    bVar.f2752a = new l(context, 1);
                }
                lVar = bVar.f2752a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return lVar;
    }
}
