package jb;

import aa.k;
import ha.p;
import ha.q;
import ha.r;
import va.u;

/* loaded from: classes3.dex */
public final class e {

    /* renamed from: g, reason: collision with root package name */
    public static final a f29838g = new a(null);

    /* renamed from: a, reason: collision with root package name */
    public final boolean f29839a;

    /* renamed from: b, reason: collision with root package name */
    public final Integer f29840b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f29841c;

    /* renamed from: d, reason: collision with root package name */
    public final Integer f29842d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f29843e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f29844f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }

        public final e a(u uVar) {
            k.f(uVar, "responseHeaders");
            int size = uVar.size();
            boolean z10 = false;
            Integer num = null;
            boolean z11 = false;
            Integer num2 = null;
            boolean z12 = false;
            boolean z13 = false;
            for (int i10 = 0; i10 < size; i10++) {
                if (q.n(uVar.m(i10), "Sec-WebSocket-Extensions", true)) {
                    String q10 = uVar.q(i10);
                    int i11 = 0;
                    while (i11 < q10.length()) {
                        int o10 = wa.c.o(q10, ',', i11, 0, 4, null);
                        int m10 = wa.c.m(q10, ';', i11, o10);
                        String U = wa.c.U(q10, i11, m10);
                        int i12 = m10 + 1;
                        if (q.n(U, "permessage-deflate", true)) {
                            if (z10) {
                                z13 = true;
                            }
                            while (i12 < o10) {
                                int m11 = wa.c.m(q10, ';', i12, o10);
                                int m12 = wa.c.m(q10, '=', i12, m11);
                                String U2 = wa.c.U(q10, i12, m12);
                                String j02 = m12 < m11 ? r.j0(wa.c.U(q10, m12 + 1, m11), "\"") : null;
                                int i13 = m11 + 1;
                                if (q.n(U2, "client_max_window_bits", true)) {
                                    if (num != null) {
                                        z13 = true;
                                    }
                                    Integer h10 = j02 != null ? p.h(j02) : null;
                                    num = h10;
                                    if (h10 != null) {
                                        i12 = i13;
                                    }
                                    z13 = true;
                                    i12 = i13;
                                } else {
                                    if (q.n(U2, "client_no_context_takeover", true)) {
                                        if (z11) {
                                            z13 = true;
                                        }
                                        if (j02 != null) {
                                            z13 = true;
                                        }
                                        z11 = true;
                                    } else if (q.n(U2, "server_max_window_bits", true)) {
                                        if (num2 != null) {
                                            z13 = true;
                                        }
                                        Integer h11 = j02 != null ? p.h(j02) : null;
                                        num2 = h11;
                                        if (h11 != null) {
                                        }
                                        z13 = true;
                                    } else {
                                        if (q.n(U2, "server_no_context_takeover", true)) {
                                            if (z12) {
                                                z13 = true;
                                            }
                                            if (j02 != null) {
                                                z13 = true;
                                            }
                                            z12 = true;
                                        }
                                        z13 = true;
                                    }
                                    i12 = i13;
                                }
                            }
                            i11 = i12;
                            z10 = true;
                        } else {
                            i11 = i12;
                            z13 = true;
                        }
                    }
                }
            }
            return new e(z10, num, z11, num2, z12, z13);
        }
    }

    public e(boolean z10, Integer num, boolean z11, Integer num2, boolean z12, boolean z13) {
        this.f29839a = z10;
        this.f29840b = num;
        this.f29841c = z11;
        this.f29842d = num2;
        this.f29843e = z12;
        this.f29844f = z13;
    }

    public final boolean a(boolean z10) {
        return z10 ? this.f29841c : this.f29843e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f29839a == eVar.f29839a && k.a(this.f29840b, eVar.f29840b) && this.f29841c == eVar.f29841c && k.a(this.f29842d, eVar.f29842d) && this.f29843e == eVar.f29843e && this.f29844f == eVar.f29844f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r2v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v6, types: [boolean] */
    public int hashCode() {
        boolean z10 = this.f29839a;
        ?? r02 = z10;
        if (z10) {
            r02 = 1;
        }
        int i10 = r02 * 31;
        Integer num = this.f29840b;
        int hashCode = (i10 + (num != null ? num.hashCode() : 0)) * 31;
        ?? r22 = this.f29841c;
        int i11 = r22;
        if (r22 != 0) {
            i11 = 1;
        }
        int i12 = (hashCode + i11) * 31;
        Integer num2 = this.f29842d;
        int hashCode2 = (i12 + (num2 != null ? num2.hashCode() : 0)) * 31;
        ?? r23 = this.f29843e;
        int i13 = r23;
        if (r23 != 0) {
            i13 = 1;
        }
        int i14 = (hashCode2 + i13) * 31;
        boolean z11 = this.f29844f;
        return i14 + (z11 ? 1 : z11 ? 1 : 0);
    }

    public String toString() {
        return "WebSocketExtensions(perMessageDeflate=" + this.f29839a + ", clientMaxWindowBits=" + this.f29840b + ", clientNoContextTakeover=" + this.f29841c + ", serverMaxWindowBits=" + this.f29842d + ", serverNoContextTakeover=" + this.f29843e + ", unknownValues=" + this.f29844f + ")";
    }
}
