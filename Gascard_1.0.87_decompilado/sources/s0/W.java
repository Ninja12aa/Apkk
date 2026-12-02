package s0;

import O2.J7;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import w5.EnumC1877a;
import x5.AbstractC1903c;
import x5.AbstractC1907g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class W {

    /* renamed from: a, reason: collision with root package name */
    public final X5.c f12661a = new X5.c();

    /* renamed from: b, reason: collision with root package name */
    public final C1643a f12662b = new C1643a();

    /* renamed from: c, reason: collision with root package name */
    public final A.j f12663c = new A.j((Function2) new AbstractC1907g(2, null));

    /* JADX WARN: Type inference failed for: r3v3, types: [x5.g, kotlin.jvm.functions.Function2] */
    public W(String str) {
    }

    public final Integer a() {
        return new Integer(this.f12662b.f12667a.get());
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0054, code lost:
    
        if (r9.c(r0) == r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Function1 function1, AbstractC1903c abstractC1903c) {
        T t6;
        EnumC1877a enumC1877a;
        int i6;
        X5.c cVar;
        Throwable th;
        X5.a aVar;
        Object invoke;
        try {
            if (abstractC1903c instanceof T) {
                t6 = (T) abstractC1903c;
                int i7 = t6.f12655a0;
                if ((i7 & Integer.MIN_VALUE) != 0) {
                    t6.f12655a0 = i7 - Integer.MIN_VALUE;
                    Object obj = t6.f12653Y;
                    enumC1877a = EnumC1877a.COROUTINE_SUSPENDED;
                    i6 = t6.f12655a0;
                    if (i6 == 0) {
                        if (i6 != 1) {
                            if (i6 == 2) {
                                aVar = (X5.a) t6.f12651Q;
                                try {
                                    J7.b(obj);
                                    ((X5.c) aVar).e(null);
                                    return obj;
                                } catch (Throwable th2) {
                                    th = th2;
                                    ((X5.c) aVar).e(null);
                                    throw th;
                                }
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        X5.c cVar2 = t6.f12652X;
                        Function1 function12 = (Function1) t6.f12651Q;
                        J7.b(obj);
                        cVar = cVar2;
                        function1 = function12;
                    } else {
                        J7.b(obj);
                        t6.f12651Q = function1;
                        cVar = this.f12661a;
                        t6.f12652X = cVar;
                        t6.f12655a0 = 1;
                    }
                    t6.f12651Q = cVar;
                    t6.f12652X = null;
                    t6.f12655a0 = 2;
                    invoke = function1.invoke(t6);
                    if (invoke != enumC1877a) {
                        X5.c cVar3 = cVar;
                        obj = invoke;
                        aVar = cVar3;
                        ((X5.c) aVar).e(null);
                        return obj;
                    }
                    return enumC1877a;
                }
            }
            t6.f12651Q = cVar;
            t6.f12652X = null;
            t6.f12655a0 = 2;
            invoke = function1.invoke(t6);
            if (invoke != enumC1877a) {
            }
            return enumC1877a;
        } catch (Throwable th3) {
            X5.c cVar4 = cVar;
            th = th3;
            aVar = cVar4;
            ((X5.c) aVar).e(null);
            throw th;
        }
        t6 = new T(this, abstractC1903c);
        Object obj2 = t6.f12653Y;
        enumC1877a = EnumC1877a.COROUTINE_SUSPENDED;
        i6 = t6.f12655a0;
        if (i6 == 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Function2 function2, AbstractC1903c abstractC1903c) {
        U u6;
        int i6;
        X5.c cVar;
        Throwable th;
        boolean z3;
        if (abstractC1903c instanceof U) {
            u6 = (U) abstractC1903c;
            int i7 = u6.f12660a0;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                u6.f12660a0 = i7 - Integer.MIN_VALUE;
                Object obj = u6.f12658Y;
                Object obj2 = EnumC1877a.COROUTINE_SUSPENDED;
                i6 = u6.f12660a0;
                if (i6 == 0) {
                    if (i6 == 1) {
                        z3 = u6.f12657X;
                        cVar = u6.f12656Q;
                        try {
                            J7.b(obj);
                        } catch (Throwable th2) {
                            th = th2;
                            if (z3) {
                            }
                            throw th;
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    J7.b(obj);
                    X5.c cVar2 = this.f12661a;
                    boolean d6 = cVar2.d();
                    try {
                        Object valueOf = Boolean.valueOf(d6);
                        u6.f12656Q = cVar2;
                        u6.f12657X = d6;
                        u6.f12660a0 = 1;
                        Object invoke = function2.invoke(valueOf, u6);
                        if (invoke == obj2) {
                            return obj2;
                        }
                        cVar = cVar2;
                        obj = invoke;
                        z3 = d6;
                    } catch (Throwable th3) {
                        cVar = cVar2;
                        th = th3;
                        z3 = d6;
                        if (z3) {
                            cVar.e(null);
                        }
                        throw th;
                    }
                }
                if (z3) {
                    cVar.e(null);
                }
                return obj;
            }
        }
        u6 = new U(this, abstractC1903c);
        Object obj3 = u6.f12658Y;
        Object obj22 = EnumC1877a.COROUTINE_SUSPENDED;
        i6 = u6.f12660a0;
        if (i6 == 0) {
        }
        if (z3) {
        }
        return obj3;
    }
}
