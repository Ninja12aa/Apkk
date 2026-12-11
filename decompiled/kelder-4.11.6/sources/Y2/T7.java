package Y2;

import F2.C0137m;
import android.content.Context;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import k3.C1504q;

/* loaded from: classes.dex */
public final class T7 {

    /* renamed from: k, reason: collision with root package name */
    public static A f4589k;

    /* renamed from: l, reason: collision with root package name */
    public static final X2.Z4 f4590l;

    /* renamed from: a, reason: collision with root package name */
    public final String f4591a;

    /* renamed from: b, reason: collision with root package name */
    public final String f4592b;

    /* renamed from: c, reason: collision with root package name */
    public final O7 f4593c;

    /* renamed from: d, reason: collision with root package name */
    public final K3.k f4594d;

    /* renamed from: e, reason: collision with root package name */
    public final C1504q f4595e;

    /* renamed from: f, reason: collision with root package name */
    public final C1504q f4596f;

    /* renamed from: g, reason: collision with root package name */
    public final String f4597g;

    /* renamed from: h, reason: collision with root package name */
    public final int f4598h;

    /* renamed from: i, reason: collision with root package name */
    public final HashMap f4599i = new HashMap();
    public final HashMap j = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        Objects.requireNonNull(objArr[0]);
        Objects.requireNonNull(objArr[1]);
        f4590l = new X2.Z4(1, objArr);
    }

    public T7(Context context, K3.k kVar, O7 o7, String str) {
        this.f4591a = context.getPackageName();
        this.f4592b = K3.c.a(context);
        this.f4594d = kVar;
        this.f4593c = o7;
        X7.a();
        this.f4597g = str;
        K3.g a3 = K3.g.a();
        G.c cVar = new G.c(3, this);
        a3.getClass();
        this.f4595e = K3.g.b(cVar);
        K3.g a6 = K3.g.a();
        Objects.requireNonNull(kVar);
        W2.p pVar = new W2.p(kVar, 2);
        a6.getClass();
        this.f4596f = K3.g.b(pVar);
        X2.Z4 z42 = f4590l;
        this.f4598h = z42.containsKey(str) ? P2.f.d(context, (String) z42.get(str), false) : -1;
    }

    public static long a(ArrayList arrayList, double d4) {
        return ((Long) arrayList.get(Math.max(((int) Math.ceil((d4 / 100.0d) * arrayList.size())) - 1, 0))).longValue();
    }

    public final void b(S7 s7, B5 b52) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (d(b52, elapsedRealtime)) {
            this.f4599i.put(b52, Long.valueOf(elapsedRealtime));
            K3.n.f2301S.execute(new P7(this, s7.zza(), b52, c(), 0));
        }
    }

    public final String c() {
        C1504q c1504q = this.f4595e;
        return c1504q.k() ? (String) c1504q.i() : C0137m.f1583c.a(this.f4597g);
    }

    public final boolean d(B5 b52, long j) {
        HashMap hashMap = this.f4599i;
        return hashMap.get(b52) == null || j - ((Long) hashMap.get(b52)).longValue() > TimeUnit.SECONDS.toMillis(30L);
    }
}
