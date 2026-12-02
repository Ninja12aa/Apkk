package j$.com.android.tools.r8;

import com.onesignal.outcomes.OSOutcomeConstants;
import j$.time.ZoneOffset;
import j$.time.chrono.b0;
import j$.time.chrono.h0;
import j$.time.chrono.i;
import j$.time.chrono.j;
import j$.time.chrono.m;
import j$.time.chrono.n;
import j$.time.chrono.p;
import j$.time.chrono.w;
import j$.time.temporal.q;
import j$.time.temporal.r;
import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import j$.util.concurrent.l;
import j$.util.concurrent.t;
import j$.util.function.b;
import j$.util.function.d;
import j$.util.function.e;
import j$.util.function.f;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.concurrent.ConcurrentMap;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import java.util.function.Function;
import java.util.function.IntConsumer;
import java.util.function.LongConsumer;
import java.util.function.Predicate;
import sun.misc.Unsafe;

/* loaded from: classes2.dex */
public abstract /* synthetic */ class a {
    public static /* synthetic */ long A(long j6, long j7) {
        long j8 = j6 + j7;
        if (((j7 ^ j6) < 0) || ((j6 ^ j8) >= 0)) {
            return j8;
        }
        throw new ArithmeticException();
    }

    public static /* synthetic */ Map.Entry B(Object obj, Object obj2) {
        return new AbstractMap.SimpleImmutableEntry(Objects.requireNonNull(obj), Objects.requireNonNull(obj2));
    }

    public static /* synthetic */ boolean C(Unsafe unsafe, Object obj, long j6, l lVar) {
        while (true) {
            Unsafe unsafe2 = unsafe;
            Object obj2 = obj;
            long j7 = j6;
            l lVar2 = lVar;
            if (unsafe2.compareAndSwapObject(obj2, j7, (Object) null, lVar2)) {
                return true;
            }
            if (unsafe2.getObject(obj2, j7) != null) {
                return false;
            }
            unsafe = unsafe2;
            obj = obj2;
            j6 = j7;
            lVar = lVar2;
        }
    }

    public static /* synthetic */ long D(long j6, long j7) {
        long j8 = j6 % j7;
        if (j8 == 0) {
            return 0L;
        }
        return (((j6 ^ j7) >> 63) | 1) > 0 ? j8 : j8 + j7;
    }

    public static /* synthetic */ long E(long j6, long j7) {
        long j8 = j6 / j7;
        return (j6 - (j7 * j8) != 0 && (((j6 ^ j7) >> 63) | 1) < 0) ? j8 - 1 : j8;
    }

    public static /* synthetic */ long F(long j6, long j7) {
        long j8 = j6 - j7;
        if (((j7 ^ j6) >= 0) || ((j6 ^ j8) >= 0)) {
            return j8;
        }
        throw new ArithmeticException();
    }

    public static /* synthetic */ long z(long j6, int i6) {
        long j7 = i6;
        int numberOfLeadingZeros = Long.numberOfLeadingZeros(~j7) + Long.numberOfLeadingZeros(j7) + Long.numberOfLeadingZeros(~j6) + Long.numberOfLeadingZeros(j6);
        if (numberOfLeadingZeros > 65) {
            return j6 * j7;
        }
        if (numberOfLeadingZeros >= 64) {
            if ((j7 != Long.MIN_VALUE) | (j6 >= 0)) {
                long j8 = j6 * j7;
                if (j6 == 0 || j8 / j6 == j7) {
                    return j8;
                }
            }
        }
        throw new ArithmeticException();
    }

    public static t e(Consumer consumer, Consumer consumer2) {
        Objects.requireNonNull(consumer2);
        return new t(3, consumer, consumer2);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [j$.util.function.b] */
    public static b f(final DoubleConsumer doubleConsumer, final DoubleConsumer doubleConsumer2) {
        Objects.requireNonNull(doubleConsumer2);
        return new DoubleConsumer() { // from class: j$.util.function.b
            public final /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer3) {
                return j$.com.android.tools.r8.a.f(this, doubleConsumer3);
            }

            @Override // java.util.function.DoubleConsumer
            public final void accept(double d6) {
                DoubleConsumer.this.accept(d6);
                doubleConsumer2.accept(d6);
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [j$.util.function.d] */
    public static d g(final IntConsumer intConsumer, final IntConsumer intConsumer2) {
        Objects.requireNonNull(intConsumer2);
        return new IntConsumer() { // from class: j$.util.function.d
            public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer3) {
                return j$.com.android.tools.r8.a.g(this, intConsumer3);
            }

            @Override // java.util.function.IntConsumer
            public final void accept(int i6) {
                IntConsumer.this.accept(i6);
                intConsumer2.accept(i6);
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [j$.util.function.e] */
    public static e h(final LongConsumer longConsumer, final LongConsumer longConsumer2) {
        Objects.requireNonNull(longConsumer2);
        return new LongConsumer() { // from class: j$.util.function.e
            public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer3) {
                return j$.com.android.tools.r8.a.h(this, longConsumer3);
            }

            @Override // java.util.function.LongConsumer
            public final void accept(long j6) {
                LongConsumer.this.accept(j6);
                longConsumer2.accept(j6);
            }
        };
    }

    public static f b(Predicate predicate, Predicate predicate2) {
        Objects.requireNonNull(predicate2);
        return new f(predicate, predicate2, 0);
    }

    public static t c(BiConsumer biConsumer, BiConsumer biConsumer2) {
        Objects.requireNonNull(biConsumer2);
        return new t(1, biConsumer, biConsumer2);
    }

    public static t d(BiFunction biFunction, Function function) {
        Objects.requireNonNull(function);
        return new t(biFunction, function);
    }

    public static f r(Predicate predicate, Predicate predicate2) {
        Objects.requireNonNull(predicate2);
        return new f(predicate, predicate2, 1);
    }

    public static void l(ConcurrentMap concurrentMap, BiConsumer biConsumer) {
        Objects.requireNonNull(biConsumer);
        for (Map.Entry entry : concurrentMap.entrySet()) {
            try {
                biConsumer.accept(entry.getKey(), entry.getValue());
            } catch (IllegalStateException unused) {
            }
        }
    }

    public static String G(Object obj, Object obj2) {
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

    public static boolean q(n nVar, q qVar) {
        return qVar instanceof j$.time.temporal.a ? qVar == j$.time.temporal.a.ERA : qVar != null && qVar.h(nVar);
    }

    public static m y(j$.time.temporal.n nVar) {
        Objects.requireNonNull(nVar, "temporal");
        Object obj = (m) nVar.k(r.f12309b);
        j$.time.chrono.t tVar = j$.time.chrono.t.f12181c;
        if (obj == null) {
            obj = Objects.requireNonNull(tVar, "defaultObj");
        }
        return (m) obj;
    }

    public static int m(j jVar, q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            int i6 = i.f12156a[((j$.time.temporal.a) qVar).ordinal()];
            if (i6 == 1) {
                throw new RuntimeException("Invalid field 'InstantSeconds' for get() method, use getLong() instead");
            }
            if (i6 != 2) {
                return jVar.o().h(qVar);
            }
            return jVar.g().f12132b;
        }
        return r.a(jVar, qVar);
    }

    public static int n(n nVar, q qVar) {
        if (qVar == j$.time.temporal.a.ERA) {
            return nVar.getValue();
        }
        return r.a(nVar, qVar);
    }

    public static long o(n nVar, q qVar) {
        if (qVar == j$.time.temporal.a.ERA) {
            return nVar.getValue();
        }
        if (qVar instanceof j$.time.temporal.a) {
            throw new RuntimeException(j$.time.b.a("Unsupported field: ", qVar));
        }
        return qVar.k(nVar);
    }

    public static m H(String str) {
        ConcurrentHashMap concurrentHashMap = j$.time.chrono.a.f12136a;
        Objects.requireNonNull(str, OSOutcomeConstants.OUTCOME_ID);
        while (true) {
            ConcurrentHashMap concurrentHashMap2 = j$.time.chrono.a.f12136a;
            m mVar = (m) concurrentHashMap2.get(str);
            if (mVar == null) {
                mVar = (m) j$.time.chrono.a.f12137b.get(str);
            }
            if (mVar != null) {
                return mVar;
            }
            if (concurrentHashMap2.get("ISO") != null) {
                Iterator it = ServiceLoader.load(m.class).iterator();
                while (it.hasNext()) {
                    m mVar2 = (m) it.next();
                    if (str.equals(mVar2.getId()) || str.equals(mVar2.m())) {
                        return mVar2;
                    }
                }
                throw new RuntimeException("Unknown chronology: " + str);
            }
            p pVar = p.f12165l;
            pVar.getClass();
            j$.time.chrono.a.h(pVar, "Hijrah-umalqura");
            w wVar = w.f12184c;
            wVar.getClass();
            j$.time.chrono.a.h(wVar, "Japanese");
            b0 b0Var = b0.f12139c;
            b0Var.getClass();
            j$.time.chrono.a.h(b0Var, "Minguo");
            h0 h0Var = h0.f12155c;
            h0Var.getClass();
            j$.time.chrono.a.h(h0Var, "ThaiBuddhist");
            try {
                for (j$.time.chrono.a aVar : Arrays.asList(new j$.time.chrono.a[0])) {
                    if (!aVar.getId().equals("ISO")) {
                        j$.time.chrono.a.h(aVar, aVar.getId());
                    }
                }
                j$.time.chrono.t tVar = j$.time.chrono.t.f12181c;
                tVar.getClass();
                j$.time.chrono.a.h(tVar, "ISO");
            } catch (Throwable th) {
                throw new ServiceConfigurationError(th.getMessage(), th);
            }
        }
    }

    public static Object v(n nVar, j$.time.format.a aVar) {
        if (aVar == r.f12310c) {
            return j$.time.temporal.b.ERAS;
        }
        return r.c(nVar, aVar);
    }

    public static Object t(j$.time.chrono.e eVar, j$.time.format.a aVar) {
        if (aVar == r.f12308a || aVar == r.f12312e || aVar == r.f12311d) {
            return null;
        }
        if (aVar == r.f12314g) {
            return eVar.b();
        }
        if (aVar == r.f12309b) {
            return eVar.a();
        }
        if (aVar == r.f12310c) {
            return j$.time.temporal.b.NANOS;
        }
        return aVar.a(eVar);
    }

    public static boolean p(j$.time.chrono.b bVar, q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) qVar).isDateBased();
        }
        return qVar != null && qVar.h(bVar);
    }

    public static long w(j$.time.chrono.e eVar, ZoneOffset zoneOffset) {
        Objects.requireNonNull(zoneOffset, "offset");
        return ((eVar.f().w() * 86400) + eVar.b().N()) - zoneOffset.f12132b;
    }

    public static Object u(j jVar, j$.time.format.a aVar) {
        if (aVar == r.f12312e || aVar == r.f12308a) {
            return jVar.u();
        }
        if (aVar == r.f12311d) {
            return jVar.g();
        }
        if (aVar == r.f12314g) {
            return jVar.b();
        }
        if (aVar == r.f12309b) {
            return jVar.a();
        }
        if (aVar == r.f12310c) {
            return j$.time.temporal.b.NANOS;
        }
        return aVar.a(jVar);
    }

    public static int j(j$.time.chrono.e eVar, j$.time.chrono.e eVar2) {
        int compareTo = eVar.f().compareTo(eVar2.f());
        return (compareTo == 0 && (compareTo = eVar.b().compareTo(eVar2.b())) == 0) ? ((j$.time.chrono.a) eVar.a()).getId().compareTo(eVar2.a().getId()) : compareTo;
    }

    public static Object s(j$.time.chrono.b bVar, j$.time.format.a aVar) {
        if (aVar == r.f12308a || aVar == r.f12312e || aVar == r.f12311d || aVar == r.f12314g) {
            return null;
        }
        if (aVar == r.f12309b) {
            return bVar.a();
        }
        if (aVar == r.f12310c) {
            return j$.time.temporal.b.DAYS;
        }
        return aVar.a(bVar);
    }

    public static j$.time.temporal.m a(j$.time.chrono.b bVar, j$.time.temporal.m mVar) {
        return mVar.c(bVar.w(), j$.time.temporal.a.EPOCH_DAY);
    }

    public static long x(j jVar) {
        return ((jVar.f().w() * 86400) + jVar.b().N()) - jVar.g().f12132b;
    }

    public static int k(j jVar, j jVar2) {
        int compare = Long.compare(jVar.A(), jVar2.A());
        return (compare == 0 && (compare = jVar.b().f12266d - jVar2.b().f12266d) == 0 && (compare = jVar.o().compareTo(jVar2.o())) == 0 && (compare = jVar.u().getId().compareTo(jVar2.u().getId())) == 0) ? ((j$.time.chrono.a) jVar.a()).getId().compareTo(jVar2.a().getId()) : compare;
    }

    public static int i(j$.time.chrono.b bVar, j$.time.chrono.b bVar2) {
        int compare = Long.compare(bVar.w(), bVar2.w());
        if (compare != 0) {
            return compare;
        }
        return ((j$.time.chrono.a) bVar.a()).getId().compareTo(bVar2.a().getId());
    }
}
