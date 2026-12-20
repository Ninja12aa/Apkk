package va;

import com.fasterxml.jackson.core.JsonFactory;
import com.google.android.gms.common.api.Api;
import com.google.common.net.HttpHeaders;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f34903a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f34904b;

    /* renamed from: c, reason: collision with root package name */
    private final int f34905c;

    /* renamed from: d, reason: collision with root package name */
    private final int f34906d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f34907e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f34908f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f34909g;

    /* renamed from: h, reason: collision with root package name */
    private final int f34910h;

    /* renamed from: i, reason: collision with root package name */
    private final int f34911i;

    /* renamed from: j, reason: collision with root package name */
    private final boolean f34912j;

    /* renamed from: k, reason: collision with root package name */
    private final boolean f34913k;

    /* renamed from: l, reason: collision with root package name */
    private final boolean f34914l;

    /* renamed from: m, reason: collision with root package name */
    private String f34915m;

    /* renamed from: p, reason: collision with root package name */
    public static final b f34902p = new b(null);

    /* renamed from: n, reason: collision with root package name */
    public static final d f34900n = new a().d().a();

    /* renamed from: o, reason: collision with root package name */
    public static final d f34901o = new a().f().c(Api.BaseClientBuilder.API_PRIORITY_OTHER, TimeUnit.SECONDS).a();

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private boolean f34916a;

        /* renamed from: b, reason: collision with root package name */
        private boolean f34917b;

        /* renamed from: c, reason: collision with root package name */
        private int f34918c = -1;

        /* renamed from: d, reason: collision with root package name */
        private int f34919d = -1;

        /* renamed from: e, reason: collision with root package name */
        private int f34920e = -1;

        /* renamed from: f, reason: collision with root package name */
        private boolean f34921f;

        /* renamed from: g, reason: collision with root package name */
        private boolean f34922g;

        /* renamed from: h, reason: collision with root package name */
        private boolean f34923h;

        private final int b(long j10) {
            return j10 > ((long) Api.BaseClientBuilder.API_PRIORITY_OTHER) ? Api.BaseClientBuilder.API_PRIORITY_OTHER : (int) j10;
        }

        public final d a() {
            return new d(this.f34916a, this.f34917b, this.f34918c, -1, false, false, false, this.f34919d, this.f34920e, this.f34921f, this.f34922g, this.f34923h, null, null);
        }

        public final a c(int i10, TimeUnit timeUnit) {
            aa.k.f(timeUnit, "timeUnit");
            if (i10 >= 0) {
                this.f34919d = b(timeUnit.toSeconds(i10));
                return this;
            }
            throw new IllegalArgumentException(("maxStale < 0: " + i10).toString());
        }

        public final a d() {
            this.f34916a = true;
            return this;
        }

        public final a e() {
            this.f34917b = true;
            return this;
        }

        public final a f() {
            this.f34921f = true;
            return this;
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(aa.g gVar) {
            this();
        }

        private final int a(String str, String str2, int i10) {
            boolean F;
            int length = str.length();
            while (i10 < length) {
                F = ha.r.F(str2, str.charAt(i10), false, 2, null);
                if (F) {
                    return i10;
                }
                i10++;
            }
            return str.length();
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x004b  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x00de  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x00e2  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final d b(u uVar) {
            int i10;
            int i11;
            CharSequence G0;
            boolean z10;
            int i12;
            String str;
            CharSequence G02;
            u uVar2 = uVar;
            aa.k.f(uVar2, "headers");
            int size = uVar.size();
            boolean z11 = true;
            int i13 = 0;
            boolean z12 = true;
            String str2 = null;
            boolean z13 = false;
            boolean z14 = false;
            int i14 = -1;
            int i15 = -1;
            boolean z15 = false;
            boolean z16 = false;
            boolean z17 = false;
            int i16 = -1;
            int i17 = -1;
            boolean z18 = false;
            boolean z19 = false;
            boolean z20 = false;
            while (i13 < size) {
                String m10 = uVar2.m(i13);
                String q10 = uVar2.q(i13);
                if (ha.q.n(m10, HttpHeaders.CACHE_CONTROL, z11)) {
                    if (str2 == null) {
                        str2 = q10;
                        i11 = 0;
                        while (i11 < q10.length()) {
                            int a10 = a(q10, "=,;", i11);
                            String substring = q10.substring(i11, a10);
                            aa.k.e(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                            if (substring == null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
                            }
                            G0 = ha.r.G0(substring);
                            String obj = G0.toString();
                            int i18 = size;
                            if (a10 != q10.length()) {
                                z10 = z12;
                                if (q10.charAt(a10) != ',' && q10.charAt(a10) != ';') {
                                    int A = wa.c.A(q10, a10 + 1);
                                    if (A >= q10.length() || q10.charAt(A) != '\"') {
                                        i12 = a(q10, ",;", A);
                                        String substring2 = q10.substring(A, i12);
                                        aa.k.e(substring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                                        if (substring2 == null) {
                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
                                        }
                                        G02 = ha.r.G0(substring2);
                                        str = G02.toString();
                                    } else {
                                        int i19 = A + 1;
                                        int Q = ha.r.Q(q10, JsonFactory.DEFAULT_QUOTE_CHAR, i19, false, 4, null);
                                        str = q10.substring(i19, Q);
                                        aa.k.e(str, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                                        i12 = Q + 1;
                                    }
                                    z11 = true;
                                    if (!ha.q.n("no-cache", obj, true)) {
                                        z13 = true;
                                    } else if (ha.q.n("no-store", obj, true)) {
                                        z14 = true;
                                    } else if (ha.q.n("max-age", obj, true)) {
                                        i14 = wa.c.T(str, -1);
                                    } else if (ha.q.n("s-maxage", obj, true)) {
                                        i15 = wa.c.T(str, -1);
                                    } else if (ha.q.n("private", obj, true)) {
                                        z15 = true;
                                    } else if (ha.q.n("public", obj, true)) {
                                        z16 = true;
                                    } else if (ha.q.n("must-revalidate", obj, true)) {
                                        z17 = true;
                                    } else if (ha.q.n("max-stale", obj, true)) {
                                        i16 = wa.c.T(str, Api.BaseClientBuilder.API_PRIORITY_OTHER);
                                    } else if (ha.q.n("min-fresh", obj, true)) {
                                        i17 = wa.c.T(str, -1);
                                    } else if (ha.q.n("only-if-cached", obj, true)) {
                                        z18 = true;
                                    } else if (ha.q.n("no-transform", obj, true)) {
                                        z19 = true;
                                    } else if (ha.q.n("immutable", obj, true)) {
                                        z20 = true;
                                    }
                                    i11 = i12;
                                    size = i18;
                                    z12 = z10;
                                }
                            } else {
                                z10 = z12;
                            }
                            i12 = a10 + 1;
                            str = null;
                            z11 = true;
                            if (!ha.q.n("no-cache", obj, true)) {
                            }
                            i11 = i12;
                            size = i18;
                            z12 = z10;
                        }
                        i10 = size;
                        i13++;
                        uVar2 = uVar;
                        size = i10;
                    }
                } else if (!ha.q.n(m10, HttpHeaders.PRAGMA, z11)) {
                    i10 = size;
                    i13++;
                    uVar2 = uVar;
                    size = i10;
                }
                z12 = false;
                i11 = 0;
                while (i11 < q10.length()) {
                }
                i10 = size;
                i13++;
                uVar2 = uVar;
                size = i10;
            }
            return new d(z13, z14, i14, i15, z15, z16, z17, i16, i17, z18, z19, z20, !z12 ? null : str2, null);
        }
    }

    private d(boolean z10, boolean z11, int i10, int i11, boolean z12, boolean z13, boolean z14, int i12, int i13, boolean z15, boolean z16, boolean z17, String str) {
        this.f34903a = z10;
        this.f34904b = z11;
        this.f34905c = i10;
        this.f34906d = i11;
        this.f34907e = z12;
        this.f34908f = z13;
        this.f34909g = z14;
        this.f34910h = i12;
        this.f34911i = i13;
        this.f34912j = z15;
        this.f34913k = z16;
        this.f34914l = z17;
        this.f34915m = str;
    }

    public final boolean a() {
        return this.f34907e;
    }

    public final boolean b() {
        return this.f34908f;
    }

    public final int c() {
        return this.f34905c;
    }

    public final int d() {
        return this.f34910h;
    }

    public final int e() {
        return this.f34911i;
    }

    public final boolean f() {
        return this.f34909g;
    }

    public final boolean g() {
        return this.f34903a;
    }

    public final boolean h() {
        return this.f34904b;
    }

    public final boolean i() {
        return this.f34912j;
    }

    public String toString() {
        String str = this.f34915m;
        if (str != null) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f34903a) {
            sb2.append("no-cache, ");
        }
        if (this.f34904b) {
            sb2.append("no-store, ");
        }
        if (this.f34905c != -1) {
            sb2.append("max-age=");
            sb2.append(this.f34905c);
            sb2.append(", ");
        }
        if (this.f34906d != -1) {
            sb2.append("s-maxage=");
            sb2.append(this.f34906d);
            sb2.append(", ");
        }
        if (this.f34907e) {
            sb2.append("private, ");
        }
        if (this.f34908f) {
            sb2.append("public, ");
        }
        if (this.f34909g) {
            sb2.append("must-revalidate, ");
        }
        if (this.f34910h != -1) {
            sb2.append("max-stale=");
            sb2.append(this.f34910h);
            sb2.append(", ");
        }
        if (this.f34911i != -1) {
            sb2.append("min-fresh=");
            sb2.append(this.f34911i);
            sb2.append(", ");
        }
        if (this.f34912j) {
            sb2.append("only-if-cached, ");
        }
        if (this.f34913k) {
            sb2.append("no-transform, ");
        }
        if (this.f34914l) {
            sb2.append("immutable, ");
        }
        if (sb2.length() == 0) {
            return "";
        }
        sb2.delete(sb2.length() - 2, sb2.length());
        String sb3 = sb2.toString();
        aa.k.e(sb3, "StringBuilder().apply(builderAction).toString()");
        this.f34915m = sb3;
        return sb3;
    }

    public /* synthetic */ d(boolean z10, boolean z11, int i10, int i11, boolean z12, boolean z13, boolean z14, int i12, int i13, boolean z15, boolean z16, boolean z17, String str, aa.g gVar) {
        this(z10, z11, i10, i11, z12, z13, z14, i12, i13, z15, z16, z17, str);
    }
}
