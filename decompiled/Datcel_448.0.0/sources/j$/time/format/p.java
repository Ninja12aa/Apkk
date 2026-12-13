package j$.time.format;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class p {

    /* renamed from: f, reason: collision with root package name */
    private static final C0846a f13132f = new C0846a();

    /* renamed from: a, reason: collision with root package name */
    private p f13133a;

    /* renamed from: b, reason: collision with root package name */
    private final p f13134b;

    /* renamed from: c, reason: collision with root package name */
    private final ArrayList f13135c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f13136d;

    /* renamed from: e, reason: collision with root package name */
    private int f13137e;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put('G', j$.time.temporal.a.ERA);
        hashMap.put('y', j$.time.temporal.a.YEAR_OF_ERA);
        hashMap.put('u', j$.time.temporal.a.YEAR);
        j$.time.temporal.p pVar = j$.time.temporal.i.f13206a;
        hashMap.put('Q', pVar);
        hashMap.put('q', pVar);
        j$.time.temporal.a aVar = j$.time.temporal.a.MONTH_OF_YEAR;
        hashMap.put('M', aVar);
        hashMap.put('L', aVar);
        hashMap.put('D', j$.time.temporal.a.DAY_OF_YEAR);
        hashMap.put('d', j$.time.temporal.a.DAY_OF_MONTH);
        hashMap.put('F', j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_MONTH);
        j$.time.temporal.a aVar2 = j$.time.temporal.a.DAY_OF_WEEK;
        hashMap.put('E', aVar2);
        hashMap.put('c', aVar2);
        hashMap.put('e', aVar2);
        hashMap.put('a', j$.time.temporal.a.AMPM_OF_DAY);
        hashMap.put('H', j$.time.temporal.a.HOUR_OF_DAY);
        hashMap.put('k', j$.time.temporal.a.CLOCK_HOUR_OF_DAY);
        hashMap.put('K', j$.time.temporal.a.HOUR_OF_AMPM);
        hashMap.put('h', j$.time.temporal.a.CLOCK_HOUR_OF_AMPM);
        hashMap.put('m', j$.time.temporal.a.MINUTE_OF_HOUR);
        hashMap.put('s', j$.time.temporal.a.SECOND_OF_MINUTE);
        j$.time.temporal.a aVar3 = j$.time.temporal.a.NANO_OF_SECOND;
        hashMap.put('S', aVar3);
        hashMap.put('A', j$.time.temporal.a.MILLI_OF_DAY);
        hashMap.put('n', aVar3);
        hashMap.put('N', j$.time.temporal.a.NANO_OF_DAY);
        hashMap.put('g', j$.time.temporal.k.f13213a);
    }

    public p() {
        this.f13133a = this;
        this.f13135c = new ArrayList();
        this.f13137e = -1;
        this.f13134b = null;
        this.f13136d = false;
    }

    private p(p pVar) {
        this.f13133a = this;
        this.f13135c = new ArrayList();
        this.f13137e = -1;
        this.f13134b = pVar;
        this.f13136d = true;
    }

    public final void q() {
        d(m.SENSITIVE);
    }

    public final void p() {
        d(m.INSENSITIVE);
    }

    public final void s() {
        d(m.STRICT);
    }

    public final void r() {
        d(m.LENIENT);
    }

    public final void k(j$.time.temporal.p pVar, int i9) {
        Objects.requireNonNull(pVar, "field");
        if (i9 < 1 || i9 > 19) {
            throw new IllegalArgumentException("The width must be from 1 to 19 inclusive but was " + i9);
        }
        j(new i(pVar, i9, i9, z.NOT_NEGATIVE));
    }

    public final void l(j$.time.temporal.p pVar, int i9, int i10, z zVar) {
        if (i9 == i10 && zVar == z.NOT_NEGATIVE) {
            k(pVar, i10);
            return;
        }
        Objects.requireNonNull(pVar, "field");
        Objects.requireNonNull(zVar, "signStyle");
        if (i9 < 1 || i9 > 19) {
            throw new IllegalArgumentException("The minimum width must be from 1 to 19 inclusive but was " + i9);
        }
        if (i10 < 1 || i10 > 19) {
            throw new IllegalArgumentException("The maximum width must be from 1 to 19 inclusive but was " + i10);
        }
        if (i10 < i9) {
            throw new IllegalArgumentException("The maximum width must exceed or equal the minimum width but " + i10 + " < " + i9);
        }
        j(new i(pVar, i9, i10, zVar));
    }

    private void j(i iVar) {
        i c3;
        z zVar;
        p pVar = this.f13133a;
        int i9 = pVar.f13137e;
        if (i9 >= 0) {
            i iVar2 = (i) pVar.f13135c.get(i9);
            int i10 = iVar.f13108b;
            int i11 = iVar.f13109c;
            if (i10 == i11) {
                zVar = iVar.f13110d;
                if (zVar == z.NOT_NEGATIVE) {
                    c3 = iVar2.d(i11);
                    d(iVar.c());
                    this.f13133a.f13137e = i9;
                    this.f13133a.f13135c.set(i9, c3);
                    return;
                }
            }
            c3 = iVar2.c();
            this.f13133a.f13137e = d(iVar);
            this.f13133a.f13135c.set(i9, c3);
            return;
        }
        pVar.f13137e = d(iVar);
    }

    public final void b(j$.time.temporal.a aVar) {
        g gVar = new g(aVar, 0, 9, true, 0);
        Objects.requireNonNull(aVar, "field");
        if (aVar.C().g()) {
            d(gVar);
        } else {
            throw new IllegalArgumentException("Field must have a fixed set of values: " + aVar);
        }
    }

    public final void i(j$.time.temporal.a aVar, HashMap hashMap) {
        Objects.requireNonNull(aVar, "field");
        LinkedHashMap linkedHashMap = new LinkedHashMap(hashMap);
        A a2 = A.FULL;
        d(new o(aVar, a2, new b(new v(Collections.singletonMap(a2, linkedHashMap)))));
    }

    public final void c() {
        d(new h());
    }

    public final void h() {
        d(j.f13113e);
    }

    public final void g(String str, String str2) {
        d(new j(str, str2));
    }

    public final void m() {
        d(new n(f13132f, 1));
    }

    public final void e(char c3) {
        d(new d(c3));
    }

    public final void f(String str) {
        if (str.isEmpty()) {
            return;
        }
        if (str.length() == 1) {
            d(new d(str.charAt(0)));
        } else {
            d(new n(str, 0));
        }
    }

    public final void a(DateTimeFormatter dateTimeFormatter) {
        Objects.requireNonNull(dateTimeFormatter, "formatter");
        d(dateTimeFormatter.f());
    }

    public final void o() {
        p pVar = this.f13133a;
        pVar.f13137e = -1;
        this.f13133a = new p(pVar);
    }

    public final void n() {
        p pVar = this.f13133a;
        if (pVar.f13134b == null) {
            throw new IllegalStateException("Cannot call optionalEnd() as there was no previous call to optionalStart()");
        }
        if (pVar.f13135c.size() > 0) {
            p pVar2 = this.f13133a;
            e eVar = new e(pVar2.f13135c, pVar2.f13136d);
            this.f13133a = this.f13133a.f13134b;
            d(eVar);
            return;
        }
        this.f13133a = this.f13133a.f13134b;
    }

    private int d(f fVar) {
        Objects.requireNonNull(fVar, "pp");
        p pVar = this.f13133a;
        pVar.getClass();
        pVar.f13135c.add(fVar);
        this.f13133a.f13137e = -1;
        return r2.f13135c.size() - 1;
    }

    public final DateTimeFormatter t() {
        return v(Locale.getDefault(), y.SMART, null);
    }

    final DateTimeFormatter u(y yVar, j$.time.chrono.s sVar) {
        return v(Locale.getDefault(), yVar, sVar);
    }

    private DateTimeFormatter v(Locale locale, y yVar, j$.time.chrono.s sVar) {
        Objects.requireNonNull(locale, "locale");
        while (this.f13133a.f13134b != null) {
            n();
        }
        e eVar = new e(this.f13135c, false);
        w wVar = w.f13151a;
        return new DateTimeFormatter(eVar, locale, yVar, sVar);
    }
}
