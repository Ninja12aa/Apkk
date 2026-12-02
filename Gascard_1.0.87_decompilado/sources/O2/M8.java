package O2;

import M1.C0153z;
import android.content.Context;
import io.sentry.C1174q;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class M8 {

    /* renamed from: s, reason: collision with root package name */
    public static final C0153z f2499s = new C0153z("AutoZoom", null);

    /* renamed from: a, reason: collision with root package name */
    public final I8 f2500a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f2501b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f2502c;

    /* renamed from: d, reason: collision with root package name */
    public final C0363v f2503d;

    /* renamed from: e, reason: collision with root package name */
    public final ScheduledExecutorService f2504e;

    /* renamed from: f, reason: collision with root package name */
    public final C0224h f2505f;

    /* renamed from: g, reason: collision with root package name */
    public final C8 f2506g;

    /* renamed from: h, reason: collision with root package name */
    public final String f2507h;

    /* renamed from: i, reason: collision with root package name */
    public EnumC0215g0 f2508i;
    public float j;

    /* renamed from: k, reason: collision with root package name */
    public float f2509k;

    /* renamed from: l, reason: collision with root package name */
    public long f2510l;

    /* renamed from: m, reason: collision with root package name */
    public long f2511m;

    /* renamed from: n, reason: collision with root package name */
    public ScheduledFuture f2512n;

    /* renamed from: o, reason: collision with root package name */
    public String f2513o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f2514p;

    /* renamed from: q, reason: collision with root package name */
    public int f2515q;

    /* renamed from: r, reason: collision with root package name */
    public C1174q f2516r;

    public M8(Context context, I8 i8, String str) {
        ScheduledExecutorService unconfigurableScheduledExecutorService = Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(2));
        C0224h c0224h = AbstractC0234i.f2946a;
        o4.i iVar = new o4.i(context);
        byte b6 = (byte) (((byte) (0 | 1)) | 2);
        if (b6 == 3) {
            C8 c8 = new C8(context, iVar, new C0392x8(context, new C0372v8("scanner-auto-zoom", 1)), "scanner-auto-zoom");
            this.f2502c = new Object();
            this.f2500a = i8;
            this.f2501b = new AtomicBoolean(false);
            this.f2503d = new C0363v();
            this.f2504e = unconfigurableScheduledExecutorService;
            this.f2505f = c0224h;
            this.f2506g = c8;
            this.f2507h = str;
            this.f2515q = 1;
            this.j = 1.0f;
            this.f2509k = -1.0f;
            this.f2510l = c0224h.a();
            return;
        }
        StringBuilder sb = new StringBuilder();
        if ((b6 & 1) == 0) {
            sb.append(" enableFirelog");
        }
        if ((b6 & 2) == 0) {
            sb.append(" firelogEventType");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final long a() {
        long convert;
        synchronized (this.f2502c) {
            convert = TimeUnit.MILLISECONDS.convert(this.f2505f.a() - this.f2510l, TimeUnit.NANOSECONDS);
        }
        return convert;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [O2.d0, java.lang.Object, O2.o0] */
    public final void b(float f2, EnumC0261k6 enumC0261k6, J8 j8) {
        V v6;
        synchronized (this.f2502c) {
            try {
                if (this.f2508i != null && this.f2516r != null && this.f2515q == 2) {
                    if (!this.f2501b.compareAndSet(false, true)) {
                        return;
                    }
                    float f6 = this.j;
                    K8 k8 = new K8(this, f2);
                    ?? obj = new Object();
                    obj.f3021a0 = new RunnableC0285n0(obj, k8);
                    obj.run();
                    L8 l8 = new L8(this, enumC0261k6, f6, j8, f2);
                    EnumC0215g0 enumC0215g0 = EnumC0215g0.zza;
                    RunnableC0225h0 runnableC0225h0 = new RunnableC0225h0(obj, 0, l8);
                    V v7 = V.f2661d;
                    if (enumC0215g0 != null) {
                        if (!obj.isDone() && (v6 = obj.f2785L) != v7) {
                            V v8 = new V(runnableC0225h0, enumC0215g0);
                            do {
                                v8.f2664c = v6;
                                if (!AbstractC0185d0.f2782Y.e(obj, v6, v8)) {
                                    v6 = obj.f2785L;
                                }
                            } while (v6 != v7);
                        }
                        AbstractC0185d0.f(runnableC0225h0, enumC0215g0);
                        return;
                    }
                    throw new NullPointerException("Executor was null.");
                }
            } finally {
            }
        }
    }

    public final void c(boolean z3) {
        synchronized (this.f2502c) {
            try {
                int i6 = this.f2515q;
                if (i6 != 1 && i6 != 4) {
                    e(true);
                    if (z3) {
                        if (!this.f2514p) {
                            EnumC0261k6 enumC0261k6 = EnumC0261k6.SCANNER_AUTO_ZOOM_FIRST_ATTEMPT;
                            float f2 = this.j;
                            d(enumC0261k6, f2, f2, null);
                        }
                        EnumC0261k6 enumC0261k62 = EnumC0261k6.SCANNER_AUTO_ZOOM_SCAN_SUCCESS;
                        float f6 = this.j;
                        d(enumC0261k62, f6, f6, null);
                    } else {
                        EnumC0261k6 enumC0261k63 = EnumC0261k6.SCANNER_AUTO_ZOOM_SCAN_FAILED;
                        float f7 = this.j;
                        d(enumC0261k63, f7, f7, null);
                    }
                    this.f2514p = false;
                    this.f2515q = 1;
                    this.f2513o = null;
                }
            } finally {
            }
        }
    }

    /* JADX WARN: Type inference failed for: r10v5, types: [java.lang.Object, n.H0] */
    /* JADX WARN: Type inference failed for: r10v7, types: [H.i, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v0, types: [u.f0, java.lang.Object] */
    public final void d(EnumC0261k6 enumC0261k6, float f2, float f6, J8 j8) {
        long convert;
        String str = this.f2513o;
        if (str != null) {
            ?? obj = new Object();
            obj.f13239H = this.f2507h;
            obj.f13240L = str;
            obj.f13241M = Float.valueOf(f2);
            obj.f13242Q = Float.valueOf(f6);
            synchronized (this.f2502c) {
                convert = TimeUnit.MILLISECONDS.convert(this.f2505f.a() - this.f2511m, TimeUnit.NANOSECONDS);
            }
            obj.f13243X = Long.valueOf(convert);
            if (j8 != null) {
                ?? obj2 = new Object();
                obj2.f1326H = Float.valueOf(j8.f2449a);
                obj2.f1327L = Float.valueOf(j8.f2450b);
                obj2.f1328M = Float.valueOf(j8.f2451c);
                obj2.f1329Q = Float.valueOf(j8.f2452d);
                obj2.f1330X = Float.valueOf(0.0f);
                obj.f13244Y = new R7(obj2);
            }
            C8 c8 = this.f2506g;
            ?? obj3 = new Object();
            obj3.f11853Z = new S7(obj);
            o4.l.zza.execute(new RunnableC0402y8(c8, new M4.j((n.H0) obj3, 0), enumC0261k6, c8.c(), 0));
        }
    }

    public final void e(boolean z3) {
        ScheduledFuture scheduledFuture;
        synchronized (this.f2502c) {
            try {
                this.f2503d.c();
                this.f2510l = this.f2505f.a();
                if (z3 && (scheduledFuture = this.f2512n) != null) {
                    scheduledFuture.cancel(false);
                    this.f2512n = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
