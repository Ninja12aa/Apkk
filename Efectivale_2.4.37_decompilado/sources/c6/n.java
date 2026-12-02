package c6;

import java.util.ArrayList;
import java.util.List;
import okhttp3.internal.http2.Http2;
import okio.o0;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    private final o0 f5793a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f5794b;

    /* renamed from: c, reason: collision with root package name */
    private final String f5795c;

    /* renamed from: d, reason: collision with root package name */
    private final long f5796d;

    /* renamed from: e, reason: collision with root package name */
    private final long f5797e;

    /* renamed from: f, reason: collision with root package name */
    private final long f5798f;

    /* renamed from: g, reason: collision with root package name */
    private final int f5799g;

    /* renamed from: h, reason: collision with root package name */
    private final long f5800h;

    /* renamed from: i, reason: collision with root package name */
    private final int f5801i;

    /* renamed from: j, reason: collision with root package name */
    private final int f5802j;

    /* renamed from: k, reason: collision with root package name */
    private final Long f5803k;

    /* renamed from: l, reason: collision with root package name */
    private final Long f5804l;

    /* renamed from: m, reason: collision with root package name */
    private final Long f5805m;

    /* renamed from: n, reason: collision with root package name */
    private final Integer f5806n;

    /* renamed from: o, reason: collision with root package name */
    private final Integer f5807o;

    /* renamed from: p, reason: collision with root package name */
    private final Integer f5808p;

    /* renamed from: q, reason: collision with root package name */
    private final List f5809q;

    public n(o0 o0Var, boolean z6, String str, long j6, long j7, long j8, int i6, long j9, int i7, int i8, Long l6, Long l7, Long l8, Integer num, Integer num2, Integer num3) {
        s5.h.f(o0Var, "canonicalPath");
        s5.h.f(str, "comment");
        this.f5793a = o0Var;
        this.f5794b = z6;
        this.f5795c = str;
        this.f5796d = j6;
        this.f5797e = j7;
        this.f5798f = j8;
        this.f5799g = i6;
        this.f5800h = j9;
        this.f5801i = i7;
        this.f5802j = i8;
        this.f5803k = l6;
        this.f5804l = l7;
        this.f5805m = l8;
        this.f5806n = num;
        this.f5807o = num2;
        this.f5808p = num3;
        this.f5809q = new ArrayList();
    }

    public final n a(Integer num, Integer num2, Integer num3) {
        return new n(this.f5793a, this.f5794b, this.f5795c, this.f5796d, this.f5797e, this.f5798f, this.f5799g, this.f5800h, this.f5801i, this.f5802j, this.f5803k, this.f5804l, this.f5805m, num, num2, num3);
    }

    public final o0 b() {
        return this.f5793a;
    }

    public final List c() {
        return this.f5809q;
    }

    public final long d() {
        return this.f5797e;
    }

    public final int e() {
        return this.f5799g;
    }

    public final Long f() {
        Long l6 = this.f5805m;
        if (l6 != null) {
            return Long.valueOf(r.f(l6.longValue()));
        }
        if (this.f5808p != null) {
            return Long.valueOf(r0.intValue() * 1000);
        }
        return null;
    }

    public final Long g() {
        Long l6 = this.f5804l;
        if (l6 != null) {
            return Long.valueOf(r.f(l6.longValue()));
        }
        if (this.f5807o != null) {
            return Long.valueOf(r0.intValue() * 1000);
        }
        return null;
    }

    public final Long h() {
        Long l6 = this.f5803k;
        if (l6 != null) {
            return Long.valueOf(r.f(l6.longValue()));
        }
        if (this.f5806n != null) {
            return Long.valueOf(r0.intValue() * 1000);
        }
        int i6 = this.f5802j;
        if (i6 != -1) {
            return r.e(this.f5801i, i6);
        }
        return null;
    }

    public final long i() {
        return this.f5800h;
    }

    public final long j() {
        return this.f5798f;
    }

    public final boolean k() {
        return this.f5794b;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ n(o0 o0Var, boolean z6, String str, long j6, long j7, long j8, int i6, long j9, int i7, int i8, Long l6, Long l7, Long l8, Integer num, Integer num2, Integer num3, int i9, s5.f fVar) {
        this(o0Var, r21, r2, r6, r8, r10, r3, r4, r13, r12, r14, r15, r20, r37, r1, r39);
        Integer num4;
        boolean z7;
        Integer num5;
        boolean z8 = (i9 & 2) != 0 ? false : z6;
        String str2 = (i9 & 4) != 0 ? "" : str;
        long j10 = (i9 & 8) != 0 ? -1L : j6;
        long j11 = (i9 & 16) != 0 ? -1L : j7;
        long j12 = (i9 & 32) != 0 ? -1L : j8;
        int i10 = (i9 & 64) != 0 ? -1 : i6;
        long j13 = (i9 & 128) == 0 ? j9 : -1L;
        int i11 = (i9 & 256) != 0 ? -1 : i7;
        int i12 = (i9 & 512) == 0 ? i8 : -1;
        Long l9 = (i9 & 1024) != 0 ? null : l6;
        Long l10 = (i9 & 2048) != 0 ? null : l7;
        boolean z9 = z8;
        Long l11 = (i9 & 4096) != 0 ? null : l8;
        Integer num6 = (i9 & 8192) != 0 ? null : num;
        Integer num7 = (i9 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? null : num2;
        if ((i9 & 32768) != 0) {
            num4 = num6;
            z7 = z9;
            num5 = null;
        } else {
            num4 = num6;
            z7 = z9;
            num5 = num3;
        }
    }
}
