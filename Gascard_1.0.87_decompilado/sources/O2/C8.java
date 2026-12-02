package O2;

import android.content.Context;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import o4.AbstractC1502c;
import v2.C1846h;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class C8 {

    /* renamed from: k, reason: collision with root package name */
    public static K f2332k;

    /* renamed from: l, reason: collision with root package name */
    public static final P f2333l;

    /* renamed from: a, reason: collision with root package name */
    public final String f2334a;

    /* renamed from: b, reason: collision with root package name */
    public final String f2335b;

    /* renamed from: c, reason: collision with root package name */
    public final C0392x8 f2336c;

    /* renamed from: d, reason: collision with root package name */
    public final o4.i f2337d;

    /* renamed from: e, reason: collision with root package name */
    public final b3.o f2338e;

    /* renamed from: f, reason: collision with root package name */
    public final b3.o f2339f;

    /* renamed from: g, reason: collision with root package name */
    public final String f2340g;

    /* renamed from: h, reason: collision with root package name */
    public final int f2341h;

    /* renamed from: i, reason: collision with root package name */
    public final HashMap f2342i = new HashMap();
    public final HashMap j = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        Objects.requireNonNull(objArr[0]);
        Objects.requireNonNull(objArr[1]);
        f2333l = new P(0, objArr);
    }

    public C8(Context context, o4.i iVar, C0392x8 c0392x8, String str) {
        int i6;
        this.f2334a = context.getPackageName();
        this.f2335b = AbstractC1502c.a(context);
        this.f2337d = iVar;
        this.f2336c = c0392x8;
        G8.b();
        this.f2340g = str;
        o4.e a6 = o4.e.a();
        F0.b bVar = new F0.b(3, this);
        a6.getClass();
        this.f2338e = o4.e.b(bVar);
        o4.e a7 = o4.e.a();
        Objects.requireNonNull(iVar);
        N2.p pVar = new N2.p(iVar, 1);
        a7.getClass();
        this.f2339f = o4.e.b(pVar);
        P p6 = f2333l;
        if (p6.containsKey(str)) {
            i6 = G2.f.d(context, (String) p6.get(str), false);
        } else {
            i6 = -1;
        }
        this.f2341h = i6;
    }

    public static long a(ArrayList arrayList, double d6) {
        return ((Long) arrayList.get(Math.max(((int) Math.ceil((d6 / 100.0d) * arrayList.size())) - 1, 0))).longValue();
    }

    public final void b(B8 b8, EnumC0261k6 enumC0261k6) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (!d(enumC0261k6, elapsedRealtime)) {
            return;
        }
        this.f2342i.put(enumC0261k6, Long.valueOf(elapsedRealtime));
        o4.l.zza.execute(new RunnableC0402y8(this, b8.a(), enumC0261k6, c(), 0));
    }

    public final String c() {
        b3.o oVar = this.f2338e;
        if (oVar.g()) {
            return (String) oVar.d();
        }
        return C1846h.f13782c.a(this.f2340g);
    }

    public final boolean d(EnumC0261k6 enumC0261k6, long j) {
        HashMap hashMap = this.f2342i;
        if (hashMap.get(enumC0261k6) == null || j - ((Long) hashMap.get(enumC0261k6)).longValue() > TimeUnit.SECONDS.toMillis(30L)) {
            return true;
        }
        return false;
    }
}
