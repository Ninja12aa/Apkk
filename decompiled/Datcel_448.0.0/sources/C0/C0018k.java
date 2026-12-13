package C0;

import java.util.HashMap;
import java.util.Iterator;
import y0.AbstractC1506a;
import y0.AbstractC1527v;

/* renamed from: C0.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0018k {

    /* renamed from: a, reason: collision with root package name */
    public final W0.e f923a;

    /* renamed from: b, reason: collision with root package name */
    public final long f924b;

    /* renamed from: c, reason: collision with root package name */
    public final long f925c;

    /* renamed from: d, reason: collision with root package name */
    public final long f926d;

    /* renamed from: e, reason: collision with root package name */
    public final long f927e;

    /* renamed from: f, reason: collision with root package name */
    public final int f928f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f929g;

    /* renamed from: h, reason: collision with root package name */
    public final long f930h;

    /* renamed from: i, reason: collision with root package name */
    public final HashMap f931i;

    /* renamed from: j, reason: collision with root package name */
    public long f932j;

    public C0018k(W0.e eVar, int i9, int i10, int i11, int i12, int i13, boolean z8, int i14) {
        a("bufferForPlaybackMs", i11, 0, "0");
        a("bufferForPlaybackAfterRebufferMs", i12, 0, "0");
        a("minBufferMs", i9, i11, "bufferForPlaybackMs");
        a("minBufferMs", i9, i12, "bufferForPlaybackAfterRebufferMs");
        a("maxBufferMs", i10, i9, "minBufferMs");
        a("backBufferDurationMs", i14, 0, "0");
        this.f923a = eVar;
        this.f924b = AbstractC1527v.M(i9);
        this.f925c = AbstractC1527v.M(i10);
        this.f926d = AbstractC1527v.M(i11);
        this.f927e = AbstractC1527v.M(i12);
        this.f928f = i13;
        this.f929g = z8;
        this.f930h = AbstractC1527v.M(i14);
        this.f931i = new HashMap();
        this.f932j = -1L;
    }

    public static void a(String str, int i9, int i10, String str2) {
        AbstractC1506a.b(str + " cannot be less than " + str2, i9 >= i10);
    }

    public final int b() {
        Iterator it = this.f931i.values().iterator();
        int i9 = 0;
        while (it.hasNext()) {
            i9 += ((C0017j) it.next()).f920b;
        }
        return i9;
    }

    public final boolean c(W w9) {
        int i9;
        C0017j c0017j = (C0017j) this.f931i.get(w9.f779a);
        c0017j.getClass();
        W0.e eVar = this.f923a;
        synchronized (eVar) {
            i9 = eVar.f7181d * eVar.f7179b;
        }
        boolean z8 = true;
        boolean z9 = i9 >= b();
        float f9 = w9.f781c;
        long j9 = this.f925c;
        long j10 = this.f924b;
        if (f9 > 1.0f) {
            j10 = Math.min(AbstractC1527v.y(j10, f9), j9);
        }
        long max = Math.max(j10, 500000L);
        long j11 = w9.f780b;
        if (j11 < max) {
            if (!this.f929g && z9) {
                z8 = false;
            }
            c0017j.f919a = z8;
            if (!z8 && j11 < 500000) {
                AbstractC1506a.A("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (j11 >= j9 || z9) {
            c0017j.f919a = false;
        }
        return c0017j.f919a;
    }

    public final void d() {
        if (!this.f931i.isEmpty()) {
            this.f923a.a(b());
            return;
        }
        W0.e eVar = this.f923a;
        synchronized (eVar) {
            if (eVar.f7178a) {
                eVar.a(0);
            }
        }
    }
}
