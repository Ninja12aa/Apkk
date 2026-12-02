package j$.time.format;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class o {

    /* renamed from: f, reason: collision with root package name */
    public static final j$.time.h f10622f = new j$.time.h(1);

    /* renamed from: a, reason: collision with root package name */
    public o f10623a;

    /* renamed from: b, reason: collision with root package name */
    public final o f10624b;

    /* renamed from: c, reason: collision with root package name */
    public final List f10625c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f10626d;

    /* renamed from: e, reason: collision with root package name */
    public int f10627e;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put('G', j$.time.temporal.a.ERA);
        hashMap.put('y', j$.time.temporal.a.YEAR_OF_ERA);
        hashMap.put('u', j$.time.temporal.a.YEAR);
        j$.time.temporal.h hVar = j$.time.temporal.j.f10699a;
        hashMap.put('Q', hVar);
        hashMap.put('q', hVar);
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
        hashMap.put('g', j$.time.temporal.l.f10706a);
    }

    public o() {
        this.f10623a = this;
        this.f10625c = new ArrayList();
        this.f10627e = -1;
        this.f10624b = null;
        this.f10626d = false;
    }

    public o(o oVar) {
        this.f10623a = this;
        this.f10625c = new ArrayList();
        this.f10627e = -1;
        this.f10624b = oVar;
        this.f10626d = true;
    }

    public final void g(j$.time.temporal.q qVar, int i6) {
        Objects.requireNonNull(qVar, "field");
        if (i6 < 1 || i6 > 19) {
            throw new IllegalArgumentException("The width must be from 1 to 19 inclusive but was " + i6);
        }
        f(new h(qVar, i6, i6, y.NOT_NEGATIVE));
    }

    public final void h(j$.time.temporal.q qVar, int i6, int i7, y yVar) {
        if (i6 == i7 && yVar == y.NOT_NEGATIVE) {
            g(qVar, i7);
            return;
        }
        Objects.requireNonNull(qVar, "field");
        Objects.requireNonNull(yVar, "signStyle");
        if (i6 < 1 || i6 > 19) {
            throw new IllegalArgumentException("The minimum width must be from 1 to 19 inclusive but was " + i6);
        }
        if (i7 < 1 || i7 > 19) {
            throw new IllegalArgumentException("The maximum width must be from 1 to 19 inclusive but was " + i7);
        }
        if (i7 < i6) {
            throw new IllegalArgumentException("The maximum width must exceed or equal the minimum width but " + i7 + " < " + i6);
        }
        f(new h(qVar, i6, i7, yVar));
    }

    public final void f(h hVar) {
        h b6;
        o oVar = this.f10623a;
        int i6 = oVar.f10627e;
        if (i6 >= 0) {
            h hVar2 = (h) ((ArrayList) oVar.f10625c).get(i6);
            int i7 = hVar.f10601b;
            int i8 = hVar.f10602c;
            if (i7 == i8 && hVar.f10603d == y.NOT_NEGATIVE) {
                b6 = hVar2.c(i8);
                b(hVar.b());
                this.f10623a.f10627e = i6;
            } else {
                b6 = hVar2.b();
                this.f10623a.f10627e = b(hVar);
            }
            ((ArrayList) this.f10623a.f10625c).set(i6, b6);
            return;
        }
        oVar.f10627e = b(hVar);
    }

    public final void e(j$.time.temporal.a aVar, Map map) {
        Objects.requireNonNull(aVar, "field");
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        z zVar = z.FULL;
        b(new n(aVar, zVar, new a(new u(Collections.singletonMap(zVar, linkedHashMap)))));
    }

    public final void c(char c6) {
        b(new c(c6));
    }

    public final void d(String str) {
        if (str.isEmpty()) {
            return;
        }
        if (str.length() == 1) {
            b(new c(str.charAt(0)));
        } else {
            b(new m(str));
        }
    }

    public final void a(DateTimeFormatter dateTimeFormatter) {
        Objects.requireNonNull(dateTimeFormatter, "formatter");
        d dVar = dateTimeFormatter.f10584a;
        if (dVar.f10594b) {
            dVar = new d(dVar.f10593a, false);
        }
        b(dVar);
    }

    public final void j() {
        o oVar = this.f10623a;
        oVar.f10627e = -1;
        this.f10623a = new o(oVar);
    }

    public final void i() {
        o oVar = this.f10623a;
        if (oVar.f10624b == null) {
            throw new IllegalStateException("Cannot call optionalEnd() as there was no previous call to optionalStart()");
        }
        if (((ArrayList) oVar.f10625c).size() > 0) {
            o oVar2 = this.f10623a;
            d dVar = new d(oVar2.f10625c, oVar2.f10626d);
            this.f10623a = this.f10623a.f10624b;
            b(dVar);
            return;
        }
        this.f10623a = this.f10623a.f10624b;
    }

    public final int b(e eVar) {
        Objects.requireNonNull(eVar, "pp");
        o oVar = this.f10623a;
        oVar.getClass();
        ((ArrayList) oVar.f10625c).add(eVar);
        this.f10623a.f10627e = -1;
        return ((ArrayList) r2.f10625c).size() - 1;
    }

    public final DateTimeFormatter k(x xVar, j$.time.chrono.l lVar) {
        return l(Locale.getDefault(), xVar, lVar);
    }

    public final DateTimeFormatter l(Locale locale, x xVar, j$.time.chrono.l lVar) {
        Objects.requireNonNull(locale, "locale");
        while (this.f10623a.f10624b != null) {
            i();
        }
        d dVar = new d(this.f10625c, false);
        v vVar = v.f10641a;
        return new DateTimeFormatter(dVar, locale, xVar, lVar);
    }
}
