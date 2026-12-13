package T7;

import c0.C0508q;
import java.util.concurrent.CancellationException;
import x7.C1502k;

/* loaded from: classes.dex */
public abstract class t {

    /* renamed from: a, reason: collision with root package name */
    public static final V7.v f6609a = new V7.v("NONE", 0);

    /* renamed from: b, reason: collision with root package name */
    public static final V7.v f6610b = new V7.v("PENDING", 0);

    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(v vVar, C0508q c0508q, Throwable th, B7.c cVar) {
        g gVar;
        int i9;
        try {
            if (cVar instanceof g) {
                gVar = (g) cVar;
                int i10 = gVar.f6561c;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    gVar.f6561c = i10 - Integer.MIN_VALUE;
                    Object obj = gVar.f6560b;
                    Object obj2 = A7.a.f168a;
                    i9 = gVar.f6561c;
                    if (i9 != 0) {
                        p8.a.B(obj);
                        gVar.f6559a = th;
                        gVar.f6561c = 1;
                        if (c0508q.b(vVar, th, gVar) == obj2) {
                            return obj2;
                        }
                    } else {
                        if (i9 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        th = gVar.f6559a;
                        p8.a.B(obj);
                    }
                    return C1502k.f17666a;
                }
            }
            if (i9 != 0) {
            }
            return C1502k.f17666a;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                android.support.v4.media.session.b.a(th2, th);
            }
            throw th2;
        }
        gVar = new g(cVar);
        Object obj3 = gVar.f6560b;
        Object obj22 = A7.a.f168a;
        i9 = gVar.f6561c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0094, code lost:
    
        if (r2.a(r11, r0) == r1) goto L37;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007a A[Catch: all -> 0x0036, TryCatch #1 {all -> 0x0036, blocks: (B:12:0x002f, B:14:0x005e, B:20:0x0072, B:22:0x007a, B:24:0x0080, B:26:0x0086, B:28:0x0097, B:29:0x009f, B:30:0x00a0, B:31:0x00a7, B:39:0x0049, B:42:0x0054), top: B:7:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* JADX WARN: Type inference failed for: r9v4, types: [S7.s] */
    /* JADX WARN: Type inference failed for: r9v6, types: [S7.s] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0094 -> B:13:0x0032). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(e eVar, S7.q qVar, boolean z8, B7.c cVar) {
        f fVar;
        int i9;
        S7.b bVar;
        S7.q qVar2;
        S7.b bVar2;
        e eVar2;
        S7.q qVar3;
        try {
            if (cVar instanceof f) {
                fVar = (f) cVar;
                int i10 = fVar.f6558f;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    fVar.f6558f = i10 - Integer.MIN_VALUE;
                    Object obj = fVar.f6557e;
                    A7.a aVar = A7.a.f168a;
                    i9 = fVar.f6558f;
                    if (i9 != 0) {
                        p8.a.B(obj);
                        if (eVar instanceof v) {
                            throw ((v) eVar).f6612a;
                        }
                        S7.c cVar2 = qVar.f6350d;
                        cVar2.getClass();
                        bVar = new S7.b(cVar2);
                        qVar3 = qVar;
                        fVar.f6553a = eVar;
                        fVar.f6554b = qVar3;
                        fVar.f6555c = bVar;
                        fVar.f6556d = z8;
                        fVar.f6558f = 1;
                        obj = bVar.b(fVar);
                        if (obj != aVar) {
                        }
                    } else if (i9 == 1) {
                        z8 = fVar.f6556d;
                        bVar2 = fVar.f6555c;
                        ?? r9 = fVar.f6554b;
                        eVar2 = fVar.f6553a;
                        p8.a.B(obj);
                        qVar2 = r9;
                        if (!((Boolean) obj).booleanValue()) {
                        }
                    } else {
                        if (i9 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        z8 = fVar.f6556d;
                        bVar2 = fVar.f6555c;
                        ?? r92 = fVar.f6554b;
                        eVar2 = fVar.f6553a;
                        p8.a.B(obj);
                        S7.q qVar4 = r92;
                        e eVar3 = eVar2;
                        bVar = bVar2;
                        eVar = eVar3;
                        qVar3 = qVar4;
                        fVar.f6553a = eVar;
                        fVar.f6554b = qVar3;
                        fVar.f6555c = bVar;
                        fVar.f6556d = z8;
                        fVar.f6558f = 1;
                        obj = bVar.b(fVar);
                        if (obj != aVar) {
                            return aVar;
                        }
                        S7.b bVar3 = bVar;
                        eVar2 = eVar;
                        bVar2 = bVar3;
                        qVar2 = qVar3;
                        if (!((Boolean) obj).booleanValue()) {
                            if (z8) {
                                qVar2.cancel(null);
                            }
                            return C1502k.f17666a;
                        }
                        Object obj2 = bVar2.f6306a;
                        V7.v vVar = S7.e.f6333p;
                        if (obj2 == vVar) {
                            throw new IllegalStateException("`hasNext()` has not been invoked");
                        }
                        bVar2.f6306a = vVar;
                        if (obj2 == S7.e.l) {
                            Throwable m = bVar2.f6308c.m();
                            int i11 = V7.u.f7153a;
                            throw m;
                        }
                        fVar.f6553a = eVar2;
                        fVar.f6554b = qVar2;
                        fVar.f6555c = bVar2;
                        fVar.f6556d = z8;
                        fVar.f6558f = 2;
                        qVar4 = qVar2;
                    }
                }
            }
            if (i9 != 0) {
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                if (z8) {
                    CancellationException cancellationException = th instanceof CancellationException ? th : null;
                    if (cancellationException == null) {
                        cancellationException = new CancellationException("Channel was consumed, consumer had failed");
                        cancellationException.initCause(th);
                    }
                    qVar.cancel(cancellationException);
                }
                throw th2;
            }
        }
        fVar = new f(cVar);
        Object obj3 = fVar.f6557e;
        A7.a aVar2 = A7.a.f168a;
        i9 = fVar.f6558f;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(d dVar, B7.c cVar) {
        p pVar;
        int i9;
        kotlin.jvm.internal.r rVar;
        U7.a e9;
        o oVar;
        if (cVar instanceof p) {
            pVar = (p) cVar;
            int i10 = pVar.f6598d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                pVar.f6598d = i10 - Integer.MIN_VALUE;
                Object obj = pVar.f6597c;
                Object obj2 = A7.a.f168a;
                i9 = pVar.f6598d;
                if (i9 != 0) {
                    p8.a.B(obj);
                    kotlin.jvm.internal.r rVar2 = new kotlin.jvm.internal.r();
                    o oVar2 = new o(rVar2, 0);
                    try {
                        pVar.f6595a = rVar2;
                        pVar.f6596b = oVar2;
                        pVar.f6598d = 1;
                        if (dVar.E(oVar2, pVar) == obj2) {
                            return obj2;
                        }
                        rVar = rVar2;
                    } catch (U7.a e10) {
                        rVar = rVar2;
                        e9 = e10;
                        oVar = oVar2;
                        if (e9.f6847a != oVar) {
                            throw e9;
                        }
                        return rVar.f13730a;
                    }
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    oVar = pVar.f6596b;
                    rVar = pVar.f6595a;
                    try {
                        p8.a.B(obj);
                    } catch (U7.a e11) {
                        e9 = e11;
                        if (e9.f6847a != oVar) {
                        }
                        return rVar.f13730a;
                    }
                }
                return rVar.f13730a;
            }
        }
        pVar = new p(cVar);
        Object obj3 = pVar.f6597c;
        Object obj22 = A7.a.f168a;
        i9 = pVar.f6598d;
        if (i9 != 0) {
        }
        return rVar.f13730a;
    }
}
