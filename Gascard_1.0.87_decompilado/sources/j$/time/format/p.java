package j$.time.format;

import j$.time.ZoneId;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final DateTimeFormatter f10628a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f10629b = true;

    /* renamed from: c, reason: collision with root package name */
    public boolean f10630c = true;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f10631d;

    public p(DateTimeFormatter dateTimeFormatter) {
        ArrayList arrayList = new ArrayList();
        this.f10631d = arrayList;
        this.f10628a = dateTimeFormatter;
        arrayList.add(new w());
    }

    public final boolean a(char c6, char c7) {
        if (this.f10629b) {
            return c6 == c7;
        }
        return b(c6, c7);
    }

    public final boolean g(CharSequence charSequence, int i6, CharSequence charSequence2, int i7, int i8) {
        if (i6 + i8 <= charSequence.length() && i7 + i8 <= charSequence2.length()) {
            if (this.f10629b) {
                for (int i9 = 0; i9 < i8; i9++) {
                    if (charSequence.charAt(i6 + i9) == charSequence2.charAt(i7 + i9)) {
                    }
                }
                return true;
            }
            for (int i10 = 0; i10 < i8; i10++) {
                char charAt = charSequence.charAt(i6 + i10);
                char charAt2 = charSequence2.charAt(i7 + i10);
                if (charAt == charAt2 || Character.toUpperCase(charAt) == Character.toUpperCase(charAt2) || Character.toLowerCase(charAt) == Character.toLowerCase(charAt2)) {
                }
            }
            return true;
        }
        return false;
    }

    public static boolean b(char c6, char c7) {
        return c6 == c7 || Character.toUpperCase(c6) == Character.toUpperCase(c7) || Character.toLowerCase(c6) == Character.toLowerCase(c7);
    }

    public final w c() {
        return (w) this.f10631d.get(r0.size() - 1);
    }

    public final Long d(j$.time.temporal.a aVar) {
        return (Long) ((HashMap) c().f10642a).get(aVar);
    }

    public final int f(j$.time.temporal.q qVar, long j, int i6, int i7) {
        Objects.requireNonNull(qVar, "field");
        Long l4 = (Long) ((HashMap) c().f10642a).put(qVar, Long.valueOf(j));
        return (l4 == null || l4.longValue() == j) ? i7 : ~i6;
    }

    public final void e(ZoneId zoneId) {
        Objects.requireNonNull(zoneId, "zone");
        c().f10643b = zoneId;
    }

    public final String toString() {
        return c().toString();
    }
}
