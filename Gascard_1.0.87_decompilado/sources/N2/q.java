package N2;

import android.content.Context;
import java.util.HashMap;
import java.util.Objects;
import o4.AbstractC1502c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class q {

    /* renamed from: b, reason: collision with root package name */
    public static final l f2239b = l.a(1, new Object[]{"optional-module-barcode", "com.google.android.gms.vision.barcode"}, null);

    /* renamed from: a, reason: collision with root package name */
    public final String f2240a;

    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, N2.u] */
    public q(Context context, o4.i iVar) {
        new HashMap();
        new HashMap();
        context.getPackageName();
        AbstractC1502c.a(context);
        synchronized (u.class) {
            if (u.f2244H == null) {
                u.f2244H = new Object();
            }
        }
        this.f2240a = "common";
        o4.e a6 = o4.e.a();
        F0.b bVar = new F0.b(2, this);
        a6.getClass();
        o4.e.b(bVar);
        o4.e a7 = o4.e.a();
        Objects.requireNonNull(iVar);
        p pVar = new p(iVar, 0);
        a7.getClass();
        o4.e.b(pVar);
        l lVar = f2239b;
        if (lVar.containsKey("common")) {
            G2.f.d(context, (String) lVar.get("common"), false);
        }
    }
}
