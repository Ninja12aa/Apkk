package P2;

import android.content.Context;
import java.util.HashMap;
import o4.AbstractC1502c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class N4 {
    public static W4 j;

    /* renamed from: k, reason: collision with root package name */
    public static final O2.P f3442k;

    /* renamed from: a, reason: collision with root package name */
    public final String f3443a;

    /* renamed from: b, reason: collision with root package name */
    public final String f3444b;

    /* renamed from: c, reason: collision with root package name */
    public final M4 f3445c;

    /* renamed from: d, reason: collision with root package name */
    public final o4.i f3446d;

    /* renamed from: e, reason: collision with root package name */
    public final b3.o f3447e;

    /* renamed from: f, reason: collision with root package name */
    public final b3.o f3448f;

    /* renamed from: g, reason: collision with root package name */
    public final String f3449g;

    /* renamed from: h, reason: collision with root package name */
    public final int f3450h;

    /* renamed from: i, reason: collision with root package name */
    public final HashMap f3451i = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        f3442k = new O2.P(1, objArr);
    }

    public N4(Context context, o4.i iVar, M4 m42) {
        int i6;
        new HashMap();
        this.f3443a = context.getPackageName();
        this.f3444b = AbstractC1502c.a(context);
        this.f3446d = iVar;
        this.f3445c = m42;
        R4.b();
        this.f3449g = "vision-common";
        o4.e a6 = o4.e.a();
        F0.b bVar = new F0.b(4, this);
        a6.getClass();
        this.f3447e = o4.e.b(bVar);
        o4.e a7 = o4.e.a();
        iVar.getClass();
        N2.p pVar = new N2.p(iVar, 2);
        a7.getClass();
        this.f3448f = o4.e.b(pVar);
        O2.P p6 = f3442k;
        if (p6.containsKey("vision-common")) {
            i6 = G2.f.d(context, (String) p6.get("vision-common"), false);
        } else {
            i6 = -1;
        }
        this.f3450h = i6;
    }
}
