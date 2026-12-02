package j$.time.zone;

import j$.time.DayOfWeek;
import j$.time.Instant;
import j$.time.LocalDateTime;
import j$.time.ZoneOffset;
import j$.time.chrono.s;
import j$.time.k;
import j$.time.m;
import j$.time.temporal.o;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.TimeZone;

/* loaded from: classes2.dex */
public final class f implements Serializable {

    /* renamed from: i, reason: collision with root package name */
    public static final long[] f10749i = new long[0];
    public static final e[] j = new e[0];

    /* renamed from: k, reason: collision with root package name */
    public static final LocalDateTime[] f10750k = new LocalDateTime[0];

    /* renamed from: l, reason: collision with root package name */
    public static final b[] f10751l = new b[0];
    private static final long serialVersionUID = 3044319355680032515L;

    /* renamed from: a, reason: collision with root package name */
    public final long[] f10752a;

    /* renamed from: b, reason: collision with root package name */
    public final ZoneOffset[] f10753b;

    /* renamed from: c, reason: collision with root package name */
    public final long[] f10754c;

    /* renamed from: d, reason: collision with root package name */
    public final LocalDateTime[] f10755d;

    /* renamed from: e, reason: collision with root package name */
    public final ZoneOffset[] f10756e;

    /* renamed from: f, reason: collision with root package name */
    public final e[] f10757f;

    /* renamed from: g, reason: collision with root package name */
    public final TimeZone f10758g;

    /* renamed from: h, reason: collision with root package name */
    public final transient ConcurrentHashMap f10759h = new ConcurrentHashMap();

    public static Object a(LocalDateTime localDateTime, b bVar) {
        LocalDateTime localDateTime2 = bVar.f10735b;
        if (bVar.s()) {
            if (localDateTime.F(localDateTime2)) {
                return bVar.f10736c;
            }
            if (!localDateTime.F(bVar.f10735b.X(bVar.f10737d.f10512b - bVar.f10736c.f10512b))) {
                return bVar.f10737d;
            }
        } else {
            if (!localDateTime.F(localDateTime2)) {
                return bVar.f10737d;
            }
            if (localDateTime.F(bVar.f10735b.X(bVar.f10737d.f10512b - bVar.f10736c.f10512b))) {
                return bVar.f10736c;
            }
        }
        return bVar;
    }

    public f(long[] jArr, ZoneOffset[] zoneOffsetArr, long[] jArr2, ZoneOffset[] zoneOffsetArr2, e[] eVarArr) {
        this.f10752a = jArr;
        this.f10753b = zoneOffsetArr;
        this.f10754c = jArr2;
        this.f10756e = zoneOffsetArr2;
        this.f10757f = eVarArr;
        if (jArr2.length == 0) {
            this.f10755d = f10750k;
        } else {
            ArrayList arrayList = new ArrayList();
            int i6 = 0;
            while (i6 < jArr2.length) {
                int i7 = i6 + 1;
                b bVar = new b(jArr2[i6], zoneOffsetArr2[i6], zoneOffsetArr2[i7]);
                if (bVar.s()) {
                    arrayList.add(bVar.f10735b);
                    arrayList.add(bVar.f10735b.X(bVar.f10737d.f10512b - bVar.f10736c.f10512b));
                } else {
                    arrayList.add(bVar.f10735b.X(bVar.f10737d.f10512b - bVar.f10736c.f10512b));
                    arrayList.add(bVar.f10735b);
                }
                i6 = i7;
            }
            this.f10755d = (LocalDateTime[]) arrayList.toArray(new LocalDateTime[arrayList.size()]);
        }
        this.f10758g = null;
    }

    public f(ZoneOffset zoneOffset) {
        this.f10753b = r0;
        ZoneOffset[] zoneOffsetArr = {zoneOffset};
        long[] jArr = f10749i;
        this.f10752a = jArr;
        this.f10754c = jArr;
        this.f10755d = f10750k;
        this.f10756e = zoneOffsetArr;
        this.f10757f = j;
        this.f10758g = null;
    }

    public f(TimeZone timeZone) {
        this.f10753b = r0;
        ZoneOffset[] zoneOffsetArr = {g(timeZone.getRawOffset())};
        long[] jArr = f10749i;
        this.f10752a = jArr;
        this.f10754c = jArr;
        this.f10755d = f10750k;
        this.f10756e = zoneOffsetArr;
        this.f10757f = j;
        this.f10758g = timeZone;
    }

    public static ZoneOffset g(int i6) {
        return ZoneOffset.Y(i6 / 1000);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new a(this.f10758g != null ? (byte) 100 : (byte) 1, this);
    }

    public static int c(long j6, ZoneOffset zoneOffset) {
        return j$.time.g.c0(Math.floorDiv(j6 + zoneOffset.f10512b, 86400)).f10655a;
    }

    public final ZoneOffset d(Instant instant) {
        TimeZone timeZone = this.f10758g;
        if (timeZone != null) {
            return g(timeZone.getOffset(instant.toEpochMilli()));
        }
        if (this.f10754c.length == 0) {
            return this.f10753b[0];
        }
        long epochSecond = instant.getEpochSecond();
        if (this.f10757f.length > 0) {
            if (epochSecond > this.f10754c[r7.length - 1]) {
                b[] b6 = b(c(epochSecond, this.f10756e[r7.length - 1]));
                b bVar = null;
                for (int i6 = 0; i6 < b6.length; i6++) {
                    bVar = b6[i6];
                    if (epochSecond < bVar.f10734a) {
                        return bVar.f10736c;
                    }
                }
                return bVar.f10737d;
            }
        }
        int binarySearch = Arrays.binarySearch(this.f10754c, epochSecond);
        if (binarySearch < 0) {
            binarySearch = (-binarySearch) - 2;
        }
        return this.f10756e[binarySearch + 1];
    }

    public final List f(LocalDateTime localDateTime) {
        Object e5 = e(localDateTime);
        if (e5 instanceof b) {
            b bVar = (b) e5;
            if (!bVar.s()) {
                return j$.com.android.tools.r8.a.m(new Object[]{bVar.f10736c, bVar.f10737d});
            }
            return Collections.EMPTY_LIST;
        }
        return Collections.singletonList((ZoneOffset) e5);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0062, code lost:
    
        if (r8.s(r0) > 0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0085, code lost:
    
        if (r8.f10503b.d0() <= r0.f10503b.d0()) goto L44;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(LocalDateTime localDateTime) {
        Object obj = null;
        int i6 = 0;
        if (this.f10758g != null) {
            b[] b6 = b(localDateTime.f10502a.f10655a);
            if (b6.length == 0) {
                return g(this.f10758g.getOffset(localDateTime.w(this.f10753b[0]) * 1000));
            }
            int length = b6.length;
            while (i6 < length) {
                b bVar = b6[i6];
                Object a6 = a(localDateTime, bVar);
                if ((a6 instanceof b) || a6.equals(bVar.f10736c)) {
                    return a6;
                }
                i6++;
                obj = a6;
            }
            return obj;
        }
        if (this.f10754c.length == 0) {
            return this.f10753b[0];
        }
        if (this.f10757f.length > 0) {
            LocalDateTime localDateTime2 = this.f10755d[r0.length - 1];
            if (localDateTime2 == null) {
                long K6 = localDateTime.f10502a.K();
                long K7 = localDateTime2.f10502a.K();
                if (K6 <= K7) {
                    if (K6 == K7) {
                    }
                }
                b[] b7 = b(localDateTime.f10502a.f10655a);
                int length2 = b7.length;
                while (i6 < length2) {
                    b bVar2 = b7[i6];
                    Object a7 = a(localDateTime, bVar2);
                    if ((a7 instanceof b) || a7.equals(bVar2.f10736c)) {
                        return a7;
                    }
                    i6++;
                    obj = a7;
                }
                return obj;
            }
            localDateTime.getClass();
        }
        int binarySearch = Arrays.binarySearch(this.f10755d, localDateTime);
        if (binarySearch == -1) {
            return this.f10756e[0];
        }
        if (binarySearch < 0) {
            binarySearch = (-binarySearch) - 2;
        } else {
            Object[] objArr = this.f10755d;
            if (binarySearch < objArr.length - 1) {
                int i7 = binarySearch + 1;
                if (objArr[binarySearch].equals(objArr[i7])) {
                    binarySearch = i7;
                }
            }
        }
        if ((binarySearch & 1) == 0) {
            LocalDateTime[] localDateTimeArr = this.f10755d;
            LocalDateTime localDateTime3 = localDateTimeArr[binarySearch];
            LocalDateTime localDateTime4 = localDateTimeArr[binarySearch + 1];
            ZoneOffset[] zoneOffsetArr = this.f10756e;
            int i8 = binarySearch / 2;
            ZoneOffset zoneOffset = zoneOffsetArr[i8];
            ZoneOffset zoneOffset2 = zoneOffsetArr[i8 + 1];
            if (zoneOffset2.f10512b > zoneOffset.f10512b) {
                return new b(localDateTime3, zoneOffset, zoneOffset2);
            }
            return new b(localDateTime4, zoneOffset, zoneOffset2);
        }
        return this.f10756e[(binarySearch / 2) + 1];
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final b[] b(int i6) {
        j$.time.g A6;
        b[] bVarArr = f10751l;
        Integer valueOf = Integer.valueOf(i6);
        b[] bVarArr2 = (b[]) this.f10759h.get(valueOf);
        if (bVarArr2 != null) {
            return bVarArr2;
        }
        long j6 = 1;
        int i7 = 0;
        int i8 = 1;
        if (this.f10758g != null) {
            if (i6 < 1800) {
                return bVarArr;
            }
            LocalDateTime localDateTime = LocalDateTime.f10500c;
            j$.time.g b02 = j$.time.g.b0(i6 - 1, 12, 31);
            j$.time.temporal.a.HOUR_OF_DAY.X(0);
            long w6 = new LocalDateTime(b02, k.f10665h[0]).w(this.f10753b[0]);
            long j7 = 1000;
            int offset = this.f10758g.getOffset(w6 * 1000);
            long j8 = 31968000 + w6;
            while (w6 < j8) {
                long j9 = w6 + 7776000;
                long j10 = j7;
                if (offset != this.f10758g.getOffset(j9 * j10)) {
                    while (j9 - w6 > j6) {
                        long k6 = j$.com.android.tools.r8.a.k(j9 + w6, 2L);
                        if (this.f10758g.getOffset(k6 * j10) == offset) {
                            w6 = k6;
                        } else {
                            j9 = k6;
                        }
                        j6 = 1;
                    }
                    if (this.f10758g.getOffset(w6 * j10) == offset) {
                        w6 = j9;
                    }
                    ZoneOffset g6 = g(offset);
                    int offset2 = this.f10758g.getOffset(w6 * j10);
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
                this.f10759h.putIfAbsent(valueOf, bVarArr);
            }
            return bVarArr;
        }
        e[] eVarArr = this.f10757f;
        b[] bVarArr3 = new b[eVarArr.length];
        int i9 = 0;
        while (i9 < eVarArr.length) {
            e eVar = eVarArr[i9];
            byte b6 = eVar.f10741b;
            if (b6 < 0) {
                m mVar = eVar.f10740a;
                long j11 = i6;
                s.f10562c.getClass();
                int A7 = mVar.A(s.X(j11)) + 1 + eVar.f10741b;
                j$.time.g gVar = j$.time.g.f10653d;
                j$.time.temporal.a.YEAR.X(j11);
                j$.time.temporal.a.DAY_OF_MONTH.X(A7);
                A6 = j$.time.g.A(i6, mVar.getValue(), A7);
                DayOfWeek dayOfWeek = eVar.f10742c;
                if (dayOfWeek != null) {
                    A6 = A6.k(new o(dayOfWeek.getValue(), i8));
                }
            } else {
                m mVar2 = eVar.f10740a;
                j$.time.g gVar2 = j$.time.g.f10653d;
                j$.time.temporal.a.YEAR.X(i6);
                j$.time.temporal.a.DAY_OF_MONTH.X(b6);
                A6 = j$.time.g.A(i6, mVar2.getValue(), b6);
                DayOfWeek dayOfWeek2 = eVar.f10742c;
                if (dayOfWeek2 != null) {
                    A6 = A6.k(new o(dayOfWeek2.getValue(), i7));
                }
            }
            if (eVar.f10744e) {
                A6 = A6.f0(1L);
            }
            LocalDateTime I4 = LocalDateTime.I(A6, eVar.f10743d);
            d dVar = eVar.f10745f;
            ZoneOffset zoneOffset = eVar.f10746g;
            ZoneOffset zoneOffset2 = eVar.f10747h;
            int i10 = c.f10738a[dVar.ordinal()];
            if (i10 == 1) {
                I4 = I4.X(zoneOffset2.f10512b - ZoneOffset.UTC.f10512b);
            } else if (i10 == 2) {
                I4 = I4.X(zoneOffset2.f10512b - zoneOffset.f10512b);
            }
            bVarArr3[i9] = new b(I4, eVar.f10747h, eVar.f10748i);
            i9++;
            i7 = 0;
        }
        if (i6 < 2100) {
            this.f10759h.putIfAbsent(valueOf, bVarArr3);
        }
        return bVarArr3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (Objects.equals(this.f10758g, fVar.f10758g) && Arrays.equals(this.f10752a, fVar.f10752a) && Arrays.equals(this.f10753b, fVar.f10753b) && Arrays.equals(this.f10754c, fVar.f10754c) && Arrays.equals(this.f10756e, fVar.f10756e) && Arrays.equals(this.f10757f, fVar.f10757f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((Objects.hashCode(this.f10758g) ^ Arrays.hashCode(this.f10752a)) ^ Arrays.hashCode(this.f10753b)) ^ Arrays.hashCode(this.f10754c)) ^ Arrays.hashCode(this.f10756e)) ^ Arrays.hashCode(this.f10757f);
    }

    public final String toString() {
        TimeZone timeZone = this.f10758g;
        if (timeZone != null) {
            return "ZoneRules[timeZone=" + timeZone.getID() + "]";
        }
        return "ZoneRules[currentStandardOffset=" + this.f10753b[r0.length - 1] + "]";
    }
}
