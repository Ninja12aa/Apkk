package S5;

import O2.J7;
import P2.AbstractC0468h;
import P5.C0587g;
import P5.C0598s;
import P5.S;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import s5.C1686n;
import w5.EnumC1877a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class s extends T5.b implements q, d, T5.h {

    /* renamed from: X, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f4144X = AtomicReferenceFieldUpdater.newUpdater(s.class, Object.class, "_state$volatile");

    /* renamed from: Q, reason: collision with root package name */
    public int f4145Q;
    private volatile /* synthetic */ Object _state$volatile;

    public s(Object obj) {
        this._state$volatile = obj;
    }

    public final void a(Object obj) {
        if (obj == null) {
            obj = T5.j.f4281a;
        }
        b(null, obj);
    }

    public final boolean b(Object obj, Object obj2) {
        int i6;
        u[] uVarArr;
        U3.f fVar;
        synchronized (this) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f4144X;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (obj != null && !G5.i.a(obj3, obj)) {
                return false;
            }
            if (G5.i.a(obj3, obj2)) {
                return true;
            }
            atomicReferenceFieldUpdater.set(this, obj2);
            int i7 = this.f4145Q;
            if ((i7 & 1) == 0) {
                int i8 = i7 + 1;
                this.f4145Q = i8;
                u[] uVarArr2 = this.f4262H;
                while (true) {
                    if (uVarArr2 != null) {
                        for (u uVar : uVarArr2) {
                            if (uVar != null) {
                                AtomicReference atomicReference = uVar.f4148a;
                                while (true) {
                                    Object obj4 = atomicReference.get();
                                    if (obj4 != null && obj4 != (fVar = t.f4147b)) {
                                        U3.f fVar2 = t.f4146a;
                                        if (obj4 == fVar2) {
                                            while (!atomicReference.compareAndSet(obj4, fVar)) {
                                                if (atomicReference.get() != obj4) {
                                                    break;
                                                }
                                            }
                                        } else {
                                            while (!atomicReference.compareAndSet(obj4, fVar2)) {
                                                if (atomicReference.get() != obj4) {
                                                    break;
                                                }
                                            }
                                            ((C0587g) obj4).resumeWith(C1686n.f12852a);
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    synchronized (this) {
                        i6 = this.f4145Q;
                        if (i6 == i8) {
                            this.f4145Q = i8 + 1;
                            return true;
                        }
                        uVarArr = this.f4262H;
                    }
                    uVarArr2 = uVarArr;
                    i8 = i6;
                }
            } else {
                this.f4145Q = i7 + 2;
                return true;
            }
        }
    }

    @Override // S5.e
    public final Object c(Object obj, v5.e eVar) {
        a(obj);
        return C1686n.f12852a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00e1, code lost:
    
        if (r0.equals(r4) != false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0143, code lost:
    
        if (r5 == r3) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0146, code lost:
    
        if (r4 != r3) goto L83;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00cf A[Catch: all -> 0x003f, TryCatch #2 {all -> 0x003f, blocks: (B:13:0x0039, B:16:0x00c7, B:18:0x00cf, B:21:0x00d6, B:22:0x00da, B:26:0x00dd, B:28:0x00fe, B:31:0x010e, B:32:0x012a, B:39:0x013a, B:34:0x0131, B:38:0x0137, B:47:0x00e3, B:50:0x00ea, B:58:0x0054, B:60:0x005f, B:61:0x00b7), top: B:7:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x010e A[Catch: all -> 0x003f, TryCatch #2 {all -> 0x003f, blocks: (B:13:0x0039, B:16:0x00c7, B:18:0x00cf, B:21:0x00d6, B:22:0x00da, B:26:0x00dd, B:28:0x00fe, B:31:0x010e, B:32:0x012a, B:39:0x013a, B:34:0x0131, B:38:0x0137, B:47:0x00e3, B:50:0x00ea, B:58:0x0054, B:60:0x005f, B:61:0x00b7), top: B:7:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x010d -> B:16:0x00c7). Please report as a decompilation issue!!! */
    @Override // S5.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(e eVar, v5.e eVar2) {
        r rVar;
        EnumC1877a enumC1877a;
        int i6;
        u uVar;
        AtomicReference atomicReference;
        e eVar3;
        s sVar;
        u uVar2;
        S s6;
        e eVar4;
        Object obj;
        Object obj2;
        Object andSet;
        Object obj3;
        try {
            if (eVar2 instanceof r) {
                rVar = (r) eVar2;
                int i7 = rVar.f4143d0;
                if ((i7 & Integer.MIN_VALUE) != 0) {
                    rVar.f4143d0 = i7 - Integer.MIN_VALUE;
                    Object obj4 = rVar.f4141b0;
                    enumC1877a = EnumC1877a.COROUTINE_SUSPENDED;
                    i6 = rVar.f4143d0;
                    int i8 = 3;
                    int i9 = 2;
                    if (i6 == 0) {
                        if (i6 != 1) {
                            if (i6 != 2) {
                                if (i6 == 3) {
                                    Object obj5 = rVar.f4140a0;
                                    s6 = rVar.f4139Z;
                                    uVar2 = rVar.f4138Y;
                                    eVar4 = rVar.f4137X;
                                    sVar = rVar.f4136Q;
                                    J7.b(obj4);
                                    obj = obj5;
                                    i8 = 3;
                                    i9 = 2;
                                    obj2 = f4144X.get(sVar);
                                    if (s6 != null && !s6.a()) {
                                        throw s6.C();
                                    }
                                    if (obj2 != T5.j.f4281a) {
                                        obj3 = null;
                                    } else {
                                        obj3 = obj2;
                                    }
                                    rVar.f4136Q = sVar;
                                    rVar.f4137X = eVar4;
                                    rVar.f4138Y = uVar2;
                                    rVar.f4139Z = s6;
                                    rVar.f4140a0 = obj2;
                                    rVar.f4143d0 = i9;
                                    if (eVar4.c(obj3, rVar) == enumC1877a) {
                                        return enumC1877a;
                                    }
                                    obj = obj2;
                                    AtomicReference atomicReference2 = uVar2.f4148a;
                                    U3.f fVar = t.f4146a;
                                    andSet = atomicReference2.getAndSet(fVar);
                                    G5.i.c(andSet);
                                    if (andSet == t.f4147b) {
                                        obj2 = f4144X.get(sVar);
                                        if (s6 != null) {
                                            throw s6.C();
                                        }
                                        if (obj2 != T5.j.f4281a) {
                                        }
                                        rVar.f4136Q = sVar;
                                        rVar.f4137X = eVar4;
                                        rVar.f4138Y = uVar2;
                                        rVar.f4139Z = s6;
                                        rVar.f4140a0 = obj2;
                                        rVar.f4143d0 = i9;
                                        if (eVar4.c(obj3, rVar) == enumC1877a) {
                                        }
                                        obj = obj2;
                                        AtomicReference atomicReference22 = uVar2.f4148a;
                                        U3.f fVar2 = t.f4146a;
                                        andSet = atomicReference22.getAndSet(fVar2);
                                        G5.i.c(andSet);
                                        if (andSet == t.f4147b) {
                                            rVar.f4136Q = sVar;
                                            rVar.f4137X = eVar4;
                                            rVar.f4138Y = uVar2;
                                            rVar.f4139Z = s6;
                                            rVar.f4140a0 = obj;
                                            rVar.f4143d0 = i8;
                                            C1686n c1686n = C1686n.f12852a;
                                            C0587g c0587g = new C0587g(1, AbstractC0468h.a(rVar));
                                            c0587g.s();
                                            AtomicReference atomicReference3 = uVar2.f4148a;
                                            while (true) {
                                                if (atomicReference3.compareAndSet(fVar2, c0587g)) {
                                                    break;
                                                }
                                                if (atomicReference3.get() != fVar2) {
                                                    c0587g.resumeWith(c1686n);
                                                    break;
                                                }
                                            }
                                            Object r6 = c0587g.r();
                                            if (r6 == EnumC1877a.COROUTINE_SUSPENDED) {
                                            }
                                        }
                                    }
                                } else {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                            } else {
                                obj2 = rVar.f4140a0;
                                s6 = rVar.f4139Z;
                                uVar2 = rVar.f4138Y;
                                eVar4 = rVar.f4137X;
                                sVar = rVar.f4136Q;
                                J7.b(obj4);
                                obj = obj2;
                                AtomicReference atomicReference222 = uVar2.f4148a;
                                U3.f fVar22 = t.f4146a;
                                andSet = atomicReference222.getAndSet(fVar22);
                                G5.i.c(andSet);
                                if (andSet == t.f4147b) {
                                }
                            }
                        } else {
                            uVar2 = rVar.f4138Y;
                            eVar3 = rVar.f4137X;
                            sVar = rVar.f4136Q;
                            J7.b(obj4);
                        }
                    } else {
                        J7.b(obj4);
                        synchronized (this) {
                            try {
                                u[] uVarArr = this.f4262H;
                                if (uVarArr == null) {
                                    uVarArr = new u[2];
                                    this.f4262H = uVarArr;
                                } else if (this.f4263L >= uVarArr.length) {
                                    Object[] copyOf = Arrays.copyOf(uVarArr, uVarArr.length * 2);
                                    G5.i.e("copyOf(...)", copyOf);
                                    this.f4262H = (u[]) copyOf;
                                    uVarArr = (u[]) copyOf;
                                }
                                int i10 = this.f4264M;
                                do {
                                    uVar = uVarArr[i10];
                                    if (uVar == null) {
                                        uVar = new u();
                                        uVarArr[i10] = uVar;
                                    }
                                    i10++;
                                    if (i10 >= uVarArr.length) {
                                        i10 = 0;
                                    }
                                    atomicReference = uVar.f4148a;
                                } while (atomicReference.get() != null);
                                atomicReference.set(t.f4146a);
                                this.f4264M = i10;
                                this.f4263L++;
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        eVar3 = eVar;
                        sVar = this;
                        uVar2 = uVar;
                    }
                    v5.j jVar = rVar.f14082L;
                    G5.i.c(jVar);
                    s6 = (S) jVar.c(C0598s.f3816L);
                    eVar4 = eVar3;
                    obj = null;
                    obj2 = f4144X.get(sVar);
                    if (s6 != null) {
                    }
                    if (obj2 != T5.j.f4281a) {
                    }
                    rVar.f4136Q = sVar;
                    rVar.f4137X = eVar4;
                    rVar.f4138Y = uVar2;
                    rVar.f4139Z = s6;
                    rVar.f4140a0 = obj2;
                    rVar.f4143d0 = i9;
                    if (eVar4.c(obj3, rVar) == enumC1877a) {
                    }
                    obj = obj2;
                    AtomicReference atomicReference2222 = uVar2.f4148a;
                    U3.f fVar222 = t.f4146a;
                    andSet = atomicReference2222.getAndSet(fVar222);
                    G5.i.c(andSet);
                    if (andSet == t.f4147b) {
                    }
                }
            }
            if (i6 == 0) {
            }
            v5.j jVar2 = rVar.f14082L;
            G5.i.c(jVar2);
            s6 = (S) jVar2.c(C0598s.f3816L);
            eVar4 = eVar3;
            obj = null;
            obj2 = f4144X.get(sVar);
            if (s6 != null) {
            }
            if (obj2 != T5.j.f4281a) {
            }
            rVar.f4136Q = sVar;
            rVar.f4137X = eVar4;
            rVar.f4138Y = uVar2;
            rVar.f4139Z = s6;
            rVar.f4140a0 = obj2;
            rVar.f4143d0 = i9;
            if (eVar4.c(obj3, rVar) == enumC1877a) {
            }
            obj = obj2;
            AtomicReference atomicReference22222 = uVar2.f4148a;
            U3.f fVar2222 = t.f4146a;
            andSet = atomicReference22222.getAndSet(fVar2222);
            G5.i.c(andSet);
            if (andSet == t.f4147b) {
            }
        } catch (Throwable th2) {
            synchronized (sVar) {
                try {
                    int i11 = sVar.f4263L - 1;
                    sVar.f4263L = i11;
                    if (i11 == 0) {
                        sVar.f4264M = 0;
                    }
                    G5.i.d("null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>", uVar2);
                    uVar2.f4148a.set(null);
                    throw th2;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
        rVar = new r(this, eVar2);
        Object obj42 = rVar.f4141b0;
        enumC1877a = EnumC1877a.COROUTINE_SUSPENDED;
        i6 = rVar.f4143d0;
        int i82 = 3;
        int i92 = 2;
    }
}
