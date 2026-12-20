package com.squareup.picasso;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.net.NetworkInfo;
import com.squareup.picasso.n;
import com.squareup.picasso.p;
import com.squareup.picasso.t;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;
import kb.d0;

/* loaded from: classes3.dex */
class c implements Runnable {

    /* renamed from: t, reason: collision with root package name */
    private static final Object f25833t = new Object();

    /* renamed from: u, reason: collision with root package name */
    private static final ThreadLocal f25834u = new a();

    /* renamed from: v, reason: collision with root package name */
    private static final AtomicInteger f25835v = new AtomicInteger();

    /* renamed from: w, reason: collision with root package name */
    private static final t f25836w = new b();

    /* renamed from: a, reason: collision with root package name */
    final int f25837a = f25835v.incrementAndGet();

    /* renamed from: b, reason: collision with root package name */
    final p f25838b;

    /* renamed from: c, reason: collision with root package name */
    final f f25839c;

    /* renamed from: d, reason: collision with root package name */
    final u7.a f25840d;

    /* renamed from: e, reason: collision with root package name */
    final v f25841e;

    /* renamed from: f, reason: collision with root package name */
    final String f25842f;

    /* renamed from: g, reason: collision with root package name */
    final r f25843g;

    /* renamed from: h, reason: collision with root package name */
    final int f25844h;

    /* renamed from: i, reason: collision with root package name */
    int f25845i;

    /* renamed from: j, reason: collision with root package name */
    final t f25846j;

    /* renamed from: k, reason: collision with root package name */
    com.squareup.picasso.a f25847k;

    /* renamed from: l, reason: collision with root package name */
    List f25848l;

    /* renamed from: m, reason: collision with root package name */
    Bitmap f25849m;

    /* renamed from: n, reason: collision with root package name */
    Future f25850n;

    /* renamed from: o, reason: collision with root package name */
    p.e f25851o;

    /* renamed from: p, reason: collision with root package name */
    Exception f25852p;

    /* renamed from: q, reason: collision with root package name */
    int f25853q;

    /* renamed from: r, reason: collision with root package name */
    int f25854r;

    /* renamed from: s, reason: collision with root package name */
    p.f f25855s;

    static class a extends ThreadLocal {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public StringBuilder initialValue() {
            return new StringBuilder("Picasso-");
        }
    }

    static class b extends t {
        b() {
        }

        @Override // com.squareup.picasso.t
        public boolean c(r rVar) {
            return true;
        }

        @Override // com.squareup.picasso.t
        public t.a f(r rVar, int i10) {
            throw new IllegalStateException("Unrecognized type of request: " + rVar);
        }
    }

    /* renamed from: com.squareup.picasso.c$c, reason: collision with other inner class name */
    static class RunnableC0183c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ RuntimeException f25856a;

        RunnableC0183c(u7.d dVar, RuntimeException runtimeException) {
            this.f25856a = runtimeException;
        }

        @Override // java.lang.Runnable
        public void run() {
            new StringBuilder().append("Transformation ");
            throw null;
        }
    }

    c(p pVar, f fVar, u7.a aVar, v vVar, com.squareup.picasso.a aVar2, t tVar) {
        this.f25838b = pVar;
        this.f25839c = fVar;
        this.f25840d = aVar;
        this.f25841e = vVar;
        this.f25847k = aVar2;
        this.f25842f = aVar2.d();
        this.f25843g = aVar2.i();
        this.f25855s = aVar2.h();
        this.f25844h = aVar2.e();
        this.f25845i = aVar2.f();
        this.f25846j = tVar;
        this.f25854r = tVar.e();
    }

    static Bitmap a(List list, Bitmap bitmap) {
        if (list.size() <= 0) {
            return bitmap;
        }
        android.support.v4.media.session.b.a(list.get(0));
        try {
            throw null;
        } catch (RuntimeException e10) {
            p.f25915o.post(new RunnableC0183c(null, e10));
            return null;
        }
    }

    private p.f d() {
        p.f fVar = p.f.LOW;
        List list = this.f25848l;
        boolean z10 = (list == null || list.isEmpty()) ? false : true;
        com.squareup.picasso.a aVar = this.f25847k;
        if (aVar == null && !z10) {
            return fVar;
        }
        if (aVar != null) {
            fVar = aVar.h();
        }
        if (z10) {
            int size = this.f25848l.size();
            for (int i10 = 0; i10 < size; i10++) {
                p.f h10 = ((com.squareup.picasso.a) this.f25848l.get(i10)).h();
                if (h10.ordinal() > fVar.ordinal()) {
                    fVar = h10;
                }
            }
        }
        return fVar;
    }

    static Bitmap e(d0 d0Var, r rVar) {
        kb.h d10 = kb.q.d(d0Var);
        boolean r10 = w.r(d10);
        boolean z10 = rVar.f25973r;
        BitmapFactory.Options d11 = t.d(rVar);
        boolean g10 = t.g(d11);
        if (r10) {
            byte[] I = d10.I();
            if (g10) {
                BitmapFactory.decodeByteArray(I, 0, I.length, d11);
                t.b(rVar.f25963h, rVar.f25964i, d11, rVar);
            }
            return BitmapFactory.decodeByteArray(I, 0, I.length, d11);
        }
        InputStream V0 = d10.V0();
        if (g10) {
            j jVar = new j(V0);
            jVar.a(false);
            long c10 = jVar.c(1024);
            BitmapFactory.decodeStream(jVar, null, d11);
            t.b(rVar.f25963h, rVar.f25964i, d11, rVar);
            jVar.b(c10);
            jVar.a(true);
            V0 = jVar;
        }
        Bitmap decodeStream = BitmapFactory.decodeStream(V0, null, d11);
        if (decodeStream != null) {
            return decodeStream;
        }
        throw new IOException("Failed to decode stream.");
    }

    static c g(p pVar, f fVar, u7.a aVar, v vVar, com.squareup.picasso.a aVar2) {
        r i10 = aVar2.i();
        List f10 = pVar.f();
        int size = f10.size();
        for (int i11 = 0; i11 < size; i11++) {
            t tVar = (t) f10.get(i11);
            if (tVar.c(i10)) {
                return new c(pVar, fVar, aVar, vVar, aVar2, tVar);
            }
        }
        return new c(pVar, fVar, aVar, vVar, aVar2, f25836w);
    }

    static int l(int i10) {
        switch (i10) {
            case 3:
            case 4:
                return 180;
            case 5:
            case 6:
                return 90;
            case 7:
            case 8:
                return 270;
            default:
                return 0;
        }
    }

    static int m(int i10) {
        return (i10 == 2 || i10 == 7 || i10 == 4 || i10 == 5) ? -1 : 1;
    }

    private static boolean v(boolean z10, int i10, int i11, int i12, int i13) {
        return !z10 || (i12 != 0 && i10 > i12) || (i13 != 0 && i11 > i13);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0266  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static Bitmap y(r rVar, Bitmap bitmap, int i10) {
        int i11;
        int i12;
        boolean z10;
        Matrix matrix;
        int i13;
        int i14;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        int i15;
        int i16;
        float f18;
        float f19;
        float f20;
        int i17;
        int i18;
        float f21;
        boolean z11;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        Bitmap createBitmap;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        boolean z12 = rVar.f25968m;
        Matrix matrix2 = new Matrix();
        if (rVar.e() || i10 != 0) {
            int i25 = rVar.f25963h;
            int i26 = rVar.f25964i;
            float f22 = rVar.f25969n;
            if (f22 != 0.0f) {
                double d10 = f22;
                double cos = Math.cos(Math.toRadians(d10));
                double sin = Math.sin(Math.toRadians(d10));
                if (rVar.f25972q) {
                    matrix2.setRotate(f22, rVar.f25970o, rVar.f25971p);
                    float f23 = rVar.f25970o;
                    double d11 = 1.0d - cos;
                    float f24 = rVar.f25971p;
                    i12 = height;
                    z10 = z12;
                    double d12 = (f23 * d11) + (f24 * sin);
                    double d13 = (f24 * d11) - (f23 * sin);
                    int i27 = rVar.f25963h;
                    double d14 = (i27 * cos) + d12;
                    double d15 = (i27 * sin) + d13;
                    int i28 = rVar.f25964i;
                    i11 = width;
                    double d16 = (d12 + (i27 * cos)) - (i28 * sin);
                    double d17 = (i27 * sin) + d13 + (i28 * cos);
                    double d18 = d12 - (i28 * sin);
                    double d19 = (i28 * cos) + d13;
                    double max = Math.max(d18, Math.max(d16, Math.max(d12, d14)));
                    double min = Math.min(d18, Math.min(d16, Math.min(d12, d14)));
                    double max2 = Math.max(d19, Math.max(d17, Math.max(d13, d15)));
                    double min2 = Math.min(d19, Math.min(d17, Math.min(d13, d15)));
                    i25 = (int) Math.floor(max - min);
                    i26 = (int) Math.floor(max2 - min2);
                    matrix = matrix2;
                } else {
                    i11 = width;
                    i12 = height;
                    z10 = z12;
                    matrix = matrix2;
                    matrix.setRotate(f22);
                    int i29 = rVar.f25963h;
                    double d20 = i29 * cos;
                    double d21 = i29 * sin;
                    int i30 = rVar.f25964i;
                    double d22 = (i29 * cos) - (i30 * sin);
                    double d23 = (i29 * sin) + (i30 * cos);
                    double d24 = -(i30 * sin);
                    double d25 = i30 * cos;
                    double max3 = Math.max(d24, Math.max(d22, Math.max(0.0d, d20)));
                    double min3 = Math.min(d24, Math.min(d22, Math.min(0.0d, d20)));
                    double max4 = Math.max(d25, Math.max(d23, Math.max(0.0d, d21)));
                    double min4 = Math.min(d25, Math.min(d23, Math.min(0.0d, d21)));
                    int floor = (int) Math.floor(max3 - min3);
                    i26 = (int) Math.floor(max4 - min4);
                    i25 = floor;
                }
            } else {
                i11 = width;
                i12 = height;
                z10 = z12;
                matrix = matrix2;
            }
            if (i10 != 0) {
                int l10 = l(i10);
                int m10 = m(i10);
                if (l10 != 0) {
                    matrix.preRotate(l10);
                    if (l10 == 90 || l10 == 270) {
                        int i31 = i26;
                        i26 = i25;
                        i25 = i31;
                    }
                }
                if (m10 != 1) {
                    matrix.postScale(m10, 1.0f);
                }
            }
            if (rVar.f25965j) {
                if (i25 != 0) {
                    i15 = i11;
                    f18 = i25 / i15;
                    i16 = i12;
                } else {
                    i15 = i11;
                    i16 = i12;
                    f18 = i26 / i16;
                }
                if (i26 != 0) {
                    f19 = i26;
                    f20 = i16;
                } else {
                    f19 = i25;
                    f20 = i15;
                }
                float f25 = f19 / f20;
                if (f18 > f25) {
                    int ceil = (int) Math.ceil(i16 * (f25 / f18));
                    int i32 = rVar.f25966k;
                    f21 = i26 / ceil;
                    i18 = ceil;
                    z11 = z10;
                    i20 = 0;
                    i19 = (i32 & 48) == 48 ? 0 : (i32 & 80) == 80 ? i16 - ceil : (i16 - ceil) / 2;
                    i17 = i15;
                } else if (f18 < f25) {
                    int ceil2 = (int) Math.ceil(i15 * (f18 / f25));
                    int i33 = rVar.f25966k;
                    i20 = (i33 & 3) == 3 ? 0 : (i33 & 5) == 5 ? i15 - ceil2 : (i15 - ceil2) / 2;
                    i17 = ceil2;
                    i18 = i16;
                    f18 = i25 / ceil2;
                    z11 = z10;
                    f21 = f25;
                    i19 = 0;
                } else {
                    i17 = i15;
                    i18 = i16;
                    f18 = f25;
                    f21 = f18;
                    z11 = z10;
                    i19 = 0;
                    i20 = 0;
                }
                if (v(z11, i15, i16, i25, i26)) {
                    matrix.preScale(f18, f21);
                }
                i21 = i19;
                i22 = i18;
                i23 = i20;
                i24 = i17;
                createBitmap = Bitmap.createBitmap(bitmap, i23, i21, i24, i22, matrix, true);
                if (createBitmap != bitmap) {
                    return bitmap;
                }
                bitmap.recycle();
                return createBitmap;
            }
            i13 = i12;
            boolean z13 = z10;
            i14 = i11;
            if (rVar.f25967l) {
                if (i25 != 0) {
                    f14 = i25;
                    f15 = i14;
                } else {
                    f14 = i26;
                    f15 = i13;
                }
                float f26 = f14 / f15;
                if (i26 != 0) {
                    f16 = i26;
                    f17 = i13;
                } else {
                    f16 = i25;
                    f17 = i14;
                }
                float f27 = f16 / f17;
                if (f26 >= f27) {
                    f26 = f27;
                }
                if (v(z13, i14, i13, i25, i26)) {
                    matrix.preScale(f26, f26);
                }
            } else if ((i25 != 0 || i26 != 0) && (i25 != i14 || i26 != i13)) {
                if (i25 != 0) {
                    f10 = i25;
                    f11 = i14;
                } else {
                    f10 = i26;
                    f11 = i13;
                }
                float f28 = f10 / f11;
                if (i26 != 0) {
                    f12 = i26;
                    f13 = i13;
                } else {
                    f12 = i25;
                    f13 = i14;
                }
                float f29 = f12 / f13;
                if (v(z13, i14, i13, i25, i26)) {
                    matrix.preScale(f28, f29);
                }
            }
        } else {
            i14 = width;
            i13 = height;
            matrix = matrix2;
        }
        i24 = i14;
        i22 = i13;
        i23 = 0;
        i21 = 0;
        createBitmap = Bitmap.createBitmap(bitmap, i23, i21, i24, i22, matrix, true);
        if (createBitmap != bitmap) {
        }
    }

    static void z(r rVar) {
        String a10 = rVar.a();
        StringBuilder sb2 = (StringBuilder) f25834u.get();
        sb2.ensureCapacity(a10.length() + 8);
        sb2.replace(8, sb2.length(), a10);
        Thread.currentThread().setName(sb2.toString());
    }

    void b(com.squareup.picasso.a aVar) {
        String d10;
        String str;
        boolean z10 = this.f25838b.f25929m;
        r rVar = aVar.f25817b;
        if (this.f25847k != null) {
            if (this.f25848l == null) {
                this.f25848l = new ArrayList(3);
            }
            this.f25848l.add(aVar);
            if (z10) {
                w.t("Hunter", "joined", rVar.d(), w.k(this, "to "));
            }
            p.f h10 = aVar.h();
            if (h10.ordinal() > this.f25855s.ordinal()) {
                this.f25855s = h10;
                return;
            }
            return;
        }
        this.f25847k = aVar;
        if (z10) {
            List list = this.f25848l;
            if (list == null || list.isEmpty()) {
                d10 = rVar.d();
                str = "to empty hunter";
            } else {
                d10 = rVar.d();
                str = w.k(this, "to ");
            }
            w.t("Hunter", "joined", d10, str);
        }
    }

    boolean c() {
        Future future;
        if (this.f25847k != null) {
            return false;
        }
        List list = this.f25848l;
        return (list == null || list.isEmpty()) && (future = this.f25850n) != null && future.cancel(false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0010, code lost:
    
        if (r0.remove(r4) != false) goto L9;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void f(com.squareup.picasso.a aVar) {
        if (this.f25847k != aVar) {
            List list = this.f25848l;
            if (list != null) {
            }
            if (this.f25838b.f25929m) {
                return;
            }
            w.t("Hunter", "removed", aVar.f25817b.d(), w.k(this, "from "));
            return;
        }
        this.f25847k = null;
        if (aVar.h() == this.f25855s) {
            this.f25855s = d();
        }
        if (this.f25838b.f25929m) {
        }
    }

    com.squareup.picasso.a h() {
        return this.f25847k;
    }

    List i() {
        return this.f25848l;
    }

    r j() {
        return this.f25843g;
    }

    Exception k() {
        return this.f25852p;
    }

    String n() {
        return this.f25842f;
    }

    p.e o() {
        return this.f25851o;
    }

    int p() {
        return this.f25844h;
    }

    p q() {
        return this.f25838b;
    }

    p.f r() {
        return this.f25855s;
    }

    @Override // java.lang.Runnable
    public void run() {
        f fVar;
        try {
            try {
                try {
                    try {
                        z(this.f25843g);
                        if (this.f25838b.f25929m) {
                            w.s("Hunter", "executing", w.j(this));
                        }
                        Bitmap t10 = t();
                        this.f25849m = t10;
                        if (t10 == null) {
                            this.f25839c.e(this);
                        } else {
                            this.f25839c.d(this);
                        }
                    } catch (IOException e10) {
                        this.f25852p = e10;
                        this.f25839c.g(this);
                    }
                } catch (n.b e11) {
                    if (!m.a(e11.f25911b) || e11.f25910a != 504) {
                        this.f25852p = e11;
                    }
                    fVar = this.f25839c;
                    fVar.e(this);
                    Thread.currentThread().setName("Picasso-Idle");
                }
            } catch (Exception e12) {
                this.f25852p = e12;
                fVar = this.f25839c;
                fVar.e(this);
                Thread.currentThread().setName("Picasso-Idle");
            } catch (OutOfMemoryError e13) {
                StringWriter stringWriter = new StringWriter();
                this.f25841e.a().a(new PrintWriter(stringWriter));
                this.f25852p = new RuntimeException(stringWriter.toString(), e13);
                fVar = this.f25839c;
                fVar.e(this);
                Thread.currentThread().setName("Picasso-Idle");
            }
            Thread.currentThread().setName("Picasso-Idle");
        } catch (Throwable th) {
            Thread.currentThread().setName("Picasso-Idle");
            throw th;
        }
    }

    Bitmap s() {
        return this.f25849m;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00cc A[Catch: all -> 0x00a7, TryCatch #1 {all -> 0x00a7, blocks: (B:43:0x009a, B:45:0x00a2, B:48:0x00c4, B:50:0x00cc, B:52:0x00da, B:53:0x00e9, B:57:0x00a9, B:59:0x00b7), top: B:42:0x009a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    Bitmap t() {
        Bitmap bitmap;
        if (l.a(this.f25844h)) {
            bitmap = this.f25840d.get(this.f25842f);
            if (bitmap != null) {
                this.f25841e.d();
                this.f25851o = p.e.MEMORY;
                if (this.f25838b.f25929m) {
                    w.t("Hunter", "decoded", this.f25843g.d(), "from cache");
                }
                return bitmap;
            }
        } else {
            bitmap = null;
        }
        int i10 = this.f25854r == 0 ? m.OFFLINE.f25907a : this.f25845i;
        this.f25845i = i10;
        t.a f10 = this.f25846j.f(this.f25843g, i10);
        if (f10 != null) {
            this.f25851o = f10.c();
            this.f25853q = f10.b();
            bitmap = f10.a();
            if (bitmap == null) {
                d0 d10 = f10.d();
                try {
                    bitmap = e(d10, this.f25843g);
                } finally {
                    try {
                        d10.close();
                    } catch (IOException unused) {
                    }
                }
            }
        }
        if (bitmap != null) {
            if (this.f25838b.f25929m) {
                w.s("Hunter", "decoded", this.f25843g.d());
            }
            this.f25841e.b(bitmap);
            if (this.f25843g.f() || this.f25853q != 0) {
                synchronized (f25833t) {
                    try {
                        if (!this.f25843g.e()) {
                            if (this.f25853q != 0) {
                            }
                            if (this.f25843g.b()) {
                                bitmap = a(this.f25843g.f25962g, bitmap);
                                if (this.f25838b.f25929m) {
                                    w.t("Hunter", "transformed", this.f25843g.d(), "from custom transformations");
                                }
                            }
                        }
                        bitmap = y(this.f25843g, bitmap, this.f25853q);
                        if (this.f25838b.f25929m) {
                            w.s("Hunter", "transformed", this.f25843g.d());
                        }
                        if (this.f25843g.b()) {
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (bitmap != null) {
                    this.f25841e.c(bitmap);
                }
            }
        }
        return bitmap;
    }

    boolean u() {
        Future future = this.f25850n;
        return future != null && future.isCancelled();
    }

    boolean w(boolean z10, NetworkInfo networkInfo) {
        int i10 = this.f25854r;
        if (i10 <= 0) {
            return false;
        }
        this.f25854r = i10 - 1;
        return this.f25846j.h(z10, networkInfo);
    }

    boolean x() {
        return this.f25846j.i();
    }
}
