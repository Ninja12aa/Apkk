package u4;

import B0.RunnableC0053p;
import M4.j;
import O2.AbstractC0291n6;
import O2.C0370v6;
import O2.C8;
import O2.EnumC0215g0;
import O2.EnumC0241i6;
import O2.EnumC0261k6;
import O2.I8;
import O2.M8;
import O2.RunnableC0402y8;
import b3.o;
import io.sentry.C1174q;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import k4.C1373a;
import n.H0;
import o4.l;
import q4.C1623b;
import q4.C1624c;
import q4.InterfaceC1622a;
import v4.C1853a;
import w4.AbstractC1873c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c extends AbstractC1873c implements InterfaceC1622a {

    /* renamed from: d0, reason: collision with root package name */
    public static final C1623b f13592d0 = new C1623b(0, null);

    /* renamed from: Y, reason: collision with root package name */
    public final boolean f13593Y;

    /* renamed from: Z, reason: collision with root package name */
    public final C1623b f13594Z;

    /* renamed from: a0, reason: collision with root package name */
    public final M8 f13595a0;

    /* renamed from: b0, reason: collision with root package name */
    public int f13596b0;

    /* renamed from: c0, reason: collision with root package name */
    public boolean f13597c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r5v15, types: [H.i, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v16, types: [java.lang.Object, n.H0] */
    public c(C1623b c1623b, f fVar, Executor executor, C8 c8, o4.f fVar2) {
        super(fVar, executor);
        EnumC0241i6 enumC0241i6;
        C1624c c1624c = c1623b.f12479b;
        M8 m8 = null;
        if (c1624c != null) {
            M8 m82 = new M8(fVar2.b(), I8.f2426l, fVar2.b().getPackageName());
            C1174q c1174q = new C1174q(c1624c);
            EnumC0215g0 enumC0215g0 = EnumC0215g0.zza;
            m82.f2516r = c1174q;
            m82.f2508i = enumC0215g0;
            float f2 = c1624c.f12481b;
            if (f2 >= 1.0f) {
                synchronized (m82.f2502c) {
                    try {
                        if (f2 >= 1.0f) {
                            m82.f2509k = f2;
                        } else {
                            throw new IllegalArgumentException();
                        }
                    } finally {
                    }
                }
            }
            synchronized (m82.f2502c) {
                try {
                    int i6 = m82.f2515q;
                    if (i6 != 2 && i6 != 4) {
                        m82.e(true);
                        m82.f2512n = m82.f2504e.scheduleWithFixedDelay(new RunnableC0053p(10, m82), 500L, 500L, TimeUnit.MILLISECONDS);
                        if (m82.f2515q == 1) {
                            m82.f2513o = UUID.randomUUID().toString();
                            m82.f2511m = m82.f2505f.a();
                            m82.f2514p = false;
                            EnumC0261k6 enumC0261k6 = EnumC0261k6.SCANNER_AUTO_ZOOM_START;
                            float f6 = m82.j;
                            m82.d(enumC0261k6, f6, f6, null);
                        } else {
                            EnumC0261k6 enumC0261k62 = EnumC0261k6.SCANNER_AUTO_ZOOM_RESUME;
                            float f7 = m82.j;
                            m82.d(enumC0261k62, f7, f7, null);
                        }
                        m82.f2515q = 2;
                    }
                } finally {
                }
            }
            m8 = m82;
        }
        this.f13594Z = c1623b;
        boolean c6 = AbstractC1814a.c();
        this.f13593Y = c6;
        ?? obj = new Object();
        obj.f1327L = AbstractC1814a.a(c1623b);
        C0370v6 c0370v6 = new C0370v6(obj);
        ?? obj2 = new Object();
        if (c6) {
            enumC0241i6 = EnumC0241i6.TYPE_THICK;
        } else {
            enumC0241i6 = EnumC0241i6.TYPE_THIN;
        }
        obj2.f11849M = enumC0241i6;
        obj2.f11850Q = c0370v6;
        l.zza.execute(new RunnableC0402y8(c8, new j((H0) obj2, 1), EnumC0261k6.ON_DEVICE_BARCODE_CREATE, c8.c(), 0));
        this.f13595a0 = m8;
    }

    @Override // t2.InterfaceC1715k
    public final s2.d[] a() {
        if (this.f13593Y) {
            return o4.h.f12206a;
        }
        return new s2.d[]{o4.h.f12207b};
    }

    public final o b(C1853a c1853a) {
        o d6;
        synchronized (this) {
            if (this.f13990H.get()) {
                d6 = AbstractC0291n6.d(new C1373a("This detector is already closed!", 14));
            } else if (c1853a.f13839c >= 32 && c1853a.f13840d >= 32) {
                d6 = this.f13991L.a(this.f13993Q, new a5.b(this, c1853a), (Q3.c) this.f13992M.f3867L);
            } else {
                d6 = AbstractC0291n6.d(new C1373a("InputImage width and height should be at least 32!", 3));
            }
        }
        return d6.m(new K4.b(this, c1853a.f13839c, c1853a.f13840d));
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0027, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x002f, code lost:
    
        throw r0;
     */
    @Override // w4.AbstractC1873c, java.io.Closeable, java.lang.AutoCloseable, q4.InterfaceC1622a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void close() {
        try {
            M8 m8 = this.f13595a0;
            if (m8 != null) {
                m8.c(this.f13597c0);
                M8 m82 = this.f13595a0;
                synchronized (m82.f2502c) {
                    if (m82.f2515q != 4) {
                        m82.c(false);
                        m82.f2504e.shutdown();
                        m82.f2515q = 4;
                    }
                }
            }
            super.close();
        } finally {
        }
    }
}
