package j$.time.format;

import j$.time.ZoneId;
import j$.time.temporal.TemporalAccessor;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Objects;

/* loaded from: classes2.dex */
final class q {

    /* renamed from: a, reason: collision with root package name */
    private DateTimeFormatter f13138a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f13139b = true;

    /* renamed from: c, reason: collision with root package name */
    private boolean f13140c = true;

    /* renamed from: d, reason: collision with root package name */
    private final ArrayList f13141d;

    q(DateTimeFormatter dateTimeFormatter) {
        ArrayList arrayList = new ArrayList();
        this.f13141d = arrayList;
        this.f13138a = dateTimeFormatter;
        arrayList.add(new x());
    }

    final q c() {
        q qVar = new q(this.f13138a);
        qVar.f13139b = this.f13139b;
        qVar.f13140c = this.f13140c;
        return qVar;
    }

    final Locale h() {
        return this.f13138a.c();
    }

    final w f() {
        return this.f13138a.b();
    }

    final j$.time.chrono.l g() {
        j$.time.chrono.l lVar = d().f13154c;
        if (lVar != null) {
            return lVar;
        }
        j$.time.chrono.l a2 = this.f13138a.a();
        return a2 == null ? j$.time.chrono.s.f13071d : a2;
    }

    final boolean a(char c3, char c9) {
        if (this.f13139b) {
            return c3 == c9;
        }
        return b(c3, c9);
    }

    final boolean j() {
        return this.f13139b;
    }

    final void l(boolean z8) {
        this.f13139b = z8;
    }

    final boolean r(CharSequence charSequence, int i9, CharSequence charSequence2, int i10, int i11) {
        if (i9 + i11 <= charSequence.length() && i10 + i11 <= charSequence2.length()) {
            if (this.f13139b) {
                for (int i12 = 0; i12 < i11; i12++) {
                    if (charSequence.charAt(i9 + i12) == charSequence2.charAt(i10 + i12)) {
                    }
                }
                return true;
            }
            for (int i13 = 0; i13 < i11; i13++) {
                char charAt = charSequence.charAt(i9 + i13);
                char charAt2 = charSequence2.charAt(i10 + i13);
                if (charAt == charAt2 || Character.toUpperCase(charAt) == Character.toUpperCase(charAt2) || Character.toLowerCase(charAt) == Character.toLowerCase(charAt2)) {
                }
            }
            return true;
        }
        return false;
    }

    static boolean b(char c3, char c9) {
        return c3 == c9 || Character.toUpperCase(c3) == Character.toUpperCase(c9) || Character.toLowerCase(c3) == Character.toLowerCase(c9);
    }

    final boolean k() {
        return this.f13140c;
    }

    final void p(boolean z8) {
        this.f13140c = z8;
    }

    final void q() {
        ArrayList arrayList = this.f13141d;
        x d4 = d();
        d4.getClass();
        x xVar = new x();
        xVar.f13152a.putAll(d4.f13152a);
        xVar.f13153b = d4.f13153b;
        xVar.f13154c = d4.f13154c;
        xVar.f13155d = d4.f13155d;
        arrayList.add(xVar);
    }

    final void e(boolean z8) {
        ArrayList arrayList = this.f13141d;
        if (z8) {
            arrayList.remove(arrayList.size() - 2);
        } else {
            arrayList.remove(arrayList.size() - 1);
        }
    }

    private x d() {
        return (x) this.f13141d.get(r0.size() - 1);
    }

    final TemporalAccessor s(y yVar) {
        x d4 = d();
        d4.f13154c = g();
        ZoneId zoneId = d4.f13153b;
        if (zoneId == null) {
            this.f13138a.getClass();
            zoneId = null;
        }
        d4.f13153b = zoneId;
        d4.s(yVar);
        return d4;
    }

    final Long i(j$.time.temporal.a aVar) {
        return (Long) d().f13152a.get(aVar);
    }

    final int n(j$.time.temporal.p pVar, long j9, int i9, int i10) {
        Objects.requireNonNull(pVar, "field");
        Long l = (Long) d().f13152a.put(pVar, Long.valueOf(j9));
        return (l == null || l.longValue() == j9) ? i10 : ~i9;
    }

    final void m(ZoneId zoneId) {
        Objects.requireNonNull(zoneId, "zone");
        d().f13153b = zoneId;
    }

    final void o() {
        d().f13155d = true;
    }

    public final String toString() {
        return d().toString();
    }
}
