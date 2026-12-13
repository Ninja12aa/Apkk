package j$.time.zone;

import j$.time.Instant;
import j$.time.LocalDateTime;
import j$.time.ZoneOffset;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.tika.mime.MimeTypesReaderMetKeys;
import org.apache.tika.pipes.pipesiterator.PipesIterator;

/* loaded from: classes2.dex */
public final class f implements Serializable {

    /* renamed from: i, reason: collision with root package name */
    private static final long[] f13259i = new long[0];

    /* renamed from: j, reason: collision with root package name */
    private static final e[] f13260j = new e[0];

    /* renamed from: k, reason: collision with root package name */
    private static final LocalDateTime[] f13261k = new LocalDateTime[0];
    private static final b[] l = new b[0];
    private static final long serialVersionUID = 3044319355680032515L;

    /* renamed from: a, reason: collision with root package name */
    private final long[] f13262a;

    /* renamed from: b, reason: collision with root package name */
    private final ZoneOffset[] f13263b;

    /* renamed from: c, reason: collision with root package name */
    private final long[] f13264c;

    /* renamed from: d, reason: collision with root package name */
    private final LocalDateTime[] f13265d;

    /* renamed from: e, reason: collision with root package name */
    private final ZoneOffset[] f13266e;

    /* renamed from: f, reason: collision with root package name */
    private final e[] f13267f;

    /* renamed from: g, reason: collision with root package name */
    private final TimeZone f13268g;

    /* renamed from: h, reason: collision with root package name */
    private final transient ConcurrentHashMap f13269h = new ConcurrentHashMap();

    public static f h(ZoneOffset zoneOffset) {
        Objects.requireNonNull(zoneOffset, MimeTypesReaderMetKeys.MATCH_OFFSET_ATTR);
        return new f(zoneOffset);
    }

    private f(long[] jArr, ZoneOffset[] zoneOffsetArr, long[] jArr2, ZoneOffset[] zoneOffsetArr2, e[] eVarArr) {
        this.f13262a = jArr;
        this.f13263b = zoneOffsetArr;
        this.f13264c = jArr2;
        this.f13266e = zoneOffsetArr2;
        this.f13267f = eVarArr;
        if (jArr2.length == 0) {
            this.f13265d = f13261k;
        } else {
            ArrayList arrayList = new ArrayList();
            int i9 = 0;
            while (i9 < jArr2.length) {
                int i10 = i9 + 1;
                b bVar = new b(jArr2[i9], zoneOffsetArr2[i9], zoneOffsetArr2[i10]);
                if (bVar.Y()) {
                    arrayList.add(bVar.s());
                    arrayList.add(bVar.q());
                } else {
                    arrayList.add(bVar.q());
                    arrayList.add(bVar.s());
                }
                i9 = i10;
            }
            this.f13265d = (LocalDateTime[]) arrayList.toArray(new LocalDateTime[arrayList.size()]);
        }
        this.f13268g = null;
    }

    private f(ZoneOffset zoneOffset) {
        ZoneOffset[] zoneOffsetArr = {zoneOffset};
        this.f13263b = zoneOffsetArr;
        long[] jArr = f13259i;
        this.f13262a = jArr;
        this.f13264c = jArr;
        this.f13265d = f13261k;
        this.f13266e = zoneOffsetArr;
        this.f13267f = f13260j;
        this.f13268g = null;
    }

    f(TimeZone timeZone) {
        ZoneOffset[] zoneOffsetArr = {i(timeZone.getRawOffset())};
        this.f13263b = zoneOffsetArr;
        long[] jArr = f13259i;
        this.f13262a = jArr;
        this.f13264c = jArr;
        this.f13265d = f13261k;
        this.f13266e = zoneOffsetArr;
        this.f13267f = f13260j;
        this.f13268g = timeZone;
    }

    private static ZoneOffset i(int i9) {
        return ZoneOffset.h0(i9 / PipesIterator.DEFAULT_QUEUE_SIZE);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new a(this.f13268g != null ? (byte) 100 : (byte) 1, this);
    }

    final void writeExternal(ObjectOutput objectOutput) {
        long[] jArr = this.f13262a;
        objectOutput.writeInt(jArr.length);
        for (long j9 : jArr) {
            a.c(j9, objectOutput);
        }
        for (ZoneOffset zoneOffset : this.f13263b) {
            a.d(zoneOffset, objectOutput);
        }
        long[] jArr2 = this.f13264c;
        objectOutput.writeInt(jArr2.length);
        for (long j10 : jArr2) {
            a.c(j10, objectOutput);
        }
        for (ZoneOffset zoneOffset2 : this.f13266e) {
            a.d(zoneOffset2, objectOutput);
        }
        e[] eVarArr = this.f13267f;
        objectOutput.writeByte(eVarArr.length);
        for (e eVar : eVarArr) {
            eVar.writeExternal(objectOutput);
        }
    }

    final void k(ObjectOutput objectOutput) {
        objectOutput.writeUTF(this.f13268g.getID());
    }

    static f j(ObjectInput objectInput) {
        int readInt = objectInput.readInt();
        long[] jArr = f13259i;
        long[] jArr2 = readInt == 0 ? jArr : new long[readInt];
        for (int i9 = 0; i9 < readInt; i9++) {
            jArr2[i9] = a.a(objectInput);
        }
        int i10 = readInt + 1;
        ZoneOffset[] zoneOffsetArr = new ZoneOffset[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            zoneOffsetArr[i11] = a.b(objectInput);
        }
        int readInt2 = objectInput.readInt();
        if (readInt2 != 0) {
            jArr = new long[readInt2];
        }
        long[] jArr3 = jArr;
        for (int i12 = 0; i12 < readInt2; i12++) {
            jArr3[i12] = a.a(objectInput);
        }
        int i13 = readInt2 + 1;
        ZoneOffset[] zoneOffsetArr2 = new ZoneOffset[i13];
        for (int i14 = 0; i14 < i13; i14++) {
            zoneOffsetArr2[i14] = a.b(objectInput);
        }
        int readByte = objectInput.readByte();
        e[] eVarArr = readByte == 0 ? f13260j : new e[readByte];
        for (int i15 = 0; i15 < readByte; i15++) {
            eVarArr[i15] = e.b(objectInput);
        }
        return new f(jArr2, zoneOffsetArr, jArr3, zoneOffsetArr2, eVarArr);
    }

    public final ZoneOffset d(Instant instant) {
        TimeZone timeZone = this.f13268g;
        if (timeZone != null) {
            return i(timeZone.getOffset(instant.toEpochMilli()));
        }
        long[] jArr = this.f13264c;
        if (jArr.length == 0) {
            return this.f13263b[0];
        }
        long K8 = instant.K();
        int length = this.f13267f.length;
        ZoneOffset[] zoneOffsetArr = this.f13266e;
        if (length > 0 && K8 > jArr[jArr.length - 1]) {
            b[] b9 = b(c(K8, zoneOffsetArr[zoneOffsetArr.length - 1]));
            b bVar = null;
            for (int i9 = 0; i9 < b9.length; i9++) {
                bVar = b9[i9];
                if (K8 < bVar.Q()) {
                    return bVar.U();
                }
            }
            return bVar.K();
        }
        int binarySearch = Arrays.binarySearch(jArr, K8);
        if (binarySearch < 0) {
            binarySearch = (-binarySearch) - 2;
        }
        return zoneOffsetArr[binarySearch + 1];
    }

    public final List g(LocalDateTime localDateTime) {
        Object e9 = e(localDateTime);
        if (e9 instanceof b) {
            return ((b) e9).V();
        }
        return Collections.singletonList((ZoneOffset) e9);
    }

    public final b f(LocalDateTime localDateTime) {
        Object e9 = e(localDateTime);
        if (e9 instanceof b) {
            return (b) e9;
        }
        return null;
    }

    private Object e(LocalDateTime localDateTime) {
        Object obj = null;
        ZoneOffset[] zoneOffsetArr = this.f13263b;
        int i9 = 0;
        TimeZone timeZone = this.f13268g;
        if (timeZone != null) {
            b[] b9 = b(localDateTime.f0());
            if (b9.length == 0) {
                return i(timeZone.getOffset(localDateTime.b0(zoneOffsetArr[0]) * 1000));
            }
            int length = b9.length;
            while (i9 < length) {
                b bVar = b9[i9];
                Object a2 = a(localDateTime, bVar);
                if ((a2 instanceof b) || a2.equals(bVar.U())) {
                    return a2;
                }
                i9++;
                obj = a2;
            }
            return obj;
        }
        if (this.f13264c.length == 0) {
            return zoneOffsetArr[0];
        }
        int length2 = this.f13267f.length;
        LocalDateTime[] localDateTimeArr = this.f13265d;
        if (length2 > 0 && localDateTime.g0(localDateTimeArr[localDateTimeArr.length - 1])) {
            b[] b10 = b(localDateTime.f0());
            int length3 = b10.length;
            while (i9 < length3) {
                b bVar2 = b10[i9];
                Object a4 = a(localDateTime, bVar2);
                if ((a4 instanceof b) || a4.equals(bVar2.U())) {
                    return a4;
                }
                i9++;
                obj = a4;
            }
            return obj;
        }
        int binarySearch = Arrays.binarySearch(localDateTimeArr, localDateTime);
        ZoneOffset[] zoneOffsetArr2 = this.f13266e;
        if (binarySearch == -1) {
            return zoneOffsetArr2[0];
        }
        if (binarySearch < 0) {
            binarySearch = (-binarySearch) - 2;
        } else if (binarySearch < localDateTimeArr.length - 1) {
            int i10 = binarySearch + 1;
            if (localDateTimeArr[binarySearch].equals(localDateTimeArr[i10])) {
                binarySearch = i10;
            }
        }
        if ((binarySearch & 1) == 0) {
            LocalDateTime localDateTime2 = localDateTimeArr[binarySearch];
            LocalDateTime localDateTime3 = localDateTimeArr[binarySearch + 1];
            int i11 = binarySearch / 2;
            ZoneOffset zoneOffset = zoneOffsetArr2[i11];
            ZoneOffset zoneOffset2 = zoneOffsetArr2[i11 + 1];
            if (zoneOffset2.e0() > zoneOffset.e0()) {
                return new b(localDateTime2, zoneOffset, zoneOffset2);
            }
            return new b(localDateTime3, zoneOffset, zoneOffset2);
        }
        return zoneOffsetArr2[(binarySearch / 2) + 1];
    }

    private static Object a(LocalDateTime localDateTime, b bVar) {
        LocalDateTime s5 = bVar.s();
        if (bVar.Y()) {
            if (localDateTime.h0(s5)) {
                return bVar.U();
            }
            if (!localDateTime.h0(bVar.q())) {
                return bVar.K();
            }
        } else {
            if (!localDateTime.h0(s5)) {
                return bVar.K();
            }
            if (localDateTime.h0(bVar.q())) {
                return bVar.U();
            }
        }
        return bVar;
    }

    private b[] b(int i9) {
        Integer valueOf = Integer.valueOf(i9);
        ConcurrentHashMap concurrentHashMap = this.f13269h;
        b[] bVarArr = (b[]) concurrentHashMap.get(valueOf);
        if (bVarArr != null) {
            return bVarArr;
        }
        TimeZone timeZone = this.f13268g;
        if (timeZone != null) {
            b[] bVarArr2 = l;
            if (i9 < 1800) {
                return bVarArr2;
            }
            long b02 = LocalDateTime.i0(i9 - 1).b0(this.f13263b[0]);
            long j9 = 1000;
            int offset = timeZone.getOffset(b02 * 1000);
            long j10 = 31968000 + b02;
            while (b02 < j10) {
                long j11 = 7776000 + b02;
                long j12 = j9;
                if (offset != timeZone.getOffset(j11 * j12)) {
                    while (j11 - b02 > 1) {
                        int i10 = offset;
                        long floorDiv = Math.floorDiv(j11 + b02, 2L);
                        if (timeZone.getOffset(floorDiv * j12) == i10) {
                            b02 = floorDiv;
                        } else {
                            j11 = floorDiv;
                        }
                        offset = i10;
                    }
                    int i11 = offset;
                    if (timeZone.getOffset(b02 * j12) == i11) {
                        b02 = j11;
                    }
                    ZoneOffset i12 = i(i11);
                    offset = timeZone.getOffset(b02 * j12);
                    ZoneOffset i13 = i(offset);
                    if (c(b02, i13) == i9) {
                        bVarArr2 = (b[]) Arrays.copyOf(bVarArr2, bVarArr2.length + 1);
                        bVarArr2[bVarArr2.length - 1] = new b(b02, i12, i13);
                    }
                } else {
                    b02 = j11;
                }
                j9 = j12;
            }
            if (1916 <= i9 && i9 < 2100) {
                concurrentHashMap.putIfAbsent(valueOf, bVarArr2);
            }
            return bVarArr2;
        }
        e[] eVarArr = this.f13267f;
        b[] bVarArr3 = new b[eVarArr.length];
        for (int i14 = 0; i14 < eVarArr.length; i14++) {
            bVarArr3[i14] = eVarArr[i14].a(i9);
        }
        if (i9 < 2100) {
            concurrentHashMap.putIfAbsent(valueOf, bVarArr3);
        }
        return bVarArr3;
    }

    private static int c(long j9, ZoneOffset zoneOffset) {
        return j$.time.h.n0(Math.floorDiv(j9 + zoneOffset.e0(), 86400)).f0();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (Objects.equals(this.f13268g, fVar.f13268g) && Arrays.equals(this.f13262a, fVar.f13262a) && Arrays.equals(this.f13263b, fVar.f13263b) && Arrays.equals(this.f13264c, fVar.f13264c) && Arrays.equals(this.f13266e, fVar.f13266e) && Arrays.equals(this.f13267f, fVar.f13267f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((Objects.hashCode(this.f13268g) ^ Arrays.hashCode(this.f13262a)) ^ Arrays.hashCode(this.f13263b)) ^ Arrays.hashCode(this.f13264c)) ^ Arrays.hashCode(this.f13266e)) ^ Arrays.hashCode(this.f13267f);
    }

    public final String toString() {
        TimeZone timeZone = this.f13268g;
        if (timeZone != null) {
            return "ZoneRules[timeZone=" + timeZone.getID() + "]";
        }
        return "ZoneRules[currentStandardOffset=" + this.f13263b[r1.length - 1] + "]";
    }
}
