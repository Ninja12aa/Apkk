package j$.time.zone;

import j$.time.Instant;
import j$.time.LocalDateTime;
import j$.time.ZoneOffset;
import j$.time.chrono.t;
import j$.time.j;
import j$.time.l;
import j$.time.temporal.o;
import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.TimeZone;

/* loaded from: classes2.dex */
public final class f implements Serializable {

    /* renamed from: i, reason: collision with root package name */
    public static final long[] f12346i = new long[0];

    /* renamed from: j, reason: collision with root package name */
    public static final e[] f12347j = new e[0];

    /* renamed from: k, reason: collision with root package name */
    public static final LocalDateTime[] f12348k = new LocalDateTime[0];

    /* renamed from: l, reason: collision with root package name */
    public static final b[] f12349l = new b[0];
    private static final long serialVersionUID = 3044319355680032515L;

    /* renamed from: a, reason: collision with root package name */
    public final long[] f12350a;

    /* renamed from: b, reason: collision with root package name */
    public final ZoneOffset[] f12351b;

    /* renamed from: c, reason: collision with root package name */
    public final long[] f12352c;

    /* renamed from: d, reason: collision with root package name */
    public final LocalDateTime[] f12353d;

    /* renamed from: e, reason: collision with root package name */
    public final ZoneOffset[] f12354e;

    /* renamed from: f, reason: collision with root package name */
    public final e[] f12355f;

    /* renamed from: g, reason: collision with root package name */
    public final TimeZone f12356g;

    /* renamed from: h, reason: collision with root package name */
    public final transient ConcurrentHashMap f12357h = new ConcurrentHashMap();

    public static Object a(LocalDateTime localDateTime, b bVar) {
        LocalDateTime localDateTime2 = bVar.f12332b;
        if (bVar.h()) {
            if (localDateTime.D(localDateTime2)) {
                return bVar.f12333c;
            }
            if (!localDateTime.D(bVar.f12332b.H(bVar.f12334d.f12129b - bVar.f12333c.f12129b))) {
                return bVar.f12334d;
            }
        } else {
            if (!localDateTime.D(localDateTime2)) {
                return bVar.f12334d;
            }
            if (localDateTime.D(bVar.f12332b.H(bVar.f12334d.f12129b - bVar.f12333c.f12129b))) {
                return bVar.f12333c;
            }
        }
        return bVar;
    }

    public f(long[] jArr, ZoneOffset[] zoneOffsetArr, long[] jArr2, ZoneOffset[] zoneOffsetArr2, e[] eVarArr) {
        this.f12350a = jArr;
        this.f12351b = zoneOffsetArr;
        this.f12352c = jArr2;
        this.f12354e = zoneOffsetArr2;
        this.f12355f = eVarArr;
        if (jArr2.length == 0) {
            this.f12353d = f12348k;
        } else {
            ArrayList arrayList = new ArrayList();
            int i6 = 0;
            while (i6 < jArr2.length) {
                int i7 = i6 + 1;
                b bVar = new b(jArr2[i6], zoneOffsetArr2[i6], zoneOffsetArr2[i7]);
                if (bVar.h()) {
                    arrayList.add(bVar.f12332b);
                    arrayList.add(bVar.f12332b.H(bVar.f12334d.f12129b - bVar.f12333c.f12129b));
                } else {
                    arrayList.add(bVar.f12332b.H(bVar.f12334d.f12129b - bVar.f12333c.f12129b));
                    arrayList.add(bVar.f12332b);
                }
                i6 = i7;
            }
            this.f12353d = (LocalDateTime[]) arrayList.toArray(new LocalDateTime[arrayList.size()]);
        }
        this.f12356g = null;
    }

    public f(ZoneOffset zoneOffset) {
        this.f12351b = r0;
        ZoneOffset[] zoneOffsetArr = {zoneOffset};
        long[] jArr = f12346i;
        this.f12350a = jArr;
        this.f12352c = jArr;
        this.f12353d = f12348k;
        this.f12354e = zoneOffsetArr;
        this.f12355f = f12347j;
        this.f12356g = null;
    }

    public f(TimeZone timeZone) {
        this.f12351b = r0;
        ZoneOffset[] zoneOffsetArr = {g(timeZone.getRawOffset())};
        long[] jArr = f12346i;
        this.f12350a = jArr;
        this.f12352c = jArr;
        this.f12353d = f12348k;
        this.f12354e = zoneOffsetArr;
        this.f12355f = f12347j;
        this.f12356g = timeZone;
    }

    public static ZoneOffset g(int i6) {
        return ZoneOffset.I(i6 / 1000);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new a(this.f12356g != null ? (byte) 100 : (byte) 1, this);
    }

    public static int c(long j6, ZoneOffset zoneOffset) {
        return j$.time.g.K(j$.com.android.tools.r8.a.E(j6 + zoneOffset.f12129b, 86400)).f12250a;
    }

    public final ZoneOffset d(Instant instant) {
        long A;
        TimeZone timeZone = this.f12356g;
        if (timeZone == null) {
            long[] jArr = this.f12352c;
            if (jArr.length == 0) {
                return this.f12351b[0];
            }
            long j6 = instant.f12115a;
            if (this.f12355f.length > 0 && j6 > jArr[jArr.length - 1]) {
                b[] b7 = b(c(j6, this.f12354e[r9.length - 1]));
                b bVar = null;
                for (int i6 = 0; i6 < b7.length; i6++) {
                    bVar = b7[i6];
                    if (j6 < bVar.f12331a) {
                        return bVar.f12333c;
                    }
                }
                return bVar.f12334d;
            }
            int binarySearch = Arrays.binarySearch(jArr, j6);
            if (binarySearch < 0) {
                binarySearch = (-binarySearch) - 2;
            }
            return this.f12354e[binarySearch + 1];
        }
        long j7 = instant.f12115a;
        if (j7 < 0 && instant.f12116b > 0) {
            A = j$.com.android.tools.r8.a.A(j$.com.android.tools.r8.a.z(j7 + 1, 1000), (instant.f12116b / 1000000) - 1000);
        } else {
            A = j$.com.android.tools.r8.a.A(j$.com.android.tools.r8.a.z(j7, 1000), instant.f12116b / 1000000);
        }
        return g(timeZone.getOffset(A));
    }

    public final List f(LocalDateTime localDateTime) {
        Object e6 = e(localDateTime);
        if (e6 instanceof b) {
            b bVar = (b) e6;
            if (!bVar.h()) {
                Object[] objArr = {bVar.f12333c, bVar.f12334d};
                ArrayList arrayList = new ArrayList(2);
                for (int i6 = 0; i6 < 2; i6++) {
                    arrayList.add(Objects.requireNonNull(objArr[i6]));
                }
                return Collections.unmodifiableList(arrayList);
            }
            return Collections.EMPTY_LIST;
        }
        return Collections.singletonList((ZoneOffset) e6);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0062, code lost:
    
        if (r8.B(r0) > 0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0085, code lost:
    
        if (r8.f12120b.M() <= r0.f12120b.M()) goto L44;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(LocalDateTime localDateTime) {
        Object obj = null;
        int i6 = 0;
        if (this.f12356g != null) {
            b[] b7 = b(localDateTime.f12119a.f12250a);
            if (b7.length == 0) {
                return g(this.f12356g.getOffset(j$.com.android.tools.r8.a.w(localDateTime, this.f12351b[0]) * 1000));
            }
            int length = b7.length;
            while (i6 < length) {
                b bVar = b7[i6];
                Object a7 = a(localDateTime, bVar);
                if ((a7 instanceof b) || a7.equals(bVar.f12333c)) {
                    return a7;
                }
                i6++;
                obj = a7;
            }
            return obj;
        }
        if (this.f12352c.length == 0) {
            return this.f12351b[0];
        }
        if (this.f12355f.length > 0) {
            LocalDateTime localDateTime2 = this.f12353d[r0.length - 1];
            if (localDateTime2 == null) {
                long w6 = localDateTime.f12119a.w();
                long w7 = localDateTime2.f12119a.w();
                if (w6 <= w7) {
                    if (w6 == w7) {
                    }
                }
                b[] b8 = b(localDateTime.f12119a.f12250a);
                int length2 = b8.length;
                while (i6 < length2) {
                    b bVar2 = b8[i6];
                    Object a8 = a(localDateTime, bVar2);
                    if ((a8 instanceof b) || a8.equals(bVar2.f12333c)) {
                        return a8;
                    }
                    i6++;
                    obj = a8;
                }
                return obj;
            }
            localDateTime.getClass();
        }
        int binarySearch = Arrays.binarySearch(this.f12353d, localDateTime);
        if (binarySearch == -1) {
            return this.f12354e[0];
        }
        if (binarySearch < 0) {
            binarySearch = (-binarySearch) - 2;
        } else {
            Object[] objArr = this.f12353d;
            if (binarySearch < objArr.length - 1) {
                int i7 = binarySearch + 1;
                if (objArr[binarySearch].equals(objArr[i7])) {
                    binarySearch = i7;
                }
            }
        }
        if ((binarySearch & 1) == 0) {
            LocalDateTime[] localDateTimeArr = this.f12353d;
            LocalDateTime localDateTime3 = localDateTimeArr[binarySearch];
            LocalDateTime localDateTime4 = localDateTimeArr[binarySearch + 1];
            ZoneOffset[] zoneOffsetArr = this.f12354e;
            int i8 = binarySearch / 2;
            ZoneOffset zoneOffset = zoneOffsetArr[i8];
            ZoneOffset zoneOffset2 = zoneOffsetArr[i8 + 1];
            if (zoneOffset2.f12129b > zoneOffset.f12129b) {
                return new b(localDateTime3, zoneOffset, zoneOffset2);
            }
            return new b(localDateTime4, zoneOffset, zoneOffset2);
        }
        return this.f12354e[(binarySearch / 2) + 1];
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final b[] b(int i6) {
        j$.time.g C;
        b[] bVarArr = f12349l;
        Integer valueOf = Integer.valueOf(i6);
        b[] bVarArr2 = (b[]) this.f12357h.get(valueOf);
        if (bVarArr2 != null) {
            return bVarArr2;
        }
        long j6 = 1;
        final int i7 = 0;
        final int i8 = 1;
        if (this.f12356g != null) {
            if (i6 < 1800) {
                return bVarArr;
            }
            LocalDateTime localDateTime = LocalDateTime.f12117c;
            j$.time.g J = j$.time.g.J(i6 - 1, 12, 31);
            j$.time.temporal.a.HOUR_OF_DAY.r(0);
            long w6 = j$.com.android.tools.r8.a.w(new LocalDateTime(J, j.f12259h[0]), this.f12351b[0]);
            long j7 = 1000;
            int offset = this.f12356g.getOffset(w6 * 1000);
            long j8 = 31968000 + w6;
            while (w6 < j8) {
                long j9 = w6 + 7776000;
                long j10 = j7;
                if (offset != this.f12356g.getOffset(j9 * j10)) {
                    while (j9 - w6 > j6) {
                        long E = j$.com.android.tools.r8.a.E(j9 + w6, 2L);
                        if (this.f12356g.getOffset(E * j10) == offset) {
                            w6 = E;
                        } else {
                            j9 = E;
                        }
                        j6 = 1;
                    }
                    if (this.f12356g.getOffset(w6 * j10) == offset) {
                        w6 = j9;
                    }
                    ZoneOffset g6 = g(offset);
                    int offset2 = this.f12356g.getOffset(w6 * j10);
                    ZoneOffset g7 = g(offset2);
                    if (c(w6, g7) == i6) {
                        bVarArr = (b[]) Arrays.copyOf(bVarArr, bVarArr.length + 1);
                        bVarArr[bVarArr.length - 1] = new b(w6, g6, g7);
                    }
                    offset = offset2;
                } else {
                    w6 = j9;
                }
                j7 = j10;
                j6 = 1;
            }
            if (1916 <= i6 && i6 < 2100) {
                this.f12357h.putIfAbsent(valueOf, bVarArr);
            }
            return bVarArr;
        }
        e[] eVarArr = this.f12355f;
        b[] bVarArr3 = new b[eVarArr.length];
        int i9 = 0;
        while (i9 < eVarArr.length) {
            e eVar = eVarArr[i9];
            byte b7 = eVar.f12338b;
            if (b7 < 0) {
                l lVar = eVar.f12337a;
                long j11 = i6;
                t.f12178c.getClass();
                int C2 = lVar.C(t.i(j11)) + 1 + eVar.f12338b;
                j$.time.g gVar = j$.time.g.f12248d;
                j$.time.temporal.a.YEAR.r(j11);
                Objects.requireNonNull(lVar, "month");
                j$.time.temporal.a.DAY_OF_MONTH.r(C2);
                C = j$.time.g.C(i6, lVar.getValue(), C2);
                j$.time.c cVar = eVar.f12339c;
                if (cVar != null) {
                    final int value = cVar.getValue();
                    C = C.i(new o() { // from class: j$.time.temporal.p
                        @Override // j$.time.temporal.o
                        public final m n(m mVar) {
                            switch (i8) {
                                case 0:
                                    int h6 = mVar.h(a.DAY_OF_WEEK);
                                    int i10 = value;
                                    if (h6 == i10) {
                                        return mVar;
                                    }
                                    return mVar.d(h6 - i10 >= 0 ? 7 - r0 : -r0, b.DAYS);
                                default:
                                    int h7 = mVar.h(a.DAY_OF_WEEK);
                                    int i11 = value;
                                    if (h7 == i11) {
                                        return mVar;
                                    }
                                    return mVar.r(i11 - h7 >= 0 ? 7 - r1 : -r1, b.DAYS);
                            }
                        }
                    });
                }
            } else {
                l lVar2 = eVar.f12337a;
                j$.time.g gVar2 = j$.time.g.f12248d;
                j$.time.temporal.a.YEAR.r(i6);
                Objects.requireNonNull(lVar2, "month");
                j$.time.temporal.a.DAY_OF_MONTH.r(b7);
                C = j$.time.g.C(i6, lVar2.getValue(), b7);
                j$.time.c cVar2 = eVar.f12339c;
                if (cVar2 != null) {
                    final int value2 = cVar2.getValue();
                    C = C.i(new o() { // from class: j$.time.temporal.p
                        @Override // j$.time.temporal.o
                        public final m n(m mVar) {
                            switch (i7) {
                                case 0:
                                    int h6 = mVar.h(a.DAY_OF_WEEK);
                                    int i10 = value2;
                                    if (h6 == i10) {
                                        return mVar;
                                    }
                                    return mVar.d(h6 - i10 >= 0 ? 7 - r0 : -r0, b.DAYS);
                                default:
                                    int h7 = mVar.h(a.DAY_OF_WEEK);
                                    int i11 = value2;
                                    if (h7 == i11) {
                                        return mVar;
                                    }
                                    return mVar.r(i11 - h7 >= 0 ? 7 - r1 : -r1, b.DAYS);
                            }
                        }
                    });
                }
            }
            if (eVar.f12341e) {
                C = C.M(1L);
            }
            LocalDateTime E2 = LocalDateTime.E(C, eVar.f12340d);
            d dVar = eVar.f12342f;
            ZoneOffset zoneOffset = eVar.f12343g;
            ZoneOffset zoneOffset2 = eVar.f12344h;
            dVar.getClass();
            int i10 = c.f12335a[dVar.ordinal()];
            if (i10 == 1) {
                E2 = E2.H(zoneOffset2.f12129b - ZoneOffset.UTC.f12129b);
            } else if (i10 == 2) {
                E2 = E2.H(zoneOffset2.f12129b - zoneOffset.f12129b);
            }
            bVarArr3[i9] = new b(E2, eVar.f12344h, eVar.f12345i);
            i9++;
            i7 = 0;
        }
        if (i6 < 2100) {
            this.f12357h.putIfAbsent(valueOf, bVarArr3);
        }
        return bVarArr3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (Objects.equals(this.f12356g, fVar.f12356g) && Arrays.equals(this.f12350a, fVar.f12350a) && Arrays.equals(this.f12351b, fVar.f12351b) && Arrays.equals(this.f12352c, fVar.f12352c) && Arrays.equals(this.f12354e, fVar.f12354e) && Arrays.equals(this.f12355f, fVar.f12355f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((Objects.hashCode(this.f12356g) ^ Arrays.hashCode(this.f12350a)) ^ Arrays.hashCode(this.f12351b)) ^ Arrays.hashCode(this.f12352c)) ^ Arrays.hashCode(this.f12354e)) ^ Arrays.hashCode(this.f12355f);
    }

    public final String toString() {
        TimeZone timeZone = this.f12356g;
        if (timeZone != null) {
            return "ZoneRules[timeZone=" + timeZone.getID() + "]";
        }
        return "ZoneRules[currentStandardOffset=" + this.f12351b[r0.length - 1] + "]";
    }
}
