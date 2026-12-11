package W2;

import android.content.Context;
import java.util.HashMap;
import java.util.Objects;

/* loaded from: classes.dex */
public final class q {

    /* renamed from: b, reason: collision with root package name */
    public static final l f3604b = l.a(1, new Object[]{"optional-module-barcode", "com.google.android.gms.vision.barcode"}, null);

    /* renamed from: a, reason: collision with root package name */
    public final String f3605a;

    public q(Context context, K3.k kVar) {
        new HashMap();
        new HashMap();
        context.getPackageName();
        K3.c.a(context);
        synchronized (u.class) {
            if (u.f3610T == null) {
                u.f3610T = new u(0);
            }
        }
        this.f3605a = "common";
        K3.g a3 = K3.g.a();
        G.c cVar = new G.c(1, this);
        a3.getClass();
        K3.g.b(cVar);
        K3.g a6 = K3.g.a();
        Objects.requireNonNull(kVar);
        p pVar = new p(kVar, 0);
        a6.getClass();
        K3.g.b(pVar);
        l lVar = f3604b;
        if (lVar.containsKey("common")) {
            P2.f.d(context, (String) lVar.get("common"), false);
        }
    }
}
