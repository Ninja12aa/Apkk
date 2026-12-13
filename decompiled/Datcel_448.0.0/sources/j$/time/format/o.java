package j$.time.format;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes2.dex */
final class o implements f {

    /* renamed from: a, reason: collision with root package name */
    private final j$.time.temporal.a f13128a;

    /* renamed from: b, reason: collision with root package name */
    private final A f13129b;

    /* renamed from: c, reason: collision with root package name */
    private final b f13130c;

    /* renamed from: d, reason: collision with root package name */
    private volatile i f13131d;

    o(j$.time.temporal.a aVar, A a2, b bVar) {
        this.f13128a = aVar;
        this.f13129b = a2;
        this.f13130c = bVar;
    }

    @Override // j$.time.format.f
    public final boolean q(t tVar, StringBuilder sb) {
        String a2;
        Long e9 = tVar.e(this.f13128a);
        if (e9 == null) {
            return false;
        }
        j$.time.chrono.l lVar = (j$.time.chrono.l) tVar.d().a(j$.time.temporal.q.a());
        if (lVar == null || lVar == j$.time.chrono.s.f13071d) {
            long longValue = e9.longValue();
            A a4 = this.f13129b;
            tVar.c();
            a2 = this.f13130c.f13100a.a(longValue, a4);
        } else {
            long longValue2 = e9.longValue();
            A a6 = this.f13129b;
            tVar.c();
            a2 = this.f13130c.f13100a.a(longValue2, a6);
        }
        if (a2 != null) {
            sb.append(a2);
            return true;
        }
        if (this.f13131d == null) {
            this.f13131d = new i(this.f13128a, 1, 19, z.NORMAL);
        }
        return this.f13131d.q(tVar, sb);
    }

    @Override // j$.time.format.f
    public final int s(q qVar, CharSequence charSequence, int i9) {
        Iterator b9;
        int length = charSequence.length();
        if (i9 < 0 || i9 > length) {
            throw new IndexOutOfBoundsException();
        }
        A a2 = qVar.k() ? this.f13129b : null;
        j$.time.chrono.l g2 = qVar.g();
        b bVar = this.f13130c;
        j$.time.temporal.a aVar = this.f13128a;
        if (g2 == null || g2 == j$.time.chrono.s.f13071d) {
            qVar.h();
            b9 = bVar.f13100a.b(a2);
        } else {
            qVar.h();
            b9 = bVar.f13100a.b(a2);
        }
        Iterator it = b9;
        if (it != null) {
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                String str = (String) entry.getKey();
                if (qVar.r(str, 0, charSequence, i9, str.length())) {
                    return qVar.n(this.f13128a, ((Long) entry.getValue()).longValue(), i9, str.length() + i9);
                }
            }
            if (aVar == j$.time.temporal.a.ERA && !qVar.k()) {
                Iterator it2 = g2.D().iterator();
                while (it2.hasNext()) {
                    String obj = ((j$.time.chrono.m) it2.next()).toString();
                    if (qVar.r(obj, 0, charSequence, i9, obj.length())) {
                        return qVar.n(this.f13128a, r7.q(), i9, obj.length() + i9);
                    }
                }
            }
            if (qVar.k()) {
                return ~i9;
            }
        }
        if (this.f13131d == null) {
            this.f13131d = new i(this.f13128a, 1, 19, z.NORMAL);
        }
        return this.f13131d.s(qVar, charSequence, i9);
    }

    public final String toString() {
        A a2 = A.FULL;
        j$.time.temporal.a aVar = this.f13128a;
        A a4 = this.f13129b;
        if (a4 == a2) {
            return "Text(" + aVar + ")";
        }
        return "Text(" + aVar + "," + a4 + ")";
    }
}
