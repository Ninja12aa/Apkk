package Fc;

import E.z;
import io.reactivex.BackpressureStrategy;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.operators.observable.A;
import io.reactivex.internal.operators.observable.A0;
import io.reactivex.internal.operators.observable.A1;
import io.reactivex.internal.operators.observable.B;
import io.reactivex.internal.operators.observable.B0;
import io.reactivex.internal.operators.observable.B1;
import io.reactivex.internal.operators.observable.C;
import io.reactivex.internal.operators.observable.C0;
import io.reactivex.internal.operators.observable.C1;
import io.reactivex.internal.operators.observable.C2897a0;
import io.reactivex.internal.operators.observable.C2898a1;
import io.reactivex.internal.operators.observable.C2899b;
import io.reactivex.internal.operators.observable.C2900b0;
import io.reactivex.internal.operators.observable.C2901b1;
import io.reactivex.internal.operators.observable.C2902c;
import io.reactivex.internal.operators.observable.C2903c0;
import io.reactivex.internal.operators.observable.C2904c1;
import io.reactivex.internal.operators.observable.C2905d;
import io.reactivex.internal.operators.observable.C2907d1;
import io.reactivex.internal.operators.observable.C2908e;
import io.reactivex.internal.operators.observable.C2909e0;
import io.reactivex.internal.operators.observable.C2910e1;
import io.reactivex.internal.operators.observable.C2912f0;
import io.reactivex.internal.operators.observable.C2913f1;
import io.reactivex.internal.operators.observable.C2914g;
import io.reactivex.internal.operators.observable.C2915g0;
import io.reactivex.internal.operators.observable.C2916g1;
import io.reactivex.internal.operators.observable.C2917h;
import io.reactivex.internal.operators.observable.C2918h0;
import io.reactivex.internal.operators.observable.C2919h1;
import io.reactivex.internal.operators.observable.C2921i0;
import io.reactivex.internal.operators.observable.C2922i1;
import io.reactivex.internal.operators.observable.C2923j;
import io.reactivex.internal.operators.observable.C2924j0;
import io.reactivex.internal.operators.observable.C2925j1;
import io.reactivex.internal.operators.observable.C2926k;
import io.reactivex.internal.operators.observable.C2927k0;
import io.reactivex.internal.operators.observable.C2928k1;
import io.reactivex.internal.operators.observable.C2929l;
import io.reactivex.internal.operators.observable.C2930l0;
import io.reactivex.internal.operators.observable.C2931l1;
import io.reactivex.internal.operators.observable.C2932m;
import io.reactivex.internal.operators.observable.C2933m0;
import io.reactivex.internal.operators.observable.C2934m1;
import io.reactivex.internal.operators.observable.C2935n;
import io.reactivex.internal.operators.observable.C2936n0;
import io.reactivex.internal.operators.observable.C2937n1;
import io.reactivex.internal.operators.observable.C2938o;
import io.reactivex.internal.operators.observable.C2941p;
import io.reactivex.internal.operators.observable.C2943p1;
import io.reactivex.internal.operators.observable.C2944q;
import io.reactivex.internal.operators.observable.C2945q0;
import io.reactivex.internal.operators.observable.C2946q1;
import io.reactivex.internal.operators.observable.C2948r1;
import io.reactivex.internal.operators.observable.C2949s;
import io.reactivex.internal.operators.observable.C2950s0;
import io.reactivex.internal.operators.observable.C2951s1;
import io.reactivex.internal.operators.observable.C2952t;
import io.reactivex.internal.operators.observable.C2953t0;
import io.reactivex.internal.operators.observable.C2954t1;
import io.reactivex.internal.operators.observable.C2955u;
import io.reactivex.internal.operators.observable.C2956u0;
import io.reactivex.internal.operators.observable.C2957u1;
import io.reactivex.internal.operators.observable.C2958v;
import io.reactivex.internal.operators.observable.C2959v0;
import io.reactivex.internal.operators.observable.C2960v1;
import io.reactivex.internal.operators.observable.C2961w;
import io.reactivex.internal.operators.observable.C2962w0;
import io.reactivex.internal.operators.observable.C2963w1;
import io.reactivex.internal.operators.observable.C2964x;
import io.reactivex.internal.operators.observable.C2966x1;
import io.reactivex.internal.operators.observable.C2967y;
import io.reactivex.internal.operators.observable.C2968y0;
import io.reactivex.internal.operators.observable.C2969y1;
import io.reactivex.internal.operators.observable.C2971z0;
import io.reactivex.internal.operators.observable.C2972z1;
import io.reactivex.internal.operators.observable.CallableC2906d0;
import io.reactivex.internal.operators.observable.CallableC2939o0;
import io.reactivex.internal.operators.observable.CallableC2942p0;
import io.reactivex.internal.operators.observable.CallableC2965x0;
import io.reactivex.internal.operators.observable.D;
import io.reactivex.internal.operators.observable.D0;
import io.reactivex.internal.operators.observable.D1;
import io.reactivex.internal.operators.observable.E;
import io.reactivex.internal.operators.observable.E0;
import io.reactivex.internal.operators.observable.E1;
import io.reactivex.internal.operators.observable.F;
import io.reactivex.internal.operators.observable.F0;
import io.reactivex.internal.operators.observable.F1;
import io.reactivex.internal.operators.observable.G;
import io.reactivex.internal.operators.observable.G0;
import io.reactivex.internal.operators.observable.G1;
import io.reactivex.internal.operators.observable.H;
import io.reactivex.internal.operators.observable.H0;
import io.reactivex.internal.operators.observable.H1;
import io.reactivex.internal.operators.observable.I;
import io.reactivex.internal.operators.observable.I0;
import io.reactivex.internal.operators.observable.I1;
import io.reactivex.internal.operators.observable.J;
import io.reactivex.internal.operators.observable.J0;
import io.reactivex.internal.operators.observable.J1;
import io.reactivex.internal.operators.observable.K;
import io.reactivex.internal.operators.observable.K0;
import io.reactivex.internal.operators.observable.K1;
import io.reactivex.internal.operators.observable.L;
import io.reactivex.internal.operators.observable.L0;
import io.reactivex.internal.operators.observable.L1;
import io.reactivex.internal.operators.observable.M;
import io.reactivex.internal.operators.observable.M0;
import io.reactivex.internal.operators.observable.M1;
import io.reactivex.internal.operators.observable.N;
import io.reactivex.internal.operators.observable.N0;
import io.reactivex.internal.operators.observable.N1;
import io.reactivex.internal.operators.observable.O;
import io.reactivex.internal.operators.observable.O0;
import io.reactivex.internal.operators.observable.O1;
import io.reactivex.internal.operators.observable.P0;
import io.reactivex.internal.operators.observable.P1;
import io.reactivex.internal.operators.observable.Q;
import io.reactivex.internal.operators.observable.Q0;
import io.reactivex.internal.operators.observable.Q1;
import io.reactivex.internal.operators.observable.R0;
import io.reactivex.internal.operators.observable.R1;
import io.reactivex.internal.operators.observable.S;
import io.reactivex.internal.operators.observable.S0;
import io.reactivex.internal.operators.observable.S1;
import io.reactivex.internal.operators.observable.T;
import io.reactivex.internal.operators.observable.T0;
import io.reactivex.internal.operators.observable.T1;
import io.reactivex.internal.operators.observable.U;
import io.reactivex.internal.operators.observable.U0;
import io.reactivex.internal.operators.observable.U1;
import io.reactivex.internal.operators.observable.V;
import io.reactivex.internal.operators.observable.V0;
import io.reactivex.internal.operators.observable.V1;
import io.reactivex.internal.operators.observable.W;
import io.reactivex.internal.operators.observable.W0;
import io.reactivex.internal.operators.observable.W1;
import io.reactivex.internal.operators.observable.X0;
import io.reactivex.internal.operators.observable.X1;
import io.reactivex.internal.operators.observable.Y;
import io.reactivex.internal.operators.observable.Y0;
import io.reactivex.internal.operators.observable.Y1;
import io.reactivex.internal.operators.observable.Z;
import io.reactivex.internal.operators.observable.Z0;
import io.reactivex.internal.operators.observable.Z1;
import io.reactivex.internal.util.ArrayListSupplier;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.internal.util.HashMapSupplier;
import io.reactivex.observers.TestObserver;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Observable.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class k<T> implements o<T> {

    /* JADX INFO: compiled from: Observable.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f2294a;

        static {
            int[] iArr = new int[BackpressureStrategy.values().length];
            f2294a = iArr;
            try {
                iArr[BackpressureStrategy.DROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2294a[BackpressureStrategy.LATEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2294a[BackpressureStrategy.MISSING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2294a[BackpressureStrategy.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static <T> k<T> amb(Iterable<? extends o<? extends T>> iterable) {
        io.reactivex.internal.functions.a.b(iterable, "sources is null");
        return new C2917h(null, iterable);
    }

    public static <T> k<T> ambArray(o<? extends T>... oVarArr) {
        io.reactivex.internal.functions.a.b(oVarArr, "sources is null");
        int length = oVarArr.length;
        if (length == 0) {
            return empty();
        }
        return length == 1 ? wrap(oVarArr[0]) : new C2917h(oVarArr, null);
    }

    public static int bufferSize() {
        return e.f2291a;
    }

    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> k<R> combineLatest(o<? extends T1> oVar, o<? extends T2> oVar2, o<? extends T3> oVar3, o<? extends T4> oVar4, o<? extends T5> oVar5, o<? extends T6> oVar6, o<? extends T7> oVar7, o<? extends T8> oVar8, o<? extends T9> oVar9, Ic.m<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? super T9, ? extends R> mVar) {
        io.reactivex.internal.functions.a.b(oVar, "source1 is null");
        io.reactivex.internal.functions.a.b(oVar2, "source2 is null");
        io.reactivex.internal.functions.a.b(oVar3, "source3 is null");
        io.reactivex.internal.functions.a.b(oVar4, "source4 is null");
        io.reactivex.internal.functions.a.b(oVar5, "source5 is null");
        io.reactivex.internal.functions.a.b(oVar6, "source6 is null");
        io.reactivex.internal.functions.a.b(oVar7, "source7 is null");
        io.reactivex.internal.functions.a.b(oVar8, "source8 is null");
        io.reactivex.internal.functions.a.b(oVar9, "source9 is null");
        Functions.n nVar = Functions.f29184a;
        io.reactivex.internal.functions.a.b(null, "f is null");
        throw null;
    }

    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> k<R> combineLatest(o<? extends T1> oVar, o<? extends T2> oVar2, o<? extends T3> oVar3, o<? extends T4> oVar4, o<? extends T5> oVar5, o<? extends T6> oVar6, o<? extends T7> oVar7, o<? extends T8> oVar8, Ic.l<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? extends R> lVar) {
        io.reactivex.internal.functions.a.b(oVar, "source1 is null");
        io.reactivex.internal.functions.a.b(oVar2, "source2 is null");
        io.reactivex.internal.functions.a.b(oVar3, "source3 is null");
        io.reactivex.internal.functions.a.b(oVar4, "source4 is null");
        io.reactivex.internal.functions.a.b(oVar5, "source5 is null");
        io.reactivex.internal.functions.a.b(oVar6, "source6 is null");
        io.reactivex.internal.functions.a.b(oVar7, "source7 is null");
        io.reactivex.internal.functions.a.b(oVar8, "source8 is null");
        Functions.n nVar = Functions.f29184a;
        io.reactivex.internal.functions.a.b(null, "f is null");
        throw null;
    }

    public static <T1, T2, T3, T4, T5, T6, T7, R> k<R> combineLatest(o<? extends T1> oVar, o<? extends T2> oVar2, o<? extends T3> oVar3, o<? extends T4> oVar4, o<? extends T5> oVar5, o<? extends T6> oVar6, o<? extends T7> oVar7, Ic.k<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? extends R> kVar) {
        io.reactivex.internal.functions.a.b(oVar, "source1 is null");
        io.reactivex.internal.functions.a.b(oVar2, "source2 is null");
        io.reactivex.internal.functions.a.b(oVar3, "source3 is null");
        io.reactivex.internal.functions.a.b(oVar4, "source4 is null");
        io.reactivex.internal.functions.a.b(oVar5, "source5 is null");
        io.reactivex.internal.functions.a.b(oVar6, "source6 is null");
        io.reactivex.internal.functions.a.b(oVar7, "source7 is null");
        Functions.n nVar = Functions.f29184a;
        io.reactivex.internal.functions.a.b(null, "f is null");
        throw null;
    }

    public static <T1, T2, T3, T4, T5, T6, R> k<R> combineLatest(o<? extends T1> oVar, o<? extends T2> oVar2, o<? extends T3> oVar3, o<? extends T4> oVar4, o<? extends T5> oVar5, o<? extends T6> oVar6, Ic.j<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? extends R> jVar) {
        io.reactivex.internal.functions.a.b(oVar, "source1 is null");
        io.reactivex.internal.functions.a.b(oVar2, "source2 is null");
        io.reactivex.internal.functions.a.b(oVar3, "source3 is null");
        io.reactivex.internal.functions.a.b(oVar4, "source4 is null");
        io.reactivex.internal.functions.a.b(oVar5, "source5 is null");
        io.reactivex.internal.functions.a.b(oVar6, "source6 is null");
        Functions.n nVar = Functions.f29184a;
        io.reactivex.internal.functions.a.b(null, "f is null");
        throw null;
    }

    public static <T1, T2, T3, T4, T5, R> k<R> combineLatest(o<? extends T1> oVar, o<? extends T2> oVar2, o<? extends T3> oVar3, o<? extends T4> oVar4, o<? extends T5> oVar5, Ic.i<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R> iVar) {
        io.reactivex.internal.functions.a.b(oVar, "source1 is null");
        io.reactivex.internal.functions.a.b(oVar2, "source2 is null");
        io.reactivex.internal.functions.a.b(oVar3, "source3 is null");
        io.reactivex.internal.functions.a.b(oVar4, "source4 is null");
        io.reactivex.internal.functions.a.b(oVar5, "source5 is null");
        Functions.n nVar = Functions.f29184a;
        io.reactivex.internal.functions.a.b(null, "f is null");
        throw null;
    }

    public static <T1, T2, T3, T4, R> k<R> combineLatest(o<? extends T1> oVar, o<? extends T2> oVar2, o<? extends T3> oVar3, o<? extends T4> oVar4, Ic.h<? super T1, ? super T2, ? super T3, ? super T4, ? extends R> hVar) {
        io.reactivex.internal.functions.a.b(oVar, "source1 is null");
        io.reactivex.internal.functions.a.b(oVar2, "source2 is null");
        io.reactivex.internal.functions.a.b(oVar3, "source3 is null");
        io.reactivex.internal.functions.a.b(oVar4, "source4 is null");
        Functions.n nVar = Functions.f29184a;
        io.reactivex.internal.functions.a.b(null, "f is null");
        throw null;
    }

    public static <T1, T2, T3, R> k<R> combineLatest(o<? extends T1> oVar, o<? extends T2> oVar2, o<? extends T3> oVar3, Ic.g<? super T1, ? super T2, ? super T3, ? extends R> gVar) {
        io.reactivex.internal.functions.a.b(oVar, "source1 is null");
        io.reactivex.internal.functions.a.b(oVar2, "source2 is null");
        io.reactivex.internal.functions.a.b(oVar3, "source3 is null");
        Functions.n nVar = Functions.f29184a;
        io.reactivex.internal.functions.a.b(null, "f is null");
        throw null;
    }

    public static <T1, T2, R> k<R> combineLatest(o<? extends T1> oVar, o<? extends T2> oVar2, Ic.c<? super T1, ? super T2, ? extends R> cVar) {
        io.reactivex.internal.functions.a.b(oVar, "source1 is null");
        io.reactivex.internal.functions.a.b(oVar2, "source2 is null");
        Functions.n nVar = Functions.f29184a;
        io.reactivex.internal.functions.a.b(cVar, "f is null");
        return combineLatest(new Functions.C2895b(cVar), bufferSize(), oVar, oVar2);
    }

    public static <T, R> k<R> combineLatest(Ic.n<? super Object[], ? extends R> nVar, int i10, o<? extends T>... oVarArr) {
        return combineLatest(oVarArr, nVar, i10);
    }

    public static <T, R> k<R> combineLatest(Iterable<? extends o<? extends T>> iterable, Ic.n<? super Object[], ? extends R> nVar) {
        return combineLatest(iterable, nVar, bufferSize());
    }

    public static <T, R> k<R> combineLatest(Iterable<? extends o<? extends T>> iterable, Ic.n<? super Object[], ? extends R> nVar, int i10) {
        io.reactivex.internal.functions.a.b(iterable, "sources is null");
        io.reactivex.internal.functions.a.b(nVar, "combiner is null");
        io.reactivex.internal.functions.a.c(i10, "bufferSize");
        return new C2952t(null, iterable, nVar, i10 << 1, false);
    }

    public static <T, R> k<R> combineLatest(o<? extends T>[] oVarArr, Ic.n<? super Object[], ? extends R> nVar) {
        return combineLatest(oVarArr, nVar, bufferSize());
    }

    public static <T, R> k<R> combineLatest(o<? extends T>[] oVarArr, Ic.n<? super Object[], ? extends R> nVar, int i10) {
        io.reactivex.internal.functions.a.b(oVarArr, "sources is null");
        if (oVarArr.length == 0) {
            return empty();
        }
        io.reactivex.internal.functions.a.b(nVar, "combiner is null");
        io.reactivex.internal.functions.a.c(i10, "bufferSize");
        return new C2952t(oVarArr, null, nVar, i10 << 1, false);
    }

    public static <T, R> k<R> combineLatestDelayError(Ic.n<? super Object[], ? extends R> nVar, int i10, o<? extends T>... oVarArr) {
        return combineLatestDelayError(oVarArr, nVar, i10);
    }

    public static <T, R> k<R> combineLatestDelayError(Iterable<? extends o<? extends T>> iterable, Ic.n<? super Object[], ? extends R> nVar) {
        return combineLatestDelayError(iterable, nVar, bufferSize());
    }

    public static <T, R> k<R> combineLatestDelayError(Iterable<? extends o<? extends T>> iterable, Ic.n<? super Object[], ? extends R> nVar, int i10) {
        io.reactivex.internal.functions.a.b(iterable, "sources is null");
        io.reactivex.internal.functions.a.b(nVar, "combiner is null");
        io.reactivex.internal.functions.a.c(i10, "bufferSize");
        return new C2952t(null, iterable, nVar, i10 << 1, true);
    }

    public static <T, R> k<R> combineLatestDelayError(o<? extends T>[] oVarArr, Ic.n<? super Object[], ? extends R> nVar) {
        return combineLatestDelayError(oVarArr, nVar, bufferSize());
    }

    public static <T, R> k<R> combineLatestDelayError(o<? extends T>[] oVarArr, Ic.n<? super Object[], ? extends R> nVar, int i10) {
        io.reactivex.internal.functions.a.c(i10, "bufferSize");
        io.reactivex.internal.functions.a.b(nVar, "combiner is null");
        return oVarArr.length == 0 ? empty() : new C2952t(oVarArr, null, nVar, i10 << 1, true);
    }

    public static <T> k<T> concat(o<? extends o<? extends T>> oVar) {
        return concat(oVar, bufferSize());
    }

    public static <T> k<T> concat(o<? extends o<? extends T>> oVar, int i10) {
        io.reactivex.internal.functions.a.b(oVar, "sources is null");
        io.reactivex.internal.functions.a.c(i10, "prefetch");
        return new C2955u(oVar, Functions.f29184a, i10, ErrorMode.IMMEDIATE);
    }

    public static <T> k<T> concat(o<? extends T> oVar, o<? extends T> oVar2) {
        io.reactivex.internal.functions.a.b(oVar, "source1 is null");
        io.reactivex.internal.functions.a.b(oVar2, "source2 is null");
        return concatArray(oVar, oVar2);
    }

    public static <T> k<T> concat(o<? extends T> oVar, o<? extends T> oVar2, o<? extends T> oVar3) {
        io.reactivex.internal.functions.a.b(oVar, "source1 is null");
        io.reactivex.internal.functions.a.b(oVar2, "source2 is null");
        io.reactivex.internal.functions.a.b(oVar3, "source3 is null");
        return concatArray(oVar, oVar2, oVar3);
    }

    public static <T> k<T> concat(o<? extends T> oVar, o<? extends T> oVar2, o<? extends T> oVar3, o<? extends T> oVar4) {
        io.reactivex.internal.functions.a.b(oVar, "source1 is null");
        io.reactivex.internal.functions.a.b(oVar2, "source2 is null");
        io.reactivex.internal.functions.a.b(oVar3, "source3 is null");
        io.reactivex.internal.functions.a.b(oVar4, "source4 is null");
        return concatArray(oVar, oVar2, oVar3, oVar4);
    }

    public static <T> k<T> concat(Iterable<? extends o<? extends T>> iterable) {
        io.reactivex.internal.functions.a.b(iterable, "sources is null");
        return fromIterable(iterable).concatMapDelayError(Functions.f29184a, bufferSize(), false);
    }

    public static <T> k<T> concatArray(o<? extends T>... oVarArr) {
        if (oVarArr.length == 0) {
            return empty();
        }
        return oVarArr.length == 1 ? wrap(oVarArr[0]) : new C2955u(fromArray(oVarArr), Functions.f29184a, bufferSize(), ErrorMode.BOUNDARY);
    }

    public static <T> k<T> concatArrayDelayError(o<? extends T>... oVarArr) {
        if (oVarArr.length == 0) {
            return empty();
        }
        return oVarArr.length == 1 ? wrap(oVarArr[0]) : concatDelayError(fromArray(oVarArr));
    }

    public static <T> k<T> concatArrayEager(int i10, int i11, o<? extends T>... oVarArr) {
        return fromArray(oVarArr).concatMapEagerDelayError(Functions.f29184a, i10, i11, false);
    }

    public static <T> k<T> concatArrayEager(o<? extends T>... oVarArr) {
        return concatArrayEager(bufferSize(), bufferSize(), oVarArr);
    }

    public static <T> k<T> concatDelayError(o<? extends o<? extends T>> oVar) {
        return concatDelayError(oVar, bufferSize(), true);
    }

    public static <T> k<T> concatDelayError(o<? extends o<? extends T>> oVar, int i10, boolean z10) {
        io.reactivex.internal.functions.a.b(oVar, "sources is null");
        io.reactivex.internal.functions.a.c(i10, "prefetch is null");
        return new C2955u(oVar, Functions.f29184a, i10, z10 ? ErrorMode.END : ErrorMode.BOUNDARY);
    }

    public static <T> k<T> concatDelayError(Iterable<? extends o<? extends T>> iterable) {
        io.reactivex.internal.functions.a.b(iterable, "sources is null");
        return concatDelayError(fromIterable(iterable));
    }

    public static <T> k<T> concatEager(o<? extends o<? extends T>> oVar) {
        return concatEager(oVar, bufferSize(), bufferSize());
    }

    public static <T> k<T> concatEager(o<? extends o<? extends T>> oVar, int i10, int i11) {
        io.reactivex.internal.functions.a.C0351a c0351a = io.reactivex.internal.functions.a.f29212a;
        return wrap(oVar).concatMapEager(Functions.f29184a, i10, i11);
    }

    public static <T> k<T> concatEager(Iterable<? extends o<? extends T>> iterable) {
        return concatEager(iterable, bufferSize(), bufferSize());
    }

    public static <T> k<T> concatEager(Iterable<? extends o<? extends T>> iterable, int i10, int i11) {
        io.reactivex.internal.functions.a.C0351a c0351a = io.reactivex.internal.functions.a.f29212a;
        return fromIterable(iterable).concatMapEagerDelayError(Functions.f29184a, i10, i11, false);
    }

    public static <T> k<T> create(m<T> mVar) {
        io.reactivex.internal.functions.a.b(mVar, "source is null");
        return new B(mVar);
    }

    public static <T> k<T> defer(Callable<? extends o<? extends T>> callable) {
        io.reactivex.internal.functions.a.b(callable, "supplier is null");
        return new E(callable);
    }

    private k<T> doOnEach(Ic.f<? super T> fVar, Ic.f<? super Throwable> fVar2, Ic.a aVar, Ic.a aVar2) {
        io.reactivex.internal.functions.a.b(fVar, "onNext is null");
        io.reactivex.internal.functions.a.b(fVar2, "onError is null");
        io.reactivex.internal.functions.a.b(aVar, "onComplete is null");
        io.reactivex.internal.functions.a.b(aVar2, "onAfterTerminate is null");
        return new N(this, fVar, fVar2, aVar, aVar2);
    }

    public static <T> k<T> empty() {
        return T.f29624a;
    }

    public static <T> k<T> error(Throwable th) {
        io.reactivex.internal.functions.a.b(th, "e is null");
        Functions.n nVar = Functions.f29184a;
        return error(new Functions.o(th));
    }

    public static <T> k<T> error(Callable<? extends Throwable> callable) {
        io.reactivex.internal.functions.a.b(callable, "errorSupplier is null");
        return new U(callable);
    }

    public static <T> k<T> fromArray(T... tArr) {
        io.reactivex.internal.functions.a.b(tArr, "items is null");
        if (tArr.length == 0) {
            return empty();
        }
        return tArr.length == 1 ? just(tArr[0]) : new C2903c0(tArr);
    }

    public static <T> k<T> fromCallable(Callable<? extends T> callable) {
        io.reactivex.internal.functions.a.b(callable, "supplier is null");
        return new CallableC2906d0(callable);
    }

    public static <T> k<T> fromFuture(Future<? extends T> future) {
        io.reactivex.internal.functions.a.b(future, "future is null");
        return new C2909e0(future, 0L, null);
    }

    public static <T> k<T> fromFuture(Future<? extends T> future, long j10, TimeUnit timeUnit) {
        io.reactivex.internal.functions.a.b(future, "future is null");
        io.reactivex.internal.functions.a.b(timeUnit, "unit is null");
        return new C2909e0(future, j10, timeUnit);
    }

    public static <T> k<T> fromFuture(Future<? extends T> future, long j10, TimeUnit timeUnit, r rVar) {
        io.reactivex.internal.functions.a.b(rVar, "scheduler is null");
        return fromFuture(future, j10, timeUnit).subscribeOn(rVar);
    }

    public static <T> k<T> fromFuture(Future<? extends T> future, r rVar) {
        io.reactivex.internal.functions.a.b(rVar, "scheduler is null");
        return fromFuture(future).subscribeOn(rVar);
    }

    public static <T> k<T> fromIterable(Iterable<? extends T> iterable) {
        io.reactivex.internal.functions.a.b(iterable, "source is null");
        return new C2912f0(iterable);
    }

    public static <T> k<T> fromPublisher(Ue.a<? extends T> aVar) {
        io.reactivex.internal.functions.a.b(aVar, "publisher is null");
        return new C2915g0(aVar);
    }

    public static <T> k<T> generate(Ic.f<d<T>> fVar) {
        io.reactivex.internal.functions.a.b(fVar, "generator  is null");
        return generate(Functions.f29191h, new A0(fVar), Functions.f29187d);
    }

    public static <T, S> k<T> generate(Callable<S> callable, Ic.b<S, d<T>> bVar) {
        io.reactivex.internal.functions.a.b(bVar, "generator  is null");
        return generate(callable, new C2971z0(bVar), Functions.f29187d);
    }

    public static <T, S> k<T> generate(Callable<S> callable, Ic.b<S, d<T>> bVar, Ic.f<? super S> fVar) {
        io.reactivex.internal.functions.a.b(bVar, "generator  is null");
        return generate(callable, new C2971z0(bVar), fVar);
    }

    public static <T, S> k<T> generate(Callable<S> callable, Ic.c<S, d<T>, S> cVar) {
        return generate(callable, cVar, Functions.f29187d);
    }

    public static <T, S> k<T> generate(Callable<S> callable, Ic.c<S, d<T>, S> cVar, Ic.f<? super S> fVar) {
        io.reactivex.internal.functions.a.b(callable, "initialState is null");
        io.reactivex.internal.functions.a.b(cVar, "generator  is null");
        io.reactivex.internal.functions.a.b(fVar, "disposeState is null");
        return new C2921i0(callable, cVar, fVar);
    }

    public static k<Long> interval(long j10, long j11, TimeUnit timeUnit) {
        return interval(j10, j11, timeUnit, Wc.a.f9168a);
    }

    public static k<Long> interval(long j10, long j11, TimeUnit timeUnit, r rVar) {
        io.reactivex.internal.functions.a.b(timeUnit, "unit is null");
        io.reactivex.internal.functions.a.b(rVar, "scheduler is null");
        return new D0(Math.max(0L, j10), Math.max(0L, j11), timeUnit, rVar);
    }

    public static k<Long> interval(long j10, TimeUnit timeUnit) {
        return interval(j10, j10, timeUnit, Wc.a.f9168a);
    }

    public static k<Long> interval(long j10, TimeUnit timeUnit, r rVar) {
        return interval(j10, j10, timeUnit, rVar);
    }

    public static k<Long> intervalRange(long j10, long j11, long j12, long j13, TimeUnit timeUnit) {
        return intervalRange(j10, j11, j12, j13, timeUnit, Wc.a.f9168a);
    }

    public static k<Long> intervalRange(long j10, long j11, long j12, long j13, TimeUnit timeUnit, r rVar) {
        if (j11 < 0) {
            throw new IllegalArgumentException(z.j(j11, "count >= 0 required but it was "));
        }
        if (j11 == 0) {
            return empty().delay(j12, timeUnit, rVar);
        }
        long j14 = (j11 - 1) + j10;
        if (j10 > 0 && j14 < 0) {
            throw new IllegalArgumentException("Overflow! start + count is bigger than Long.MAX_VALUE");
        }
        io.reactivex.internal.functions.a.b(timeUnit, "unit is null");
        io.reactivex.internal.functions.a.b(rVar, "scheduler is null");
        return new E0(j10, j14, Math.max(0L, j12), Math.max(0L, j13), timeUnit, rVar);
    }

    public static <T> k<T> just(T t10) {
        io.reactivex.internal.functions.a.b(t10, "The item is null");
        return new G0(t10);
    }

    public static <T> k<T> just(T t10, T t11) {
        io.reactivex.internal.functions.a.b(t10, "The first item is null");
        io.reactivex.internal.functions.a.b(t11, "The second item is null");
        return fromArray(t10, t11);
    }

    public static <T> k<T> just(T t10, T t11, T t12) {
        io.reactivex.internal.functions.a.b(t10, "The first item is null");
        io.reactivex.internal.functions.a.b(t11, "The second item is null");
        io.reactivex.internal.functions.a.b(t12, "The third item is null");
        return fromArray(t10, t11, t12);
    }

    public static <T> k<T> just(T t10, T t11, T t12, T t13) {
        io.reactivex.internal.functions.a.b(t10, "The first item is null");
        io.reactivex.internal.functions.a.b(t11, "The second item is null");
        io.reactivex.internal.functions.a.b(t12, "The third item is null");
        io.reactivex.internal.functions.a.b(t13, "The fourth item is null");
        return fromArray(t10, t11, t12, t13);
    }

    public static <T> k<T> just(T t10, T t11, T t12, T t13, T t14) {
        io.reactivex.internal.functions.a.b(t10, "The first item is null");
        io.reactivex.internal.functions.a.b(t11, "The second item is null");
        io.reactivex.internal.functions.a.b(t12, "The third item is null");
        io.reactivex.internal.functions.a.b(t13, "The fourth item is null");
        io.reactivex.internal.functions.a.b(t14, "The fifth item is null");
        return fromArray(t10, t11, t12, t13, t14);
    }

    public static <T> k<T> just(T t10, T t11, T t12, T t13, T t14, T t15) {
        io.reactivex.internal.functions.a.b(t10, "The first item is null");
        io.reactivex.internal.functions.a.b(t11, "The second item is null");
        io.reactivex.internal.functions.a.b(t12, "The third item is null");
        io.reactivex.internal.functions.a.b(t13, "The fourth item is null");
        io.reactivex.internal.functions.a.b(t14, "The fifth item is null");
        io.reactivex.internal.functions.a.b(t15, "The sixth item is null");
        return fromArray(t10, t11, t12, t13, t14, t15);
    }

    public static <T> k<T> just(T t10, T t11, T t12, T t13, T t14, T t15, T t16) {
        io.reactivex.internal.functions.a.b(t10, "The first item is null");
        io.reactivex.internal.functions.a.b(t11, "The second item is null");
        io.reactivex.internal.functions.a.b(t12, "The third item is null");
        io.reactivex.internal.functions.a.b(t13, "The fourth item is null");
        io.reactivex.internal.functions.a.b(t14, "The fifth item is null");
        io.reactivex.internal.functions.a.b(t15, "The sixth item is null");
        io.reactivex.internal.functions.a.b(t16, "The seventh item is null");
        return fromArray(t10, t11, t12, t13, t14, t15, t16);
    }

    public static <T> k<T> just(T t10, T t11, T t12, T t13, T t14, T t15, T t16, T t17) {
        io.reactivex.internal.functions.a.b(t10, "The first item is null");
        io.reactivex.internal.functions.a.b(t11, "The second item is null");
        io.reactivex.internal.functions.a.b(t12, "The third item is null");
        io.reactivex.internal.functions.a.b(t13, "The fourth item is null");
        io.reactivex.internal.functions.a.b(t14, "The fifth item is null");
        io.reactivex.internal.functions.a.b(t15, "The sixth item is null");
        io.reactivex.internal.functions.a.b(t16, "The seventh item is null");
        io.reactivex.internal.functions.a.b(t17, "The eighth item is null");
        return fromArray(t10, t11, t12, t13, t14, t15, t16, t17);
    }

    public static <T> k<T> just(T t10, T t11, T t12, T t13, T t14, T t15, T t16, T t17, T t18) {
        io.reactivex.internal.functions.a.b(t10, "The first item is null");
        io.reactivex.internal.functions.a.b(t11, "The second item is null");
        io.reactivex.internal.functions.a.b(t12, "The third item is null");
        io.reactivex.internal.functions.a.b(t13, "The fourth item is null");
        io.reactivex.internal.functions.a.b(t14, "The fifth item is null");
        io.reactivex.internal.functions.a.b(t15, "The sixth item is null");
        io.reactivex.internal.functions.a.b(t16, "The seventh item is null");
        io.reactivex.internal.functions.a.b(t17, "The eighth item is null");
        io.reactivex.internal.functions.a.b(t18, "The ninth item is null");
        return fromArray(t10, t11, t12, t13, t14, t15, t16, t17, t18);
    }

    public static <T> k<T> just(T t10, T t11, T t12, T t13, T t14, T t15, T t16, T t17, T t18, T t19) {
        io.reactivex.internal.functions.a.b(t10, "The first item is null");
        io.reactivex.internal.functions.a.b(t11, "The second item is null");
        io.reactivex.internal.functions.a.b(t12, "The third item is null");
        io.reactivex.internal.functions.a.b(t13, "The fourth item is null");
        io.reactivex.internal.functions.a.b(t14, "The fifth item is null");
        io.reactivex.internal.functions.a.b(t15, "The sixth item is null");
        io.reactivex.internal.functions.a.b(t16, "The seventh item is null");
        io.reactivex.internal.functions.a.b(t17, "The eighth item is null");
        io.reactivex.internal.functions.a.b(t18, "The ninth item is null");
        io.reactivex.internal.functions.a.b(t19, "The tenth item is null");
        return fromArray(t10, t11, t12, t13, t14, t15, t16, t17, t18, t19);
    }

    public static <T> k<T> merge(o<? extends o<? extends T>> oVar) {
        io.reactivex.internal.functions.a.b(oVar, "sources is null");
        return new W(oVar, Functions.f29184a, false, Integer.MAX_VALUE, bufferSize());
    }

    public static <T> k<T> merge(o<? extends o<? extends T>> oVar, int i10) {
        io.reactivex.internal.functions.a.b(oVar, "sources is null");
        io.reactivex.internal.functions.a.c(i10, "maxConcurrency");
        return new W(oVar, Functions.f29184a, false, i10, bufferSize());
    }

    public static <T> k<T> merge(o<? extends T> oVar, o<? extends T> oVar2) {
        io.reactivex.internal.functions.a.b(oVar, "source1 is null");
        io.reactivex.internal.functions.a.b(oVar2, "source2 is null");
        return fromArray(oVar, oVar2).flatMap((Ic.n) Functions.f29184a, false, 2);
    }

    public static <T> k<T> merge(o<? extends T> oVar, o<? extends T> oVar2, o<? extends T> oVar3) {
        io.reactivex.internal.functions.a.b(oVar, "source1 is null");
        io.reactivex.internal.functions.a.b(oVar2, "source2 is null");
        io.reactivex.internal.functions.a.b(oVar3, "source3 is null");
        return fromArray(oVar, oVar2, oVar3).flatMap((Ic.n) Functions.f29184a, false, 3);
    }

    public static <T> k<T> merge(o<? extends T> oVar, o<? extends T> oVar2, o<? extends T> oVar3, o<? extends T> oVar4) {
        io.reactivex.internal.functions.a.b(oVar, "source1 is null");
        io.reactivex.internal.functions.a.b(oVar2, "source2 is null");
        io.reactivex.internal.functions.a.b(oVar3, "source3 is null");
        io.reactivex.internal.functions.a.b(oVar4, "source4 is null");
        return fromArray(oVar, oVar2, oVar3, oVar4).flatMap((Ic.n) Functions.f29184a, false, 4);
    }

    public static <T> k<T> merge(Iterable<? extends o<? extends T>> iterable) {
        return fromIterable(iterable).flatMap(Functions.f29184a);
    }

    public static <T> k<T> merge(Iterable<? extends o<? extends T>> iterable, int i10) {
        return fromIterable(iterable).flatMap(Functions.f29184a, i10);
    }

    public static <T> k<T> merge(Iterable<? extends o<? extends T>> iterable, int i10, int i11) {
        return fromIterable(iterable).flatMap((Ic.n) Functions.f29184a, false, i10, i11);
    }

    public static <T> k<T> mergeArray(int i10, int i11, o<? extends T>... oVarArr) {
        return fromArray(oVarArr).flatMap((Ic.n) Functions.f29184a, false, i10, i11);
    }

    public static <T> k<T> mergeArray(o<? extends T>... oVarArr) {
        return fromArray(oVarArr).flatMap(Functions.f29184a, oVarArr.length);
    }

    public static <T> k<T> mergeArrayDelayError(int i10, int i11, o<? extends T>... oVarArr) {
        return fromArray(oVarArr).flatMap((Ic.n) Functions.f29184a, true, i10, i11);
    }

    public static <T> k<T> mergeArrayDelayError(o<? extends T>... oVarArr) {
        return fromArray(oVarArr).flatMap((Ic.n) Functions.f29184a, true, oVarArr.length);
    }

    public static <T> k<T> mergeDelayError(o<? extends o<? extends T>> oVar) {
        io.reactivex.internal.functions.a.b(oVar, "sources is null");
        return new W(oVar, Functions.f29184a, true, Integer.MAX_VALUE, bufferSize());
    }

    public static <T> k<T> mergeDelayError(o<? extends o<? extends T>> oVar, int i10) {
        io.reactivex.internal.functions.a.b(oVar, "sources is null");
        io.reactivex.internal.functions.a.c(i10, "maxConcurrency");
        return new W(oVar, Functions.f29184a, true, i10, bufferSize());
    }

    public static <T> k<T> mergeDelayError(o<? extends T> oVar, o<? extends T> oVar2) {
        io.reactivex.internal.functions.a.b(oVar, "source1 is null");
        io.reactivex.internal.functions.a.b(oVar2, "source2 is null");
        return fromArray(oVar, oVar2).flatMap((Ic.n) Functions.f29184a, true, 2);
    }

    public static <T> k<T> mergeDelayError(o<? extends T> oVar, o<? extends T> oVar2, o<? extends T> oVar3) {
        io.reactivex.internal.functions.a.b(oVar, "source1 is null");
        io.reactivex.internal.functions.a.b(oVar2, "source2 is null");
        io.reactivex.internal.functions.a.b(oVar3, "source3 is null");
        return fromArray(oVar, oVar2, oVar3).flatMap((Ic.n) Functions.f29184a, true, 3);
    }

    public static <T> k<T> mergeDelayError(o<? extends T> oVar, o<? extends T> oVar2, o<? extends T> oVar3, o<? extends T> oVar4) {
        io.reactivex.internal.functions.a.b(oVar, "source1 is null");
        io.reactivex.internal.functions.a.b(oVar2, "source2 is null");
        io.reactivex.internal.functions.a.b(oVar3, "source3 is null");
        io.reactivex.internal.functions.a.b(oVar4, "source4 is null");
        return fromArray(oVar, oVar2, oVar3, oVar4).flatMap((Ic.n) Functions.f29184a, true, 4);
    }

    public static <T> k<T> mergeDelayError(Iterable<? extends o<? extends T>> iterable) {
        return fromIterable(iterable).flatMap((Ic.n) Functions.f29184a, true);
    }

    public static <T> k<T> mergeDelayError(Iterable<? extends o<? extends T>> iterable, int i10) {
        return fromIterable(iterable).flatMap((Ic.n) Functions.f29184a, true, i10);
    }

    public static <T> k<T> mergeDelayError(Iterable<? extends o<? extends T>> iterable, int i10, int i11) {
        return fromIterable(iterable).flatMap((Ic.n) Functions.f29184a, true, i10, i11);
    }

    public static <T> k<T> never() {
        return Q0.f29548a;
    }

    public static k<Integer> range(int i10, int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException(Dc.a.k(i11, "count >= 0 required but it was "));
        }
        if (i11 == 0) {
            return empty();
        }
        if (i11 == 1) {
            return just(Integer.valueOf(i10));
        }
        if (((long) i10) + ((long) (i11 - 1)) <= 2147483647L) {
            return new W0(i10, i11);
        }
        throw new IllegalArgumentException("Integer overflow");
    }

    public static k<Long> rangeLong(long j10, long j11) {
        if (j11 < 0) {
            throw new IllegalArgumentException(z.j(j11, "count >= 0 required but it was "));
        }
        if (j11 == 0) {
            return empty();
        }
        if (j11 == 1) {
            return just(Long.valueOf(j10));
        }
        long j12 = (j11 - 1) + j10;
        if (j10 <= 0 || j12 >= 0) {
            return new X0(j10, j11);
        }
        throw new IllegalArgumentException("Overflow! start + count is bigger than Long.MAX_VALUE");
    }

    public static <T> s<Boolean> sequenceEqual(o<? extends T> oVar, o<? extends T> oVar2) {
        return sequenceEqual(oVar, oVar2, io.reactivex.internal.functions.a.f29212a, bufferSize());
    }

    public static <T> s<Boolean> sequenceEqual(o<? extends T> oVar, o<? extends T> oVar2, int i10) {
        return sequenceEqual(oVar, oVar2, io.reactivex.internal.functions.a.f29212a, i10);
    }

    public static <T> s<Boolean> sequenceEqual(o<? extends T> oVar, o<? extends T> oVar2, Ic.d<? super T, ? super T> dVar) {
        return sequenceEqual(oVar, oVar2, dVar, bufferSize());
    }

    public static <T> s<Boolean> sequenceEqual(o<? extends T> oVar, o<? extends T> oVar2, Ic.d<? super T, ? super T> dVar, int i10) {
        io.reactivex.internal.functions.a.b(oVar, "source1 is null");
        io.reactivex.internal.functions.a.b(oVar2, "source2 is null");
        io.reactivex.internal.functions.a.b(dVar, "isEqual is null");
        io.reactivex.internal.functions.a.c(i10, "bufferSize");
        return new C2943p1(oVar, oVar2, dVar, i10);
    }

    public static <T> k<T> switchOnNext(o<? extends o<? extends T>> oVar) {
        return switchOnNext(oVar, bufferSize());
    }

    public static <T> k<T> switchOnNext(o<? extends o<? extends T>> oVar, int i10) {
        io.reactivex.internal.functions.a.b(oVar, "sources is null");
        io.reactivex.internal.functions.a.c(i10, "bufferSize");
        return new A1(oVar, Functions.f29184a, i10, false);
    }

    public static <T> k<T> switchOnNextDelayError(o<? extends o<? extends T>> oVar) {
        return switchOnNextDelayError(oVar, bufferSize());
    }

    public static <T> k<T> switchOnNextDelayError(o<? extends o<? extends T>> oVar, int i10) {
        io.reactivex.internal.functions.a.b(oVar, "sources is null");
        io.reactivex.internal.functions.a.c(i10, "prefetch");
        return new A1(oVar, Functions.f29184a, i10, true);
    }

    private k<T> timeout0(long j10, TimeUnit timeUnit, o<? extends T> oVar, r rVar) {
        io.reactivex.internal.functions.a.b(timeUnit, "timeUnit is null");
        io.reactivex.internal.functions.a.b(rVar, "scheduler is null");
        return new L1(this, j10, timeUnit, rVar, oVar);
    }

    private <U, V> k<T> timeout0(o<U> oVar, Ic.n<? super T, ? extends o<V>> nVar, o<? extends T> oVar2) {
        io.reactivex.internal.functions.a.b(nVar, "itemTimeoutIndicator is null");
        return new K1(this, oVar, nVar, oVar2);
    }

    public static k<Long> timer(long j10, TimeUnit timeUnit) {
        return timer(j10, timeUnit, Wc.a.f9168a);
    }

    public static k<Long> timer(long j10, TimeUnit timeUnit, r rVar) {
        io.reactivex.internal.functions.a.b(timeUnit, "unit is null");
        io.reactivex.internal.functions.a.b(rVar, "scheduler is null");
        return new M1(Math.max(j10, 0L), timeUnit, rVar);
    }

    public static <T> k<T> unsafeCreate(o<T> oVar) {
        io.reactivex.internal.functions.a.b(oVar, "source is null");
        if (oVar instanceof k) {
            throw new IllegalArgumentException("unsafeCreate(Observable) should be upgraded");
        }
        return new C2918h0(oVar);
    }

    public static <T, D> k<T> using(Callable<? extends D> callable, Ic.n<? super D, ? extends o<? extends T>> nVar, Ic.f<? super D> fVar) {
        return using(callable, nVar, fVar, true);
    }

    public static <T, D> k<T> using(Callable<? extends D> callable, Ic.n<? super D, ? extends o<? extends T>> nVar, Ic.f<? super D> fVar, boolean z10) {
        io.reactivex.internal.functions.a.b(callable, "resourceSupplier is null");
        io.reactivex.internal.functions.a.b(nVar, "sourceSupplier is null");
        io.reactivex.internal.functions.a.b(fVar, "disposer is null");
        return new Q1(callable, nVar, fVar, z10);
    }

    public static <T> k<T> wrap(o<T> oVar) {
        io.reactivex.internal.functions.a.b(oVar, "source is null");
        return oVar instanceof k ? (k) oVar : new C2918h0(oVar);
    }

    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> k<R> zip(o<? extends T1> oVar, o<? extends T2> oVar2, o<? extends T3> oVar3, o<? extends T4> oVar4, o<? extends T5> oVar5, o<? extends T6> oVar6, o<? extends T7> oVar7, o<? extends T8> oVar8, o<? extends T9> oVar9, Ic.m<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? super T9, ? extends R> mVar) {
        io.reactivex.internal.functions.a.b(oVar, "source1 is null");
        io.reactivex.internal.functions.a.b(oVar2, "source2 is null");
        io.reactivex.internal.functions.a.b(oVar3, "source3 is null");
        io.reactivex.internal.functions.a.b(oVar4, "source4 is null");
        io.reactivex.internal.functions.a.b(oVar5, "source5 is null");
        io.reactivex.internal.functions.a.b(oVar6, "source6 is null");
        io.reactivex.internal.functions.a.b(oVar7, "source7 is null");
        io.reactivex.internal.functions.a.b(oVar8, "source8 is null");
        io.reactivex.internal.functions.a.b(oVar9, "source9 is null");
        Functions.n nVar = Functions.f29184a;
        io.reactivex.internal.functions.a.b(null, "f is null");
        throw null;
    }

    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> k<R> zip(o<? extends T1> oVar, o<? extends T2> oVar2, o<? extends T3> oVar3, o<? extends T4> oVar4, o<? extends T5> oVar5, o<? extends T6> oVar6, o<? extends T7> oVar7, o<? extends T8> oVar8, Ic.l<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? extends R> lVar) {
        io.reactivex.internal.functions.a.b(oVar, "source1 is null");
        io.reactivex.internal.functions.a.b(oVar2, "source2 is null");
        io.reactivex.internal.functions.a.b(oVar3, "source3 is null");
        io.reactivex.internal.functions.a.b(oVar4, "source4 is null");
        io.reactivex.internal.functions.a.b(oVar5, "source5 is null");
        io.reactivex.internal.functions.a.b(oVar6, "source6 is null");
        io.reactivex.internal.functions.a.b(oVar7, "source7 is null");
        io.reactivex.internal.functions.a.b(oVar8, "source8 is null");
        Functions.n nVar = Functions.f29184a;
        io.reactivex.internal.functions.a.b(null, "f is null");
        throw null;
    }

    public static <T1, T2, T3, T4, T5, T6, T7, R> k<R> zip(o<? extends T1> oVar, o<? extends T2> oVar2, o<? extends T3> oVar3, o<? extends T4> oVar4, o<? extends T5> oVar5, o<? extends T6> oVar6, o<? extends T7> oVar7, Ic.k<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? extends R> kVar) {
        io.reactivex.internal.functions.a.b(oVar, "source1 is null");
        io.reactivex.internal.functions.a.b(oVar2, "source2 is null");
        io.reactivex.internal.functions.a.b(oVar3, "source3 is null");
        io.reactivex.internal.functions.a.b(oVar4, "source4 is null");
        io.reactivex.internal.functions.a.b(oVar5, "source5 is null");
        io.reactivex.internal.functions.a.b(oVar6, "source6 is null");
        io.reactivex.internal.functions.a.b(oVar7, "source7 is null");
        Functions.n nVar = Functions.f29184a;
        io.reactivex.internal.functions.a.b(null, "f is null");
        throw null;
    }

    public static <T1, T2, T3, T4, T5, T6, R> k<R> zip(o<? extends T1> oVar, o<? extends T2> oVar2, o<? extends T3> oVar3, o<? extends T4> oVar4, o<? extends T5> oVar5, o<? extends T6> oVar6, Ic.j<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? extends R> jVar) {
        io.reactivex.internal.functions.a.b(oVar, "source1 is null");
        io.reactivex.internal.functions.a.b(oVar2, "source2 is null");
        io.reactivex.internal.functions.a.b(oVar3, "source3 is null");
        io.reactivex.internal.functions.a.b(oVar4, "source4 is null");
        io.reactivex.internal.functions.a.b(oVar5, "source5 is null");
        io.reactivex.internal.functions.a.b(oVar6, "source6 is null");
        Functions.n nVar = Functions.f29184a;
        io.reactivex.internal.functions.a.b(null, "f is null");
        throw null;
    }

    public static <T1, T2, T3, T4, T5, R> k<R> zip(o<? extends T1> oVar, o<? extends T2> oVar2, o<? extends T3> oVar3, o<? extends T4> oVar4, o<? extends T5> oVar5, Ic.i<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R> iVar) {
        io.reactivex.internal.functions.a.b(oVar, "source1 is null");
        io.reactivex.internal.functions.a.b(oVar2, "source2 is null");
        io.reactivex.internal.functions.a.b(oVar3, "source3 is null");
        io.reactivex.internal.functions.a.b(oVar4, "source4 is null");
        io.reactivex.internal.functions.a.b(oVar5, "source5 is null");
        Functions.n nVar = Functions.f29184a;
        io.reactivex.internal.functions.a.b(null, "f is null");
        throw null;
    }

    public static <T1, T2, T3, T4, R> k<R> zip(o<? extends T1> oVar, o<? extends T2> oVar2, o<? extends T3> oVar3, o<? extends T4> oVar4, Ic.h<? super T1, ? super T2, ? super T3, ? super T4, ? extends R> hVar) {
        io.reactivex.internal.functions.a.b(oVar, "source1 is null");
        io.reactivex.internal.functions.a.b(oVar2, "source2 is null");
        io.reactivex.internal.functions.a.b(oVar3, "source3 is null");
        io.reactivex.internal.functions.a.b(oVar4, "source4 is null");
        Functions.n nVar = Functions.f29184a;
        io.reactivex.internal.functions.a.b(null, "f is null");
        throw null;
    }

    public static <T1, T2, T3, R> k<R> zip(o<? extends T1> oVar, o<? extends T2> oVar2, o<? extends T3> oVar3, Ic.g<? super T1, ? super T2, ? super T3, ? extends R> gVar) {
        io.reactivex.internal.functions.a.b(oVar, "source1 is null");
        io.reactivex.internal.functions.a.b(oVar2, "source2 is null");
        io.reactivex.internal.functions.a.b(oVar3, "source3 is null");
        Functions.n nVar = Functions.f29184a;
        io.reactivex.internal.functions.a.b(null, "f is null");
        throw null;
    }

    public static <T1, T2, R> k<R> zip(o<? extends T1> oVar, o<? extends T2> oVar2, Ic.c<? super T1, ? super T2, ? extends R> cVar) {
        io.reactivex.internal.functions.a.b(oVar, "source1 is null");
        io.reactivex.internal.functions.a.b(oVar2, "source2 is null");
        Functions.n nVar = Functions.f29184a;
        io.reactivex.internal.functions.a.b(cVar, "f is null");
        return zipArray(new Functions.C2895b(cVar), false, bufferSize(), oVar, oVar2);
    }

    public static <T1, T2, R> k<R> zip(o<? extends T1> oVar, o<? extends T2> oVar2, Ic.c<? super T1, ? super T2, ? extends R> cVar, boolean z10) {
        io.reactivex.internal.functions.a.b(oVar, "source1 is null");
        io.reactivex.internal.functions.a.b(oVar2, "source2 is null");
        Functions.n nVar = Functions.f29184a;
        io.reactivex.internal.functions.a.b(cVar, "f is null");
        return zipArray(new Functions.C2895b(cVar), z10, bufferSize(), oVar, oVar2);
    }

    public static <T1, T2, R> k<R> zip(o<? extends T1> oVar, o<? extends T2> oVar2, Ic.c<? super T1, ? super T2, ? extends R> cVar, boolean z10, int i10) {
        io.reactivex.internal.functions.a.b(oVar, "source1 is null");
        io.reactivex.internal.functions.a.b(oVar2, "source2 is null");
        Functions.n nVar = Functions.f29184a;
        io.reactivex.internal.functions.a.b(cVar, "f is null");
        return zipArray(new Functions.C2895b(cVar), z10, i10, oVar, oVar2);
    }

    public static <T, R> k<R> zip(o<? extends o<? extends T>> oVar, Ic.n<? super Object[], ? extends R> nVar) {
        io.reactivex.internal.functions.a.b(nVar, "zipper is null");
        io.reactivex.internal.functions.a.b(oVar, "sources is null");
        return new N1(oVar, 16).flatMap(new C0(nVar));
    }

    public static <T, R> k<R> zip(Iterable<? extends o<? extends T>> iterable, Ic.n<? super Object[], ? extends R> nVar) {
        io.reactivex.internal.functions.a.b(nVar, "zipper is null");
        io.reactivex.internal.functions.a.b(iterable, "sources is null");
        return new Y1(null, iterable, nVar, bufferSize(), false);
    }

    public static <T, R> k<R> zipArray(Ic.n<? super Object[], ? extends R> nVar, boolean z10, int i10, o<? extends T>... oVarArr) {
        if (oVarArr.length == 0) {
            return empty();
        }
        io.reactivex.internal.functions.a.b(nVar, "zipper is null");
        io.reactivex.internal.functions.a.c(i10, "bufferSize");
        return new Y1(oVarArr, null, nVar, i10, z10);
    }

    public static <T, R> k<R> zipIterable(Iterable<? extends o<? extends T>> iterable, Ic.n<? super Object[], ? extends R> nVar, boolean z10, int i10) {
        io.reactivex.internal.functions.a.b(nVar, "zipper is null");
        io.reactivex.internal.functions.a.b(iterable, "sources is null");
        io.reactivex.internal.functions.a.c(i10, "bufferSize");
        return new Y1(null, iterable, nVar, i10, z10);
    }

    public final s<Boolean> all(Ic.o<? super T> oVar) {
        io.reactivex.internal.functions.a.b(oVar, "predicate is null");
        return new C2914g(this, oVar);
    }

    public final k<T> ambWith(o<? extends T> oVar) {
        io.reactivex.internal.functions.a.b(oVar, "other is null");
        return ambArray(this, oVar);
    }

    public final s<Boolean> any(Ic.o<? super T> oVar) {
        io.reactivex.internal.functions.a.b(oVar, "predicate is null");
        return new C2923j(this, oVar);
    }

    public final <R> R as(l<T, ? extends R> lVar) {
        io.reactivex.internal.functions.a.b(lVar, "converter is null");
        return (R) lVar.apply();
    }

    public final T blockingFirst() {
        Lc.e eVar = new Lc.e();
        subscribe(eVar);
        T tA = eVar.a();
        if (tA != null) {
            return tA;
        }
        throw new NoSuchElementException();
    }

    public final T blockingFirst(T t10) {
        Lc.e eVar = new Lc.e();
        subscribe(eVar);
        T tA = eVar.a();
        return tA != null ? tA : t10;
    }

    public final void blockingForEach(Ic.f<? super T> fVar) {
        Iterator<T> it = blockingIterable().iterator();
        while (it.hasNext()) {
            try {
                fVar.accept(it.next());
            } catch (Throwable th) {
                Hc.b.a(th);
                ((Gc.b) it).dispose();
                throw Tc.f.c(th);
            }
        }
    }

    public final Iterable<T> blockingIterable() {
        return blockingIterable(bufferSize());
    }

    public final Iterable<T> blockingIterable(int i10) {
        io.reactivex.internal.functions.a.c(i10, "bufferSize");
        return new C2899b(this, i10);
    }

    public final T blockingLast() {
        Lc.f fVar = new Lc.f();
        subscribe(fVar);
        T tA = fVar.a();
        if (tA != null) {
            return tA;
        }
        throw new NoSuchElementException();
    }

    public final T blockingLast(T t10) {
        Lc.f fVar = new Lc.f();
        subscribe(fVar);
        T tA = fVar.a();
        return tA != null ? tA : t10;
    }

    public final Iterable<T> blockingLatest() {
        return new C2902c(this);
    }

    public final Iterable<T> blockingMostRecent(T t10) {
        return new C2905d(this, t10);
    }

    public final Iterable<T> blockingNext() {
        return new C2908e(this);
    }

    public final T blockingSingle() {
        g<T> gVarSingleElement = singleElement();
        gVarSingleElement.getClass();
        Lc.g gVar = new Lc.g();
        gVarSingleElement.a(gVar);
        T t10 = (T) gVar.a();
        if (t10 != null) {
            return t10;
        }
        throw new NoSuchElementException();
    }

    public final T blockingSingle(T t10) {
        s<T> sVarSingle = single(t10);
        sVarSingle.getClass();
        Lc.g gVar = new Lc.g();
        sVarSingle.a(gVar);
        return (T) gVar.a();
    }

    public final void blockingSubscribe() {
        Tc.d dVar = new Tc.d();
        Functions.h hVar = Functions.f29187d;
        Lc.p pVar = new Lc.p(hVar, dVar, dVar, hVar);
        subscribe(pVar);
        if (dVar.getCount() != 0) {
            try {
                dVar.await();
            } catch (InterruptedException e10) {
                DisposableHelper.dispose(pVar);
                Thread.currentThread().interrupt();
                throw new IllegalStateException("Interrupted while waiting for subscription to complete.", e10);
            }
        }
        Throwable th = dVar.f8195a;
        if (th != null) {
            throw Tc.f.c(th);
        }
    }

    public final void blockingSubscribe(q<? super T> qVar) {
        C2926k.a(this, qVar);
    }

    public final void blockingSubscribe(Ic.f<? super T> fVar) {
        C2926k.b(this, fVar, Functions.f29188e, Functions.f29186c);
    }

    public final void blockingSubscribe(Ic.f<? super T> fVar, Ic.f<? super Throwable> fVar2) {
        C2926k.b(this, fVar, fVar2, Functions.f29186c);
    }

    public final void blockingSubscribe(Ic.f<? super T> fVar, Ic.f<? super Throwable> fVar2, Ic.a aVar) {
        C2926k.b(this, fVar, fVar2, aVar);
    }

    public final k<List<T>> buffer(int i10) {
        return buffer(i10, i10);
    }

    public final k<List<T>> buffer(int i10, int i11) {
        return (k<List<T>>) buffer(i10, i11, ArrayListSupplier.asCallable());
    }

    public final <U extends Collection<? super T>> k<U> buffer(int i10, int i11, Callable<U> callable) {
        io.reactivex.internal.functions.a.c(i10, "count");
        io.reactivex.internal.functions.a.c(i11, "skip");
        io.reactivex.internal.functions.a.b(callable, "bufferSupplier is null");
        return new C2929l(this, i10, i11, callable);
    }

    public final <U extends Collection<? super T>> k<U> buffer(int i10, Callable<U> callable) {
        return buffer(i10, i10, callable);
    }

    public final k<List<T>> buffer(long j10, long j11, TimeUnit timeUnit) {
        return (k<List<T>>) buffer(j10, j11, timeUnit, Wc.a.f9168a, ArrayListSupplier.asCallable());
    }

    public final k<List<T>> buffer(long j10, long j11, TimeUnit timeUnit, r rVar) {
        return (k<List<T>>) buffer(j10, j11, timeUnit, rVar, ArrayListSupplier.asCallable());
    }

    public final <U extends Collection<? super T>> k<U> buffer(long j10, long j11, TimeUnit timeUnit, r rVar, Callable<U> callable) {
        io.reactivex.internal.functions.a.b(timeUnit, "unit is null");
        io.reactivex.internal.functions.a.b(rVar, "scheduler is null");
        io.reactivex.internal.functions.a.b(callable, "bufferSupplier is null");
        return new C2941p(this, j10, j11, timeUnit, rVar, callable, Integer.MAX_VALUE, false);
    }

    public final k<List<T>> buffer(long j10, TimeUnit timeUnit) {
        return buffer(j10, timeUnit, Wc.a.f9168a, Integer.MAX_VALUE);
    }

    public final k<List<T>> buffer(long j10, TimeUnit timeUnit, int i10) {
        return buffer(j10, timeUnit, Wc.a.f9168a, i10);
    }

    public final k<List<T>> buffer(long j10, TimeUnit timeUnit, r rVar) {
        return (k<List<T>>) buffer(j10, timeUnit, rVar, Integer.MAX_VALUE, ArrayListSupplier.asCallable(), false);
    }

    public final k<List<T>> buffer(long j10, TimeUnit timeUnit, r rVar, int i10) {
        return (k<List<T>>) buffer(j10, timeUnit, rVar, i10, ArrayListSupplier.asCallable(), false);
    }

    public final <U extends Collection<? super T>> k<U> buffer(long j10, TimeUnit timeUnit, r rVar, int i10, Callable<U> callable, boolean z10) {
        io.reactivex.internal.functions.a.b(timeUnit, "unit is null");
        io.reactivex.internal.functions.a.b(rVar, "scheduler is null");
        io.reactivex.internal.functions.a.b(callable, "bufferSupplier is null");
        io.reactivex.internal.functions.a.c(i10, "count");
        return new C2941p(this, j10, j10, timeUnit, rVar, callable, i10, z10);
    }

    public final <B> k<List<T>> buffer(o<B> oVar) {
        return (k<List<T>>) buffer(oVar, ArrayListSupplier.asCallable());
    }

    public final <B> k<List<T>> buffer(o<B> oVar, int i10) {
        io.reactivex.internal.functions.a.c(i10, "initialCapacity");
        Functions.n nVar = Functions.f29184a;
        return (k<List<T>>) buffer(oVar, new Functions.c(i10));
    }

    public final <TOpening, TClosing> k<List<T>> buffer(o<? extends TOpening> oVar, Ic.n<? super TOpening, ? extends o<? extends TClosing>> nVar) {
        return (k<List<T>>) buffer(oVar, nVar, ArrayListSupplier.asCallable());
    }

    public final <TOpening, TClosing, U extends Collection<? super T>> k<U> buffer(o<? extends TOpening> oVar, Ic.n<? super TOpening, ? extends o<? extends TClosing>> nVar, Callable<U> callable) {
        io.reactivex.internal.functions.a.b(oVar, "openingIndicator is null");
        io.reactivex.internal.functions.a.b(nVar, "closingIndicator is null");
        io.reactivex.internal.functions.a.b(callable, "bufferSupplier is null");
        return new C2932m(this, oVar, nVar, callable);
    }

    public final <B, U extends Collection<? super T>> k<U> buffer(o<B> oVar, Callable<U> callable) {
        io.reactivex.internal.functions.a.b(oVar, "boundary is null");
        io.reactivex.internal.functions.a.b(callable, "bufferSupplier is null");
        return new C2938o(this, oVar, callable);
    }

    public final <B> k<List<T>> buffer(Callable<? extends o<B>> callable) {
        return (k<List<T>>) buffer(callable, ArrayListSupplier.asCallable());
    }

    public final <B, U extends Collection<? super T>> k<U> buffer(Callable<? extends o<B>> callable, Callable<U> callable2) {
        io.reactivex.internal.functions.a.b(callable, "boundarySupplier is null");
        io.reactivex.internal.functions.a.b(callable2, "bufferSupplier is null");
        return new C2935n(this, callable, callable2);
    }

    public final k<T> cache() {
        return C2944q.a(this, 16);
    }

    public final k<T> cacheWithInitialCapacity(int i10) {
        return C2944q.a(this, i10);
    }

    public final <U> k<U> cast(Class<U> cls) {
        io.reactivex.internal.functions.a.b(cls, "clazz is null");
        Functions.n nVar = Functions.f29184a;
        return (k<U>) map(new Functions.e(cls));
    }

    public final <U> s<U> collect(Callable<? extends U> callable, Ic.b<? super U, ? super T> bVar) {
        io.reactivex.internal.functions.a.b(callable, "initialValueSupplier is null");
        io.reactivex.internal.functions.a.b(bVar, "collector is null");
        return new C2949s(this, callable, bVar);
    }

    public final <U> s<U> collectInto(U u10, Ic.b<? super U, ? super T> bVar) {
        io.reactivex.internal.functions.a.b(u10, "initialValue is null");
        Functions.n nVar = Functions.f29184a;
        return collect(new Functions.o(u10), bVar);
    }

    public final <R> k<R> compose(p<? super T, ? extends R> pVar) {
        io.reactivex.internal.functions.a.b(pVar, "composer is null");
        return wrap(pVar.apply());
    }

    public final <R> k<R> concatMap(Ic.n<? super T, ? extends o<? extends R>> nVar) {
        return concatMap(nVar, 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R> k<R> concatMap(Ic.n<? super T, ? extends o<? extends R>> nVar, int i10) throws Exception {
        io.reactivex.internal.functions.a.b(nVar, "mapper is null");
        io.reactivex.internal.functions.a.c(i10, "prefetch");
        if (!(this instanceof Kc.d)) {
            return new C2955u(this, nVar, i10, ErrorMode.IMMEDIATE);
        }
        T tCall = ((Kc.d) this).call();
        return tCall == null ? empty() : new C2931l1.b(tCall, nVar);
    }

    public final Fc.a concatMapCompletable(Ic.n<? super T, ? extends c> nVar) {
        return concatMapCompletable(nVar, 2);
    }

    public final Fc.a concatMapCompletable(Ic.n<? super T, ? extends c> nVar, int i10) {
        io.reactivex.internal.functions.a.b(nVar, "mapper is null");
        io.reactivex.internal.functions.a.c(i10, "capacityHint");
        return new Pc.a(this, nVar, ErrorMode.IMMEDIATE, i10);
    }

    public final Fc.a concatMapCompletableDelayError(Ic.n<? super T, ? extends c> nVar) {
        return concatMapCompletableDelayError(nVar, true, 2);
    }

    public final Fc.a concatMapCompletableDelayError(Ic.n<? super T, ? extends c> nVar, boolean z10) {
        return concatMapCompletableDelayError(nVar, z10, 2);
    }

    public final Fc.a concatMapCompletableDelayError(Ic.n<? super T, ? extends c> nVar, boolean z10, int i10) {
        io.reactivex.internal.functions.a.b(nVar, "mapper is null");
        io.reactivex.internal.functions.a.c(i10, "prefetch");
        return new Pc.a(this, nVar, z10 ? ErrorMode.END : ErrorMode.BOUNDARY, i10);
    }

    public final <R> k<R> concatMapDelayError(Ic.n<? super T, ? extends o<? extends R>> nVar) {
        return concatMapDelayError(nVar, bufferSize(), true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R> k<R> concatMapDelayError(Ic.n<? super T, ? extends o<? extends R>> nVar, int i10, boolean z10) throws Exception {
        io.reactivex.internal.functions.a.b(nVar, "mapper is null");
        io.reactivex.internal.functions.a.c(i10, "prefetch");
        if (!(this instanceof Kc.d)) {
            return new C2955u(this, nVar, i10, z10 ? ErrorMode.END : ErrorMode.BOUNDARY);
        }
        T tCall = ((Kc.d) this).call();
        return tCall == null ? empty() : new C2931l1.b(tCall, nVar);
    }

    public final <R> k<R> concatMapEager(Ic.n<? super T, ? extends o<? extends R>> nVar) {
        return concatMapEager(nVar, Integer.MAX_VALUE, bufferSize());
    }

    public final <R> k<R> concatMapEager(Ic.n<? super T, ? extends o<? extends R>> nVar, int i10, int i11) {
        io.reactivex.internal.functions.a.b(nVar, "mapper is null");
        io.reactivex.internal.functions.a.c(i10, "maxConcurrency");
        io.reactivex.internal.functions.a.c(i11, "prefetch");
        return new C2958v(this, nVar, ErrorMode.IMMEDIATE, i10, i11);
    }

    public final <R> k<R> concatMapEagerDelayError(Ic.n<? super T, ? extends o<? extends R>> nVar, int i10, int i11, boolean z10) {
        io.reactivex.internal.functions.a.b(nVar, "mapper is null");
        io.reactivex.internal.functions.a.c(i10, "maxConcurrency");
        io.reactivex.internal.functions.a.c(i11, "prefetch");
        return new C2958v(this, nVar, z10 ? ErrorMode.END : ErrorMode.BOUNDARY, i10, i11);
    }

    public final <R> k<R> concatMapEagerDelayError(Ic.n<? super T, ? extends o<? extends R>> nVar, boolean z10) {
        return concatMapEagerDelayError(nVar, Integer.MAX_VALUE, bufferSize(), z10);
    }

    public final <U> k<U> concatMapIterable(Ic.n<? super T, ? extends Iterable<? extends U>> nVar) {
        io.reactivex.internal.functions.a.b(nVar, "mapper is null");
        return new C2900b0(this, nVar);
    }

    public final <U> k<U> concatMapIterable(Ic.n<? super T, ? extends Iterable<? extends U>> nVar, int i10) {
        io.reactivex.internal.functions.a.b(nVar, "mapper is null");
        io.reactivex.internal.functions.a.c(i10, "prefetch");
        return (k<U>) concatMap(new C2945q0(nVar), i10);
    }

    public final <R> k<R> concatMapMaybe(Ic.n<? super T, ? extends i<? extends R>> nVar) {
        return concatMapMaybe(nVar, 2);
    }

    public final <R> k<R> concatMapMaybe(Ic.n<? super T, ? extends i<? extends R>> nVar, int i10) {
        io.reactivex.internal.functions.a.b(nVar, "mapper is null");
        io.reactivex.internal.functions.a.c(i10, "prefetch");
        return new Pc.b(this, nVar, ErrorMode.IMMEDIATE, i10);
    }

    public final <R> k<R> concatMapMaybeDelayError(Ic.n<? super T, ? extends i<? extends R>> nVar) {
        return concatMapMaybeDelayError(nVar, true, 2);
    }

    public final <R> k<R> concatMapMaybeDelayError(Ic.n<? super T, ? extends i<? extends R>> nVar, boolean z10) {
        return concatMapMaybeDelayError(nVar, z10, 2);
    }

    public final <R> k<R> concatMapMaybeDelayError(Ic.n<? super T, ? extends i<? extends R>> nVar, boolean z10, int i10) {
        io.reactivex.internal.functions.a.b(nVar, "mapper is null");
        io.reactivex.internal.functions.a.c(i10, "prefetch");
        return new Pc.b(this, nVar, z10 ? ErrorMode.END : ErrorMode.BOUNDARY, i10);
    }

    public final <R> k<R> concatMapSingle(Ic.n<? super T, ? extends u<? extends R>> nVar) {
        return concatMapSingle(nVar, 2);
    }

    public final <R> k<R> concatMapSingle(Ic.n<? super T, ? extends u<? extends R>> nVar, int i10) {
        io.reactivex.internal.functions.a.b(nVar, "mapper is null");
        io.reactivex.internal.functions.a.c(i10, "prefetch");
        return new Pc.c(this, nVar, ErrorMode.IMMEDIATE, i10);
    }

    public final <R> k<R> concatMapSingleDelayError(Ic.n<? super T, ? extends u<? extends R>> nVar) {
        return concatMapSingleDelayError(nVar, true, 2);
    }

    public final <R> k<R> concatMapSingleDelayError(Ic.n<? super T, ? extends u<? extends R>> nVar, boolean z10) {
        return concatMapSingleDelayError(nVar, z10, 2);
    }

    public final <R> k<R> concatMapSingleDelayError(Ic.n<? super T, ? extends u<? extends R>> nVar, boolean z10, int i10) {
        io.reactivex.internal.functions.a.b(nVar, "mapper is null");
        io.reactivex.internal.functions.a.c(i10, "prefetch");
        return new Pc.c(this, nVar, z10 ? ErrorMode.END : ErrorMode.BOUNDARY, i10);
    }

    public final k<T> concatWith(c cVar) {
        io.reactivex.internal.functions.a.b(cVar, "other is null");
        return new C2961w(this, cVar);
    }

    public final k<T> concatWith(i<? extends T> iVar) {
        io.reactivex.internal.functions.a.b(iVar, "other is null");
        return new C2964x(this, iVar);
    }

    public final k<T> concatWith(o<? extends T> oVar) {
        io.reactivex.internal.functions.a.b(oVar, "other is null");
        return concat(this, oVar);
    }

    public final k<T> concatWith(u<? extends T> uVar) {
        io.reactivex.internal.functions.a.b(uVar, "other is null");
        return new C2967y(this, uVar);
    }

    public final s<Boolean> contains(Object obj) {
        io.reactivex.internal.functions.a.b(obj, "element is null");
        Functions.n nVar = Functions.f29184a;
        return any(new Functions.k(obj));
    }

    public final s<Long> count() {
        return new A(this);
    }

    public final k<T> debounce(long j10, TimeUnit timeUnit) {
        return debounce(j10, timeUnit, Wc.a.f9168a);
    }

    public final k<T> debounce(long j10, TimeUnit timeUnit, r rVar) {
        io.reactivex.internal.functions.a.b(timeUnit, "unit is null");
        io.reactivex.internal.functions.a.b(rVar, "scheduler is null");
        return new D(this, j10, timeUnit, rVar);
    }

    public final <U> k<T> debounce(Ic.n<? super T, ? extends o<U>> nVar) {
        io.reactivex.internal.functions.a.b(nVar, "debounceSelector is null");
        return new C(this, nVar);
    }

    public final k<T> defaultIfEmpty(T t10) {
        io.reactivex.internal.functions.a.b(t10, "defaultItem is null");
        return switchIfEmpty(just(t10));
    }

    public final k<T> delay(long j10, TimeUnit timeUnit) {
        return delay(j10, timeUnit, Wc.a.f9168a, false);
    }

    public final k<T> delay(long j10, TimeUnit timeUnit, r rVar) {
        return delay(j10, timeUnit, rVar, false);
    }

    public final k<T> delay(long j10, TimeUnit timeUnit, r rVar, boolean z10) {
        io.reactivex.internal.functions.a.b(timeUnit, "unit is null");
        io.reactivex.internal.functions.a.b(rVar, "scheduler is null");
        return new F(this, j10, timeUnit, rVar, z10);
    }

    public final k<T> delay(long j10, TimeUnit timeUnit, boolean z10) {
        return delay(j10, timeUnit, Wc.a.f9168a, z10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <U, V> k<T> delay(o<U> oVar, Ic.n<? super T, ? extends o<V>> nVar) {
        return delaySubscription(oVar).delay(nVar);
    }

    public final <U> k<T> delay(Ic.n<? super T, ? extends o<U>> nVar) {
        io.reactivex.internal.functions.a.b(nVar, "itemDelay is null");
        return (k<T>) flatMap(new C2953t0(nVar));
    }

    public final k<T> delaySubscription(long j10, TimeUnit timeUnit) {
        return delaySubscription(j10, timeUnit, Wc.a.f9168a);
    }

    public final k<T> delaySubscription(long j10, TimeUnit timeUnit, r rVar) {
        return delaySubscription(timer(j10, timeUnit, rVar));
    }

    public final <U> k<T> delaySubscription(o<U> oVar) {
        io.reactivex.internal.functions.a.b(oVar, "other is null");
        return new G(this, oVar);
    }

    public final <T2> k<T2> dematerialize() {
        return new H(this);
    }

    public final k<T> distinct() {
        return distinct(Functions.f29184a, Functions.a());
    }

    public final <K> k<T> distinct(Ic.n<? super T, K> nVar) {
        return distinct(nVar, Functions.a());
    }

    public final <K> k<T> distinct(Ic.n<? super T, K> nVar, Callable<? extends Collection<? super K>> callable) {
        io.reactivex.internal.functions.a.b(nVar, "keySelector is null");
        io.reactivex.internal.functions.a.b(callable, "collectionSupplier is null");
        return new J(this, nVar, callable);
    }

    public final k<T> distinctUntilChanged() {
        return distinctUntilChanged(Functions.f29184a);
    }

    public final k<T> distinctUntilChanged(Ic.d<? super T, ? super T> dVar) {
        io.reactivex.internal.functions.a.b(dVar, "comparer is null");
        return new K(this, Functions.f29184a, dVar);
    }

    public final <K> k<T> distinctUntilChanged(Ic.n<? super T, K> nVar) {
        io.reactivex.internal.functions.a.b(nVar, "keySelector is null");
        return new K(this, nVar, io.reactivex.internal.functions.a.f29212a);
    }

    public final k<T> doAfterNext(Ic.f<? super T> fVar) {
        io.reactivex.internal.functions.a.b(fVar, "onAfterNext is null");
        return new L(this, fVar);
    }

    public final k<T> doAfterTerminate(Ic.a aVar) {
        io.reactivex.internal.functions.a.b(aVar, "onFinally is null");
        Functions.h hVar = Functions.f29187d;
        return doOnEach(hVar, hVar, Functions.f29186c, aVar);
    }

    public final k<T> doFinally(Ic.a aVar) {
        io.reactivex.internal.functions.a.b(aVar, "onFinally is null");
        return new M(this, aVar);
    }

    public final k<T> doOnComplete(Ic.a aVar) {
        Functions.h hVar = Functions.f29187d;
        return doOnEach(hVar, hVar, aVar, Functions.f29186c);
    }

    public final k<T> doOnDispose(Ic.a aVar) {
        return doOnLifecycle(Functions.f29187d, aVar);
    }

    public final k<T> doOnEach(q<? super T> qVar) {
        io.reactivex.internal.functions.a.b(qVar, "observer is null");
        return doOnEach(new C2962w0(qVar), new C2959v0(qVar), new C2956u0(qVar), Functions.f29186c);
    }

    public final k<T> doOnEach(Ic.f<? super j<T>> fVar) {
        io.reactivex.internal.functions.a.b(fVar, "consumer is null");
        Functions.n nVar = Functions.f29184a;
        return doOnEach(new Functions.u(fVar), new Functions.t(fVar), new Functions.s(fVar), Functions.f29186c);
    }

    public final k<T> doOnError(Ic.f<? super Throwable> fVar) {
        Functions.h hVar = Functions.f29187d;
        Functions.g gVar = Functions.f29186c;
        return doOnEach(hVar, fVar, gVar, gVar);
    }

    public final k<T> doOnLifecycle(Ic.f<? super Gc.b> fVar, Ic.a aVar) {
        io.reactivex.internal.functions.a.b(fVar, "onSubscribe is null");
        io.reactivex.internal.functions.a.b(aVar, "onDispose is null");
        return new O(this, fVar, aVar);
    }

    public final k<T> doOnNext(Ic.f<? super T> fVar) {
        Functions.h hVar = Functions.f29187d;
        Functions.g gVar = Functions.f29186c;
        return doOnEach(fVar, hVar, gVar, gVar);
    }

    public final k<T> doOnSubscribe(Ic.f<? super Gc.b> fVar) {
        return doOnLifecycle(fVar, Functions.f29186c);
    }

    public final k<T> doOnTerminate(Ic.a aVar) {
        io.reactivex.internal.functions.a.b(aVar, "onTerminate is null");
        return doOnEach(Functions.f29187d, new Functions.C2894a(aVar), aVar, Functions.f29186c);
    }

    public final g<T> elementAt(long j10) {
        if (j10 >= 0) {
            return new Q(this, j10);
        }
        throw new IndexOutOfBoundsException(z.j(j10, "index >= 0 required but it was "));
    }

    public final s<T> elementAt(long j10, T t10) {
        if (j10 < 0) {
            throw new IndexOutOfBoundsException(z.j(j10, "index >= 0 required but it was "));
        }
        io.reactivex.internal.functions.a.b(t10, "defaultItem is null");
        return new S(this, j10, t10);
    }

    public final s<T> elementAtOrError(long j10) {
        if (j10 >= 0) {
            return new S(this, j10, null);
        }
        throw new IndexOutOfBoundsException(z.j(j10, "index >= 0 required but it was "));
    }

    public final k<T> filter(Ic.o<? super T> oVar) {
        io.reactivex.internal.functions.a.b(oVar, "predicate is null");
        return new V(this, oVar);
    }

    public final s<T> first(T t10) {
        return elementAt(0L, t10);
    }

    public final g<T> firstElement() {
        return elementAt(0L);
    }

    public final s<T> firstOrError() {
        return elementAtOrError(0L);
    }

    public final <R> k<R> flatMap(Ic.n<? super T, ? extends o<? extends R>> nVar) {
        return flatMap((Ic.n) nVar, false);
    }

    public final <R> k<R> flatMap(Ic.n<? super T, ? extends o<? extends R>> nVar, int i10) {
        return flatMap((Ic.n) nVar, false, i10, bufferSize());
    }

    public final <U, R> k<R> flatMap(Ic.n<? super T, ? extends o<? extends U>> nVar, Ic.c<? super T, ? super U, ? extends R> cVar) {
        return flatMap(nVar, cVar, false, bufferSize(), bufferSize());
    }

    public final <U, R> k<R> flatMap(Ic.n<? super T, ? extends o<? extends U>> nVar, Ic.c<? super T, ? super U, ? extends R> cVar, int i10) {
        return flatMap(nVar, cVar, false, i10, bufferSize());
    }

    public final <U, R> k<R> flatMap(Ic.n<? super T, ? extends o<? extends U>> nVar, Ic.c<? super T, ? super U, ? extends R> cVar, boolean z10) {
        return flatMap(nVar, cVar, z10, bufferSize(), bufferSize());
    }

    public final <U, R> k<R> flatMap(Ic.n<? super T, ? extends o<? extends U>> nVar, Ic.c<? super T, ? super U, ? extends R> cVar, boolean z10, int i10) {
        return flatMap(nVar, cVar, z10, i10, bufferSize());
    }

    public final <U, R> k<R> flatMap(Ic.n<? super T, ? extends o<? extends U>> nVar, Ic.c<? super T, ? super U, ? extends R> cVar, boolean z10, int i10, int i11) {
        io.reactivex.internal.functions.a.b(nVar, "mapper is null");
        io.reactivex.internal.functions.a.b(cVar, "combiner is null");
        return flatMap(new C2950s0(cVar, nVar), z10, i10, i11);
    }

    public final <R> k<R> flatMap(Ic.n<? super T, ? extends o<? extends R>> nVar, Ic.n<? super Throwable, ? extends o<? extends R>> nVar2, Callable<? extends o<? extends R>> callable) {
        io.reactivex.internal.functions.a.b(nVar, "onNextMapper is null");
        io.reactivex.internal.functions.a.b(nVar2, "onErrorMapper is null");
        io.reactivex.internal.functions.a.b(callable, "onCompleteSupplier is null");
        return merge(new L0(this, nVar, nVar2, callable));
    }

    public final <R> k<R> flatMap(Ic.n<? super T, ? extends o<? extends R>> nVar, Ic.n<Throwable, ? extends o<? extends R>> nVar2, Callable<? extends o<? extends R>> callable, int i10) {
        io.reactivex.internal.functions.a.b(nVar, "onNextMapper is null");
        io.reactivex.internal.functions.a.b(nVar2, "onErrorMapper is null");
        io.reactivex.internal.functions.a.b(callable, "onCompleteSupplier is null");
        return merge(new L0(this, nVar, nVar2, callable), i10);
    }

    public final <R> k<R> flatMap(Ic.n<? super T, ? extends o<? extends R>> nVar, boolean z10) {
        return flatMap(nVar, z10, Integer.MAX_VALUE);
    }

    public final <R> k<R> flatMap(Ic.n<? super T, ? extends o<? extends R>> nVar, boolean z10, int i10) {
        return flatMap(nVar, z10, i10, bufferSize());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R> k<R> flatMap(Ic.n<? super T, ? extends o<? extends R>> nVar, boolean z10, int i10, int i11) throws Exception {
        io.reactivex.internal.functions.a.b(nVar, "mapper is null");
        io.reactivex.internal.functions.a.c(i10, "maxConcurrency");
        io.reactivex.internal.functions.a.c(i11, "bufferSize");
        if (!(this instanceof Kc.d)) {
            return new W(this, nVar, z10, i10, i11);
        }
        T tCall = ((Kc.d) this).call();
        return tCall == null ? empty() : new C2931l1.b(tCall, nVar);
    }

    public final Fc.a flatMapCompletable(Ic.n<? super T, ? extends c> nVar) {
        return flatMapCompletable(nVar, false);
    }

    public final Fc.a flatMapCompletable(Ic.n<? super T, ? extends c> nVar, boolean z10) {
        io.reactivex.internal.functions.a.b(nVar, "mapper is null");
        return new Y(this, nVar, z10);
    }

    public final <U> k<U> flatMapIterable(Ic.n<? super T, ? extends Iterable<? extends U>> nVar) {
        io.reactivex.internal.functions.a.b(nVar, "mapper is null");
        return new C2900b0(this, nVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <U, V> k<V> flatMapIterable(Ic.n<? super T, ? extends Iterable<? extends U>> nVar, Ic.c<? super T, ? super U, ? extends V> cVar) {
        io.reactivex.internal.functions.a.b(nVar, "mapper is null");
        io.reactivex.internal.functions.a.b(cVar, "resultSelector is null");
        return (k<V>) flatMap(new C2945q0(nVar), cVar, false, bufferSize(), bufferSize());
    }

    public final <R> k<R> flatMapMaybe(Ic.n<? super T, ? extends i<? extends R>> nVar) {
        return flatMapMaybe(nVar, false);
    }

    public final <R> k<R> flatMapMaybe(Ic.n<? super T, ? extends i<? extends R>> nVar, boolean z10) {
        io.reactivex.internal.functions.a.b(nVar, "mapper is null");
        return new Z(this, nVar, z10);
    }

    public final <R> k<R> flatMapSingle(Ic.n<? super T, ? extends u<? extends R>> nVar) {
        return flatMapSingle(nVar, false);
    }

    public final <R> k<R> flatMapSingle(Ic.n<? super T, ? extends u<? extends R>> nVar, boolean z10) {
        io.reactivex.internal.functions.a.b(nVar, "mapper is null");
        return new C2897a0(this, nVar, z10);
    }

    public final Gc.b forEach(Ic.f<? super T> fVar) {
        return subscribe(fVar);
    }

    public final Gc.b forEachWhile(Ic.o<? super T> oVar) {
        return forEachWhile(oVar, Functions.f29188e, Functions.f29186c);
    }

    public final Gc.b forEachWhile(Ic.o<? super T> oVar, Ic.f<? super Throwable> fVar) {
        return forEachWhile(oVar, fVar, Functions.f29186c);
    }

    public final Gc.b forEachWhile(Ic.o<? super T> oVar, Ic.f<? super Throwable> fVar, Ic.a aVar) {
        io.reactivex.internal.functions.a.b(oVar, "onNext is null");
        io.reactivex.internal.functions.a.b(fVar, "onError is null");
        io.reactivex.internal.functions.a.b(aVar, "onComplete is null");
        Lc.l lVar = new Lc.l(oVar, fVar, aVar);
        subscribe(lVar);
        return lVar;
    }

    public final <K> k<Uc.b<K, T>> groupBy(Ic.n<? super T, ? extends K> nVar) {
        return (k<Uc.b<K, T>>) groupBy(nVar, Functions.f29184a, false, bufferSize());
    }

    public final <K, V> k<Uc.b<K, V>> groupBy(Ic.n<? super T, ? extends K> nVar, Ic.n<? super T, ? extends V> nVar2) {
        return groupBy(nVar, nVar2, false, bufferSize());
    }

    public final <K, V> k<Uc.b<K, V>> groupBy(Ic.n<? super T, ? extends K> nVar, Ic.n<? super T, ? extends V> nVar2, boolean z10) {
        return groupBy(nVar, nVar2, z10, bufferSize());
    }

    public final <K, V> k<Uc.b<K, V>> groupBy(Ic.n<? super T, ? extends K> nVar, Ic.n<? super T, ? extends V> nVar2, boolean z10, int i10) {
        io.reactivex.internal.functions.a.b(nVar, "keySelector is null");
        io.reactivex.internal.functions.a.b(nVar2, "valueSelector is null");
        io.reactivex.internal.functions.a.c(i10, "bufferSize");
        return new C2924j0(this, nVar, nVar2, i10, z10);
    }

    public final <K> k<Uc.b<K, T>> groupBy(Ic.n<? super T, ? extends K> nVar, boolean z10) {
        return (k<Uc.b<K, T>>) groupBy(nVar, Functions.f29184a, z10, bufferSize());
    }

    public final <TRight, TLeftEnd, TRightEnd, R> k<R> groupJoin(o<? extends TRight> oVar, Ic.n<? super T, ? extends o<TLeftEnd>> nVar, Ic.n<? super TRight, ? extends o<TRightEnd>> nVar2, Ic.c<? super T, ? super k<TRight>, ? extends R> cVar) {
        io.reactivex.internal.functions.a.b(oVar, "other is null");
        io.reactivex.internal.functions.a.b(nVar, "leftEnd is null");
        io.reactivex.internal.functions.a.b(nVar2, "rightEnd is null");
        io.reactivex.internal.functions.a.b(cVar, "resultSelector is null");
        return new C2927k0(this, oVar, nVar, nVar2, cVar);
    }

    public final k<T> hide() {
        return new C2930l0(this);
    }

    public final Fc.a ignoreElements() {
        return new C2936n0(this);
    }

    public final s<Boolean> isEmpty() {
        return all(Functions.f29190g);
    }

    public final <TRight, TLeftEnd, TRightEnd, R> k<R> join(o<? extends TRight> oVar, Ic.n<? super T, ? extends o<TLeftEnd>> nVar, Ic.n<? super TRight, ? extends o<TRightEnd>> nVar2, Ic.c<? super T, ? super TRight, ? extends R> cVar) {
        io.reactivex.internal.functions.a.b(oVar, "other is null");
        io.reactivex.internal.functions.a.b(nVar, "leftEnd is null");
        io.reactivex.internal.functions.a.b(nVar2, "rightEnd is null");
        io.reactivex.internal.functions.a.b(cVar, "resultSelector is null");
        return new F0(this, oVar, nVar, nVar2, cVar);
    }

    public final s<T> last(T t10) {
        io.reactivex.internal.functions.a.b(t10, "defaultItem is null");
        return new I0(this, t10);
    }

    public final g<T> lastElement() {
        return new H0(this);
    }

    public final s<T> lastOrError() {
        return new I0(this, null);
    }

    public final <R> k<R> lift(n<? extends R, ? super T> nVar) {
        io.reactivex.internal.functions.a.b(nVar, "onLift is null");
        return new J0(this, nVar);
    }

    public final <R> k<R> map(Ic.n<? super T, ? extends R> nVar) {
        io.reactivex.internal.functions.a.b(nVar, "mapper is null");
        return new K0(this, nVar);
    }

    public final k<j<T>> materialize() {
        return new M0(this);
    }

    public final k<T> mergeWith(c cVar) {
        io.reactivex.internal.functions.a.b(cVar, "other is null");
        return new N0(this, cVar);
    }

    public final k<T> mergeWith(i<? extends T> iVar) {
        io.reactivex.internal.functions.a.b(iVar, "other is null");
        return new O0(this, iVar);
    }

    public final k<T> mergeWith(o<? extends T> oVar) {
        io.reactivex.internal.functions.a.b(oVar, "other is null");
        return merge(this, oVar);
    }

    public final k<T> mergeWith(u<? extends T> uVar) {
        io.reactivex.internal.functions.a.b(uVar, "other is null");
        return new P0(this, uVar);
    }

    public final k<T> observeOn(r rVar) {
        return observeOn(rVar, false, bufferSize());
    }

    public final k<T> observeOn(r rVar, boolean z10) {
        return observeOn(rVar, z10, bufferSize());
    }

    public final k<T> observeOn(r rVar, boolean z10, int i10) {
        io.reactivex.internal.functions.a.b(rVar, "scheduler is null");
        io.reactivex.internal.functions.a.c(i10, "bufferSize");
        return new R0(this, rVar, z10, i10);
    }

    public final <U> k<U> ofType(Class<U> cls) {
        io.reactivex.internal.functions.a.b(cls, "clazz is null");
        Functions.n nVar = Functions.f29184a;
        return filter(new Functions.f(cls)).cast(cls);
    }

    public final k<T> onErrorResumeNext(o<? extends T> oVar) {
        io.reactivex.internal.functions.a.b(oVar, "next is null");
        Functions.n nVar = Functions.f29184a;
        return onErrorResumeNext(new Functions.o(oVar));
    }

    public final k<T> onErrorResumeNext(Ic.n<? super Throwable, ? extends o<? extends T>> nVar) {
        io.reactivex.internal.functions.a.b(nVar, "resumeFunction is null");
        return new S0(this, nVar, false);
    }

    public final k<T> onErrorReturn(Ic.n<? super Throwable, ? extends T> nVar) {
        io.reactivex.internal.functions.a.b(nVar, "valueSupplier is null");
        return new T0(this, nVar);
    }

    public final k<T> onErrorReturnItem(T t10) {
        io.reactivex.internal.functions.a.b(t10, "item is null");
        Functions.n nVar = Functions.f29184a;
        return onErrorReturn(new Functions.o(t10));
    }

    public final k<T> onExceptionResumeNext(o<? extends T> oVar) {
        io.reactivex.internal.functions.a.b(oVar, "next is null");
        Functions.n nVar = Functions.f29184a;
        return new S0(this, new Functions.o(oVar), true);
    }

    public final k<T> onTerminateDetach() {
        return new I(this);
    }

    public final <R> k<R> publish(Ic.n<? super k<T>, ? extends o<R>> nVar) {
        io.reactivex.internal.functions.a.b(nVar, "selector is null");
        return new V0(this, nVar);
    }

    public final Uc.a<T> publish() {
        return U0.b(this);
    }

    public final g<T> reduce(Ic.c<T, T, T> cVar) {
        io.reactivex.internal.functions.a.b(cVar, "reducer is null");
        return new Y0(this, cVar);
    }

    public final <R> s<R> reduce(R r10, Ic.c<R, ? super T, R> cVar) {
        io.reactivex.internal.functions.a.b(r10, "seed is null");
        io.reactivex.internal.functions.a.b(cVar, "reducer is null");
        return new Z0(this, r10, cVar);
    }

    public final <R> s<R> reduceWith(Callable<R> callable, Ic.c<R, ? super T, R> cVar) {
        io.reactivex.internal.functions.a.b(callable, "seedSupplier is null");
        io.reactivex.internal.functions.a.b(cVar, "reducer is null");
        return new C2898a1(this, callable, cVar);
    }

    public final k<T> repeat() {
        return repeat(Long.MAX_VALUE);
    }

    public final k<T> repeat(long j10) {
        if (j10 >= 0) {
            return j10 == 0 ? empty() : new C2904c1(this, j10);
        }
        throw new IllegalArgumentException(z.j(j10, "times >= 0 required but it was "));
    }

    public final k<T> repeatUntil(Ic.e eVar) {
        io.reactivex.internal.functions.a.b(eVar, "stop is null");
        return new C2907d1(this, eVar);
    }

    public final k<T> repeatWhen(Ic.n<? super k<Object>, ? extends o<?>> nVar) {
        io.reactivex.internal.functions.a.b(nVar, "handler is null");
        return new C2910e1(this, nVar);
    }

    public final <R> k<R> replay(Ic.n<? super k<T>, ? extends o<R>> nVar) {
        io.reactivex.internal.functions.a.b(nVar, "selector is null");
        CallableC2965x0 callableC2965x0 = new CallableC2965x0(this);
        C2913f1.o oVar = C2913f1.f29957e;
        return new C2913f1.e(callableC2965x0, nVar);
    }

    public final <R> k<R> replay(Ic.n<? super k<T>, ? extends o<R>> nVar, int i10) {
        io.reactivex.internal.functions.a.b(nVar, "selector is null");
        io.reactivex.internal.functions.a.c(i10, "bufferSize");
        CallableC2939o0 callableC2939o0 = new CallableC2939o0(this, i10);
        C2913f1.o oVar = C2913f1.f29957e;
        return new C2913f1.e(callableC2939o0, nVar);
    }

    public final <R> k<R> replay(Ic.n<? super k<T>, ? extends o<R>> nVar, int i10, long j10, TimeUnit timeUnit) {
        return replay(nVar, i10, j10, timeUnit, Wc.a.f9168a);
    }

    public final <R> k<R> replay(Ic.n<? super k<T>, ? extends o<R>> nVar, int i10, long j10, TimeUnit timeUnit, r rVar) {
        io.reactivex.internal.functions.a.b(nVar, "selector is null");
        io.reactivex.internal.functions.a.c(i10, "bufferSize");
        io.reactivex.internal.functions.a.b(timeUnit, "unit is null");
        io.reactivex.internal.functions.a.b(rVar, "scheduler is null");
        CallableC2942p0 callableC2942p0 = new CallableC2942p0(this, i10, j10, timeUnit, rVar);
        C2913f1.o oVar = C2913f1.f29957e;
        return new C2913f1.e(callableC2942p0, nVar);
    }

    public final <R> k<R> replay(Ic.n<? super k<T>, ? extends o<R>> nVar, int i10, r rVar) {
        io.reactivex.internal.functions.a.b(nVar, "selector is null");
        io.reactivex.internal.functions.a.b(rVar, "scheduler is null");
        io.reactivex.internal.functions.a.c(i10, "bufferSize");
        CallableC2939o0 callableC2939o0 = new CallableC2939o0(this, i10);
        C2968y0 c2968y0 = new C2968y0(nVar, rVar);
        C2913f1.o oVar = C2913f1.f29957e;
        return new C2913f1.e(callableC2939o0, c2968y0);
    }

    public final <R> k<R> replay(Ic.n<? super k<T>, ? extends o<R>> nVar, long j10, TimeUnit timeUnit) {
        return replay(nVar, j10, timeUnit, Wc.a.f9168a);
    }

    public final <R> k<R> replay(Ic.n<? super k<T>, ? extends o<R>> nVar, long j10, TimeUnit timeUnit, r rVar) {
        io.reactivex.internal.functions.a.b(nVar, "selector is null");
        io.reactivex.internal.functions.a.b(timeUnit, "unit is null");
        io.reactivex.internal.functions.a.b(rVar, "scheduler is null");
        B0 b10 = new B0(this, j10, timeUnit, rVar);
        C2913f1.o oVar = C2913f1.f29957e;
        return new C2913f1.e(b10, nVar);
    }

    public final <R> k<R> replay(Ic.n<? super k<T>, ? extends o<R>> nVar, r rVar) {
        io.reactivex.internal.functions.a.b(nVar, "selector is null");
        io.reactivex.internal.functions.a.b(rVar, "scheduler is null");
        CallableC2965x0 callableC2965x0 = new CallableC2965x0(this);
        C2968y0 c2968y0 = new C2968y0(nVar, rVar);
        C2913f1.o oVar = C2913f1.f29957e;
        return new C2913f1.e(callableC2965x0, c2968y0);
    }

    public final Uc.a<T> replay() {
        return C2913f1.b(this, C2913f1.f29957e);
    }

    public final Uc.a<T> replay(int i10) {
        io.reactivex.internal.functions.a.c(i10, "bufferSize");
        if (i10 == Integer.MAX_VALUE) {
            return C2913f1.b(this, C2913f1.f29957e);
        }
        C2913f1.o oVar = C2913f1.f29957e;
        return C2913f1.b(this, new C2913f1.i(i10));
    }

    public final Uc.a<T> replay(int i10, long j10, TimeUnit timeUnit) {
        return replay(i10, j10, timeUnit, Wc.a.f9168a);
    }

    public final Uc.a<T> replay(int i10, long j10, TimeUnit timeUnit, r rVar) {
        io.reactivex.internal.functions.a.c(i10, "bufferSize");
        io.reactivex.internal.functions.a.b(timeUnit, "unit is null");
        io.reactivex.internal.functions.a.b(rVar, "scheduler is null");
        C2913f1.o oVar = C2913f1.f29957e;
        return C2913f1.b(this, new C2913f1.l(i10, j10, timeUnit, rVar));
    }

    public final Uc.a<T> replay(int i10, r rVar) {
        io.reactivex.internal.functions.a.c(i10, "bufferSize");
        Uc.a<T> aVarReplay = replay(i10);
        C2913f1.o oVar = C2913f1.f29957e;
        return new C2913f1.g(aVarReplay, aVarReplay.observeOn(rVar));
    }

    public final Uc.a<T> replay(long j10, TimeUnit timeUnit) {
        return replay(j10, timeUnit, Wc.a.f9168a);
    }

    public final Uc.a<T> replay(long j10, TimeUnit timeUnit, r rVar) {
        io.reactivex.internal.functions.a.b(timeUnit, "unit is null");
        io.reactivex.internal.functions.a.b(rVar, "scheduler is null");
        C2913f1.o oVar = C2913f1.f29957e;
        return C2913f1.b(this, new C2913f1.l(Integer.MAX_VALUE, j10, timeUnit, rVar));
    }

    public final Uc.a<T> replay(r rVar) {
        io.reactivex.internal.functions.a.b(rVar, "scheduler is null");
        Uc.a<T> aVarReplay = replay();
        C2913f1.o oVar = C2913f1.f29957e;
        return new C2913f1.g(aVarReplay, aVarReplay.observeOn(rVar));
    }

    public final k<T> retry() {
        return retry(Long.MAX_VALUE, Functions.f29189f);
    }

    public final k<T> retry(long j10) {
        return retry(j10, Functions.f29189f);
    }

    public final k<T> retry(long j10, Ic.o<? super Throwable> oVar) {
        if (j10 < 0) {
            throw new IllegalArgumentException(z.j(j10, "times >= 0 required but it was "));
        }
        io.reactivex.internal.functions.a.b(oVar, "predicate is null");
        return new C2919h1(this, j10, oVar);
    }

    public final k<T> retry(Ic.d<? super Integer, ? super Throwable> dVar) {
        io.reactivex.internal.functions.a.b(dVar, "predicate is null");
        return new C2916g1(this, dVar);
    }

    public final k<T> retry(Ic.o<? super Throwable> oVar) {
        return retry(Long.MAX_VALUE, oVar);
    }

    public final k<T> retryUntil(Ic.e eVar) {
        io.reactivex.internal.functions.a.b(eVar, "stop is null");
        Functions.n nVar = Functions.f29184a;
        return retry(Long.MAX_VALUE, new Functions.d(eVar));
    }

    public final k<T> retryWhen(Ic.n<? super k<Throwable>, ? extends o<?>> nVar) {
        io.reactivex.internal.functions.a.b(nVar, "handler is null");
        return new C2922i1(this, nVar);
    }

    public final void safeSubscribe(q<? super T> qVar) {
        io.reactivex.internal.functions.a.b(qVar, "s is null");
        if (qVar instanceof io.reactivex.observers.c) {
            subscribe(qVar);
        } else {
            subscribe(new io.reactivex.observers.c(qVar));
        }
    }

    public final k<T> sample(long j10, TimeUnit timeUnit) {
        return sample(j10, timeUnit, Wc.a.f9168a);
    }

    public final k<T> sample(long j10, TimeUnit timeUnit, r rVar) {
        io.reactivex.internal.functions.a.b(timeUnit, "unit is null");
        io.reactivex.internal.functions.a.b(rVar, "scheduler is null");
        return new C2925j1(this, j10, timeUnit, rVar, false);
    }

    public final k<T> sample(long j10, TimeUnit timeUnit, r rVar, boolean z10) {
        io.reactivex.internal.functions.a.b(timeUnit, "unit is null");
        io.reactivex.internal.functions.a.b(rVar, "scheduler is null");
        return new C2925j1(this, j10, timeUnit, rVar, z10);
    }

    public final k<T> sample(long j10, TimeUnit timeUnit, boolean z10) {
        return sample(j10, timeUnit, Wc.a.f9168a, z10);
    }

    public final <U> k<T> sample(o<U> oVar) {
        io.reactivex.internal.functions.a.b(oVar, "sampler is null");
        return new C2928k1(this, oVar, false);
    }

    public final <U> k<T> sample(o<U> oVar, boolean z10) {
        io.reactivex.internal.functions.a.b(oVar, "sampler is null");
        return new C2928k1(this, oVar, z10);
    }

    public final k<T> scan(Ic.c<T, T, T> cVar) {
        io.reactivex.internal.functions.a.b(cVar, "accumulator is null");
        return new C2934m1(this, cVar);
    }

    public final <R> k<R> scan(R r10, Ic.c<R, ? super T, R> cVar) {
        io.reactivex.internal.functions.a.b(r10, "seed is null");
        Functions.n nVar = Functions.f29184a;
        return scanWith(new Functions.o(r10), cVar);
    }

    public final <R> k<R> scanWith(Callable<R> callable, Ic.c<R, ? super T, R> cVar) {
        io.reactivex.internal.functions.a.b(callable, "seedSupplier is null");
        io.reactivex.internal.functions.a.b(cVar, "accumulator is null");
        return new C2937n1(this, callable, cVar);
    }

    public final k<T> serialize() {
        return new C2946q1(this);
    }

    public final k<T> share() {
        Uc.a<T> aVarPublish = publish();
        aVarPublish.getClass();
        return new C2901b1(aVarPublish);
    }

    public final s<T> single(T t10) {
        io.reactivex.internal.functions.a.b(t10, "defaultItem is null");
        return new C2951s1(this, t10);
    }

    public final g<T> singleElement() {
        return new C2948r1(this);
    }

    public final s<T> singleOrError() {
        return new C2951s1(this, null);
    }

    public final k<T> skip(long j10) {
        return j10 <= 0 ? this : new C2954t1(this, j10);
    }

    public final k<T> skip(long j10, TimeUnit timeUnit) {
        return skipUntil(timer(j10, timeUnit));
    }

    public final k<T> skip(long j10, TimeUnit timeUnit, r rVar) {
        return skipUntil(timer(j10, timeUnit, rVar));
    }

    public final k<T> skipLast(int i10) {
        if (i10 >= 0) {
            return i10 == 0 ? this : new C2957u1(this, i10);
        }
        throw new IndexOutOfBoundsException(Dc.a.k(i10, "count >= 0 required but it was "));
    }

    public final k<T> skipLast(long j10, TimeUnit timeUnit) {
        return skipLast(j10, timeUnit, Wc.a.f9170c, false, bufferSize());
    }

    public final k<T> skipLast(long j10, TimeUnit timeUnit, r rVar) {
        return skipLast(j10, timeUnit, rVar, false, bufferSize());
    }

    public final k<T> skipLast(long j10, TimeUnit timeUnit, r rVar, boolean z10) {
        return skipLast(j10, timeUnit, rVar, z10, bufferSize());
    }

    public final k<T> skipLast(long j10, TimeUnit timeUnit, r rVar, boolean z10, int i10) {
        io.reactivex.internal.functions.a.b(timeUnit, "unit is null");
        io.reactivex.internal.functions.a.b(rVar, "scheduler is null");
        io.reactivex.internal.functions.a.c(i10, "bufferSize");
        return new C2960v1(this, j10, timeUnit, rVar, i10 << 1, z10);
    }

    public final k<T> skipLast(long j10, TimeUnit timeUnit, boolean z10) {
        return skipLast(j10, timeUnit, Wc.a.f9170c, z10, bufferSize());
    }

    public final <U> k<T> skipUntil(o<U> oVar) {
        io.reactivex.internal.functions.a.b(oVar, "other is null");
        return new C2963w1(this, oVar);
    }

    public final k<T> skipWhile(Ic.o<? super T> oVar) {
        io.reactivex.internal.functions.a.b(oVar, "predicate is null");
        return new C2966x1(this, oVar);
    }

    public final k<T> sorted() {
        s<List<T>> list = toList();
        list.getClass();
        return (list instanceof Kc.a ? ((Kc.a) list).b() : new io.reactivex.internal.operators.single.c(list)).map(new Functions.p(Functions.b())).flatMapIterable(Functions.f29184a);
    }

    public final k<T> sorted(Comparator<? super T> comparator) {
        io.reactivex.internal.functions.a.b(comparator, "sortFunction is null");
        s<List<T>> list = toList();
        list.getClass();
        k<T> kVarB = list instanceof Kc.a ? ((Kc.a) list).b() : new io.reactivex.internal.operators.single.c(list);
        Functions.n nVar = Functions.f29184a;
        return kVarB.map(new Functions.p(comparator)).flatMapIterable(Functions.f29184a);
    }

    public final k<T> startWith(o<? extends T> oVar) {
        io.reactivex.internal.functions.a.b(oVar, "other is null");
        return concatArray(oVar, this);
    }

    public final k<T> startWith(Iterable<? extends T> iterable) {
        return concatArray(fromIterable(iterable), this);
    }

    public final k<T> startWith(T t10) {
        io.reactivex.internal.functions.a.b(t10, "item is null");
        return concatArray(just(t10), this);
    }

    public final k<T> startWithArray(T... tArr) {
        k kVarFromArray = fromArray(tArr);
        return kVarFromArray == empty() ? this : concatArray(kVarFromArray, this);
    }

    public final Gc.b subscribe() {
        Functions.h hVar = Functions.f29187d;
        return subscribe(hVar, Functions.f29188e, Functions.f29186c, hVar);
    }

    public final Gc.b subscribe(Ic.f<? super T> fVar) {
        return subscribe(fVar, Functions.f29188e, Functions.f29186c, Functions.f29187d);
    }

    public final Gc.b subscribe(Ic.f<? super T> fVar, Ic.f<? super Throwable> fVar2) {
        return subscribe(fVar, fVar2, Functions.f29186c, Functions.f29187d);
    }

    public final Gc.b subscribe(Ic.f<? super T> fVar, Ic.f<? super Throwable> fVar2, Ic.a aVar) {
        return subscribe(fVar, fVar2, aVar, Functions.f29187d);
    }

    public final Gc.b subscribe(Ic.f<? super T> fVar, Ic.f<? super Throwable> fVar2, Ic.a aVar, Ic.f<? super Gc.b> fVar3) {
        io.reactivex.internal.functions.a.b(fVar, "onNext is null");
        io.reactivex.internal.functions.a.b(fVar2, "onError is null");
        io.reactivex.internal.functions.a.b(aVar, "onComplete is null");
        io.reactivex.internal.functions.a.b(fVar3, "onSubscribe is null");
        Lc.p pVar = new Lc.p(fVar, fVar2, aVar, fVar3);
        subscribe(pVar);
        return pVar;
    }

    @Override // Fc.o
    public final void subscribe(q<? super T> qVar) {
        io.reactivex.internal.functions.a.b(qVar, "observer is null");
        try {
            subscribeActual(qVar);
        } catch (NullPointerException e10) {
            throw e10;
        } catch (Throwable th) {
            Hc.b.a(th);
            Vc.a.b(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public abstract void subscribeActual(q<? super T> qVar);

    public final k<T> subscribeOn(r rVar) {
        io.reactivex.internal.functions.a.b(rVar, "scheduler is null");
        return new C2969y1(this, rVar);
    }

    public final <E extends q<? super T>> E subscribeWith(E e10) {
        subscribe(e10);
        return e10;
    }

    public final k<T> switchIfEmpty(o<? extends T> oVar) {
        io.reactivex.internal.functions.a.b(oVar, "other is null");
        return new C2972z1(this, oVar);
    }

    public final <R> k<R> switchMap(Ic.n<? super T, ? extends o<? extends R>> nVar) {
        return switchMap(nVar, bufferSize());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R> k<R> switchMap(Ic.n<? super T, ? extends o<? extends R>> nVar, int i10) throws Exception {
        io.reactivex.internal.functions.a.b(nVar, "mapper is null");
        io.reactivex.internal.functions.a.c(i10, "bufferSize");
        if (!(this instanceof Kc.d)) {
            return new A1(this, nVar, i10, false);
        }
        T tCall = ((Kc.d) this).call();
        return tCall == null ? empty() : new C2931l1.b(tCall, nVar);
    }

    public final Fc.a switchMapCompletable(Ic.n<? super T, ? extends c> nVar) {
        io.reactivex.internal.functions.a.b(nVar, "mapper is null");
        return new Pc.d(this, nVar, false);
    }

    public final Fc.a switchMapCompletableDelayError(Ic.n<? super T, ? extends c> nVar) {
        io.reactivex.internal.functions.a.b(nVar, "mapper is null");
        return new Pc.d(this, nVar, true);
    }

    public final <R> k<R> switchMapDelayError(Ic.n<? super T, ? extends o<? extends R>> nVar) {
        return switchMapDelayError(nVar, bufferSize());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R> k<R> switchMapDelayError(Ic.n<? super T, ? extends o<? extends R>> nVar, int i10) throws Exception {
        io.reactivex.internal.functions.a.b(nVar, "mapper is null");
        io.reactivex.internal.functions.a.c(i10, "bufferSize");
        if (!(this instanceof Kc.d)) {
            return new A1(this, nVar, i10, true);
        }
        T tCall = ((Kc.d) this).call();
        return tCall == null ? empty() : new C2931l1.b(tCall, nVar);
    }

    public final <R> k<R> switchMapMaybe(Ic.n<? super T, ? extends i<? extends R>> nVar) {
        io.reactivex.internal.functions.a.b(nVar, "mapper is null");
        return new Pc.e(this, nVar, false);
    }

    public final <R> k<R> switchMapMaybeDelayError(Ic.n<? super T, ? extends i<? extends R>> nVar) {
        io.reactivex.internal.functions.a.b(nVar, "mapper is null");
        return new Pc.e(this, nVar, true);
    }

    public final <R> k<R> switchMapSingle(Ic.n<? super T, ? extends u<? extends R>> nVar) {
        io.reactivex.internal.functions.a.b(nVar, "mapper is null");
        return new Pc.f(this, nVar, false);
    }

    public final <R> k<R> switchMapSingleDelayError(Ic.n<? super T, ? extends u<? extends R>> nVar) {
        io.reactivex.internal.functions.a.b(nVar, "mapper is null");
        return new Pc.f(this, nVar, true);
    }

    public final k<T> take(long j10) {
        if (j10 >= 0) {
            return new B1(this, j10);
        }
        throw new IllegalArgumentException(z.j(j10, "count >= 0 required but it was "));
    }

    public final k<T> take(long j10, TimeUnit timeUnit) {
        return takeUntil(timer(j10, timeUnit));
    }

    public final k<T> take(long j10, TimeUnit timeUnit, r rVar) {
        return takeUntil(timer(j10, timeUnit, rVar));
    }

    public final k<T> takeLast(int i10) {
        if (i10 < 0) {
            throw new IndexOutOfBoundsException(Dc.a.k(i10, "count >= 0 required but it was "));
        }
        if (i10 == 0) {
            return new C2933m0(this);
        }
        return i10 == 1 ? new D1(this) : new C1(this, i10);
    }

    public final k<T> takeLast(long j10, long j11, TimeUnit timeUnit) {
        return takeLast(j10, j11, timeUnit, Wc.a.f9170c, false, bufferSize());
    }

    public final k<T> takeLast(long j10, long j11, TimeUnit timeUnit, r rVar) {
        return takeLast(j10, j11, timeUnit, rVar, false, bufferSize());
    }

    public final k<T> takeLast(long j10, long j11, TimeUnit timeUnit, r rVar, boolean z10, int i10) {
        io.reactivex.internal.functions.a.b(timeUnit, "unit is null");
        io.reactivex.internal.functions.a.b(rVar, "scheduler is null");
        io.reactivex.internal.functions.a.c(i10, "bufferSize");
        if (j10 >= 0) {
            return new E1(this, j10, j11, timeUnit, rVar, i10, z10);
        }
        throw new IndexOutOfBoundsException(z.j(j10, "count >= 0 required but it was "));
    }

    public final k<T> takeLast(long j10, TimeUnit timeUnit) {
        return takeLast(j10, timeUnit, Wc.a.f9170c, false, bufferSize());
    }

    public final k<T> takeLast(long j10, TimeUnit timeUnit, r rVar) {
        return takeLast(j10, timeUnit, rVar, false, bufferSize());
    }

    public final k<T> takeLast(long j10, TimeUnit timeUnit, r rVar, boolean z10) {
        return takeLast(j10, timeUnit, rVar, z10, bufferSize());
    }

    public final k<T> takeLast(long j10, TimeUnit timeUnit, r rVar, boolean z10, int i10) {
        return takeLast(Long.MAX_VALUE, j10, timeUnit, rVar, z10, i10);
    }

    public final k<T> takeLast(long j10, TimeUnit timeUnit, boolean z10) {
        return takeLast(j10, timeUnit, Wc.a.f9170c, z10, bufferSize());
    }

    public final <U> k<T> takeUntil(o<U> oVar) {
        io.reactivex.internal.functions.a.b(oVar, "other is null");
        return new F1(this, oVar);
    }

    public final k<T> takeUntil(Ic.o<? super T> oVar) {
        io.reactivex.internal.functions.a.b(oVar, "predicate is null");
        return new G1(this, oVar);
    }

    public final k<T> takeWhile(Ic.o<? super T> oVar) {
        io.reactivex.internal.functions.a.b(oVar, "predicate is null");
        return new H1(this, oVar);
    }

    public final TestObserver<T> test() {
        TestObserver<T> testObserver = new TestObserver<>();
        subscribe(testObserver);
        return testObserver;
    }

    public final TestObserver<T> test(boolean z10) {
        TestObserver<T> testObserver = new TestObserver<>();
        if (z10) {
            testObserver.dispose();
        }
        subscribe(testObserver);
        return testObserver;
    }

    public final k<T> throttleFirst(long j10, TimeUnit timeUnit) {
        return throttleFirst(j10, timeUnit, Wc.a.f9168a);
    }

    public final k<T> throttleFirst(long j10, TimeUnit timeUnit, r rVar) {
        io.reactivex.internal.functions.a.b(timeUnit, "unit is null");
        io.reactivex.internal.functions.a.b(rVar, "scheduler is null");
        return new I1(this, j10, timeUnit, rVar);
    }

    public final k<T> throttleLast(long j10, TimeUnit timeUnit) {
        return sample(j10, timeUnit);
    }

    public final k<T> throttleLast(long j10, TimeUnit timeUnit, r rVar) {
        return sample(j10, timeUnit, rVar);
    }

    public final k<T> throttleWithTimeout(long j10, TimeUnit timeUnit) {
        return debounce(j10, timeUnit);
    }

    public final k<T> throttleWithTimeout(long j10, TimeUnit timeUnit, r rVar) {
        return debounce(j10, timeUnit, rVar);
    }

    public final k<Wc.b<T>> timeInterval() {
        return timeInterval(TimeUnit.MILLISECONDS, Wc.a.f9168a);
    }

    public final k<Wc.b<T>> timeInterval(r rVar) {
        return timeInterval(TimeUnit.MILLISECONDS, rVar);
    }

    public final k<Wc.b<T>> timeInterval(TimeUnit timeUnit) {
        return timeInterval(timeUnit, Wc.a.f9168a);
    }

    public final k<Wc.b<T>> timeInterval(TimeUnit timeUnit, r rVar) {
        io.reactivex.internal.functions.a.b(timeUnit, "unit is null");
        io.reactivex.internal.functions.a.b(rVar, "scheduler is null");
        return new J1(this, timeUnit, rVar);
    }

    public final k<T> timeout(long j10, TimeUnit timeUnit) {
        return timeout0(j10, timeUnit, null, Wc.a.f9168a);
    }

    public final k<T> timeout(long j10, TimeUnit timeUnit, o<? extends T> oVar) {
        io.reactivex.internal.functions.a.b(oVar, "other is null");
        return timeout0(j10, timeUnit, oVar, Wc.a.f9168a);
    }

    public final k<T> timeout(long j10, TimeUnit timeUnit, r rVar) {
        return timeout0(j10, timeUnit, null, rVar);
    }

    public final k<T> timeout(long j10, TimeUnit timeUnit, r rVar, o<? extends T> oVar) {
        io.reactivex.internal.functions.a.b(oVar, "other is null");
        return timeout0(j10, timeUnit, oVar, rVar);
    }

    public final <U, V> k<T> timeout(o<U> oVar, Ic.n<? super T, ? extends o<V>> nVar) {
        io.reactivex.internal.functions.a.b(oVar, "firstTimeoutIndicator is null");
        return timeout0(oVar, nVar, null);
    }

    public final <U, V> k<T> timeout(o<U> oVar, Ic.n<? super T, ? extends o<V>> nVar, o<? extends T> oVar2) {
        io.reactivex.internal.functions.a.b(oVar, "firstTimeoutIndicator is null");
        io.reactivex.internal.functions.a.b(oVar2, "other is null");
        return timeout0(oVar, nVar, oVar2);
    }

    public final <V> k<T> timeout(Ic.n<? super T, ? extends o<V>> nVar) {
        return timeout0(null, nVar, null);
    }

    public final <V> k<T> timeout(Ic.n<? super T, ? extends o<V>> nVar, o<? extends T> oVar) {
        io.reactivex.internal.functions.a.b(oVar, "other is null");
        return timeout0(null, nVar, oVar);
    }

    public final k<Wc.b<T>> timestamp() {
        return timestamp(TimeUnit.MILLISECONDS, Wc.a.f9168a);
    }

    public final k<Wc.b<T>> timestamp(r rVar) {
        return timestamp(TimeUnit.MILLISECONDS, rVar);
    }

    public final k<Wc.b<T>> timestamp(TimeUnit timeUnit) {
        return timestamp(timeUnit, Wc.a.f9168a);
    }

    public final k<Wc.b<T>> timestamp(TimeUnit timeUnit, r rVar) {
        io.reactivex.internal.functions.a.b(timeUnit, "unit is null");
        io.reactivex.internal.functions.a.b(rVar, "scheduler is null");
        Functions.n nVar = Functions.f29184a;
        return (k<Wc.b<T>>) map(new Functions.x(timeUnit, rVar));
    }

    public final <R> R to(Ic.n<? super k<T>, R> nVar) {
        try {
            io.reactivex.internal.functions.a.b(nVar, "converter is null");
            return nVar.apply(this);
        } catch (Throwable th) {
            Hc.b.a(th);
            throw Tc.f.c(th);
        }
    }

    public final e<T> toFlowable(BackpressureStrategy backpressureStrategy) {
        Nc.b bVar = new Nc.b(this);
        int i10 = a.f2294a[backpressureStrategy.ordinal()];
        if (i10 == 1) {
            return new Nc.d(bVar);
        }
        if (i10 == 2) {
            return new Nc.f(bVar);
        }
        if (i10 == 3) {
            return bVar;
        }
        if (i10 == 4) {
            return new Nc.e(bVar);
        }
        int i11 = e.f2291a;
        io.reactivex.internal.functions.a.c(i11, "bufferSize");
        return new Nc.c(bVar, i11, true, false, Functions.f29186c);
    }

    public final Future<T> toFuture() {
        return (Future) subscribeWith(new Lc.m());
    }

    public final s<List<T>> toList() {
        return toList(16);
    }

    public final s<List<T>> toList(int i10) {
        io.reactivex.internal.functions.a.c(i10, "capacityHint");
        return new O1(this, i10);
    }

    public final <U extends Collection<? super T>> s<U> toList(Callable<U> callable) {
        io.reactivex.internal.functions.a.b(callable, "collectionSupplier is null");
        return new O1(this, callable);
    }

    public final <K> s<Map<K, T>> toMap(Ic.n<? super T, ? extends K> nVar) {
        io.reactivex.internal.functions.a.b(nVar, "keySelector is null");
        Callable<? extends U> callableAsCallable = HashMapSupplier.asCallable();
        Functions.n nVar2 = Functions.f29184a;
        return (s<Map<K, T>>) collect(callableAsCallable, new Functions.y(nVar));
    }

    public final <K, V> s<Map<K, V>> toMap(Ic.n<? super T, ? extends K> nVar, Ic.n<? super T, ? extends V> nVar2) {
        io.reactivex.internal.functions.a.b(nVar, "keySelector is null");
        io.reactivex.internal.functions.a.b(nVar2, "valueSelector is null");
        Callable<? extends U> callableAsCallable = HashMapSupplier.asCallable();
        Functions.n nVar3 = Functions.f29184a;
        return (s<Map<K, V>>) collect(callableAsCallable, new Functions.z(nVar2, nVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <K, V> s<Map<K, V>> toMap(Ic.n<? super T, ? extends K> nVar, Ic.n<? super T, ? extends V> nVar2, Callable<? extends Map<K, V>> callable) {
        io.reactivex.internal.functions.a.b(nVar, "keySelector is null");
        io.reactivex.internal.functions.a.b(nVar2, "valueSelector is null");
        io.reactivex.internal.functions.a.b(callable, "mapSupplier is null");
        Functions.n nVar3 = Functions.f29184a;
        return (s<Map<K, V>>) collect(callable, new Functions.z(nVar2, nVar));
    }

    public final <K> s<Map<K, Collection<T>>> toMultimap(Ic.n<? super T, ? extends K> nVar) {
        return (s<Map<K, Collection<T>>>) toMultimap(nVar, Functions.f29184a, HashMapSupplier.asCallable(), ArrayListSupplier.asFunction());
    }

    public final <K, V> s<Map<K, Collection<V>>> toMultimap(Ic.n<? super T, ? extends K> nVar, Ic.n<? super T, ? extends V> nVar2) {
        return toMultimap(nVar, nVar2, HashMapSupplier.asCallable(), ArrayListSupplier.asFunction());
    }

    public final <K, V> s<Map<K, Collection<V>>> toMultimap(Ic.n<? super T, ? extends K> nVar, Ic.n<? super T, ? extends V> nVar2, Callable<Map<K, Collection<V>>> callable) {
        return toMultimap(nVar, nVar2, callable, ArrayListSupplier.asFunction());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <K, V> s<Map<K, Collection<V>>> toMultimap(Ic.n<? super T, ? extends K> nVar, Ic.n<? super T, ? extends V> nVar2, Callable<? extends Map<K, Collection<V>>> callable, Ic.n<? super K, ? extends Collection<? super V>> nVar3) {
        io.reactivex.internal.functions.a.b(nVar, "keySelector is null");
        io.reactivex.internal.functions.a.b(nVar2, "valueSelector is null");
        io.reactivex.internal.functions.a.b(callable, "mapSupplier is null");
        io.reactivex.internal.functions.a.b(nVar3, "collectionFactory is null");
        Functions.n nVar4 = Functions.f29184a;
        return (s<Map<K, Collection<V>>>) collect(callable, new Functions.A(nVar3, nVar2, nVar));
    }

    public final s<List<T>> toSortedList() {
        return toSortedList(Functions.f29192i);
    }

    public final s<List<T>> toSortedList(int i10) {
        return toSortedList(Functions.f29192i, i10);
    }

    public final s<List<T>> toSortedList(Comparator<? super T> comparator) {
        io.reactivex.internal.functions.a.b(comparator, "comparator is null");
        s<List<T>> list = toList();
        Functions.n nVar = Functions.f29184a;
        Functions.p pVar = new Functions.p(comparator);
        list.getClass();
        return new io.reactivex.internal.operators.single.a(list, pVar);
    }

    public final s<List<T>> toSortedList(Comparator<? super T> comparator, int i10) {
        io.reactivex.internal.functions.a.b(comparator, "comparator is null");
        s<List<T>> list = toList(i10);
        Functions.n nVar = Functions.f29184a;
        Functions.p pVar = new Functions.p(comparator);
        list.getClass();
        return new io.reactivex.internal.operators.single.a(list, pVar);
    }

    public final k<T> unsubscribeOn(r rVar) {
        io.reactivex.internal.functions.a.b(rVar, "scheduler is null");
        return new P1(this, rVar);
    }

    public final k<k<T>> window(long j10) {
        return window(j10, j10, bufferSize());
    }

    public final k<k<T>> window(long j10, long j11) {
        return window(j10, j11, bufferSize());
    }

    public final k<k<T>> window(long j10, long j11, int i10) {
        io.reactivex.internal.functions.a.d(j10, "count");
        io.reactivex.internal.functions.a.d(j11, "skip");
        io.reactivex.internal.functions.a.c(i10, "bufferSize");
        return new R1(this, j10, j11, i10);
    }

    public final k<k<T>> window(long j10, long j11, TimeUnit timeUnit) {
        return window(j10, j11, timeUnit, Wc.a.f9168a, bufferSize());
    }

    public final k<k<T>> window(long j10, long j11, TimeUnit timeUnit, r rVar) {
        return window(j10, j11, timeUnit, rVar, bufferSize());
    }

    public final k<k<T>> window(long j10, long j11, TimeUnit timeUnit, r rVar, int i10) {
        io.reactivex.internal.functions.a.d(j10, "timespan");
        io.reactivex.internal.functions.a.d(j11, "timeskip");
        io.reactivex.internal.functions.a.c(i10, "bufferSize");
        io.reactivex.internal.functions.a.b(rVar, "scheduler is null");
        io.reactivex.internal.functions.a.b(timeUnit, "unit is null");
        return new V1(this, j10, j11, timeUnit, rVar, Long.MAX_VALUE, i10, false);
    }

    public final k<k<T>> window(long j10, TimeUnit timeUnit) {
        return window(j10, timeUnit, Wc.a.f9168a, Long.MAX_VALUE, false);
    }

    public final k<k<T>> window(long j10, TimeUnit timeUnit, long j11) {
        return window(j10, timeUnit, Wc.a.f9168a, j11, false);
    }

    public final k<k<T>> window(long j10, TimeUnit timeUnit, long j11, boolean z10) {
        return window(j10, timeUnit, Wc.a.f9168a, j11, z10);
    }

    public final k<k<T>> window(long j10, TimeUnit timeUnit, r rVar) {
        return window(j10, timeUnit, rVar, Long.MAX_VALUE, false);
    }

    public final k<k<T>> window(long j10, TimeUnit timeUnit, r rVar, long j11) {
        return window(j10, timeUnit, rVar, j11, false);
    }

    public final k<k<T>> window(long j10, TimeUnit timeUnit, r rVar, long j11, boolean z10) {
        return window(j10, timeUnit, rVar, j11, z10, bufferSize());
    }

    public final k<k<T>> window(long j10, TimeUnit timeUnit, r rVar, long j11, boolean z10, int i10) {
        io.reactivex.internal.functions.a.c(i10, "bufferSize");
        io.reactivex.internal.functions.a.b(rVar, "scheduler is null");
        io.reactivex.internal.functions.a.b(timeUnit, "unit is null");
        io.reactivex.internal.functions.a.d(j11, "count");
        return new V1(this, j10, j10, timeUnit, rVar, j11, i10, z10);
    }

    public final <B> k<k<T>> window(o<B> oVar) {
        return window(oVar, bufferSize());
    }

    public final <B> k<k<T>> window(o<B> oVar, int i10) {
        io.reactivex.internal.functions.a.b(oVar, "boundary is null");
        io.reactivex.internal.functions.a.c(i10, "bufferSize");
        return new S1(this, oVar, i10);
    }

    public final <U, V> k<k<T>> window(o<U> oVar, Ic.n<? super U, ? extends o<V>> nVar) {
        return window(oVar, nVar, bufferSize());
    }

    public final <U, V> k<k<T>> window(o<U> oVar, Ic.n<? super U, ? extends o<V>> nVar, int i10) {
        io.reactivex.internal.functions.a.b(oVar, "openingIndicator is null");
        io.reactivex.internal.functions.a.b(nVar, "closingIndicator is null");
        io.reactivex.internal.functions.a.c(i10, "bufferSize");
        return new T1(this, oVar, nVar, i10);
    }

    public final <B> k<k<T>> window(Callable<? extends o<B>> callable) {
        return window(callable, bufferSize());
    }

    public final <B> k<k<T>> window(Callable<? extends o<B>> callable, int i10) {
        io.reactivex.internal.functions.a.b(callable, "boundary is null");
        io.reactivex.internal.functions.a.c(i10, "bufferSize");
        return new U1(this, callable, i10);
    }

    public final <T1, T2, T3, T4, R> k<R> withLatestFrom(o<T1> oVar, o<T2> oVar2, o<T3> oVar3, o<T4> oVar4, Ic.i<? super T, ? super T1, ? super T2, ? super T3, ? super T4, R> iVar) {
        io.reactivex.internal.functions.a.b(oVar, "o1 is null");
        io.reactivex.internal.functions.a.b(oVar2, "o2 is null");
        io.reactivex.internal.functions.a.b(oVar3, "o3 is null");
        io.reactivex.internal.functions.a.b(oVar4, "o4 is null");
        io.reactivex.internal.functions.a.b(iVar, "combiner is null");
        Functions.n nVar = Functions.f29184a;
        io.reactivex.internal.functions.a.b(null, "f is null");
        throw null;
    }

    public final <T1, T2, T3, R> k<R> withLatestFrom(o<T1> oVar, o<T2> oVar2, o<T3> oVar3, Ic.h<? super T, ? super T1, ? super T2, ? super T3, R> hVar) {
        io.reactivex.internal.functions.a.b(oVar, "o1 is null");
        io.reactivex.internal.functions.a.b(oVar2, "o2 is null");
        io.reactivex.internal.functions.a.b(oVar3, "o3 is null");
        io.reactivex.internal.functions.a.b(hVar, "combiner is null");
        Functions.n nVar = Functions.f29184a;
        io.reactivex.internal.functions.a.b(null, "f is null");
        throw null;
    }

    public final <T1, T2, R> k<R> withLatestFrom(o<T1> oVar, o<T2> oVar2, Ic.g<? super T, ? super T1, ? super T2, R> gVar) {
        io.reactivex.internal.functions.a.b(oVar, "o1 is null");
        io.reactivex.internal.functions.a.b(oVar2, "o2 is null");
        io.reactivex.internal.functions.a.b(gVar, "combiner is null");
        Functions.n nVar = Functions.f29184a;
        io.reactivex.internal.functions.a.b(null, "f is null");
        throw null;
    }

    public final <U, R> k<R> withLatestFrom(o<? extends U> oVar, Ic.c<? super T, ? super U, ? extends R> cVar) {
        io.reactivex.internal.functions.a.b(oVar, "other is null");
        io.reactivex.internal.functions.a.b(cVar, "combiner is null");
        return new W1(this, cVar, oVar);
    }

    public final <R> k<R> withLatestFrom(Iterable<? extends o<?>> iterable, Ic.n<? super Object[], R> nVar) {
        io.reactivex.internal.functions.a.b(iterable, "others is null");
        io.reactivex.internal.functions.a.b(nVar, "combiner is null");
        return new X1(this, iterable, nVar);
    }

    public final <R> k<R> withLatestFrom(o<?>[] oVarArr, Ic.n<? super Object[], R> nVar) {
        io.reactivex.internal.functions.a.b(oVarArr, "others is null");
        io.reactivex.internal.functions.a.b(nVar, "combiner is null");
        return new X1(this, oVarArr, nVar);
    }

    public final <U, R> k<R> zipWith(o<? extends U> oVar, Ic.c<? super T, ? super U, ? extends R> cVar) {
        io.reactivex.internal.functions.a.b(oVar, "other is null");
        return zip(this, oVar, cVar);
    }

    public final <U, R> k<R> zipWith(o<? extends U> oVar, Ic.c<? super T, ? super U, ? extends R> cVar, boolean z10) {
        return zip(this, oVar, cVar, z10);
    }

    public final <U, R> k<R> zipWith(o<? extends U> oVar, Ic.c<? super T, ? super U, ? extends R> cVar, boolean z10, int i10) {
        return zip(this, oVar, cVar, z10, i10);
    }

    public final <U, R> k<R> zipWith(Iterable<U> iterable, Ic.c<? super T, ? super U, ? extends R> cVar) {
        io.reactivex.internal.functions.a.b(iterable, "other is null");
        io.reactivex.internal.functions.a.b(cVar, "zipper is null");
        return new Z1(this, iterable, cVar);
    }
}
