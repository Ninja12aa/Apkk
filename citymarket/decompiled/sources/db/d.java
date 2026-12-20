package db;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.api.client.http.HttpMethods;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import com.medallia.digital.mobilesdk.j3;
import com.medallia.digital.mobilesdk.o2;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kb.d0;
import kb.q;
import o9.w;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    private static final c[] f26231a;

    /* renamed from: b, reason: collision with root package name */
    private static final Map f26232b;

    /* renamed from: c, reason: collision with root package name */
    public static final d f26233c;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final List f26234a;

        /* renamed from: b, reason: collision with root package name */
        private final kb.h f26235b;

        /* renamed from: c, reason: collision with root package name */
        public c[] f26236c;

        /* renamed from: d, reason: collision with root package name */
        private int f26237d;

        /* renamed from: e, reason: collision with root package name */
        public int f26238e;

        /* renamed from: f, reason: collision with root package name */
        public int f26239f;

        /* renamed from: g, reason: collision with root package name */
        private final int f26240g;

        /* renamed from: h, reason: collision with root package name */
        private int f26241h;

        public a(d0 d0Var, int i10, int i11) {
            aa.k.f(d0Var, "source");
            this.f26240g = i10;
            this.f26241h = i11;
            this.f26234a = new ArrayList();
            this.f26235b = q.d(d0Var);
            this.f26236c = new c[8];
            this.f26237d = r2.length - 1;
        }

        private final void a() {
            int i10 = this.f26241h;
            int i11 = this.f26239f;
            if (i10 < i11) {
                if (i10 == 0) {
                    b();
                } else {
                    d(i11 - i10);
                }
            }
        }

        private final void b() {
            o9.j.j(this.f26236c, null, 0, 0, 6, null);
            this.f26237d = this.f26236c.length - 1;
            this.f26238e = 0;
            this.f26239f = 0;
        }

        private final int c(int i10) {
            return this.f26237d + 1 + i10;
        }

        private final int d(int i10) {
            int i11;
            int i12 = 0;
            if (i10 > 0) {
                int length = this.f26236c.length;
                while (true) {
                    length--;
                    i11 = this.f26237d;
                    if (length < i11 || i10 <= 0) {
                        break;
                    }
                    c cVar = this.f26236c[length];
                    aa.k.c(cVar);
                    int i13 = cVar.f26228a;
                    i10 -= i13;
                    this.f26239f -= i13;
                    this.f26238e--;
                    i12++;
                }
                c[] cVarArr = this.f26236c;
                System.arraycopy(cVarArr, i11 + 1, cVarArr, i11 + 1 + i12, this.f26238e);
                this.f26237d += i12;
            }
            return i12;
        }

        private final kb.i f(int i10) {
            c cVar;
            if (!h(i10)) {
                int c10 = c(i10 - d.f26233c.c().length);
                if (c10 >= 0) {
                    c[] cVarArr = this.f26236c;
                    if (c10 < cVarArr.length) {
                        cVar = cVarArr[c10];
                        aa.k.c(cVar);
                    }
                }
                throw new IOException("Header index too large " + (i10 + 1));
            }
            cVar = d.f26233c.c()[i10];
            return cVar.f26229b;
        }

        private final void g(int i10, c cVar) {
            this.f26234a.add(cVar);
            int i11 = cVar.f26228a;
            if (i10 != -1) {
                c cVar2 = this.f26236c[c(i10)];
                aa.k.c(cVar2);
                i11 -= cVar2.f26228a;
            }
            int i12 = this.f26241h;
            if (i11 > i12) {
                b();
                return;
            }
            int d10 = d((this.f26239f + i11) - i12);
            if (i10 == -1) {
                int i13 = this.f26238e + 1;
                c[] cVarArr = this.f26236c;
                if (i13 > cVarArr.length) {
                    c[] cVarArr2 = new c[cVarArr.length * 2];
                    System.arraycopy(cVarArr, 0, cVarArr2, cVarArr.length, cVarArr.length);
                    this.f26237d = this.f26236c.length - 1;
                    this.f26236c = cVarArr2;
                }
                int i14 = this.f26237d;
                this.f26237d = i14 - 1;
                this.f26236c[i14] = cVar;
                this.f26238e++;
            } else {
                this.f26236c[i10 + c(i10) + d10] = cVar;
            }
            this.f26239f += i11;
        }

        private final boolean h(int i10) {
            return i10 >= 0 && i10 <= d.f26233c.c().length - 1;
        }

        private final int i() {
            return wa.c.b(this.f26235b.readByte(), j3.f23711c);
        }

        private final void l(int i10) {
            if (h(i10)) {
                this.f26234a.add(d.f26233c.c()[i10]);
                return;
            }
            int c10 = c(i10 - d.f26233c.c().length);
            if (c10 >= 0) {
                c[] cVarArr = this.f26236c;
                if (c10 < cVarArr.length) {
                    List list = this.f26234a;
                    c cVar = cVarArr[c10];
                    aa.k.c(cVar);
                    list.add(cVar);
                    return;
                }
            }
            throw new IOException("Header index too large " + (i10 + 1));
        }

        private final void n(int i10) {
            g(-1, new c(f(i10), j()));
        }

        private final void o() {
            g(-1, new c(d.f26233c.a(j()), j()));
        }

        private final void p(int i10) {
            this.f26234a.add(new c(f(i10), j()));
        }

        private final void q() {
            this.f26234a.add(new c(d.f26233c.a(j()), j()));
        }

        public final List e() {
            List U = w.U(this.f26234a);
            this.f26234a.clear();
            return U;
        }

        public final kb.i j() {
            int i10 = i();
            boolean z10 = (i10 & 128) == 128;
            long m10 = m(i10, j3.f23712d);
            if (!z10) {
                return this.f26235b.x(m10);
            }
            kb.f fVar = new kb.f();
            k.f26421d.b(this.f26235b, m10, fVar);
            return fVar.u();
        }

        public final void k() {
            while (!this.f26235b.K()) {
                int b10 = wa.c.b(this.f26235b.readByte(), j3.f23711c);
                if (b10 == 128) {
                    throw new IOException("index == 0");
                }
                if ((b10 & 128) == 128) {
                    l(m(b10, j3.f23712d) - 1);
                } else if (b10 == 64) {
                    o();
                } else if ((b10 & 64) == 64) {
                    n(m(b10, 63) - 1);
                } else if ((b10 & 32) == 32) {
                    int m10 = m(b10, 31);
                    this.f26241h = m10;
                    if (m10 < 0 || m10 > this.f26240g) {
                        throw new IOException("Invalid dynamic table size update " + this.f26241h);
                    }
                    a();
                } else if (b10 == 16 || b10 == 0) {
                    q();
                } else {
                    p(m(b10, 15) - 1);
                }
            }
        }

        public final int m(int i10, int i11) {
            int i12 = i10 & i11;
            if (i12 < i11) {
                return i12;
            }
            int i13 = 0;
            while (true) {
                int i14 = i();
                if ((i14 & 128) == 0) {
                    return i11 + (i14 << i13);
                }
                i11 += (i14 & j3.f23712d) << i13;
                i13 += 7;
            }
        }

        public /* synthetic */ a(d0 d0Var, int i10, int i11, int i12, aa.g gVar) {
            this(d0Var, i10, (i12 & 4) != 0 ? i10 : i11);
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private int f26242a;

        /* renamed from: b, reason: collision with root package name */
        private boolean f26243b;

        /* renamed from: c, reason: collision with root package name */
        public int f26244c;

        /* renamed from: d, reason: collision with root package name */
        public c[] f26245d;

        /* renamed from: e, reason: collision with root package name */
        private int f26246e;

        /* renamed from: f, reason: collision with root package name */
        public int f26247f;

        /* renamed from: g, reason: collision with root package name */
        public int f26248g;

        /* renamed from: h, reason: collision with root package name */
        public int f26249h;

        /* renamed from: i, reason: collision with root package name */
        private final boolean f26250i;

        /* renamed from: j, reason: collision with root package name */
        private final kb.f f26251j;

        public b(int i10, boolean z10, kb.f fVar) {
            aa.k.f(fVar, "out");
            this.f26249h = i10;
            this.f26250i = z10;
            this.f26251j = fVar;
            this.f26242a = Api.BaseClientBuilder.API_PRIORITY_OTHER;
            this.f26244c = i10;
            this.f26245d = new c[8];
            this.f26246e = r2.length - 1;
        }

        private final void a() {
            int i10 = this.f26244c;
            int i11 = this.f26248g;
            if (i10 < i11) {
                if (i10 == 0) {
                    b();
                } else {
                    c(i11 - i10);
                }
            }
        }

        private final void b() {
            o9.j.j(this.f26245d, null, 0, 0, 6, null);
            this.f26246e = this.f26245d.length - 1;
            this.f26247f = 0;
            this.f26248g = 0;
        }

        private final int c(int i10) {
            int i11;
            int i12 = 0;
            if (i10 > 0) {
                int length = this.f26245d.length;
                while (true) {
                    length--;
                    i11 = this.f26246e;
                    if (length < i11 || i10 <= 0) {
                        break;
                    }
                    c cVar = this.f26245d[length];
                    aa.k.c(cVar);
                    i10 -= cVar.f26228a;
                    int i13 = this.f26248g;
                    c cVar2 = this.f26245d[length];
                    aa.k.c(cVar2);
                    this.f26248g = i13 - cVar2.f26228a;
                    this.f26247f--;
                    i12++;
                }
                c[] cVarArr = this.f26245d;
                System.arraycopy(cVarArr, i11 + 1, cVarArr, i11 + 1 + i12, this.f26247f);
                c[] cVarArr2 = this.f26245d;
                int i14 = this.f26246e;
                Arrays.fill(cVarArr2, i14 + 1, i14 + 1 + i12, (Object) null);
                this.f26246e += i12;
            }
            return i12;
        }

        private final void d(c cVar) {
            int i10 = cVar.f26228a;
            int i11 = this.f26244c;
            if (i10 > i11) {
                b();
                return;
            }
            c((this.f26248g + i10) - i11);
            int i12 = this.f26247f + 1;
            c[] cVarArr = this.f26245d;
            if (i12 > cVarArr.length) {
                c[] cVarArr2 = new c[cVarArr.length * 2];
                System.arraycopy(cVarArr, 0, cVarArr2, cVarArr.length, cVarArr.length);
                this.f26246e = this.f26245d.length - 1;
                this.f26245d = cVarArr2;
            }
            int i13 = this.f26246e;
            this.f26246e = i13 - 1;
            this.f26245d[i13] = cVar;
            this.f26247f++;
            this.f26248g += i10;
        }

        public final void e(int i10) {
            this.f26249h = i10;
            int min = Math.min(i10, 16384);
            int i11 = this.f26244c;
            if (i11 == min) {
                return;
            }
            if (min < i11) {
                this.f26242a = Math.min(this.f26242a, min);
            }
            this.f26243b = true;
            this.f26244c = min;
            a();
        }

        public final void f(kb.i iVar) {
            int t10;
            int i10;
            aa.k.f(iVar, "data");
            if (this.f26250i) {
                k kVar = k.f26421d;
                if (kVar.d(iVar) < iVar.t()) {
                    kb.f fVar = new kb.f();
                    kVar.c(iVar, fVar);
                    iVar = fVar.u();
                    t10 = iVar.t();
                    i10 = 128;
                    h(t10, j3.f23712d, i10);
                    this.f26251j.q0(iVar);
                }
            }
            t10 = iVar.t();
            i10 = 0;
            h(t10, j3.f23712d, i10);
            this.f26251j.q0(iVar);
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x007e  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x00c4  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x00cc  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void g(List list) {
            int i10;
            int i11;
            aa.k.f(list, "headerBlock");
            if (this.f26243b) {
                int i12 = this.f26242a;
                if (i12 < this.f26244c) {
                    h(i12, 31, 32);
                }
                this.f26243b = false;
                this.f26242a = Api.BaseClientBuilder.API_PRIORITY_OTHER;
                h(this.f26244c, 31, 32);
            }
            int size = list.size();
            for (int i13 = 0; i13 < size; i13++) {
                c cVar = (c) list.get(i13);
                kb.i y10 = cVar.f26229b.y();
                kb.i iVar = cVar.f26230c;
                d dVar = d.f26233c;
                Integer num = (Integer) dVar.b().get(y10);
                if (num != null) {
                    int intValue = num.intValue();
                    i11 = intValue + 1;
                    if (2 <= i11 && 7 >= i11) {
                        if (aa.k.a(dVar.c()[intValue].f26230c, iVar)) {
                            i10 = i11;
                        } else if (aa.k.a(dVar.c()[i11].f26230c, iVar)) {
                            i10 = i11;
                            i11 = intValue + 2;
                        }
                        if (i11 == -1) {
                            int i14 = this.f26246e + 1;
                            int length = this.f26245d.length;
                            while (true) {
                                if (i14 >= length) {
                                    break;
                                }
                                c cVar2 = this.f26245d[i14];
                                aa.k.c(cVar2);
                                if (aa.k.a(cVar2.f26229b, y10)) {
                                    c cVar3 = this.f26245d[i14];
                                    aa.k.c(cVar3);
                                    if (aa.k.a(cVar3.f26230c, iVar)) {
                                        i11 = d.f26233c.c().length + (i14 - this.f26246e);
                                        break;
                                    } else if (i10 == -1) {
                                        i10 = (i14 - this.f26246e) + d.f26233c.c().length;
                                    }
                                }
                                i14++;
                            }
                        }
                        if (i11 == -1) {
                            h(i11, j3.f23712d, 128);
                        } else {
                            if (i10 == -1) {
                                this.f26251j.writeByte(64);
                                f(y10);
                            } else if (y10.x(c.f26221d) && (!aa.k.a(c.f26226i, y10))) {
                                h(i10, 15, 0);
                                f(iVar);
                            } else {
                                h(i10, 63, 64);
                            }
                            f(iVar);
                            d(cVar);
                        }
                    }
                    i10 = i11;
                } else {
                    i10 = -1;
                }
                i11 = -1;
                if (i11 == -1) {
                }
                if (i11 == -1) {
                }
            }
        }

        public final void h(int i10, int i11, int i12) {
            int i13;
            kb.f fVar;
            if (i10 < i11) {
                fVar = this.f26251j;
                i13 = i10 | i12;
            } else {
                this.f26251j.writeByte(i12 | i11);
                i13 = i10 - i11;
                while (i13 >= 128) {
                    this.f26251j.writeByte(128 | (i13 & j3.f23712d));
                    i13 >>>= 7;
                }
                fVar = this.f26251j;
            }
            fVar.writeByte(i13);
        }

        public /* synthetic */ b(int i10, boolean z10, kb.f fVar, int i11, aa.g gVar) {
            this((i11 & 1) != 0 ? 4096 : i10, (i11 & 2) != 0 ? true : z10, fVar);
        }
    }

    static {
        d dVar = new d();
        f26233c = dVar;
        kb.i iVar = c.f26223f;
        kb.i iVar2 = c.f26224g;
        kb.i iVar3 = c.f26225h;
        kb.i iVar4 = c.f26222e;
        f26231a = new c[]{new c(c.f26226i, ""), new c(iVar, HttpMethods.GET), new c(iVar, HttpMethods.POST), new c(iVar2, o2.f23978c), new c(iVar2, "/index.html"), new c(iVar3, "http"), new c(iVar3, "https"), new c(iVar4, "200"), new c(iVar4, "204"), new c(iVar4, "206"), new c(iVar4, "304"), new c(iVar4, "400"), new c(iVar4, "404"), new c(iVar4, "500"), new c("accept-charset", ""), new c("accept-encoding", "gzip, deflate"), new c("accept-language", ""), new c("accept-ranges", ""), new c("accept", ""), new c("access-control-allow-origin", ""), new c("age", ""), new c("allow", ""), new c("authorization", ""), new c("cache-control", ""), new c("content-disposition", ""), new c("content-encoding", ""), new c("content-language", ""), new c("content-length", ""), new c("content-location", ""), new c("content-range", ""), new c("content-type", ""), new c("cookie", ""), new c("date", ""), new c("etag", ""), new c("expect", ""), new c("expires", ""), new c(Constants.MessagePayloadKeys.FROM, ""), new c("host", ""), new c("if-match", ""), new c("if-modified-since", ""), new c("if-none-match", ""), new c("if-range", ""), new c("if-unmodified-since", ""), new c("last-modified", ""), new c("link", ""), new c(FirebaseAnalytics.Param.LOCATION, ""), new c("max-forwards", ""), new c("proxy-authenticate", ""), new c("proxy-authorization", ""), new c("range", ""), new c("referer", ""), new c("refresh", ""), new c("retry-after", ""), new c("server", ""), new c("set-cookie", ""), new c("strict-transport-security", ""), new c("transfer-encoding", ""), new c("user-agent", ""), new c("vary", ""), new c("via", ""), new c("www-authenticate", "")};
        f26232b = dVar.d();
    }

    private d() {
    }

    private final Map d() {
        c[] cVarArr = f26231a;
        LinkedHashMap linkedHashMap = new LinkedHashMap(cVarArr.length);
        int length = cVarArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            c[] cVarArr2 = f26231a;
            if (!linkedHashMap.containsKey(cVarArr2[i10].f26229b)) {
                linkedHashMap.put(cVarArr2[i10].f26229b, Integer.valueOf(i10));
            }
        }
        Map unmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        aa.k.e(unmodifiableMap, "Collections.unmodifiableMap(result)");
        return unmodifiableMap;
    }

    public final kb.i a(kb.i iVar) {
        aa.k.f(iVar, AppMeasurementSdk.ConditionalUserProperty.NAME);
        int t10 = iVar.t();
        for (int i10 = 0; i10 < t10; i10++) {
            byte b10 = (byte) 65;
            byte b11 = (byte) 90;
            byte e10 = iVar.e(i10);
            if (b10 <= e10 && b11 >= e10) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: " + iVar.z());
            }
        }
        return iVar;
    }

    public final Map b() {
        return f26232b;
    }

    public final c[] c() {
        return f26231a;
    }
}
