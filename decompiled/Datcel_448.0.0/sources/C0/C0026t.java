package C0;

import android.content.Context;
import android.os.Looper;
import org.apache.tika.utils.StringUtils;
import v0.C1361d;
import y0.AbstractC1506a;
import y0.AbstractC1527v;
import y0.C1523r;
import z5.C1563d;

/* renamed from: C0.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0026t {

    /* renamed from: a, reason: collision with root package name */
    public final Context f1005a;

    /* renamed from: b, reason: collision with root package name */
    public final C1523r f1006b;

    /* renamed from: c, reason: collision with root package name */
    public final w4.h f1007c;

    /* renamed from: d, reason: collision with root package name */
    public w4.h f1008d;

    /* renamed from: e, reason: collision with root package name */
    public w4.h f1009e;

    /* renamed from: f, reason: collision with root package name */
    public w4.h f1010f;

    /* renamed from: g, reason: collision with root package name */
    public final C0011d f1011g;

    /* renamed from: h, reason: collision with root package name */
    public final C0025s f1012h;

    /* renamed from: i, reason: collision with root package name */
    public final Looper f1013i;

    /* renamed from: j, reason: collision with root package name */
    public final int f1014j;

    /* renamed from: k, reason: collision with root package name */
    public final C1361d f1015k;
    public final int l;
    public boolean m;

    /* renamed from: n, reason: collision with root package name */
    public final z0 f1016n;

    /* renamed from: o, reason: collision with root package name */
    public final y0 f1017o;

    /* renamed from: p, reason: collision with root package name */
    public C0016i f1018p;

    /* renamed from: q, reason: collision with root package name */
    public final long f1019q;

    /* renamed from: r, reason: collision with root package name */
    public final long f1020r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f1021s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f1022t;

    /* renamed from: u, reason: collision with root package name */
    public final String f1023u;

    public C0026t(Context context) {
        this(context, new C0011d(context, 5), new C0011d(context, 1));
    }

    public final L a() {
        AbstractC1506a.i(!this.f1022t);
        this.f1022t = true;
        return new L(this);
    }

    public C0026t(Context context, w4.h hVar, w4.h hVar2) {
        C0011d c0011d = new C0011d(context, 3);
        r rVar = new r(0);
        C0011d c0011d2 = new C0011d(context, 4);
        C0025s c0025s = new C0025s(0);
        context.getClass();
        this.f1005a = context;
        this.f1007c = hVar;
        this.f1008d = hVar2;
        this.f1009e = c0011d;
        this.f1010f = rVar;
        this.f1011g = c0011d2;
        this.f1012h = c0025s;
        String str = AbstractC1527v.f17731a;
        Looper myLooper = Looper.myLooper();
        this.f1013i = myLooper == null ? Looper.getMainLooper() : myLooper;
        this.f1015k = C1361d.f16874e;
        this.l = 1;
        this.m = true;
        this.f1016n = z0.f1043c;
        this.f1017o = y0.f1040b;
        this.f1018p = new C0016i(0.97f, 1.03f, 1000L, 1.0E-7f, AbstractC1527v.M(20L), AbstractC1527v.M(500L), 0.999f);
        this.f1006b = C1523r.f17723a;
        this.f1019q = 500L;
        this.f1020r = 2000L;
        this.f1021s = true;
        this.f1023u = StringUtils.EMPTY;
        this.f1014j = -1000;
        new C1563d();
    }
}
