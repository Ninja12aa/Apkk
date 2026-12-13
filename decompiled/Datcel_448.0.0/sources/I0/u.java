package I0;

import B2.v;
import C0.C0010c;
import a1.I;
import android.text.TextUtils;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p7.C1073K;
import v0.AbstractC1341D;
import v0.C1342E;
import v0.C1371n;
import y0.AbstractC1527v;
import y0.C1521p;
import y0.C1526u;

/* loaded from: classes.dex */
public final class u implements a1.q {

    /* renamed from: i, reason: collision with root package name */
    public static final Pattern f3192i = Pattern.compile("LOCAL:([^,]+)");

    /* renamed from: j, reason: collision with root package name */
    public static final Pattern f3193j = Pattern.compile("MPEGTS:(-?\\d+)");

    /* renamed from: a, reason: collision with root package name */
    public final String f3194a;

    /* renamed from: b, reason: collision with root package name */
    public final C1526u f3195b;

    /* renamed from: d, reason: collision with root package name */
    public final C1073K f3197d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f3198e;

    /* renamed from: f, reason: collision with root package name */
    public a1.s f3199f;

    /* renamed from: h, reason: collision with root package name */
    public int f3201h;

    /* renamed from: c, reason: collision with root package name */
    public final C1521p f3196c = new C1521p();

    /* renamed from: g, reason: collision with root package name */
    public byte[] f3200g = new byte[1024];

    public u(String str, C1526u c1526u, C1073K c1073k, boolean z8) {
        this.f3194a = str;
        this.f3195b = c1526u;
        this.f3197d = c1073k;
        this.f3198e = z8;
    }

    @Override // a1.q
    public final void a(long j9, long j10) {
        throw new IllegalStateException();
    }

    public final I b(long j9) {
        I w9 = this.f3199f.w(0, 3);
        C1371n c1371n = new C1371n();
        c1371n.m = AbstractC1341D.n("text/vtt");
        c1371n.f16923d = this.f3194a;
        c1371n.f16935r = j9;
        v.p(c1371n, w9);
        this.f3199f.j();
        return w9;
    }

    @Override // a1.q
    public final int d(a1.r rVar, a1.u uVar) {
        String l;
        this.f3199f.getClass();
        int i9 = (int) ((a1.n) rVar).f8367c;
        int i10 = this.f3201h;
        byte[] bArr = this.f3200g;
        if (i10 == bArr.length) {
            this.f3200g = Arrays.copyOf(bArr, ((i9 != -1 ? i9 : bArr.length) * 3) / 2);
        }
        byte[] bArr2 = this.f3200g;
        int i11 = this.f3201h;
        int read = ((a1.n) rVar).read(bArr2, i11, bArr2.length - i11);
        if (read != -1) {
            int i12 = this.f3201h + read;
            this.f3201h = i12;
            if (i9 == -1 || i12 != i9) {
                return 0;
            }
        }
        C1521p c1521p = new C1521p(this.f3200g);
        G1.i.d(c1521p);
        String l8 = c1521p.l(StandardCharsets.UTF_8);
        long j9 = 0;
        long j10 = 0;
        while (true) {
            Matcher matcher = null;
            if (TextUtils.isEmpty(l8)) {
                while (true) {
                    String l9 = c1521p.l(StandardCharsets.UTF_8);
                    if (l9 == null) {
                        break;
                    }
                    if (G1.i.f2426a.matcher(l9).matches()) {
                        do {
                            l = c1521p.l(StandardCharsets.UTF_8);
                            if (l != null) {
                            }
                        } while (!l.isEmpty());
                    } else {
                        Matcher matcher2 = G1.h.f2422a.matcher(l9);
                        if (matcher2.matches()) {
                            matcher = matcher2;
                            break;
                        }
                    }
                }
                if (matcher == null) {
                    b(0L);
                    return -1;
                }
                String group = matcher.group(1);
                group.getClass();
                long c3 = G1.i.c(group);
                String str = AbstractC1527v.f17731a;
                long b9 = this.f3195b.b(AbstractC1527v.U((j9 + c3) - j10, 90000L, 1000000L, RoundingMode.DOWN) % 8589934592L);
                I b10 = b(b9 - c3);
                byte[] bArr3 = this.f3200g;
                int i13 = this.f3201h;
                C1521p c1521p2 = this.f3196c;
                c1521p2.H(bArr3, i13);
                b10.d(c1521p2, this.f3201h, 0);
                b10.b(b9, 1, this.f3201h, 0, null);
                return -1;
            }
            if (l8.startsWith("X-TIMESTAMP-MAP")) {
                Matcher matcher3 = f3192i.matcher(l8);
                if (!matcher3.find()) {
                    throw C1342E.a(null, "X-TIMESTAMP-MAP doesn't contain local timestamp: ".concat(l8));
                }
                Matcher matcher4 = f3193j.matcher(l8);
                if (!matcher4.find()) {
                    throw C1342E.a(null, "X-TIMESTAMP-MAP doesn't contain media timestamp: ".concat(l8));
                }
                String group2 = matcher3.group(1);
                group2.getClass();
                j10 = G1.i.c(group2);
                String group3 = matcher4.group(1);
                group3.getClass();
                long parseLong = Long.parseLong(group3);
                String str2 = AbstractC1527v.f17731a;
                j9 = AbstractC1527v.U(parseLong, 1000000L, 90000L, RoundingMode.DOWN);
            }
            l8 = c1521p.l(StandardCharsets.UTF_8);
        }
    }

    @Override // a1.q
    public final boolean i(a1.r rVar) {
        a1.n nVar = (a1.n) rVar;
        nVar.t(this.f3200g, 0, 6, false);
        byte[] bArr = this.f3200g;
        C1521p c1521p = this.f3196c;
        c1521p.H(bArr, 6);
        if (G1.i.a(c1521p)) {
            return true;
        }
        nVar.t(this.f3200g, 6, 3, false);
        c1521p.H(this.f3200g, 9);
        return G1.i.a(c1521p);
    }

    @Override // a1.q
    public final void l(a1.s sVar) {
        if (this.f3198e) {
            sVar = new C0010c(sVar, this.f3197d);
        }
        this.f3199f = sVar;
        sVar.h(new a1.v(-9223372036854775807L));
    }

    @Override // a1.q
    public final void release() {
    }
}
