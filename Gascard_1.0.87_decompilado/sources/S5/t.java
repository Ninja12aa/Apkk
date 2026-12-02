package S5;

import O2.H7;
import O2.J7;
import P5.AbstractC0603x;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Ref$ObjectRef;
import s0.C1658p;
import s5.C1686n;
import w5.EnumC1877a;
import x5.AbstractC1903c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class t {

    /* renamed from: a, reason: collision with root package name */
    public static final U3.f f4146a = new U3.f("NONE", 2);

    /* renamed from: b, reason: collision with root package name */
    public static final U3.f f4147b = new U3.f("PENDING", 2);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(v vVar, C1658p c1658p, Throwable th, AbstractC1903c abstractC1903c) {
        g gVar;
        int i6;
        try {
            if (abstractC1903c instanceof g) {
                g gVar2 = (g) abstractC1903c;
                int i7 = gVar2.f4098Y;
                if ((i7 & Integer.MIN_VALUE) != 0) {
                    gVar2.f4098Y = i7 - Integer.MIN_VALUE;
                    gVar = gVar2;
                    Object obj = gVar.f4097X;
                    Object obj2 = EnumC1877a.COROUTINE_SUSPENDED;
                    i6 = gVar.f4098Y;
                    if (i6 == 0) {
                        if (i6 == 1) {
                            th = gVar.f4096Q;
                            J7.b(obj);
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        J7.b(obj);
                        gVar.f4096Q = th;
                        gVar.f4098Y = 1;
                        if (c1658p.a(vVar, th, gVar) == obj2) {
                            return obj2;
                        }
                    }
                    return C1686n.f12852a;
                }
            }
            if (i6 == 0) {
            }
            return C1686n.f12852a;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                H7.a(th2, th);
            }
            throw th2;
        }
        gVar = new AbstractC1903c(abstractC1903c);
        Object obj3 = gVar.f4097X;
        Object obj22 = EnumC1877a.COROUTINE_SUSPENDED;
        i6 = gVar.f4098Y;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0094, code lost:
    
        if (r11 == r1) goto L37;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007a A[Catch: all -> 0x0036, TryCatch #1 {all -> 0x0036, blocks: (B:12:0x002f, B:14:0x005e, B:20:0x0072, B:22:0x007a, B:24:0x0080, B:26:0x0086, B:28:0x0097, B:29:0x009f, B:30:0x00a0, B:31:0x00a7, B:39:0x0049, B:42:0x0054), top: B:7:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* JADX WARN: Type inference failed for: r0v2, types: [v5.e, S5.f] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v2, types: [S5.e] */
    /* JADX WARN: Type inference failed for: r2v3, types: [R5.b] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r9v4, types: [R5.s] */
    /* JADX WARN: Type inference failed for: r9v6, types: [R5.s] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0094 -> B:13:0x0032). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(e eVar, R5.q qVar, boolean z3, AbstractC1903c abstractC1903c) {
        ?? r02;
        int i6;
        CancellationException cancellationException;
        R5.q qVar2;
        R5.b bVar;
        ?? r22;
        R5.q qVar3;
        ?? r23;
        try {
            if (abstractC1903c instanceof f) {
                f fVar = (f) abstractC1903c;
                int i7 = fVar.f4095b0;
                if ((i7 & Integer.MIN_VALUE) != 0) {
                    fVar.f4095b0 = i7 - Integer.MIN_VALUE;
                    r02 = fVar;
                    Object obj = r02.f4094a0;
                    EnumC1877a enumC1877a = EnumC1877a.COROUTINE_SUSPENDED;
                    i6 = r02.f4095b0;
                    cancellationException = null;
                    if (i6 == 0) {
                        if (i6 != 1) {
                            if (i6 == 2) {
                                z3 = r02.f4093Z;
                                bVar = r02.f4092Y;
                                ?? r9 = r02.f4091X;
                                e eVar2 = r02.f4090Q;
                                J7.b(obj);
                                e eVar3 = eVar2;
                                R5.q qVar4 = r9;
                                e eVar4 = eVar3;
                                r23 = bVar;
                                eVar = eVar4;
                                qVar3 = qVar4;
                                r02.f4090Q = eVar;
                                r02.f4091X = qVar3;
                                r02.f4092Y = r23;
                                r02.f4093Z = z3;
                                r02.f4095b0 = 1;
                                obj = r23.b(r02);
                                if (obj == enumC1877a) {
                                    R5.b bVar2 = r23;
                                    r22 = eVar;
                                    bVar = bVar2;
                                    qVar2 = qVar3;
                                    if (((Boolean) obj).booleanValue()) {
                                        Object obj2 = bVar.f3997H;
                                        U3.f fVar2 = R5.e.f4025p;
                                        if (obj2 != fVar2) {
                                            bVar.f3997H = fVar2;
                                            if (obj2 != R5.e.f4021l) {
                                                r02.f4090Q = r22;
                                                r02.f4091X = qVar2;
                                                r02.f4092Y = bVar;
                                                r02.f4093Z = z3;
                                                r02.f4095b0 = 2;
                                                Object c6 = r22.c(obj2, r02);
                                                eVar3 = r22;
                                                qVar4 = qVar2;
                                            } else {
                                                Throwable n6 = bVar.f3999M.n();
                                                int i8 = U5.t.f4531a;
                                                throw n6;
                                            }
                                        } else {
                                            throw new IllegalStateException("`hasNext()` has not been invoked");
                                        }
                                    } else {
                                        if (z3) {
                                            qVar2.b(null);
                                        }
                                        return C1686n.f12852a;
                                    }
                                } else {
                                    return enumC1877a;
                                }
                            } else {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        } else {
                            z3 = r02.f4093Z;
                            bVar = r02.f4092Y;
                            ?? r92 = r02.f4091X;
                            e eVar5 = r02.f4090Q;
                            J7.b(obj);
                            r22 = eVar5;
                            qVar2 = r92;
                            if (((Boolean) obj).booleanValue()) {
                            }
                        }
                    } else {
                        J7.b(obj);
                        if (!(eVar instanceof v)) {
                            R5.c cVar = qVar.f4041Q;
                            cVar.getClass();
                            r23 = new R5.b(cVar);
                            qVar3 = qVar;
                            r02.f4090Q = eVar;
                            r02.f4091X = qVar3;
                            r02.f4092Y = r23;
                            r02.f4093Z = z3;
                            r02.f4095b0 = 1;
                            obj = r23.b(r02);
                            if (obj == enumC1877a) {
                            }
                        } else {
                            throw ((v) eVar).f4149H;
                        }
                    }
                }
            }
            if (i6 == 0) {
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                if (z3) {
                    if (th instanceof CancellationException) {
                        cancellationException = th;
                    }
                    if (cancellationException == null) {
                        cancellationException = new CancellationException("Channel was consumed, consumer had failed");
                        cancellationException.initCause(th);
                    }
                    qVar.b(cancellationException);
                }
                throw th2;
            }
        }
        r02 = new AbstractC1903c(abstractC1903c);
        Object obj3 = r02.f4094a0;
        EnumC1877a enumC1877a2 = EnumC1877a.COROUTINE_SUSPENDED;
        i6 = r02.f4095b0;
        cancellationException = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object, kotlin.jvm.internal.Ref$ObjectRef] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(d dVar, AbstractC1903c abstractC1903c) {
        p pVar;
        int i6;
        Ref$ObjectRef ref$ObjectRef;
        T5.a e5;
        o oVar;
        if (abstractC1903c instanceof p) {
            p pVar2 = (p) abstractC1903c;
            int i7 = pVar2.f4135Z;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                pVar2.f4135Z = i7 - Integer.MIN_VALUE;
                pVar = pVar2;
                Object obj = pVar.f4134Y;
                Object obj2 = EnumC1877a.COROUTINE_SUSPENDED;
                i6 = pVar.f4135Z;
                if (i6 == 0) {
                    if (i6 == 1) {
                        oVar = pVar.f4133X;
                        ref$ObjectRef = pVar.f4132Q;
                        try {
                            J7.b(obj);
                        } catch (T5.a e6) {
                            e5 = e6;
                            if (e5.f4261H != oVar) {
                                v5.j jVar = pVar.f14082L;
                                G5.i.c(jVar);
                                AbstractC0603x.b(jVar);
                                return ref$ObjectRef.f11428H;
                            }
                            throw e5;
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    J7.b(obj);
                    ?? obj3 = new Object();
                    o oVar2 = new o(0, obj3);
                    try {
                        pVar.f4132Q = obj3;
                        pVar.f4133X = oVar2;
                        pVar.f4135Z = 1;
                        if (dVar.k(oVar2, pVar) == obj2) {
                            return obj2;
                        }
                        ref$ObjectRef = obj3;
                    } catch (T5.a e7) {
                        ref$ObjectRef = obj3;
                        e5 = e7;
                        oVar = oVar2;
                        if (e5.f4261H != oVar) {
                        }
                    }
                }
                return ref$ObjectRef.f11428H;
            }
        }
        pVar = new AbstractC1903c(abstractC1903c);
        Object obj4 = pVar.f4134Y;
        Object obj22 = EnumC1877a.COROUTINE_SUSPENDED;
        i6 = pVar.f4135Z;
        if (i6 == 0) {
        }
        return ref$ObjectRef.f11428H;
    }
}
