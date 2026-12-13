package T7;

import Q7.B;
import Q7.C0234m;
import Q7.InterfaceC0226g0;
import a.AbstractC0345a;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import x7.C1502k;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
public final class s extends U7.b implements q, d, U7.i {

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f6607e = AtomicReferenceFieldUpdater.newUpdater(s.class, Object.class, "_state$volatile");
    private volatile /* synthetic */ Object _state$volatile;

    /* renamed from: d, reason: collision with root package name */
    public int f6608d;

    public s(Object obj) {
        this._state$volatile = obj;
    }

    @Override // U7.i
    public final d C(z7.k kVar, int i9, S7.a aVar) {
        return ((((i9 < 0 || i9 >= 2) && i9 != -2) || aVar != S7.a.f6303b) && !((i9 == 0 || i9 == -3) && aVar == S7.a.f6302a)) ? new U7.g(this, kVar, i9, aVar) : this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00e0, code lost:
    
        if (r0.equals(r4) != false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0142, code lost:
    
        if (r4 == r3) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0145, code lost:
    
        if (r5 != r3) goto L83;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00ce A[Catch: all -> 0x003f, TryCatch #2 {all -> 0x003f, blocks: (B:13:0x0039, B:16:0x00c6, B:18:0x00ce, B:21:0x00d5, B:22:0x00d9, B:26:0x00dc, B:28:0x00fd, B:31:0x010d, B:32:0x0127, B:39:0x0139, B:34:0x0130, B:38:0x0136, B:47:0x00e2, B:50:0x00e9, B:58:0x0054, B:60:0x005f, B:61:0x00b7), top: B:7:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x010d A[Catch: all -> 0x003f, TryCatch #2 {all -> 0x003f, blocks: (B:13:0x0039, B:16:0x00c6, B:18:0x00ce, B:21:0x00d5, B:22:0x00d9, B:26:0x00dc, B:28:0x00fd, B:31:0x010d, B:32:0x0127, B:39:0x0139, B:34:0x0130, B:38:0x0136, B:47:0x00e2, B:50:0x00e9, B:58:0x0054, B:60:0x005f, B:61:0x00b7), top: B:7:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x010c -> B:16:0x00c6). Please report as a decompilation issue!!! */
    @Override // T7.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object E(e eVar, InterfaceC1572f interfaceC1572f) {
        r rVar;
        A7.a aVar;
        int i9;
        u uVar;
        AtomicReference atomicReference;
        e eVar2;
        s sVar;
        u uVar2;
        InterfaceC0226g0 interfaceC0226g0;
        e eVar3;
        Object obj;
        Object obj2;
        Object andSet;
        Object obj3;
        try {
            if (interfaceC1572f instanceof r) {
                rVar = (r) interfaceC1572f;
                int i10 = rVar.f6606u;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    rVar.f6606u = i10 - Integer.MIN_VALUE;
                    Object obj4 = rVar.f6604f;
                    aVar = A7.a.f168a;
                    i9 = rVar.f6606u;
                    int i11 = 1;
                    int i12 = 3;
                    if (i9 != 0) {
                        p8.a.B(obj4);
                        synchronized (this) {
                            try {
                                u[] uVarArr = this.f6848a;
                                if (uVarArr == null) {
                                    uVarArr = new u[2];
                                    this.f6848a = uVarArr;
                                } else if (this.f6849b >= uVarArr.length) {
                                    Object[] copyOf = Arrays.copyOf(uVarArr, uVarArr.length * 2);
                                    kotlin.jvm.internal.k.e(copyOf, "copyOf(...)");
                                    this.f6848a = (u[]) copyOf;
                                    uVarArr = (u[]) copyOf;
                                }
                                int i13 = this.f6850c;
                                do {
                                    uVar = uVarArr[i13];
                                    if (uVar == null) {
                                        uVar = new u();
                                        uVarArr[i13] = uVar;
                                    }
                                    i13++;
                                    if (i13 >= uVarArr.length) {
                                        i13 = 0;
                                    }
                                    atomicReference = uVar.f6611a;
                                } while (atomicReference.get() != null);
                                atomicReference.set(t.f6609a);
                                this.f6850c = i13;
                                this.f6849b++;
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        eVar2 = eVar;
                        sVar = this;
                        uVar2 = uVar;
                    } else if (i9 == 1) {
                        uVar2 = rVar.f6601c;
                        eVar2 = rVar.f6600b;
                        sVar = rVar.f6599a;
                        p8.a.B(obj4);
                    } else if (i9 == 2) {
                        obj2 = rVar.f6603e;
                        interfaceC0226g0 = rVar.f6602d;
                        uVar2 = rVar.f6601c;
                        eVar3 = rVar.f6600b;
                        sVar = rVar.f6599a;
                        p8.a.B(obj4);
                        obj = obj2;
                        AtomicReference atomicReference2 = uVar2.f6611a;
                        V7.v vVar = t.f6609a;
                        andSet = atomicReference2.getAndSet(vVar);
                        kotlin.jvm.internal.k.c(andSet);
                        if (andSet == t.f6610b) {
                        }
                    } else {
                        if (i9 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Object obj5 = rVar.f6603e;
                        interfaceC0226g0 = rVar.f6602d;
                        uVar2 = rVar.f6601c;
                        eVar3 = rVar.f6600b;
                        sVar = rVar.f6599a;
                        p8.a.B(obj4);
                        obj = obj5;
                        i11 = 1;
                        i12 = 3;
                        obj2 = f6607e.get(sVar);
                        if (interfaceC0226g0 != null && !interfaceC0226g0.isActive()) {
                            throw interfaceC0226g0.getCancellationException();
                        }
                        obj3 = obj2 != U7.k.f6868a ? null : obj2;
                        rVar.f6599a = sVar;
                        rVar.f6600b = eVar3;
                        rVar.f6601c = uVar2;
                        rVar.f6602d = interfaceC0226g0;
                        rVar.f6603e = obj2;
                        rVar.f6606u = 2;
                        if (eVar3.a(obj3, rVar) == aVar) {
                            return aVar;
                        }
                        obj = obj2;
                        AtomicReference atomicReference22 = uVar2.f6611a;
                        V7.v vVar2 = t.f6609a;
                        andSet = atomicReference22.getAndSet(vVar2);
                        kotlin.jvm.internal.k.c(andSet);
                        if (andSet == t.f6610b) {
                            obj2 = f6607e.get(sVar);
                            if (interfaceC0226g0 != null) {
                                throw interfaceC0226g0.getCancellationException();
                            }
                            if (obj2 != U7.k.f6868a) {
                            }
                            rVar.f6599a = sVar;
                            rVar.f6600b = eVar3;
                            rVar.f6601c = uVar2;
                            rVar.f6602d = interfaceC0226g0;
                            rVar.f6603e = obj2;
                            rVar.f6606u = 2;
                            if (eVar3.a(obj3, rVar) == aVar) {
                            }
                            obj = obj2;
                            AtomicReference atomicReference222 = uVar2.f6611a;
                            V7.v vVar22 = t.f6609a;
                            andSet = atomicReference222.getAndSet(vVar22);
                            kotlin.jvm.internal.k.c(andSet);
                            if (andSet == t.f6610b) {
                                rVar.f6599a = sVar;
                                rVar.f6600b = eVar3;
                                rVar.f6601c = uVar2;
                                rVar.f6602d = interfaceC0226g0;
                                rVar.f6603e = obj;
                                rVar.f6606u = i12;
                                C0234m c0234m = new C0234m(i11, AbstractC0345a.m(rVar));
                                c0234m.r();
                                AtomicReference atomicReference3 = uVar2.f6611a;
                                while (true) {
                                    boolean compareAndSet = atomicReference3.compareAndSet(vVar22, c0234m);
                                    C1502k c1502k = C1502k.f17666a;
                                    if (compareAndSet) {
                                        break;
                                    }
                                    if (atomicReference3.get() != vVar22) {
                                        c0234m.resumeWith(c1502k);
                                        break;
                                    }
                                }
                                Object q4 = c0234m.q();
                                if (q4 == A7.a.f168a) {
                                }
                            }
                        }
                    }
                    interfaceC0226g0 = (InterfaceC0226g0) rVar.getContext().get(B.f5504b);
                    eVar3 = eVar2;
                    obj = null;
                    obj2 = f6607e.get(sVar);
                    if (interfaceC0226g0 != null) {
                    }
                    if (obj2 != U7.k.f6868a) {
                    }
                    rVar.f6599a = sVar;
                    rVar.f6600b = eVar3;
                    rVar.f6601c = uVar2;
                    rVar.f6602d = interfaceC0226g0;
                    rVar.f6603e = obj2;
                    rVar.f6606u = 2;
                    if (eVar3.a(obj3, rVar) == aVar) {
                    }
                    obj = obj2;
                    AtomicReference atomicReference2222 = uVar2.f6611a;
                    V7.v vVar222 = t.f6609a;
                    andSet = atomicReference2222.getAndSet(vVar222);
                    kotlin.jvm.internal.k.c(andSet);
                    if (andSet == t.f6610b) {
                    }
                }
            }
            if (i9 != 0) {
            }
            interfaceC0226g0 = (InterfaceC0226g0) rVar.getContext().get(B.f5504b);
            eVar3 = eVar2;
            obj = null;
            obj2 = f6607e.get(sVar);
            if (interfaceC0226g0 != null) {
            }
            if (obj2 != U7.k.f6868a) {
            }
            rVar.f6599a = sVar;
            rVar.f6600b = eVar3;
            rVar.f6601c = uVar2;
            rVar.f6602d = interfaceC0226g0;
            rVar.f6603e = obj2;
            rVar.f6606u = 2;
            if (eVar3.a(obj3, rVar) == aVar) {
            }
            obj = obj2;
            AtomicReference atomicReference22222 = uVar2.f6611a;
            V7.v vVar2222 = t.f6609a;
            andSet = atomicReference22222.getAndSet(vVar2222);
            kotlin.jvm.internal.k.c(andSet);
            if (andSet == t.f6610b) {
            }
        } catch (Throwable th2) {
            synchronized (sVar) {
                try {
                    int i14 = sVar.f6849b - 1;
                    sVar.f6849b = i14;
                    if (i14 == 0) {
                        sVar.f6850c = 0;
                    }
                    kotlin.jvm.internal.k.d(uVar2, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                    uVar2.f6611a.set(null);
                    throw th2;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
        rVar = new r(this, interfaceC1572f);
        Object obj42 = rVar.f6604f;
        aVar = A7.a.f168a;
        i9 = rVar.f6606u;
        int i112 = 1;
        int i122 = 3;
    }

    @Override // T7.e
    public final Object a(Object obj, InterfaceC1572f interfaceC1572f) {
        if (obj == null) {
            obj = U7.k.f6868a;
        }
        b(null, obj);
        return C1502k.f17666a;
    }

    public final boolean b(Object obj, Object obj2) {
        int i9;
        u[] uVarArr;
        V7.v vVar;
        synchronized (this) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6607e;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (obj != null && !kotlin.jvm.internal.k.a(obj3, obj)) {
                return false;
            }
            if (kotlin.jvm.internal.k.a(obj3, obj2)) {
                return true;
            }
            atomicReferenceFieldUpdater.set(this, obj2);
            int i10 = this.f6608d;
            if ((i10 & 1) != 0) {
                this.f6608d = i10 + 2;
                return true;
            }
            int i11 = i10 + 1;
            this.f6608d = i11;
            u[] uVarArr2 = this.f6848a;
            while (true) {
                if (uVarArr2 != null) {
                    for (u uVar : uVarArr2) {
                        if (uVar != null) {
                            AtomicReference atomicReference = uVar.f6611a;
                            while (true) {
                                Object obj4 = atomicReference.get();
                                if (obj4 != null && obj4 != (vVar = t.f6610b)) {
                                    V7.v vVar2 = t.f6609a;
                                    if (obj4 != vVar2) {
                                        while (!atomicReference.compareAndSet(obj4, vVar2)) {
                                            if (atomicReference.get() != obj4) {
                                                break;
                                            }
                                        }
                                        ((C0234m) obj4).resumeWith(C1502k.f17666a);
                                        break;
                                    }
                                    while (!atomicReference.compareAndSet(obj4, vVar)) {
                                        if (atomicReference.get() != obj4) {
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                synchronized (this) {
                    i9 = this.f6608d;
                    if (i9 == i11) {
                        this.f6608d = i11 + 1;
                        return true;
                    }
                    uVarArr = this.f6848a;
                }
                uVarArr2 = uVarArr;
                i11 = i9;
            }
        }
    }
}
