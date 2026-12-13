package D3;

import android.content.Context;
import u3.k;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: b, reason: collision with root package name */
    public static final d f1433b;

    /* renamed from: a, reason: collision with root package name */
    public k f1434a;

    static {
        d dVar = new d();
        dVar.f1434a = null;
        f1433b = dVar;
    }

    public static k a(Context context) {
        k kVar;
        d dVar = f1433b;
        synchronized (dVar) {
            try {
                if (dVar.f1434a == null) {
                    if (context.getApplicationContext() != null) {
                        context = context.getApplicationContext();
                    }
                    dVar.f1434a = new k(context, (byte) 0);
                }
                kVar = dVar.f1434a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return kVar;
    }
}
