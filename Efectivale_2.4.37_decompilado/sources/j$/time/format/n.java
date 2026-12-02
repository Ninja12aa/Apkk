package j$.time.format;

import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes2.dex */
public final class n {

    /* renamed from: f, reason: collision with root package name */
    public static final a f12233f = new a(0);

    /* renamed from: a, reason: collision with root package name */
    public n f12234a;

    /* renamed from: b, reason: collision with root package name */
    public final n f12235b;

    /* renamed from: c, reason: collision with root package name */
    public final List f12236c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f12237d;

    /* renamed from: e, reason: collision with root package name */
    public int f12238e;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put('G', j$.time.temporal.a.ERA);
        hashMap.put('y', j$.time.temporal.a.YEAR_OF_ERA);
        hashMap.put('u', j$.time.temporal.a.YEAR);
        j$.time.temporal.h hVar = j$.time.temporal.j.f12298a;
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
        hashMap.put('g', j$.time.temporal.l.f12305a);
    }

    public n() {
        this.f12234a = this;
        this.f12236c = new ArrayList();
        this.f12238e = -1;
        this.f12235b = null;
        this.f12237d = false;
    }

    public n(n nVar) {
        this.f12234a = this;
        this.f12236c = new ArrayList();
        this.f12238e = -1;
        this.f12235b = nVar;
        this.f12237d = true;
    }

    public final void g(j$.time.temporal.q qVar, int i6) {
        Objects.requireNonNull(qVar, "field");
        if (i6 < 1 || i6 > 19) {
            throw new IllegalArgumentException("The width must be from 1 to 19 inclusive but was " + i6);
        }
        f(new i(qVar, i6, i6, u.NOT_NEGATIVE));
    }

    public final void h(j$.time.temporal.q qVar, int i6, int i7, u uVar) {
        if (i6 == i7 && uVar == u.NOT_NEGATIVE) {
            g(qVar, i7);
            return;
        }
        Objects.requireNonNull(qVar, "field");
        Objects.requireNonNull(uVar, "signStyle");
        if (i6 < 1 || i6 > 19) {
            throw new IllegalArgumentException("The minimum width must be from 1 to 19 inclusive but was " + i6);
        }
        if (i7 < 1 || i7 > 19) {
            throw new IllegalArgumentException("The maximum width must be from 1 to 19 inclusive but was " + i7);
        }
        if (i7 < i6) {
            throw new IllegalArgumentException("The maximum width must exceed or equal the minimum width but " + i7 + " < " + i6);
        }
        f(new i(qVar, i6, i7, uVar));
    }

    public final void f(i iVar) {
        i a7;
        n nVar = this.f12234a;
        int i6 = nVar.f12238e;
        if (i6 >= 0) {
            i iVar2 = (i) ((ArrayList) nVar.f12236c).get(i6);
            int i7 = iVar.f12218b;
            int i8 = iVar.f12219c;
            if (i7 == i8 && iVar.f12220d == u.NOT_NEGATIVE) {
                a7 = iVar2.b(i8);
                b(iVar.a());
                this.f12234a.f12238e = i6;
            } else {
                a7 = iVar2.a();
                this.f12234a.f12238e = b(iVar);
            }
            ((ArrayList) this.f12234a.f12236c).set(i6, a7);
            return;
        }
        nVar.f12238e = b(iVar);
    }

    public final void e(j$.time.temporal.a aVar, Map map) {
        Objects.requireNonNull(aVar, "field");
        Objects.requireNonNull(map, "textLookup");
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        v vVar = v.FULL;
        b(new m(aVar, vVar, new b(new r(0, Collections.singletonMap(vVar, linkedHashMap)))));
    }

    public final void c(char c7) {
        b(new d(c7));
    }

    public final void d(String str) {
        Objects.requireNonNull(str, "literal");
        if (str.isEmpty()) {
            return;
        }
        if (str.length() == 1) {
            b(new d(str.charAt(0)));
        } else {
            b(new l(str));
        }
    }

    public final void a(DateTimeFormatter dateTimeFormatter) {
        Objects.requireNonNull(dateTimeFormatter, "formatter");
        e eVar = dateTimeFormatter.f12203a;
        if (eVar.f12213b) {
            eVar = new e(eVar.f12212a, false);
        }
        b(eVar);
    }

    public final void j() {
        n nVar = this.f12234a;
        nVar.f12238e = -1;
        this.f12234a = new n(nVar);
    }

    public final void i() {
        n nVar = this.f12234a;
        if (nVar.f12235b == null) {
            throw new IllegalStateException("Cannot call optionalEnd() as there was no previous call to optionalStart()");
        }
        if (((ArrayList) nVar.f12236c).size() > 0) {
            n nVar2 = this.f12234a;
            e eVar = new e(nVar2.f12236c, nVar2.f12237d);
            this.f12234a = this.f12234a.f12235b;
            b(eVar);
            return;
        }
        this.f12234a = this.f12234a.f12235b;
    }

    public final int b(f fVar) {
        Objects.requireNonNull(fVar, "pp");
        n nVar = this.f12234a;
        nVar.getClass();
        ((ArrayList) nVar.f12236c).add(fVar);
        this.f12234a.f12238e = -1;
        return ((ArrayList) r2.f12236c).size() - 1;
    }

    public final DateTimeFormatter k(t tVar, j$.time.chrono.m mVar) {
        return l(Locale.getDefault(), tVar, mVar);
    }

    public final DateTimeFormatter l(Locale locale, t tVar, j$.time.chrono.m mVar) {
        Objects.requireNonNull(locale, "locale");
        while (this.f12234a.f12235b != null) {
            i();
        }
        e eVar = new e(this.f12236c, false);
        s sVar = s.f12247a;
        return new DateTimeFormatter(eVar, locale, tVar, mVar);
    }
}
