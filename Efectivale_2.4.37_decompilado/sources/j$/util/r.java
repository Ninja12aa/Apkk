package j$.util;

import j$.util.stream.IntStream;
import j$.util.stream.d8;
import j$.util.stream.k5;
import j$.util.stream.k7;
import j$.util.stream.m7;
import j$.util.stream.o7;
import j$.util.stream.v6;
import j$.util.stream.w6;
import j$.util.stream.x6;
import java.util.List;
import java.util.Map;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.DoubleFunction;
import java.util.function.Function;
import java.util.function.LongFunction;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.DoubleStream;
import java.util.stream.LongStream;
import java.util.stream.Stream;

/* loaded from: classes2.dex */
public final /* synthetic */ class r implements Consumer, Predicate, Supplier, DoubleFunction, Function, LongFunction, BooleanSupplier {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12525a;

    /* renamed from: b, reason: collision with root package name */
    public Object f12526b;

    public /* synthetic */ r(int i6) {
        this.f12525a = i6;
    }

    public /* synthetic */ r(int i6, Object obj) {
        this.f12525a = i6;
        this.f12526b = obj;
    }

    public /* synthetic */ Predicate and(Predicate predicate) {
        return j$.com.android.tools.r8.a.b(this, predicate);
    }

    public /* synthetic */ Consumer andThen(Consumer consumer) {
        switch (this.f12525a) {
            case 0:
                return j$.com.android.tools.r8.a.e(this, consumer);
            case 7:
                return j$.com.android.tools.r8.a.e(this, consumer);
            default:
                return j$.com.android.tools.r8.a.e(this, consumer);
        }
    }

    public /* synthetic */ Predicate or(Predicate predicate) {
        return j$.com.android.tools.r8.a.r(this, predicate);
    }

    public Function compose(Function function) {
        Objects.requireNonNull(function);
        return new j$.util.function.c(this, function, 1);
    }

    public Predicate negate() {
        return new r(1, this);
    }

    @Override // java.util.function.Predicate
    public boolean test(Object obj) {
        return !((Predicate) this.f12526b).test(obj);
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        Object apply = ((Function) this.f12526b).apply(obj);
        if (apply == null) {
            return null;
        }
        if (apply instanceof x6) {
            return w6.f((x6) apply);
        }
        if (apply instanceof Stream) {
            return v6.f((Stream) apply);
        }
        if (apply instanceof IntStream) {
            return IntStream.Wrapper.convert((IntStream) apply);
        }
        if (apply instanceof java.util.stream.IntStream) {
            return IntStream.VivifiedWrapper.convert((java.util.stream.IntStream) apply);
        }
        if (apply instanceof j$.util.stream.b0) {
            return j$.util.stream.a0.f((j$.util.stream.b0) apply);
        }
        if (apply instanceof DoubleStream) {
            return j$.util.stream.z.f((DoubleStream) apply);
        }
        if (apply instanceof j$.util.stream.k1) {
            return j$.util.stream.j1.f((j$.util.stream.k1) apply);
        }
        if (apply instanceof LongStream) {
            return j$.util.stream.i1.f((LongStream) apply);
        }
        h.a(apply.getClass(), "java.util.stream.*Stream");
        throw null;
    }

    public Function andThen(Function function) {
        Objects.requireNonNull(function);
        return new j$.util.function.c(this, function, 0);
    }

    @Override // java.util.function.DoubleFunction
    public Object apply(double d6) {
        Object apply = ((DoubleFunction) this.f12526b).apply(d6);
        if (apply == null) {
            return null;
        }
        if (apply instanceof j$.util.stream.b0) {
            return j$.util.stream.a0.f((j$.util.stream.b0) apply);
        }
        if (apply instanceof DoubleStream) {
            return j$.util.stream.z.f((DoubleStream) apply);
        }
        h.a(apply.getClass(), "java.util.stream.DoubleStream");
        throw null;
    }

    @Override // java.util.function.LongFunction
    public Object apply(long j6) {
        Object apply = ((LongFunction) this.f12526b).apply(j6);
        if (apply == null) {
            return null;
        }
        if (apply instanceof j$.util.stream.k1) {
            return j$.util.stream.j1.f((j$.util.stream.k1) apply);
        }
        if (apply instanceof LongStream) {
            return j$.util.stream.i1.f((LongStream) apply);
        }
        h.a(apply.getClass(), "java.util.stream.LongStream");
        throw null;
    }

    @Override // java.util.function.BooleanSupplier
    public boolean getAsBoolean() {
        switch (this.f12525a) {
            case 9:
                k7 k7Var = (k7) this.f12526b;
                return k7Var.f12560d.tryAdvance(k7Var.f12561e);
            case 10:
                m7 m7Var = (m7) this.f12526b;
                return m7Var.f12560d.tryAdvance(m7Var.f12561e);
            case 11:
                o7 o7Var = (o7) this.f12526b;
                return o7Var.f12560d.tryAdvance(o7Var.f12561e);
            default:
                d8 d8Var = (d8) this.f12526b;
                return d8Var.f12560d.tryAdvance(d8Var.f12561e);
        }
    }

    @Override // java.util.function.Supplier
    public Object get() {
        switch (this.f12525a) {
            case 2:
                return ((j$.util.stream.a) this.f12526b).Q0(0);
            default:
                return (i1) this.f12526b;
        }
    }

    @Override // java.util.function.Consumer
    public void accept(Object obj) {
        switch (this.f12525a) {
            case 0:
                ((Consumer) this.f12526b).accept(new s((Map.Entry) obj));
                return;
            case 7:
                ((k5) this.f12526b).accept((k5) obj);
                return;
            default:
                ((List) this.f12526b).add(obj);
                return;
        }
    }
}
