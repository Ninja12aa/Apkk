package Y0;

import C0.C0019l;
import android.content.Context;
import android.util.Pair;
import android.util.SparseArray;
import java.util.concurrent.CopyOnWriteArraySet;
import v0.C1371n;
import x4.AbstractC1451L;
import x4.C1448I;
import x4.i0;
import y0.AbstractC1506a;
import y0.C1523r;
import y0.C1525t;

/* loaded from: classes.dex */
public final class s {

    /* renamed from: p, reason: collision with root package name */
    public static final L1.b f7751p = new L1.b(1);

    /* renamed from: a, reason: collision with root package name */
    public final Context f7752a;

    /* renamed from: b, reason: collision with root package name */
    public final q f7753b;

    /* renamed from: c, reason: collision with root package name */
    public final SparseArray f7754c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f7755d;

    /* renamed from: e, reason: collision with root package name */
    public final C0320c f7756e;

    /* renamed from: f, reason: collision with root package name */
    public final C1523r f7757f;

    /* renamed from: g, reason: collision with root package name */
    public final CopyOnWriteArraySet f7758g;

    /* renamed from: h, reason: collision with root package name */
    public l4.m f7759h = new l4.m();

    /* renamed from: i, reason: collision with root package name */
    public C1525t f7760i;

    /* renamed from: j, reason: collision with root package name */
    public Pair f7761j;

    /* renamed from: k, reason: collision with root package name */
    public int f7762k;
    public int l;
    public long m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f7763n;

    /* renamed from: o, reason: collision with root package name */
    public int f7764o;

    public s(C0019l c0019l) {
        this.f7752a = (Context) c0019l.f938c;
        q qVar = (q) c0019l.f940e;
        AbstractC1506a.j(qVar);
        this.f7753b = qVar;
        this.f7754c = new SparseArray();
        C1448I c1448i = AbstractC1451L.f17499b;
        i0 i0Var = i0.f17552e;
        this.f7755d = c0019l.f936a;
        C1523r c1523r = (C1523r) c0019l.f941f;
        this.f7757f = c1523r;
        this.f7756e = new C0320c((u) c0019l.f939d, c1523r);
        this.f7758g = new CopyOnWriteArraySet();
        new C1371n().a();
        this.m = -9223372036854775807L;
        this.f7764o = -1;
        this.l = 0;
    }
}
