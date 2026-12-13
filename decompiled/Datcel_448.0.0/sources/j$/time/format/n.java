package j$.time.format;

import j$.time.ZoneId;
import j$.time.ZoneOffset;
import java.text.ParsePosition;
import java.util.AbstractMap;
import java.util.Set;

/* loaded from: classes2.dex */
final class n implements f {

    /* renamed from: c, reason: collision with root package name */
    private static volatile AbstractMap.SimpleImmutableEntry f13124c;

    /* renamed from: d, reason: collision with root package name */
    private static volatile AbstractMap.SimpleImmutableEntry f13125d;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13126a;

    /* renamed from: b, reason: collision with root package name */
    private final Object f13127b;

    public /* synthetic */ n(Object obj, int i9) {
        this.f13126a = i9;
        this.f13127b = obj;
    }

    @Override // j$.time.format.f
    public final boolean q(t tVar, StringBuilder sb) {
        switch (this.f13126a) {
            case 0:
                sb.append((String) this.f13127b);
                break;
            default:
                ZoneId zoneId = (ZoneId) tVar.f((C0846a) this.f13127b);
                if (zoneId != null) {
                    sb.append(zoneId.t());
                    break;
                }
                break;
        }
        return true;
    }

    @Override // j$.time.format.f
    public final int s(q qVar, CharSequence charSequence, int i9) {
        int i10;
        switch (this.f13126a) {
            case 0:
                if (i9 > charSequence.length() || i9 < 0) {
                    throw new IndexOutOfBoundsException();
                }
                String str = (String) this.f13127b;
                return !qVar.r(charSequence, i9, str, 0, str.length()) ? ~i9 : str.length() + i9;
            default:
                int length = charSequence.length();
                if (i9 > length) {
                    throw new IndexOutOfBoundsException();
                }
                if (i9 != length) {
                    char charAt = charSequence.charAt(i9);
                    if (charAt != '+' && charAt != '-') {
                        int i11 = i9 + 2;
                        if (length >= i11) {
                            char charAt2 = charSequence.charAt(i9 + 1);
                            if (qVar.a(charAt, 'U') && qVar.a(charAt2, 'T')) {
                                int i12 = i9 + 3;
                                if (length >= i12 && qVar.a(charSequence.charAt(i11), 'C')) {
                                    return a(qVar, charSequence, i9, i12, j.f13114f);
                                }
                                return a(qVar, charSequence, i9, i11, j.f13114f);
                            }
                            if (qVar.a(charAt, 'G') && length >= (i10 = i9 + 3) && qVar.a(charAt2, 'M') && qVar.a(charSequence.charAt(i11), 'T')) {
                                int i13 = i9 + 4;
                                if (length >= i13 && qVar.a(charSequence.charAt(i10), '0')) {
                                    qVar.m(ZoneId.of("GMT0"));
                                    return i13;
                                }
                                return a(qVar, charSequence, i9, i10, j.f13114f);
                            }
                        }
                        Set a2 = j$.time.zone.j.a();
                        int size = a2.size();
                        AbstractMap.SimpleImmutableEntry simpleImmutableEntry = qVar.j() ? f13124c : f13125d;
                        if (simpleImmutableEntry == null || ((Integer) simpleImmutableEntry.getKey()).intValue() != size) {
                            synchronized (this) {
                                try {
                                    simpleImmutableEntry = qVar.j() ? f13124c : f13125d;
                                    if (simpleImmutableEntry == null || ((Integer) simpleImmutableEntry.getKey()).intValue() != size) {
                                        simpleImmutableEntry = new AbstractMap.SimpleImmutableEntry(Integer.valueOf(size), l.e(a2, qVar));
                                        if (qVar.j()) {
                                            f13124c = simpleImmutableEntry;
                                        } else {
                                            f13125d = simpleImmutableEntry;
                                        }
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                        l lVar = (l) simpleImmutableEntry.getValue();
                        ParsePosition parsePosition = new ParsePosition(i9);
                        String c3 = lVar.c(charSequence, parsePosition);
                        if (c3 == null) {
                            if (qVar.a(charAt, 'Z')) {
                                qVar.m(ZoneOffset.UTC);
                                return i9 + 1;
                            }
                        } else {
                            qVar.m(ZoneId.of(c3));
                            return parsePosition.getIndex();
                        }
                    } else {
                        return a(qVar, charSequence, i9, i9, j.f13113e);
                    }
                }
                return ~i9;
        }
    }

    private static int a(q qVar, CharSequence charSequence, int i9, int i10, j jVar) {
        String upperCase = charSequence.subSequence(i9, i10).toString().toUpperCase();
        if (i10 >= charSequence.length()) {
            qVar.m(ZoneId.of(upperCase));
            return i10;
        }
        if (charSequence.charAt(i10) == '0' || qVar.a(charSequence.charAt(i10), 'Z')) {
            qVar.m(ZoneId.of(upperCase));
            return i10;
        }
        q c3 = qVar.c();
        int s5 = jVar.s(c3, charSequence, i10);
        try {
            if (s5 < 0) {
                if (jVar == j.f13113e) {
                    return ~i9;
                }
                qVar.m(ZoneId.of(upperCase));
                return i10;
            }
            qVar.m(ZoneId.U(upperCase, ZoneOffset.h0((int) c3.i(j$.time.temporal.a.OFFSET_SECONDS).longValue())));
            return s5;
        } catch (j$.time.c unused) {
            return ~i9;
        }
    }

    public final String toString() {
        switch (this.f13126a) {
            case 0:
                return "'" + ((String) this.f13127b).replace("'", "''") + "'";
            default:
                return "ZoneRegionId()";
        }
    }
}
