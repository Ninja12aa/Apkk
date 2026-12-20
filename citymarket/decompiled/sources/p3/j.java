package p3;

import android.R;
import e3.u;
import java.util.ArrayList;
import java.util.List;
import u3.g0;

/* loaded from: classes.dex */
public class j extends r3.k {
    private j A;
    private boolean B;
    private j C;
    private boolean D;
    private j E;
    private boolean F;
    private Integer G;
    private boolean H;
    private n I;
    private Boolean J;
    private Boolean K;
    private Boolean L;
    private Integer M;
    private boolean N;
    private f3.f O;
    private Integer P;
    private Integer Q;
    private Boolean R;
    private Integer S;
    private String T;
    private boolean U;

    /* renamed from: g, reason: collision with root package name */
    private String f32576g;

    /* renamed from: h, reason: collision with root package name */
    private int f32577h;

    /* renamed from: i, reason: collision with root package name */
    protected l f32578i;

    /* renamed from: j, reason: collision with root package name */
    private final j f32579j;

    /* renamed from: l, reason: collision with root package name */
    private f f32581l;

    /* renamed from: m, reason: collision with root package name */
    private f f32582m;

    /* renamed from: n, reason: collision with root package name */
    private f f32583n;

    /* renamed from: o, reason: collision with root package name */
    private f f32584o;

    /* renamed from: p, reason: collision with root package name */
    private String f32585p;

    /* renamed from: q, reason: collision with root package name */
    private String f32586q;

    /* renamed from: r, reason: collision with root package name */
    private String f32587r;

    /* renamed from: s, reason: collision with root package name */
    private String f32588s;

    /* renamed from: t, reason: collision with root package name */
    private String f32589t;

    /* renamed from: u, reason: collision with root package name */
    private String f32590u;

    /* renamed from: v, reason: collision with root package name */
    private Integer f32591v;

    /* renamed from: w, reason: collision with root package name */
    private Integer f32592w;

    /* renamed from: x, reason: collision with root package name */
    private Integer[] f32593x;

    /* renamed from: y, reason: collision with root package name */
    private String f32594y;

    /* renamed from: z, reason: collision with root package name */
    private String f32595z;

    /* renamed from: k, reason: collision with root package name */
    private final ArrayList f32580k = new ArrayList();
    private d V = null;

    public j(l lVar, j jVar) {
        this.f32578i = lVar;
        this.f32579j = jVar;
    }

    private int G1(String str) {
        Integer H = g0.f34473r.H(k(str), "dip");
        return H != null ? g0.f34458c.f(H.intValue()) : d1();
    }

    private String c2() {
        return k("ThemeCaptionClassReference");
    }

    private int d1() {
        if (this.f32592w == null) {
            Integer H = g0.f34473r.H(k("border_radius"), "dip");
            this.f32592w = Integer.valueOf(H != null ? g0.f34458c.f(H.intValue()) : 0);
        }
        return this.f32592w.intValue();
    }

    private String h2() {
        return k("ThemeGroupSeparatorClassReference");
    }

    public j A1() {
        if (!this.B || g0.f34456a.e()) {
            String k10 = k("ThemeLabelClassReference");
            if (x3.v.d(k10)) {
                this.A = this.f32578i.e(k10);
            }
            this.B = true;
        }
        return this.A;
    }

    public Integer B1() {
        if (!this.N) {
            Integer H = g0.f34473r.H(k("label_width"), "dip");
            if (H != null) {
                this.M = Integer.valueOf(g0.f34458c.f(H.intValue()));
            }
            this.N = true;
        }
        return this.M;
    }

    public int C1() {
        Integer H = g0.f34473r.H(k("LineWidth"), "dip");
        Integer valueOf = H != null ? Integer.valueOf(g0.f34458c.f(H.intValue())) : null;
        if (valueOf == null) {
            valueOf = 0;
        }
        return valueOf.intValue();
    }

    public f D1() {
        if (this.f32581l == null || this.f32582m == null) {
            this.f32581l = f.b(this, "margin");
            f fVar = this.f32581l;
            this.f32582m = new f(fVar.f32566c, fVar.f32565b, fVar.f32564a, fVar.f32567d);
        }
        f fVar2 = this.f32581l;
        return (fVar2 == null || fVar2.f32566c == fVar2.f32564a || !g0.f34456a.j()) ? this.f32581l : this.f32582m;
    }

    public int E1() {
        int i10 = 0;
        for (Integer num : e1()) {
            i10 = Math.max(num.intValue(), i10);
        }
        return i10;
    }

    public j F1() {
        return g.x2(this, "no_accept_drag_class");
    }

    public f H1() {
        if (this.f32583n == null || this.f32584o == null) {
            this.f32583n = f.c(this, "padding", a1());
            f fVar = this.f32583n;
            this.f32584o = new f(fVar.f32566c, fVar.f32565b, fVar.f32564a, fVar.f32567d);
        }
        f fVar2 = this.f32583n;
        return (fVar2 == null || fVar2.f32566c == fVar2.f32564a || !g0.f34456a.j()) ? this.f32583n : this.f32584o;
    }

    public j I1() {
        return this.f32579j;
    }

    public Integer J1() {
        e3.u a10 = e3.u.a(k("PinHeight"));
        if (a10 == null || a10.f27218a != u.a.PIXELS) {
            return null;
        }
        return Integer.valueOf((int) a10.f27219b);
    }

    public f3.f K1() {
        return f3.f.b(k("PinScaleType"));
    }

    public Integer L1() {
        e3.u a10 = e3.u.a(k("PinWidth"));
        if (a10 == null || a10.f27218a != u.a.PIXELS) {
            return null;
        }
        return Integer.valueOf((int) a10.f27219b);
    }

    public int M1() {
        return this.f32577h;
    }

    public void N0() {
        this.f32581l = null;
        this.f32583n = null;
        this.f32585p = null;
        this.f32586q = null;
        this.f32587r = null;
        this.f32588s = null;
        this.f32589t = null;
        this.f32590u = null;
        this.f32591v = null;
        this.f32592w = null;
        this.f32593x = null;
        this.f32594y = null;
        this.f32595z = null;
        this.A = null;
        this.B = false;
        this.C = null;
        this.D = false;
        this.E = null;
        this.F = false;
        this.G = null;
        this.H = false;
        this.I = null;
        this.J = null;
        this.K = null;
        this.M = null;
        this.N = false;
        this.O = null;
        this.P = null;
        this.Q = null;
        this.R = null;
        this.S = null;
        this.T = null;
        this.U = false;
    }

    public j N1() {
        String k10 = k("AnimationClassReference");
        if (x3.v.d(k10)) {
            return this.f32578i.e(k10);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00aa A[Catch: CloneNotSupportedException -> 0x0191, TryCatch #0 {CloneNotSupportedException -> 0x0191, blocks: (B:5:0x0003, B:7:0x004b, B:8:0x0053, B:9:0x0064, B:11:0x006f, B:12:0x0082, B:14:0x008d, B:15:0x00a0, B:17:0x00aa, B:18:0x00b0, B:20:0x00ba, B:21:0x00c6, B:23:0x00d0, B:24:0x00d6, B:26:0x00e0, B:27:0x00e6, B:29:0x00f2, B:30:0x00fc, B:32:0x0102, B:33:0x0108, B:35:0x0112, B:36:0x0118, B:38:0x0122, B:39:0x0128, B:41:0x0132, B:42:0x0138, B:44:0x0142, B:45:0x0148, B:47:0x0154, B:48:0x015a, B:50:0x0166, B:51:0x016c, B:53:0x0176, B:54:0x017c, B:58:0x0092, B:60:0x0074, B:61:0x0056), top: B:4:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00ba A[Catch: CloneNotSupportedException -> 0x0191, TryCatch #0 {CloneNotSupportedException -> 0x0191, blocks: (B:5:0x0003, B:7:0x004b, B:8:0x0053, B:9:0x0064, B:11:0x006f, B:12:0x0082, B:14:0x008d, B:15:0x00a0, B:17:0x00aa, B:18:0x00b0, B:20:0x00ba, B:21:0x00c6, B:23:0x00d0, B:24:0x00d6, B:26:0x00e0, B:27:0x00e6, B:29:0x00f2, B:30:0x00fc, B:32:0x0102, B:33:0x0108, B:35:0x0112, B:36:0x0118, B:38:0x0122, B:39:0x0128, B:41:0x0132, B:42:0x0138, B:44:0x0142, B:45:0x0148, B:47:0x0154, B:48:0x015a, B:50:0x0166, B:51:0x016c, B:53:0x0176, B:54:0x017c, B:58:0x0092, B:60:0x0074, B:61:0x0056), top: B:4:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00d0 A[Catch: CloneNotSupportedException -> 0x0191, TryCatch #0 {CloneNotSupportedException -> 0x0191, blocks: (B:5:0x0003, B:7:0x004b, B:8:0x0053, B:9:0x0064, B:11:0x006f, B:12:0x0082, B:14:0x008d, B:15:0x00a0, B:17:0x00aa, B:18:0x00b0, B:20:0x00ba, B:21:0x00c6, B:23:0x00d0, B:24:0x00d6, B:26:0x00e0, B:27:0x00e6, B:29:0x00f2, B:30:0x00fc, B:32:0x0102, B:33:0x0108, B:35:0x0112, B:36:0x0118, B:38:0x0122, B:39:0x0128, B:41:0x0132, B:42:0x0138, B:44:0x0142, B:45:0x0148, B:47:0x0154, B:48:0x015a, B:50:0x0166, B:51:0x016c, B:53:0x0176, B:54:0x017c, B:58:0x0092, B:60:0x0074, B:61:0x0056), top: B:4:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00e0 A[Catch: CloneNotSupportedException -> 0x0191, TryCatch #0 {CloneNotSupportedException -> 0x0191, blocks: (B:5:0x0003, B:7:0x004b, B:8:0x0053, B:9:0x0064, B:11:0x006f, B:12:0x0082, B:14:0x008d, B:15:0x00a0, B:17:0x00aa, B:18:0x00b0, B:20:0x00ba, B:21:0x00c6, B:23:0x00d0, B:24:0x00d6, B:26:0x00e0, B:27:0x00e6, B:29:0x00f2, B:30:0x00fc, B:32:0x0102, B:33:0x0108, B:35:0x0112, B:36:0x0118, B:38:0x0122, B:39:0x0128, B:41:0x0132, B:42:0x0138, B:44:0x0142, B:45:0x0148, B:47:0x0154, B:48:0x015a, B:50:0x0166, B:51:0x016c, B:53:0x0176, B:54:0x017c, B:58:0x0092, B:60:0x0074, B:61:0x0056), top: B:4:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00f2 A[Catch: CloneNotSupportedException -> 0x0191, TryCatch #0 {CloneNotSupportedException -> 0x0191, blocks: (B:5:0x0003, B:7:0x004b, B:8:0x0053, B:9:0x0064, B:11:0x006f, B:12:0x0082, B:14:0x008d, B:15:0x00a0, B:17:0x00aa, B:18:0x00b0, B:20:0x00ba, B:21:0x00c6, B:23:0x00d0, B:24:0x00d6, B:26:0x00e0, B:27:0x00e6, B:29:0x00f2, B:30:0x00fc, B:32:0x0102, B:33:0x0108, B:35:0x0112, B:36:0x0118, B:38:0x0122, B:39:0x0128, B:41:0x0132, B:42:0x0138, B:44:0x0142, B:45:0x0148, B:47:0x0154, B:48:0x015a, B:50:0x0166, B:51:0x016c, B:53:0x0176, B:54:0x017c, B:58:0x0092, B:60:0x0074, B:61:0x0056), top: B:4:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0102 A[Catch: CloneNotSupportedException -> 0x0191, TryCatch #0 {CloneNotSupportedException -> 0x0191, blocks: (B:5:0x0003, B:7:0x004b, B:8:0x0053, B:9:0x0064, B:11:0x006f, B:12:0x0082, B:14:0x008d, B:15:0x00a0, B:17:0x00aa, B:18:0x00b0, B:20:0x00ba, B:21:0x00c6, B:23:0x00d0, B:24:0x00d6, B:26:0x00e0, B:27:0x00e6, B:29:0x00f2, B:30:0x00fc, B:32:0x0102, B:33:0x0108, B:35:0x0112, B:36:0x0118, B:38:0x0122, B:39:0x0128, B:41:0x0132, B:42:0x0138, B:44:0x0142, B:45:0x0148, B:47:0x0154, B:48:0x015a, B:50:0x0166, B:51:0x016c, B:53:0x0176, B:54:0x017c, B:58:0x0092, B:60:0x0074, B:61:0x0056), top: B:4:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0112 A[Catch: CloneNotSupportedException -> 0x0191, TryCatch #0 {CloneNotSupportedException -> 0x0191, blocks: (B:5:0x0003, B:7:0x004b, B:8:0x0053, B:9:0x0064, B:11:0x006f, B:12:0x0082, B:14:0x008d, B:15:0x00a0, B:17:0x00aa, B:18:0x00b0, B:20:0x00ba, B:21:0x00c6, B:23:0x00d0, B:24:0x00d6, B:26:0x00e0, B:27:0x00e6, B:29:0x00f2, B:30:0x00fc, B:32:0x0102, B:33:0x0108, B:35:0x0112, B:36:0x0118, B:38:0x0122, B:39:0x0128, B:41:0x0132, B:42:0x0138, B:44:0x0142, B:45:0x0148, B:47:0x0154, B:48:0x015a, B:50:0x0166, B:51:0x016c, B:53:0x0176, B:54:0x017c, B:58:0x0092, B:60:0x0074, B:61:0x0056), top: B:4:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0122 A[Catch: CloneNotSupportedException -> 0x0191, TryCatch #0 {CloneNotSupportedException -> 0x0191, blocks: (B:5:0x0003, B:7:0x004b, B:8:0x0053, B:9:0x0064, B:11:0x006f, B:12:0x0082, B:14:0x008d, B:15:0x00a0, B:17:0x00aa, B:18:0x00b0, B:20:0x00ba, B:21:0x00c6, B:23:0x00d0, B:24:0x00d6, B:26:0x00e0, B:27:0x00e6, B:29:0x00f2, B:30:0x00fc, B:32:0x0102, B:33:0x0108, B:35:0x0112, B:36:0x0118, B:38:0x0122, B:39:0x0128, B:41:0x0132, B:42:0x0138, B:44:0x0142, B:45:0x0148, B:47:0x0154, B:48:0x015a, B:50:0x0166, B:51:0x016c, B:53:0x0176, B:54:0x017c, B:58:0x0092, B:60:0x0074, B:61:0x0056), top: B:4:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0132 A[Catch: CloneNotSupportedException -> 0x0191, TryCatch #0 {CloneNotSupportedException -> 0x0191, blocks: (B:5:0x0003, B:7:0x004b, B:8:0x0053, B:9:0x0064, B:11:0x006f, B:12:0x0082, B:14:0x008d, B:15:0x00a0, B:17:0x00aa, B:18:0x00b0, B:20:0x00ba, B:21:0x00c6, B:23:0x00d0, B:24:0x00d6, B:26:0x00e0, B:27:0x00e6, B:29:0x00f2, B:30:0x00fc, B:32:0x0102, B:33:0x0108, B:35:0x0112, B:36:0x0118, B:38:0x0122, B:39:0x0128, B:41:0x0132, B:42:0x0138, B:44:0x0142, B:45:0x0148, B:47:0x0154, B:48:0x015a, B:50:0x0166, B:51:0x016c, B:53:0x0176, B:54:0x017c, B:58:0x0092, B:60:0x0074, B:61:0x0056), top: B:4:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0142 A[Catch: CloneNotSupportedException -> 0x0191, TryCatch #0 {CloneNotSupportedException -> 0x0191, blocks: (B:5:0x0003, B:7:0x004b, B:8:0x0053, B:9:0x0064, B:11:0x006f, B:12:0x0082, B:14:0x008d, B:15:0x00a0, B:17:0x00aa, B:18:0x00b0, B:20:0x00ba, B:21:0x00c6, B:23:0x00d0, B:24:0x00d6, B:26:0x00e0, B:27:0x00e6, B:29:0x00f2, B:30:0x00fc, B:32:0x0102, B:33:0x0108, B:35:0x0112, B:36:0x0118, B:38:0x0122, B:39:0x0128, B:41:0x0132, B:42:0x0138, B:44:0x0142, B:45:0x0148, B:47:0x0154, B:48:0x015a, B:50:0x0166, B:51:0x016c, B:53:0x0176, B:54:0x017c, B:58:0x0092, B:60:0x0074, B:61:0x0056), top: B:4:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0154 A[Catch: CloneNotSupportedException -> 0x0191, TryCatch #0 {CloneNotSupportedException -> 0x0191, blocks: (B:5:0x0003, B:7:0x004b, B:8:0x0053, B:9:0x0064, B:11:0x006f, B:12:0x0082, B:14:0x008d, B:15:0x00a0, B:17:0x00aa, B:18:0x00b0, B:20:0x00ba, B:21:0x00c6, B:23:0x00d0, B:24:0x00d6, B:26:0x00e0, B:27:0x00e6, B:29:0x00f2, B:30:0x00fc, B:32:0x0102, B:33:0x0108, B:35:0x0112, B:36:0x0118, B:38:0x0122, B:39:0x0128, B:41:0x0132, B:42:0x0138, B:44:0x0142, B:45:0x0148, B:47:0x0154, B:48:0x015a, B:50:0x0166, B:51:0x016c, B:53:0x0176, B:54:0x017c, B:58:0x0092, B:60:0x0074, B:61:0x0056), top: B:4:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0166 A[Catch: CloneNotSupportedException -> 0x0191, TryCatch #0 {CloneNotSupportedException -> 0x0191, blocks: (B:5:0x0003, B:7:0x004b, B:8:0x0053, B:9:0x0064, B:11:0x006f, B:12:0x0082, B:14:0x008d, B:15:0x00a0, B:17:0x00aa, B:18:0x00b0, B:20:0x00ba, B:21:0x00c6, B:23:0x00d0, B:24:0x00d6, B:26:0x00e0, B:27:0x00e6, B:29:0x00f2, B:30:0x00fc, B:32:0x0102, B:33:0x0108, B:35:0x0112, B:36:0x0118, B:38:0x0122, B:39:0x0128, B:41:0x0132, B:42:0x0138, B:44:0x0142, B:45:0x0148, B:47:0x0154, B:48:0x015a, B:50:0x0166, B:51:0x016c, B:53:0x0176, B:54:0x017c, B:58:0x0092, B:60:0x0074, B:61:0x0056), top: B:4:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0176 A[Catch: CloneNotSupportedException -> 0x0191, TryCatch #0 {CloneNotSupportedException -> 0x0191, blocks: (B:5:0x0003, B:7:0x004b, B:8:0x0053, B:9:0x0064, B:11:0x006f, B:12:0x0082, B:14:0x008d, B:15:0x00a0, B:17:0x00aa, B:18:0x00b0, B:20:0x00ba, B:21:0x00c6, B:23:0x00d0, B:24:0x00d6, B:26:0x00e0, B:27:0x00e6, B:29:0x00f2, B:30:0x00fc, B:32:0x0102, B:33:0x0108, B:35:0x0112, B:36:0x0118, B:38:0x0122, B:39:0x0128, B:41:0x0132, B:42:0x0138, B:44:0x0142, B:45:0x0148, B:47:0x0154, B:48:0x015a, B:50:0x0166, B:51:0x016c, B:53:0x0176, B:54:0x017c, B:58:0x0092, B:60:0x0074, B:61:0x0056), top: B:4:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public j O0(j jVar) {
        Integer num;
        if (jVar == null) {
            return this;
        }
        try {
            j jVar2 = (j) jVar.clone();
            jVar2.setName(getName() + "+" + jVar2.getName());
            jVar2.f32581l = jVar2.D1().a(D1());
            jVar2.f32583n = jVar2.H1().a(H1());
            jVar2.t2();
            Boolean bool = jVar2.R;
            jVar2.R = bool == null ? Boolean.valueOf(t2()) : Boolean.valueOf(bool.booleanValue() | t2());
            jVar2.Q0();
            Integer Q0 = Q0();
            Integer num2 = jVar2.S;
            if (num2 != null) {
                if (Q0 != null) {
                    Q0 = Integer.valueOf(num2.intValue() + Q0.intValue());
                }
                jVar2.h1();
                Integer h12 = h1();
                num = jVar2.G;
                if (num != null) {
                    if (h12 != null) {
                        h12 = Integer.valueOf(num.intValue() + h12.intValue());
                    }
                    if (jVar2.V0().isEmpty()) {
                        jVar2.f32585p = V0();
                    }
                    if (jVar2.W0().isEmpty()) {
                        jVar2.f32587r = W0();
                        jVar2.V = X0();
                    }
                    if (jVar2.Y0().isEmpty()) {
                        jVar2.f32590u = Y0();
                    }
                    if (jVar2.Z0().isEmpty()) {
                        jVar2.f32589t = Z0();
                    }
                    if (jVar2.k("border_width").isEmpty()) {
                        jVar2.f32591v = Integer.valueOf(a1());
                    }
                    if (jVar2.E1() == 0) {
                        jVar2.f32593x = e1();
                    }
                    if (jVar2.c1().isEmpty()) {
                        jVar2.f32594y = c1();
                    }
                    if (jVar2.p1().isEmpty()) {
                        jVar2.f32595z = p1();
                    }
                    if (jVar2.n1().isEmpty()) {
                        jVar2.f32586q = n1();
                    }
                    if (jVar2.o1().isEmpty()) {
                        jVar2.f32588s = o1();
                    }
                    if (jVar2.k("width").isEmpty()) {
                        jVar2.P = v1();
                    }
                    if (jVar2.k("height").isEmpty()) {
                        jVar2.Q = s1();
                    }
                    if (jVar2.t1().isEmpty()) {
                        jVar2.T = t1();
                    }
                    x3.l lVar = (x3.l) z0().clone();
                    lVar.putAll(jVar2.z0());
                    jVar2.M0(lVar);
                    return jVar2;
                }
                jVar2.G = h12;
                if (jVar2.V0().isEmpty()) {
                }
                if (jVar2.W0().isEmpty()) {
                }
                if (jVar2.Y0().isEmpty()) {
                }
                if (jVar2.Z0().isEmpty()) {
                }
                if (jVar2.k("border_width").isEmpty()) {
                }
                if (jVar2.E1() == 0) {
                }
                if (jVar2.c1().isEmpty()) {
                }
                if (jVar2.p1().isEmpty()) {
                }
                if (jVar2.n1().isEmpty()) {
                }
                if (jVar2.o1().isEmpty()) {
                }
                if (jVar2.k("width").isEmpty()) {
                }
                if (jVar2.k("height").isEmpty()) {
                }
                if (jVar2.t1().isEmpty()) {
                }
                x3.l lVar2 = (x3.l) z0().clone();
                lVar2.putAll(jVar2.z0());
                jVar2.M0(lVar2);
                return jVar2;
            }
            jVar2.S = Q0;
            jVar2.h1();
            Integer h122 = h1();
            num = jVar2.G;
            if (num != null) {
            }
            jVar2.G = h122;
            if (jVar2.V0().isEmpty()) {
            }
            if (jVar2.W0().isEmpty()) {
            }
            if (jVar2.Y0().isEmpty()) {
            }
            if (jVar2.Z0().isEmpty()) {
            }
            if (jVar2.k("border_width").isEmpty()) {
            }
            if (jVar2.E1() == 0) {
            }
            if (jVar2.c1().isEmpty()) {
            }
            if (jVar2.p1().isEmpty()) {
            }
            if (jVar2.n1().isEmpty()) {
            }
            if (jVar2.o1().isEmpty()) {
            }
            if (jVar2.k("width").isEmpty()) {
            }
            if (jVar2.k("height").isEmpty()) {
            }
            if (jVar2.t1().isEmpty()) {
            }
            x3.l lVar22 = (x3.l) z0().clone();
            lVar22.putAll(jVar2.z0());
            jVar2.M0(lVar22);
            return jVar2;
        } catch (CloneNotSupportedException unused) {
            return this;
        }
    }

    public String O1() {
        return k("BackgroundColor");
    }

    public j P0() {
        return g.x2(this, "accept_drag_class");
    }

    public j P1() {
        String k10 = k("DescriptionClassReference");
        if (x3.v.d(k10)) {
            return this.f32578i.e(k10);
        }
        return null;
    }

    public Integer Q0() {
        if (!t2()) {
            return 0;
        }
        if (this.S == null) {
            Integer H = g0.f34473r.H(k("AnimationDuration"), "ms");
            if (H == null) {
                H = Integer.valueOf(g0.f34456a.i().getResources().getInteger(R.integer.config_mediumAnimTime));
            }
            this.S = H;
        }
        return this.S;
    }

    public j Q1() {
        String k10 = k("TitleClassReference");
        if (x3.v.d(k10)) {
            return this.f32578i.e(k10);
        }
        return null;
    }

    public e3.u R0() {
        return e3.u.a(k("sd_height_withPercentage"));
    }

    Object R1(String str) {
        String str2;
        j jVar;
        Object a10 = super.a(str);
        if (a10 == null && (jVar = this.f32579j) != null) {
            a10 = jVar.a(str);
        }
        return (a10 != null || (str2 = this.f32576g) == null) ? a10 : m.a(this.f32578i, str2, str);
    }

    public String S0() {
        return k("idAnimationType");
    }

    u S1(String str) {
        j jVar;
        Object a10 = super.a(str);
        if (a10 == null && (jVar = this.f32579j) != null) {
            a10 = jVar.a(str);
        }
        if (a10 != null) {
            return new u(a10, this.f32578i, M1());
        }
        String str2 = this.f32576g;
        if (str2 == null) {
            return null;
        }
        return m.c(this.f32578i, str2, str);
    }

    public e3.u T0() {
        return e3.u.a(k("sd_width_withPercentage"));
    }

    public u T1(String str) {
        u S1 = S1(str);
        if (S1 != null && S1.a().toString().startsWith("$")) {
            S1.c(this.f32578i.m(S1.a().toString().substring(1)));
        }
        return S1;
    }

    public j U1() {
        if (!this.F || g0.f34456a.e()) {
            this.E = g.x2(this, "ReadonlyAttributeClassReference");
            this.F = true;
        }
        return this.E;
    }

    public String V0() {
        if (this.f32585p == null) {
            this.f32585p = k("background_color");
        }
        return this.f32585p;
    }

    public j V1(String str) {
        String k10 = k(str);
        if (x3.v.d(k10)) {
            return this.f32578i.e(k10);
        }
        return null;
    }

    public String W0() {
        if (this.f32587r == null) {
            this.f32587r = r1("background_image");
        }
        return this.f32587r;
    }

    public boolean W1() {
        if (this.K == null) {
            this.K = Boolean.valueOf(g0.f34473r.y(k("show_edit_text_line"), true));
        }
        return this.K.booleanValue();
    }

    public d X0() {
        d dVar = this.V;
        if (dVar != null) {
            return dVar;
        }
        d b10 = d.b(k("background_image_mode"));
        this.V = b10;
        return b10;
    }

    public j X1() {
        return g.x2(this, "start_dragging_class");
    }

    public String Y0() {
        if (this.f32590u == null) {
            this.f32590u = k("border_color");
        }
        return this.f32590u;
    }

    public String Y1() {
        return k("StrokeColor");
    }

    public String Z0() {
        if (this.f32589t == null) {
            this.f32589t = k("border_style");
        }
        return this.f32589t;
    }

    public l Z1() {
        return this.f32578i;
    }

    @Override // r3.k, b2.h
    public Object a(String str) {
        Object R1 = R1(str);
        return (R1 == null || !R1.toString().startsWith("$")) ? R1 : this.f32578i.m(R1.toString().substring(1));
    }

    public int a1() {
        if (this.f32591v == null) {
            Integer H = g0.f34473r.H(k("border_width"), "dip");
            if (H != null) {
                this.f32591v = Integer.valueOf(g0.f34458c.f(H.intValue()));
            }
            if (this.f32591v == null) {
                this.f32591v = 0;
            }
        }
        return this.f32591v.intValue();
    }

    public j a2() {
        String k10 = k("idLoadingAnimationClass");
        if (x3.v.d(k10)) {
            return this.f32578i.e(k10);
        }
        return null;
    }

    public List b1() {
        return this.f32580k;
    }

    public j b2() {
        if (c2().length() > 0) {
            return this.f32578i.e(c2());
        }
        return null;
    }

    public String c1() {
        if (this.f32594y == null) {
            this.f32594y = k("color");
        }
        return this.f32594y;
    }

    public j d2() {
        return g.y2(this, this.f32578i.e(getName() + "-select__item"));
    }

    public Integer[] e1() {
        if (this.f32593x == null) {
            this.f32593x = new Integer[]{Integer.valueOf(G1("border_top_left_radius")), Integer.valueOf(G1("border_top_right_radius")), Integer.valueOf(G1("border_bottom_right_radius")), Integer.valueOf(G1("border_bottom_left_radius"))};
        }
        return this.f32593x;
    }

    public String e2() {
        return k("ThemeGridClassReference");
    }

    public int[] f1() {
        String k10 = k("LineDashPattern");
        if (!x3.v.d(k10)) {
            return null;
        }
        String[] I = g0.f34473r.I(k10, " ");
        if (I.length == 0) {
            return null;
        }
        try {
            int[] iArr = new int[I.length];
            for (int i10 = 0; i10 < I.length; i10++) {
                int parseInt = Integer.parseInt(I[i10]);
                if (parseInt != 0 && parseInt != 1) {
                    parseInt = g0.f34458c.f(parseInt);
                }
                iArr[i10] = parseInt;
            }
            return iArr;
        } catch (NumberFormatException e10) {
            g0.f34465j.w(e10);
            return null;
        }
    }

    public j f2() {
        String k10 = k("ThemeGridEvenRowClassReference");
        if (x3.v.d(k10)) {
            return this.f32578i.e(k10);
        }
        return null;
    }

    public j g1() {
        return g.x2(this, "drag_over_class");
    }

    public j g2() {
        if (h2().length() > 0) {
            return this.f32578i.e(h2());
        }
        return null;
    }

    public String getName() {
        return this.f32576g;
    }

    public Integer h1() {
        if (!this.H) {
            Integer o10 = g0.f34473r.o(k("elevation"));
            if (o10 != null) {
                o10 = Integer.valueOf(g0.f34458c.f(o10.intValue()));
            }
            this.G = o10;
            this.H = true;
        }
        return this.G;
    }

    public String i1() {
        return k("FillColor");
    }

    public j i2() {
        String k10 = k("ThemeGridOddRowClassReference");
        if (x3.v.d(k10)) {
            return this.f32578i.e(k10);
        }
        return null;
    }

    public j j1() {
        if (!this.D || g0.f34456a.e()) {
            j e10 = this.f32578i.e(getName() + ":focused");
            if (e10 == null || !e10.w1()) {
                j y22 = g.y2(this, e10);
                this.C = y22;
                this.D = true;
                return y22;
            }
            this.C = null;
            this.C = g.x2(this, "FocusedClassReference");
            this.D = true;
        }
        return this.C;
    }

    public j j2() {
        return g2();
    }

    public n k1() {
        if (this.I == null) {
            this.I = new n(this);
        }
        return this.I;
    }

    public String k2() {
        return k("ThemeImageClassReference");
    }

    public boolean l1() {
        if (this.J == null) {
            this.J = Boolean.valueOf(g0.f34473r.y(k("font_all_caps"), true));
        }
        return this.J.booleanValue();
    }

    public String l2() {
        return k("ThemeTabClassReference");
    }

    public boolean m1() {
        if (this.L == null) {
            this.L = Boolean.valueOf(g0.f34473r.y(k("HideDateTimePicker"), false));
        }
        return this.L.booleanValue();
    }

    public v m2() {
        return this.f32578i.o(k("ThemeTransformationReference"));
    }

    public String n1() {
        if (this.f32586q == null) {
            this.f32586q = k("highlighted_background_color");
        }
        return this.f32586q;
    }

    public int n2() {
        String k10 = k("label_vertical_alignment");
        if (k10.equalsIgnoreCase("Bottom")) {
            return 80;
        }
        if (k10.equalsIgnoreCase("Middle")) {
            return 16;
        }
        return k10.equalsIgnoreCase("Top") ? 48 : 0;
    }

    public String o1() {
        if (this.f32588s == null) {
            this.f32588s = r1("highlighted_image");
        }
        return this.f32588s;
    }

    public boolean o2(boolean z10) {
        return x3.v.d(z10 ? n1() : V0());
    }

    public String p1() {
        if (this.f32595z == null) {
            this.f32595z = k("highlighted_color");
        }
        return this.f32595z;
    }

    public boolean p2() {
        String Z0 = Z0();
        return x3.v.d(Y0()) && x3.v.d(Z0) && !Z0.equalsIgnoreCase("none");
    }

    public int q1() {
        String k10 = k("label_horizontal_alignment");
        if (k10.equalsIgnoreCase("Left")) {
            return 8388611;
        }
        if (k10.equalsIgnoreCase("Center")) {
            return 1;
        }
        return k10.equalsIgnoreCase("Right") ? 8388613 : 0;
    }

    public boolean q2() {
        return x3.v.d(n1()) || x3.v.d(o1());
    }

    public String r1(String str) {
        return l3.i.g(k(str));
    }

    public boolean r2() {
        return !D1().f();
    }

    public Integer s1() {
        if (this.Q == null) {
            e3.u a10 = e3.u.a(k("height"));
            this.Q = (a10 == null || a10.f27218a != u.a.PIXELS) ? -1 : Integer.valueOf((int) a10.f27219b);
        }
        if (this.Q.intValue() != -1) {
            return this.Q;
        }
        return null;
    }

    public boolean s2() {
        return !H1().f();
    }

    public void setName(String str) {
        this.f32576g = str;
    }

    public String t1() {
        if (this.T == null) {
            this.T = k("invitemessage_color");
        }
        return this.T;
    }

    public boolean t2() {
        if (this.R == null) {
            this.R = Boolean.valueOf(g0.f34473r.g(k("ThemeAnimated")));
        }
        return this.R.booleanValue();
    }

    public String toString() {
        return this.f32576g;
    }

    public f3.f u1() {
        if (this.O == null) {
            this.O = f3.f.b(k("content_mode"));
        }
        return this.O;
    }

    public void u2(boolean z10) {
        this.U = z10;
    }

    public String v() {
        j jVar = this.f32579j;
        return jVar != null ? jVar.v() : this.f32576g;
    }

    public Integer v1() {
        if (this.P == null) {
            e3.u a10 = e3.u.a(k("width"));
            this.P = (a10 == null || a10.f27218a != u.a.PIXELS) ? -1 : Integer.valueOf((int) a10.f27219b);
        }
        if (this.P.intValue() != -1) {
            return this.P;
        }
        return null;
    }

    public void v2(int i10) {
        this.f32577h = i10;
    }

    public boolean w1() {
        return this.U;
    }

    public int x1() {
        return k("label_horizontal_alignment").equalsIgnoreCase("Justify") ? 1 : 0;
    }

    public int y1() {
        return q1() | n2();
    }

    public int z1() {
        return (q1() == 0 || q1() == 8388611) ? n2() | 5 : y1();
    }
}
