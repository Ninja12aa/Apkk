package j$.com.android.tools.r8;

import j$.time.ZoneId;
import j$.util.C1206d;
import j$.util.C1207e;
import j$.util.C1208f;
import j$.util.C1209g;
import j$.util.Spliterator;
import j$.util.concurrent.l;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.OptionalLong;
import java.util.TimeZone;
import sun.misc.Unsafe;

/* loaded from: classes2.dex */
public abstract /* synthetic */ class a {
    public static /* synthetic */ List m(Object[] objArr) {
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            Objects.requireNonNull(obj);
            arrayList.add(obj);
        }
        return Collections.unmodifiableList(arrayList);
    }

    public static /* synthetic */ boolean n(Unsafe unsafe, Object obj, long j, l lVar) {
        while (true) {
            Unsafe unsafe2 = unsafe;
            Object obj2 = obj;
            long j6 = j;
            l lVar2 = lVar;
            if (unsafe2.compareAndSwapObject(obj2, j6, (Object) null, lVar2)) {
                return true;
            }
            if (unsafe2.getObject(obj2, j6) != null) {
                return false;
            }
            unsafe = unsafe2;
            obj = obj2;
            j = j6;
            lVar = lVar2;
        }
    }

    public static C1206d c(Optional optional) {
        if (optional == null) {
            return null;
        }
        if (!optional.isPresent()) {
            return C1206d.f10879b;
        }
        return new C1206d(optional.get());
    }

    public static C1207e d(OptionalDouble optionalDouble) {
        if (optionalDouble == null) {
            return null;
        }
        if (!optionalDouble.isPresent()) {
            return C1207e.f10881c;
        }
        return new C1207e(optionalDouble.getAsDouble());
    }

    public static C1209g f(OptionalLong optionalLong) {
        if (optionalLong == null) {
            return null;
        }
        if (!optionalLong.isPresent()) {
            return C1209g.f10887c;
        }
        return new C1209g(optionalLong.getAsLong());
    }

    public static C1208f e(OptionalInt optionalInt) {
        if (optionalInt == null) {
            return null;
        }
        if (!optionalInt.isPresent()) {
            return C1208f.f10884c;
        }
        return new C1208f(optionalInt.getAsInt());
    }

    public static String o(Object obj, Object obj2) {
        String str;
        String obj3;
        String str2 = "null";
        if (obj == null || (str = obj.toString()) == null) {
            str = "null";
        }
        int length = str.length();
        if (obj2 != null && (obj3 = obj2.toString()) != null) {
            str2 = obj3;
        }
        int length2 = str2.length();
        char[] cArr = new char[length + length2 + 1];
        str.getChars(0, length, cArr, 0);
        cArr[length] = '=';
        str2.getChars(0, length2, cArr, length + 1);
        return new String(cArr);
    }

    public static OptionalDouble h(C1207e c1207e) {
        if (c1207e == null) {
            return null;
        }
        boolean z3 = c1207e.f10882a;
        if (!z3) {
            return OptionalDouble.empty();
        }
        if (z3) {
            return OptionalDouble.of(c1207e.f10883b);
        }
        throw new NoSuchElementException("No value present");
    }

    public static OptionalInt i(C1208f c1208f) {
        if (c1208f == null) {
            return null;
        }
        boolean z3 = c1208f.f10885a;
        if (!z3) {
            return OptionalInt.empty();
        }
        if (z3) {
            return OptionalInt.of(c1208f.f10886b);
        }
        throw new NoSuchElementException("No value present");
    }

    public static OptionalLong j(C1209g c1209g) {
        if (c1209g == null) {
            return null;
        }
        boolean z3 = c1209g.f10888a;
        if (!z3) {
            return OptionalLong.empty();
        }
        if (z3) {
            return OptionalLong.of(c1209g.f10889b);
        }
        throw new NoSuchElementException("No value present");
    }

    public static Optional g(C1206d c1206d) {
        if (c1206d == null) {
            return null;
        }
        Object obj = c1206d.f10880a;
        if (obj == null) {
            return Optional.empty();
        }
        if (obj != null) {
            return Optional.of(obj);
        }
        throw new NoSuchElementException("No value present");
    }

    public static j$.time.a r() {
        String id = TimeZone.getDefault().getID();
        Map map = ZoneId.f10507a;
        Objects.requireNonNull(id, "zoneId");
        Objects.requireNonNull(map, "aliasMap");
        String str = (String) map.get(id);
        if (str != null) {
            id = str;
        }
        return new j$.time.a(ZoneId.of(id));
    }

    public Spliterator trySplit() {
        return null;
    }

    public boolean tryAdvance(Object obj) {
        Objects.requireNonNull(obj);
        return false;
    }

    public static long a(long j, long j6) {
        long j7 = j + j6;
        if (((j ^ j7) & (j6 ^ j7)) >= 0) {
            return j7;
        }
        throw new ArithmeticException("long overflow");
    }

    public void forEachRemaining(Object obj) {
        Objects.requireNonNull(obj);
    }

    public long estimateSize() {
        return 0L;
    }

    public int characteristics() {
        return 16448;
    }

    public static long q(long j, long j6) {
        long j7 = j - j6;
        if (((j ^ j7) & (j6 ^ j)) >= 0) {
            return j7;
        }
        throw new ArithmeticException("long overflow");
    }

    public static long p(long j, long j6) {
        long j7 = j * j6;
        if (((Math.abs(j) | Math.abs(j6)) >>> 31) == 0 || ((j6 == 0 || j7 / j6 == j) && !(j == Long.MIN_VALUE && j6 == -1))) {
            return j7;
        }
        throw new ArithmeticException("long overflow");
    }

    public static long k(long j, long j6) {
        long j7 = j / j6;
        return ((j ^ j6) >= 0 || j6 * j7 == j) ? j7 : j7 - 1;
    }

    public static long l(long j, long j6) {
        return j - (k(j, j6) * j6);
    }

    public static int b(long j, long j6) {
        if (j < j6) {
            return -1;
        }
        return j == j6 ? 0 : 1;
    }
}
