package j$.util.stream;

import j$.util.Optional;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.IntBinaryOperator;
import java.util.function.IntFunction;
import java.util.function.LongBinaryOperator;
import java.util.function.LongFunction;
import java.util.function.ObjIntConsumer;
import java.util.function.ObjLongConsumer;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.ToIntFunction;
import java.util.function.ToLongFunction;

/* loaded from: classes2.dex */
public final /* synthetic */ class e0 implements Predicate, Supplier, IntFunction, ToIntFunction, IntBinaryOperator, ObjIntConsumer, BiConsumer, ObjLongConsumer, LongBinaryOperator, ToLongFunction, LongFunction, Consumer {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12606a;

    public /* synthetic */ e0(int i6) {
        this.f12606a = i6;
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public void n(Object obj) {
    }

    public /* synthetic */ Predicate and(Predicate predicate) {
        switch (this.f12606a) {
            case 0:
                return j$.com.android.tools.r8.a.b(this, predicate);
            case 1:
            default:
                return j$.com.android.tools.r8.a.b(this, predicate);
            case 2:
                return j$.com.android.tools.r8.a.b(this, predicate);
        }
    }

    public /* synthetic */ BiConsumer andThen(BiConsumer biConsumer) {
        switch (this.f12606a) {
            case 12:
                return j$.com.android.tools.r8.a.c(this, biConsumer);
            case 17:
                return j$.com.android.tools.r8.a.c(this, biConsumer);
            case 21:
                return j$.com.android.tools.r8.a.c(this, biConsumer);
            default:
                return j$.com.android.tools.r8.a.c(this, biConsumer);
        }
    }

    public /* synthetic */ Consumer andThen(Consumer consumer) {
        return j$.com.android.tools.r8.a.e(this, consumer);
    }

    @Override // java.util.function.LongFunction
    public Object apply(long j6) {
        return Long.valueOf(j6);
    }

    @Override // java.util.function.IntBinaryOperator
    public int applyAsInt(int i6, int i7) {
        switch (this.f12606a) {
            case 10:
                return Math.min(i6, i7);
            case 13:
                return i6 + i7;
            default:
                return Math.max(i6, i7);
        }
    }

    @Override // java.util.function.LongBinaryOperator
    public long applyAsLong(long j6, long j7) {
        switch (this.f12606a) {
            case 19:
                return Math.min(j6, j7);
            case 27:
                return Math.max(j6, j7);
            default:
                return j6 + j7;
        }
    }

    public /* synthetic */ Predicate or(Predicate predicate) {
        switch (this.f12606a) {
            case 0:
                return j$.com.android.tools.r8.a.r(this, predicate);
            case 1:
            default:
                return j$.com.android.tools.r8.a.r(this, predicate);
            case 2:
                return j$.com.android.tools.r8.a.r(this, predicate);
        }
    }

    public Predicate negate() {
        switch (this.f12606a) {
            case 0:
                return new j$.util.r(1, this);
            case 1:
            default:
                return new j$.util.r(1, this);
            case 2:
                return new j$.util.r(1, this);
        }
    }

    @Override // java.util.function.Predicate
    public boolean test(Object obj) {
        switch (this.f12606a) {
            case 0:
                return ((j$.util.e0) obj).f12454a;
            case 1:
            default:
                return ((Optional) obj).f12366a != null;
            case 2:
                return ((j$.util.f0) obj).f12461a;
        }
    }

    @Override // java.util.function.ToLongFunction
    public long applyAsLong(Object obj) {
        return ((Long) obj).longValue();
    }

    @Override // java.util.function.ToIntFunction
    public int applyAsInt(Object obj) {
        return ((Integer) obj).intValue();
    }

    @Override // java.util.function.Supplier
    public Object get() {
        switch (this.f12606a) {
            case 1:
                return new Object();
            case 3:
                return new Object();
            case 5:
                return new Object();
            case 15:
                return new long[2];
            default:
                return new long[2];
        }
    }

    @Override // java.util.function.ObjLongConsumer
    public void accept(Object obj, long j6) {
        switch (this.f12606a) {
            case 18:
                ((j$.util.c0) obj).accept(j6);
                return;
            default:
                long[] jArr = (long[]) obj;
                jArr[0] = jArr[0] + 1;
                jArr[1] = jArr[1] + j6;
                return;
        }
    }

    @Override // java.util.function.BiConsumer
    public void accept(Object obj, Object obj2) {
        switch (this.f12606a) {
            case 12:
                ((j$.util.z) obj).a((j$.util.z) obj2);
                return;
            case 17:
                long[] jArr = (long[]) obj;
                long[] jArr2 = (long[]) obj2;
                jArr[0] = jArr[0] + jArr2[0];
                jArr[1] = jArr[1] + jArr2[1];
                return;
            case 21:
                ((j$.util.c0) obj).a((j$.util.c0) obj2);
                return;
            default:
                long[] jArr3 = (long[]) obj;
                long[] jArr4 = (long[]) obj2;
                jArr3[0] = jArr3[0] + jArr4[0];
                jArr3[1] = jArr3[1] + jArr4[1];
                return;
        }
    }

    @Override // java.util.function.ObjIntConsumer
    public void accept(Object obj, int i6) {
        switch (this.f12606a) {
            case 11:
                ((j$.util.z) obj).accept(i6);
                return;
            default:
                long[] jArr = (long[]) obj;
                jArr[0] = jArr[0] + 1;
                jArr[1] = jArr[1] + i6;
                return;
        }
    }

    @Override // java.util.function.IntFunction
    public Object apply(int i6) {
        switch (this.f12606a) {
            case 6:
                return new Object[i6];
            case 7:
                return new Integer[i6];
            case 8:
            default:
                return new Long[i6];
            case 9:
                return Integer.valueOf(i6);
        }
    }
}
