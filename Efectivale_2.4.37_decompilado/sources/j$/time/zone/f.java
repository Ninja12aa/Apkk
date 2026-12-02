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
    public static final long[] f12349i = new long[0];

    /* renamed from: j, reason: collision with root package name */
    public static final e[] f12350j = new e[0];

    /* renamed from: k, reason: collision with root package name */
    public static final LocalDateTime[] f12351k = new LocalDateTime[0];

    /* renamed from: l, reason: collision with root package name */
    public static final b[] f12352l = new b[0];
    private static final long serialVersionUID = 3044319355680032515L;

    /* renamed from: a, reason: collision with root package name */
    public final long[] f12353a;

    /* renamed from: b, reason: collision with root package name */
    public final ZoneOffset[] f12354b;

    /* renamed from: c, reason: collision with root package name */
    public final long[] f12355c;

    /* renamed from: d, reason: collision with root package name */
    public final LocalDateTime[] f12356d;

    /* renamed from: e, reason: collision with root package name */
    public final ZoneOffset[] f12357e;

    /* renamed from: f, reason: collision with root package name */
    public final e[] f12358f;

    /* renamed from: g, reason: collision with root package name */
    public final TimeZone f12359g;

    /* renamed from: h, reason: collision with root package name */
    public final transient ConcurrentHashMap f12360h = new ConcurrentHashMap();

    public static Object a(LocalDateTime localDateTime, b bVar) {
        LocalDateTime localDateTime2 = bVar.f12335b;
        if (bVar.h()) {
            if (localDateTime.D(localDateTime2)) {
                return bVar.f12336c;
            }
            if (!localDateTime.D(bVar.f12335b.H(bVar.f12337d.f12132b - bVar.f12336c.f12132b))) {
                return bVar.f12337d;
            }
        } else {
            if (!localDateTime.D(localDateTime2)) {
                return bVar.f12337d;
            }
            if (localDateTime.D(bVar.f12335b.H(bVar.f12337d.f12132b - bVar.f12336c.f12132b))) {
                return bVar.f12336c;
            }
        }
        return bVar;
    }

    public f(long[] jArr, ZoneOffset[] zoneOffsetArr, long[] jArr2, ZoneOffset[] zoneOffsetArr2, e[] eVarArr) {
        this.f12353a = jArr;
        this.f12354b = zoneOffsetArr;
        this.f12355c = jArr2;
        this.f12357e = zoneOffsetArr2;
        this.f12358f = eVarArr;
        if (jArr2.length == 0) {
            this.f12356d = f12351k;
        } else {
            ArrayList arrayList = new ArrayList();
            int i6 = 0;
            while (i6 < jArr2.length) {
                int i7 = i6 + 1;
                b bVar = new b(jArr2[i6], zoneOffsetArr2[i6], zoneOffsetArr2[i7]);
                if (bVar.h()) {
                    arrayList.add(bVar.f12335b);
                    arrayList.add(bVar.f12335b.H(bVar.f12337d.f12132b - bVar.f12336c.f12132b));
                } else {
                    arrayList.add(bVar.f12335b.H(bVar.f12337d.f12132b - bVar.f12336c.f12132b));
                    arrayList.add(bVar.f12335b);
                }
                i6 = i7;
            }
            this.f12356d = (LocalDateTime[]) arrayList.toArray(new LocalDateTime[arrayList.size()]);
        }
        this.f12359g = null;
    }

    public f(ZoneOffset zoneOffset) {
        this.f12354b = r0;
        ZoneOffset[] zoneOffsetArr = {zoneOffset};
        long[] jArr = f12349i;
        this.f12353a = jArr;
        this.f12355c = jArr;
        this.f12356d = f12351k;
        this.f12357e = zoneOffsetArr;
        this.f12358f = f12350j;
        this.f12359g = null;
    }

    public f(TimeZone timeZone) {
        this.f12354b = r0;
        ZoneOffset[] zoneOffsetArr = {g(timeZone.getRawOffset())};
        long[] jArr = f12349i;
        this.f12353a = jArr;
        this.f12355c = jArr;
        this.f12356d = f12351k;
        this.f12357e = zoneOffsetArr;
        this.f12358f = f12350j;
        this.f12359g = timeZone;
    }

    public static ZoneOffset g(int i6) {
        return ZoneOffset.I(i6 / 1000);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new a(this.f12359g != null ? (byte) 100 : (byte) 1, this);
    }

    public static int c(long j6, ZoneOffset zoneOffset) {
        return j$.time.g.K(j$.com.android.tools.r8.a.E(j6 + zoneOffset.f12132b, 86400)).f12253a;
    }

    public final ZoneOffset d(Instant instant) {
        long A;
        TimeZone timeZone = this.f12359g;
        if (timeZone == null) {
            long[] jArr = this.f12355c;
            if (jArr.length == 0) {
                return this.f12354b[0];
            }
            long j6 = instant.f12118a;
            if (this.f12358f.length > 0 && j6 > jArr[jArr.length - 1]) {
                b[] b7 = b(c(j6, this.f12357e[r9.length - 1]));
                b bVar = null;
                for (int i6 = 0; i6 < b7.length; i6++) {
                    bVar = b7[i6];
                    if (j6 < bVar.f12334a) {
                        return bVar.f12336c;
                    }
                }
                return bVar.f12337d;
            }
            int binarySearch = Arrays.binarySearch(jArr, j6);
            if (binarySearch < 0) {
                binarySearch = (-binarySearch) - 2;
            }
            return this.f12357e[binarySearch + 1];
        }
        long j7 = instant.f12118a;
        if (j7 < 0 && instant.f12119b > 0) {
            A = j$.com.android.tools.r8.a.A(j$.com.android.tools.r8.a.z(j7 + 1, 1000), (instant.f12119b / 1000000) - 1000);
        } else {
            A = j$.com.android.tools.r8.a.A(j$.com.android.tools.r8.a.z(j7, 1000), instant.f12119b / 1000000);
        }
        return g(timeZone.getOffset(A));
    }

    public final List f(LocalDateTime localDateTime) {
        Object e6 = e(localDateTime);
        if (e6 instanceof b) {
            b bVar = (b) e6;
            if (!bVar.h()) {
                Object[] objArr = {bVar.f12336c, bVar.f12337d};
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
    
        if (r8.f12123b.M() <= r0.f12123b.M()) goto L44;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(LocalDateTime localDateTime) {
        Object obj = null;
        int i6 = 0;
        if (this.f12359g != null) {
            b[] b7 = b(localDateTime.f12122a.f12253a);
            if (b7.length == 0) {
                return g(this.f12359g.getOffset(j$.com.android.tools.r8.a.w(localDateTime, this.f12354b[0]) * 1000));
            }
            int length = b7.length;
            while (i6 < length) {
                b bVar = b7[i6];
                Object a7 = a(localDateTime, bVar);
                if ((a7 instanceof b) || a7.equals(bVar.f12336c)) {
                    return a7;
                }
                i6++;
                obj = a7;
            }
            return obj;
        }
        if (this.f12355c.length == 0) {
            return this.f12354b[0];
        }
        if (this.f12358f.length > 0) {
            LocalDateTime localDateTime2 = this.f12356d[r0.length - 1];
            if (localDateTime2 == null) {
                long w6 = localDateTime.f12122a.w();
                long w7 = localDateTime2.f12122a.w();
                if (w6 <= w7) {
                    if (w6 == w7) {
                    }
                }
                b[] b8 = b(localDateTime.f12122a.f12253a);
                int length2 = b8.length;
                while (i6 < length2) {
                    b bVar2 = b8[i6];
                    Object a8 = a(localDateTime, bVar2);
                    if ((a8 instanceof b) || a8.equals(bVar2.f12336c)) {
                        return a8;
                    }
                    i6++;
                    obj = a8;
                }
                return obj;
            }
            localDateTime.getClass();
        }
        int binarySearch = Arrays.binarySearch(this.f12356d, localDateTime);
        if (binarySearch == -1) {
            return this.f12357e[0];
        }
        if (binarySearch < 0) {
            binarySearch = (-binarySearch) - 2;
        } else {
            Object[] objArr = this.f12356d;
            if (binarySearch < objArr.length - 1) {
                int i7 = binarySearch + 1;
                if (objArr[binarySearch].equals(objArr[i7])) {
                    binarySearch = i7;
                }
            }
        }
        if ((binarySearch & 1) == 0) {
            LocalDateTime[] localDateTimeArr = this.f12356d;
            LocalDateTime localDateTime3 = localDateTimeArr[binarySearch];
            LocalDateTime localDateTime4 = localDateTimeArr[binarySearch + 1];
            ZoneOffset[] zoneOffsetArr = this.f12357e;
            int i8 = binarySearch / 2;
            ZoneOffset zoneOffset = zoneOffsetArr[i8];
            ZoneOffset zoneOffset2 = zoneOffsetArr[i8 + 1];
            if (zoneOffset2.f12132b > zoneOffset.f12132b) {
                return new b(localDateTime3, zoneOffset, zoneOffset2);
            }
            return new b(localDateTime4, zoneOffset, zoneOffset2);
        }
        return this.f12357e[(binarySearch / 2) + 1];
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final b[] b(int i6) {
        j$.time.g C;
        b[] bVarArr = f12352l;
        Integer valueOf = Integer.valueOf(i6);
        b[] bVarArr2 = (b[]) this.f12360h.get(valueOf);
        if (bVarArr2 != null) {
            return bVarArr2;
        }
        long j6 = 1;
        final int i7 = 0;
        final int i8 = 1;
        if (this.f12359g != null) {
            if (i6 < 1800) {
                return bVarArr;
            }
            LocalDateTime localDateTime = LocalDateTime.f12120c;
            j$.time.g J = j$.time.g.J(i6 - 1, 12, 31);
            j$.time.temporal.a.HOUR_OF_DAY.r(0);
            long w6 = j$.com.android.tools.r8.a.w(new LocalDateTime(J, j.f12262h[0]), this.f12354b[0]);
            long j7 = 1000;
            int offset = this.f12359g.getOffset(w6 * 1000);
            long j8 = 31968000 + w6;
            while (w6 < j8) {
                long j9 = w6 + 7776000;
                long j10 = j7;
                if (offset != this.f12359g.getOffset(j9 * j10)) {
                    while (j9 - w6 > j6) {
                        long E = j$.com.android.tools.r8.a.E(j9 + w6, 2L);
                        if (this.f12359g.getOffset(E * j10) == offset) {
                            w6 = E;
                        } else {
                            j9 = E;
                        }
                        j6 = 1;
                    }
                    if (this.f12359g.getOffset(w6 * j10) == offset) {
                        w6 = j9;
                    }
                    ZoneOffset g6 = g(offset);
                    int offset2 = this.f12359g.getOffset(w6 * j10);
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
                this.f12360h.putIfAbsent(valueOf, bVarArr);
            }
            return bVarArr;
        }
        e[] eVarArr = this.f12358f;
        b[] bVarArr3 = new b[eVarArr.length];
        int i9 = 0;
        while (i9 < eVarArr.length) {
            e eVar = eVarArr[i9];
            byte b7 = eVar.f12341b;
            if (b7 < 0) {
                l lVar = eVar.f12340a;
                long j11 = i6;
                t.f12181c.getClass();
                int C2 = lVar.C(t.i(j11)) + 1 + eVar.f12341b;
                j$.time.g gVar = j$.time.g.f12251d;
                j$.time.temporal.a.YEAR.r(j11);
                Objects.requireNonNull(lVar, "month");
                j$.time.temporal.a.DAY_OF_MONTH.r(C2);
                C = j$.time.g.C(i6, lVar.getValue(), C2);
                j$.time.c cVar = eVar.f12342c;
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
                l lVar2 = eVar.f12340a;
                j$.time.g gVar2 = j$.time.g.f12251d;
                j$.time.temporal.a.YEAR.r(i6);
                Objects.requireNonNull(lVar2, "month");
                j$.time.temporal.a.DAY_OF_MONTH.r(b7);
                C = j$.time.g.C(i6, lVar2.getValue(), b7);
                j$.time.c cVar2 = eVar.f12342c;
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
            if (eVar.f12344e) {
                C = C.M(1L);
            }
            LocalDateTime E2 = LocalDateTime.E(C, eVar.f12343d);
            d dVar = eVar.f12345f;
            ZoneOffset zoneOffset = eVar.f12346g;
            ZoneOffset zoneOffset2 = eVar.f12347h;
            dVar.getClass();
            int i10 = c.f12338a[dVar.ordinal()];
            if (i10 == 1) {
                E2 = E2.H(zoneOffset2.f12132b - ZoneOffset.UTC.f12132b);
            } else if (i10 == 2) {
                E2 = E2.H(zoneOffset2.f12132b - zoneOffset.f12132b);
            }
            bVarArr3[i9] = new b(E2, eVar.f12347h, eVar.f12348i);
            i9++;
            i7 = 0;
        }
        if (i6 < 2100) {
            this.f12360h.putIfAbsent(valueOf, bVarArr3);
        }
        return bVarArr3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (Objects.equals(this.f12359g, fVar.f12359g) && Arrays.equals(this.f12353a, fVar.f12353a) && Arrays.equals(this.f12354b, fVar.f12354b) && Arrays.equals(this.f12355c, fVar.f12355c) && Arrays.equals(this.f12357e, fVar.f12357e) && Arrays.equals(this.f12358f, fVar.f12358f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((Objects.hashCode(this.f12359g) ^ Arrays.hashCode(this.f12353a)) ^ Arrays.hashCode(this.f12354b)) ^ Arrays.hashCode(this.f12355c)) ^ Arrays.hashCode(this.f12357e)) ^ Arrays.hashCode(this.f12358f);
    }

    public final String toString() {
        TimeZone timeZone = this.f12359g;
        if (timeZone != null) {
            return "ZoneRules[timeZone=" + timeZone.getID() + "]";
        }
        return "ZoneRules[currentStandardOffset=" + this.f12354b[r0.length - 1] + "]";
    }
}
