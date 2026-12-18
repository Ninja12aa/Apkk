package j$.time.format;

import java.util.Locale;

/* loaded from: classes2.dex */
public final class m implements f {

    /* renamed from: a, reason: collision with root package name */
    public final j$.time.temporal.q f12226a;

    /* renamed from: b, reason: collision with root package name */
    public final v f12227b;

    /* renamed from: c, reason: collision with root package name */
    public final b f12228c;

    /* renamed from: d, reason: collision with root package name */
    public volatile i f12229d;

    public m(j$.time.temporal.q qVar, v vVar, b bVar) {
        this.f12226a = qVar;
        this.f12227b = vVar;
        this.f12228c = bVar;
    }

    @Override // j$.time.format.f
    public final boolean h(p pVar, StringBuilder sb) {
        String a7;
        Long a8 = pVar.a(this.f12226a);
        if (a8 == null) {
            return false;
        }
        j$.time.chrono.m mVar = (j$.time.chrono.m) pVar.f12240a.k(j$.time.temporal.r.f12306b);
        if (mVar == null || mVar == j$.time.chrono.t.f12178c) {
            b bVar = this.f12228c;
            long longValue = a8.longValue();
            v vVar = this.f12227b;
            Locale locale = pVar.f12241b.f12201b;
            a7 = bVar.f12206a.a(longValue, vVar);
        } else {
            b bVar2 = this.f12228c;
            long longValue2 = a8.longValue();
            v vVar2 = this.f12227b;
            Locale locale2 = pVar.f12241b.f12201b;
            a7 = bVar2.f12206a.a(longValue2, vVar2);
        }
        if (a7 != null) {
            sb.append(a7);
            return true;
        }
        if (this.f12229d == null) {
            this.f12229d = new i(this.f12226a, 1, 19, u.NORMAL);
        }
        return this.f12229d.h(pVar, sb);
    }

    public final String toString() {
        v vVar = v.FULL;
        j$.time.temporal.q qVar = this.f12226a;
        v vVar2 = this.f12227b;
        if (vVar2 == vVar) {
            return "Text(" + qVar + ")";
        }
        return "Text(" + qVar + "," + vVar2 + ")";
    }
}
