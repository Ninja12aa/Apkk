package X2;

import android.content.Context;
import java.util.HashMap;
import k3.C1504q;

/* loaded from: classes.dex */
public final class M4 {
    public static U4 j;

    /* renamed from: k, reason: collision with root package name */
    public static final Z4 f3686k;

    /* renamed from: a, reason: collision with root package name */
    public final String f3687a;

    /* renamed from: b, reason: collision with root package name */
    public final String f3688b;

    /* renamed from: c, reason: collision with root package name */
    public final L4 f3689c;

    /* renamed from: d, reason: collision with root package name */
    public final K3.k f3690d;

    /* renamed from: e, reason: collision with root package name */
    public final C1504q f3691e;

    /* renamed from: f, reason: collision with root package name */
    public final C1504q f3692f;

    /* renamed from: g, reason: collision with root package name */
    public final String f3693g;

    /* renamed from: h, reason: collision with root package name */
    public final int f3694h;

    /* renamed from: i, reason: collision with root package name */
    public final HashMap f3695i = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        f3686k = new Z4(0, objArr);
    }

    public M4(Context context, K3.k kVar, L4 l42) {
        new HashMap();
        this.f3687a = context.getPackageName();
        this.f3688b = K3.c.a(context);
        this.f3690d = kVar;
        this.f3689c = l42;
        P4.a();
        this.f3693g = "vision-common";
        K3.g a3 = K3.g.a();
        G.c cVar = new G.c(2, this);
        a3.getClass();
        this.f3691e = K3.g.b(cVar);
        K3.g a6 = K3.g.a();
        kVar.getClass();
        W2.p pVar = new W2.p(kVar, 1);
        a6.getClass();
        this.f3692f = K3.g.b(pVar);
        Z4 z42 = f3686k;
        this.f3694h = z42.containsKey("vision-common") ? P2.f.d(context, (String) z42.get("vision-common"), false) : -1;
    }
}
