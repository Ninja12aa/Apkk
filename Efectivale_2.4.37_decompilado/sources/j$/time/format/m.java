package j$.time.format;

import java.util.Locale;

/* loaded from: classes2.dex */
public final class m implements f {

    /* renamed from: a, reason: collision with root package name */
    public final j$.time.temporal.q f12229a;

    /* renamed from: b, reason: collision with root package name */
    public final v f12230b;

    /* renamed from: c, reason: collision with root package name */
    public final b f12231c;

    /* renamed from: d, reason: collision with root package name */
    public volatile i f12232d;

    public m(j$.time.temporal.q qVar, v vVar, b bVar) {
        this.f12229a = qVar;
        this.f12230b = vVar;
        this.f12231c = bVar;
    }

    @Override // j$.time.format.f
    public final boolean h(p pVar, StringBuilder sb) {
        String a7;
        Long a8 = pVar.a(this.f12229a);
        if (a8 == null) {
            return false;
        }
        j$.time.chrono.m mVar = (j$.time.chrono.m) pVar.f12243a.k(j$.time.temporal.r.f12309b);
        if (mVar == null || mVar == j$.time.chrono.t.f12181c) {
            b bVar = this.f12231c;
            long longValue = a8.longValue();
            v vVar = this.f12230b;
            Locale locale = pVar.f12244b.f12204b;
            a7 = bVar.f12209a.a(longValue, vVar);
        } else {
            b bVar2 = this.f12231c;
            long longValue2 = a8.longValue();
            v vVar2 = this.f12230b;
            Locale locale2 = pVar.f12244b.f12204b;
            a7 = bVar2.f12209a.a(longValue2, vVar2);
        }
        if (a7 != null) {
            sb.append(a7);
            return true;
        }
        if (this.f12232d == null) {
            this.f12232d = new i(this.f12229a, 1, 19, u.NORMAL);
        }
        return this.f12232d.h(pVar, sb);
    }

    public final String toString() {
        v vVar = v.FULL;
        j$.time.temporal.q qVar = this.f12229a;
        v vVar2 = this.f12230b;
        if (vVar2 == vVar) {
            return "Text(" + qVar + ")";
        }
        return "Text(" + qVar + "," + vVar2 + ")";
    }
}
