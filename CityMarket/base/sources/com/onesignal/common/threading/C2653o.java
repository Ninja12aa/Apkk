package com.onesignal.common.threading;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;
import p316te.C3279g;
import p316te.C3304t;
import p316te.E0;
import p316te.InterfaceC3302s;

/* JADX INFO: renamed from: com.onesignal.common.threading.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: InFlightResult.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/onesignal/common/threading/o;", "T", "", "<init>", "()V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class C2653o<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Ce.d f25702a = Ce.e.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public C3304t f25703b;

    /* JADX WARN: Code duplicated, block: B:47:0x00f2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:48:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:54:0x0110 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:65:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v14, types: [te.s] */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v9, types: [te.s] */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v6, types: [te.s] */
    /* JADX WARN: Type inference failed for: r14v9 */
    @Nullable
    public final Object a(Boolean bool, @NotNull Function1 function1, @NotNull p077ed.c cVar) throws Throwable {
        C2651m c2651m;
        C2653o<T> c2653o;
        Object obj;
        Ce.d dVar;
        Pair pair;
        ?? r14;
        Throwable th;
        Object obj2;
        C2653o<T> c2653o2;
        E0 e10;
        C2652n c2652n;
        ?? r13;
        E0 e11;
        C2652n c2652n2;
        if (cVar instanceof C2651m) {
            c2651m = (C2651m) cVar;
            int i10 = c2651m.f25694g;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c2651m.f25694g = i10 - Integer.MIN_VALUE;
            } else {
                c2651m = new C2651m(this, cVar);
            }
        } else {
            c2651m = new C2651m(this, cVar);
        }
        Object objInvoke = c2651m.f25692e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = c2651m.f25694g;
        try {
            if (i11 == 0) {
                kotlin.q.b(objInvoke);
                Ce.d dVar2 = this.f25702a;
                c2651m.f25688a = this;
                c2651m.f25689b = bool;
                c2651m.f25690c = function1;
                c2651m.f25691d = dVar2;
                c2651m.f25694g = 1;
                if (dVar2.a(c2651m, null) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                c2653o = this;
                obj = bool;
                dVar = dVar2;
            } else {
                if (i11 != 1) {
                    if (i11 == 2) {
                        kotlin.q.b(objInvoke);
                    }
                    if (i11 != 3) {
                        if (i11 == 4) {
                            Object obj3 = c2651m.f25688a;
                            kotlin.q.b(objInvoke);
                            return obj3;
                        }
                        if (i11 != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Throwable th2 = (Throwable) c2651m.f25688a;
                        kotlin.q.b(objInvoke);
                        throw th2;
                    }
                    r13 = (InterfaceC3302s) c2651m.f25690c;
                    obj2 = c2651m.f25689b;
                    c2653o2 = (C2653o) c2651m.f25688a;
                    try {
                        kotlin.q.b(objInvoke);
                        r13 = r13;
                        r13.f0(objInvoke);
                        e11 = E0.f36249b;
                        c2652n2 = new C2652n(r13, obj2, c2653o2, null);
                        c2651m.f25688a = objInvoke;
                        c2651m.f25689b = null;
                        c2651m.f25690c = null;
                        c2651m.f25694g = 4;
                        if (C3279g.h(e11, c2652n2, c2651m) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        return objInvoke;
                    } catch (Throwable th3) {
                        c2653o = c2653o2;
                        obj = obj2;
                        r14 = r13;
                        th = th3;
                        e10 = E0.f36249b;
                        c2652n = new C2652n(r14, obj, c2653o, null);
                        c2651m.f25688a = th;
                        c2651m.f25689b = null;
                        c2651m.f25690c = null;
                        c2651m.f25691d = null;
                        c2651m.f25694g = 5;
                        if (C3279g.h(e10, c2652n, c2651m) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        throw th;
                    }
                }
                dVar = c2651m.f25691d;
                function1 = (Function1) c2651m.f25690c;
                obj = c2651m.f25689b;
                c2653o = (C2653o) c2651m.f25688a;
                kotlin.q.b(objInvoke);
            }
            C3304t c3304t = c2653o.f25703b;
            if (c3304t != null) {
                pair = new Pair(c3304t, Boolean.FALSE);
            } else {
                C3304t c3304tB = C3279g.b();
                c2653o.f25703b = c3304tB;
                pair = new Pair(c3304tB, Boolean.TRUE);
            }
            dVar.b(null);
            InterfaceC3302s interfaceC3302s = (InterfaceC3302s) pair.f31174a;
            if (!((Boolean) pair.f31175b).booleanValue()) {
                c2651m.f25688a = null;
                c2651m.f25689b = null;
                c2651m.f25690c = null;
                c2651m.f25691d = null;
                c2651m.f25694g = 2;
                objInvoke = interfaceC3302s.E(c2651m);
                return objInvoke == coroutineSingletons ? coroutineSingletons : objInvoke;
            }
            try {
                c2651m.f25688a = c2653o;
                c2651m.f25689b = obj;
                c2651m.f25690c = interfaceC3302s;
                c2651m.f25691d = null;
                c2651m.f25694g = 3;
                objInvoke = function1.invoke(c2651m);
                if (objInvoke == coroutineSingletons) {
                    return coroutineSingletons;
                }
                obj2 = obj;
                c2653o2 = c2653o;
                r13 = interfaceC3302s;
                r13.f0(objInvoke);
                e11 = E0.f36249b;
                c2652n2 = new C2652n(r13, obj2, c2653o2, null);
                c2651m.f25688a = objInvoke;
                c2651m.f25689b = null;
                c2651m.f25690c = null;
                c2651m.f25694g = 4;
                if (C3279g.h(e11, c2652n2, c2651m) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                return objInvoke;
            } catch (Throwable th4) {
                r14 = interfaceC3302s;
                th = th4;
                e10 = E0.f36249b;
                c2652n = new C2652n(r14, obj, c2653o, null);
                c2651m.f25688a = th;
                c2651m.f25689b = null;
                c2651m.f25690c = null;
                c2651m.f25691d = null;
                c2651m.f25694g = 5;
                if (C3279g.h(e10, c2652n, c2651m) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                throw th;
            }
        } catch (Throwable th5) {
            dVar.b(null);
            throw th5;
        }
    }
}
