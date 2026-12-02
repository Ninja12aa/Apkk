package j$.util.concurrent;

import j$.util.i1;
import j$.util.stream.a7;
import j$.util.stream.f8;
import j$.util.stream.i7;
import j$.util.stream.m1;
import j$.util.stream.q1;
import j$.util.stream.r1;
import j$.util.stream.s1;
import j$.util.stream.u3;
import j$.util.stream.z6;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

/* loaded from: classes2.dex */
public final /* synthetic */ class t implements BiConsumer, BiFunction, Consumer, Supplier, f8 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12432a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f12433b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f12434c;

    public /* synthetic */ t(int i6, Object obj, Object obj2) {
        this.f12432a = i6;
        this.f12433b = obj;
        this.f12434c = obj2;
    }

    public /* synthetic */ t(BiFunction biFunction, Function function) {
        this.f12432a = 2;
        this.f12434c = biFunction;
        this.f12433b = function;
    }

    public /* synthetic */ BiConsumer andThen(BiConsumer biConsumer) {
        switch (this.f12432a) {
            case 0:
                return j$.com.android.tools.r8.a.c(this, biConsumer);
            default:
                return j$.com.android.tools.r8.a.c(this, biConsumer);
        }
    }

    public /* synthetic */ BiFunction andThen(Function function) {
        return j$.com.android.tools.r8.a.d(this, function);
    }

    public /* synthetic */ Consumer andThen(Consumer consumer) {
        switch (this.f12432a) {
            case 3:
                return j$.com.android.tools.r8.a.e(this, consumer);
            case 4:
                return j$.com.android.tools.r8.a.e(this, consumer);
            case 5:
            case 6:
            default:
                return j$.com.android.tools.r8.a.e(this, consumer);
            case 7:
                return j$.com.android.tools.r8.a.e(this, consumer);
        }
    }

    @Override // java.util.function.BiFunction
    public Object apply(Object obj, Object obj2) {
        return ((Function) this.f12433b).apply(((BiFunction) this.f12434c).apply(obj, obj2));
    }

    @Override // java.util.function.BiConsumer
    public void accept(Object obj, Object obj2) {
        switch (this.f12432a) {
            case 0:
                ConcurrentMap concurrentMap = (ConcurrentMap) this.f12433b;
                BiFunction biFunction = (BiFunction) this.f12434c;
                while (!concurrentMap.replace(obj, obj2, biFunction.apply(obj, obj2)) && (obj2 = concurrentMap.get(obj)) != null) {
                }
                return;
            default:
                BiConsumer biConsumer = (BiConsumer) this.f12433b;
                BiConsumer biConsumer2 = (BiConsumer) this.f12434c;
                biConsumer.accept(obj, obj2);
                biConsumer2.accept(obj, obj2);
                return;
        }
    }

    @Override // java.util.function.Supplier
    public Object get() {
        return new m1((r1) this.f12433b, (Predicate) this.f12434c);
    }

    public t(a7 a7Var, r1 r1Var, Supplier supplier) {
        this.f12432a = 6;
        this.f12433b = r1Var;
        this.f12434c = supplier;
    }

    @Override // j$.util.stream.f8
    public int w() {
        return z6.f12920u | z6.f12917r;
    }

    @Override // j$.util.stream.f8
    public Object f(j$.util.stream.a aVar, i1 i1Var) {
        q1 q1Var = (q1) ((Supplier) this.f12434c).get();
        aVar.E0(i1Var, q1Var);
        return Boolean.valueOf(q1Var.f12771b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // j$.util.stream.f8
    public Object j(u3 u3Var, i1 i1Var) {
        return (Boolean) new s1(this, (j$.util.stream.a) u3Var, i1Var).invoke();
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public void n(Object obj) {
        switch (this.f12432a) {
            case 3:
                Consumer consumer = (Consumer) this.f12433b;
                Consumer consumer2 = (Consumer) this.f12434c;
                consumer.n(obj);
                consumer2.n(obj);
                return;
            case 4:
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.f12433b;
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f12434c;
                if (obj == null) {
                    atomicBoolean.set(true);
                    return;
                } else {
                    concurrentHashMap.putIfAbsent(obj, Boolean.TRUE);
                    return;
                }
            case 5:
            case 6:
            default:
                i7 i7Var = (i7) this.f12433b;
                Consumer consumer3 = (Consumer) this.f12434c;
                if (i7Var.f12667b.putIfAbsent(obj != null ? obj : i7.f12665d, Boolean.TRUE) == null) {
                    consumer3.n(obj);
                    return;
                }
                return;
            case 7:
                ((BiConsumer) this.f12433b).accept(this.f12434c, obj);
                return;
        }
    }
}
