package T5;

import O2.B7;
import O2.J7;
import O3.y;
import P2.AbstractC0468h;
import P5.AbstractC0603x;
import P5.C0587g;
import P5.InterfaceC0599t;
import R5.r;
import U5.t;
import java.util.List;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function2;
import m0.InterfaceC1392a;
import s0.C1641A;
import s0.C1643a;
import s0.C1646d;
import s0.C1654l;
import s0.D;
import s0.M;
import s0.N;
import s0.O;
import s0.P;
import s0.X;
import s0.Y;
import s5.C1677e;
import s5.C1686n;
import w5.EnumC1877a;
import x5.AbstractC1907g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class d extends AbstractC1907g implements Function2 {

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ int f4270X;

    /* renamed from: Y, reason: collision with root package name */
    public int f4271Y;

    /* renamed from: Z, reason: collision with root package name */
    public Object f4272Z;

    /* renamed from: a0, reason: collision with root package name */
    public final /* synthetic */ Object f4273a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(Object obj, Object obj2, v5.e eVar, int i6) {
        super(2, eVar);
        this.f4270X = i6;
        this.f4272Z = obj;
        this.f4273a0 = obj2;
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [x5.g, kotlin.jvm.functions.Function2] */
    @Override // x5.AbstractC1901a
    public final v5.e e(Object obj, v5.e eVar) {
        switch (this.f4270X) {
            case 0:
                d dVar = new d((e) this.f4273a0, eVar, 0);
                dVar.f4272Z = obj;
                return dVar;
            case 1:
                d dVar2 = new d((f) this.f4273a0, eVar, 1);
                dVar2.f4272Z = obj;
                return dVar2;
            case 2:
                d dVar3 = new d((S5.e) this.f4273a0, eVar, 2);
                dVar3.f4272Z = obj;
                return dVar3;
            case 3:
                return new d((S5.d) this.f4272Z, (InterfaceC1392a) this.f4273a0, eVar, 3);
            case 4:
                d dVar4 = new d((List) this.f4273a0, eVar, 4);
                dVar4.f4272Z = obj;
                return dVar4;
            case 5:
                return new d((D) this.f4272Z, (N) this.f4273a0, eVar, 5);
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                return new d((Function2) this.f4272Z, (C1646d) this.f4273a0, eVar);
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                d dVar5 = new d((D) this.f4273a0, eVar, 7);
                dVar5.f4272Z = obj;
                return dVar5;
            default:
                return new d((y) this.f4273a0, eVar, 8);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:173:0x027c, code lost:
    
        if (s0.D.d(r0, r18) == r2) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0174, code lost:
    
        if (r2 == r0) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0180, code lost:
    
        if (r5.invoke(r2, r18) == r0) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0192, code lost:
    
        return r0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0076  */
    /* JADX WARN: Type inference failed for: r2v26, types: [x5.g, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r3v8, types: [x5.g, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r3v9, types: [x5.g, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v7, types: [int] */
    /* JADX WARN: Type inference failed for: r7v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Object, R5.c] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x0180 -> B:8:0x0184). Please report as a decompilation issue!!! */
    @Override // x5.AbstractC1901a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(Object obj) {
        C1686n c1686n;
        d dVar;
        Object obj2;
        ?? r9;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        R5.k kVar;
        int i6 = this.f4270X;
        C1686n c1686n2 = C1686n.f12852a;
        Object obj3 = this.f4273a0;
        ?? r7 = 1;
        ?? r72 = 1;
        switch (i6) {
            case 0:
                EnumC1877a enumC1877a = EnumC1877a.COROUTINE_SUSPENDED;
                int i7 = this.f4271Y;
                if (i7 != 0) {
                    if (i7 == 1) {
                        J7.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    J7.b(obj);
                    r rVar = (r) this.f4272Z;
                    this.f4271Y = 1;
                    if (((e) obj3).a(rVar, this) == enumC1877a) {
                        return enumC1877a;
                    }
                }
                return c1686n2;
            case 1:
                EnumC1877a enumC1877a2 = EnumC1877a.COROUTINE_SUSPENDED;
                int i8 = this.f4271Y;
                if (i8 != 0) {
                    if (i8 == 1) {
                        J7.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    J7.b(obj);
                    S5.e eVar = (S5.e) this.f4272Z;
                    this.f4271Y = 1;
                    Object k6 = ((f) obj3).f4277Q.k(eVar, this);
                    if (k6 != enumC1877a2) {
                        k6 = c1686n2;
                    }
                    if (k6 == enumC1877a2) {
                        return enumC1877a2;
                    }
                }
                return c1686n2;
            case 2:
                EnumC1877a enumC1877a3 = EnumC1877a.COROUTINE_SUSPENDED;
                int i9 = this.f4271Y;
                if (i9 != 0) {
                    if (i9 == 1) {
                        J7.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    J7.b(obj);
                    Object obj4 = this.f4272Z;
                    this.f4271Y = 1;
                    if (((S5.e) obj3).c(obj4, this) == enumC1877a3) {
                        return enumC1877a3;
                    }
                }
                return c1686n2;
            case 3:
                EnumC1877a enumC1877a4 = EnumC1877a.COROUTINE_SUSPENDED;
                int i10 = this.f4271Y;
                if (i10 != 0) {
                    if (i10 == 1) {
                        J7.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    J7.b(obj);
                    S5.d dVar2 = (S5.d) this.f4272Z;
                    S5.o oVar = new S5.o(r72 == true ? 1 : 0, (InterfaceC1392a) obj3);
                    this.f4271Y = 1;
                    if (dVar2.k(oVar, this) == enumC1877a4) {
                        return enumC1877a4;
                    }
                }
                return c1686n2;
            case 4:
                EnumC1877a enumC1877a5 = EnumC1877a.COROUTINE_SUSPENDED;
                int i11 = this.f4271Y;
                if (i11 != 0) {
                    if (i11 == 1) {
                        J7.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    J7.b(obj);
                    C1654l c1654l = (C1654l) this.f4272Z;
                    this.f4271Y = 1;
                    if (B7.a((List) obj3, c1654l, this) == enumC1877a5) {
                        return enumC1877a5;
                    }
                }
                return c1686n2;
            case 5:
                N n6 = (N) obj3;
                D d6 = (D) this.f4272Z;
                EnumC1877a enumC1877a6 = EnumC1877a.COROUTINE_SUSPENDED;
                int i12 = this.f4271Y;
                if (i12 != 0) {
                    if (i12 != 1) {
                        if (i12 != 2) {
                            if (i12 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        } else {
                            J7.b(obj);
                        }
                    }
                    J7.b(obj);
                    return obj;
                }
                J7.b(obj);
                X q6 = d6.f12607Z.q();
                if (q6 instanceof C1646d) {
                    ?? r32 = n6.f12639a;
                    v5.j jVar = n6.f12642d;
                    this.f4271Y = 1;
                    Object b6 = d6.h().b(new C1641A(d6, jVar, (Function2) r32, (v5.e) null), this);
                    if (b6 != enumC1877a6) {
                        return b6;
                    }
                } else {
                    if (!(q6 instanceof P) && !(q6 instanceof Y)) {
                        if (!(q6 instanceof M)) {
                            if (q6 instanceof O) {
                                throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                            }
                            throw new C1677e();
                        }
                        throw ((M) q6).f12638b;
                    }
                    if (q6 == n6.f12641c) {
                        this.f4271Y = 2;
                        break;
                    } else {
                        throw ((P) q6).f12643b;
                    }
                }
                return enumC1877a6;
                ?? r33 = n6.f12639a;
                v5.j jVar2 = n6.f12642d;
                this.f4271Y = 3;
                Object b7 = d6.h().b(new C1641A(d6, jVar2, (Function2) r33, (v5.e) null), this);
                if (b7 != enumC1877a6) {
                    return b7;
                }
                return enumC1877a6;
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                EnumC1877a enumC1877a7 = EnumC1877a.COROUTINE_SUSPENDED;
                int i13 = this.f4271Y;
                if (i13 != 0) {
                    if (i13 == 1) {
                        J7.b(obj);
                        return obj;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                J7.b(obj);
                ?? r22 = (AbstractC1907g) this.f4272Z;
                Object obj5 = ((C1646d) obj3).f12671b;
                this.f4271Y = 1;
                Object invoke = r22.invoke(obj5, this);
                if (invoke != enumC1877a7) {
                    return invoke;
                }
                return enumC1877a7;
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                EnumC1877a enumC1877a8 = EnumC1877a.COROUTINE_SUSPENDED;
                int i14 = this.f4271Y;
                if (i14 != 0) {
                    if (i14 == 1) {
                        J7.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    J7.b(obj);
                    N n7 = (N) this.f4272Z;
                    this.f4271Y = 1;
                    if (D.b((D) obj3, n7, this) == enumC1877a8) {
                        return enumC1877a8;
                    }
                }
                return c1686n2;
            default:
                y yVar = (y) obj3;
                EnumC1877a enumC1877a9 = EnumC1877a.COROUTINE_SUSPENDED;
                int i15 = this.f4271Y;
                if (i15 != 0) {
                    if (i15 != 1) {
                        if (i15 == 2) {
                            J7.b(obj);
                            c1686n = c1686n2;
                            c1686n2 = c1686n;
                            if (((C1643a) yVar.f3287Q).f12667a.decrementAndGet() == 0) {
                                return c1686n2;
                            }
                            r7 = 1;
                            AbstractC0603x.b(((InterfaceC0599t) yVar.f3284H).e());
                            dVar = (d) yVar.f3285L;
                            r9 = (R5.c) yVar.f3286M;
                            this.f4272Z = dVar;
                            this.f4271Y = r7;
                            r9.getClass();
                            atomicLongFieldUpdater = R5.c.f4000L;
                            AtomicLongFieldUpdater atomicLongFieldUpdater2 = R5.c.f4001M;
                            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = R5.c.f4005Z;
                            R5.k kVar2 = (R5.k) atomicReferenceFieldUpdater.get(r9);
                            while (!r9.r(atomicLongFieldUpdater.get(r9), r7)) {
                                long andIncrement = atomicLongFieldUpdater2.getAndIncrement(r9);
                                long j = R5.e.f4012b;
                                AtomicLongFieldUpdater atomicLongFieldUpdater3 = atomicLongFieldUpdater;
                                long j6 = andIncrement / j;
                                int i16 = (int) (andIncrement % j);
                                if (kVar2.f4530c != j6) {
                                    R5.k l4 = r9.l(j6, kVar2);
                                    if (l4 == null) {
                                        atomicLongFieldUpdater = atomicLongFieldUpdater3;
                                        r7 = 1;
                                    } else {
                                        kVar2 = l4;
                                    }
                                }
                                R5.k kVar3 = kVar2;
                                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = atomicReferenceFieldUpdater;
                                Object A6 = r9.A(kVar3, i16, andIncrement, null);
                                U3.f fVar = R5.e.f4022m;
                                if (A6 != fVar) {
                                    U3.f fVar2 = R5.e.f4024o;
                                    if (A6 == fVar2) {
                                        if (andIncrement < r9.p()) {
                                            kVar3.a();
                                        }
                                        atomicLongFieldUpdater = atomicLongFieldUpdater3;
                                        kVar2 = kVar3;
                                        r7 = 1;
                                        atomicReferenceFieldUpdater = atomicReferenceFieldUpdater2;
                                    } else {
                                        c1686n = c1686n2;
                                        if (A6 == R5.e.f4023n) {
                                            C0587g e5 = AbstractC0603x.e(AbstractC0468h.a(this));
                                            try {
                                                Object A7 = r9.A(kVar3, i16, andIncrement, e5);
                                                if (A7 == fVar) {
                                                    e5.a(kVar3, i16);
                                                } else if (A7 == fVar2) {
                                                    if (andIncrement < r9.p()) {
                                                        kVar3.a();
                                                    }
                                                    R5.k kVar4 = (R5.k) atomicReferenceFieldUpdater2.get(r9);
                                                    while (true) {
                                                        AtomicLongFieldUpdater atomicLongFieldUpdater4 = atomicLongFieldUpdater3;
                                                        if (r9.r(atomicLongFieldUpdater4.get(r9), true)) {
                                                            e5.resumeWith(J7.a(r9.n()));
                                                        } else {
                                                            long andIncrement2 = atomicLongFieldUpdater2.getAndIncrement(r9);
                                                            long j7 = R5.e.f4012b;
                                                            atomicLongFieldUpdater3 = atomicLongFieldUpdater4;
                                                            long j8 = andIncrement2 / j7;
                                                            int i17 = (int) (andIncrement2 % j7);
                                                            if (kVar4.f4530c != j8) {
                                                                R5.k l6 = r9.l(j8, kVar4);
                                                                if (l6 != null) {
                                                                    kVar = l6;
                                                                }
                                                            } else {
                                                                kVar = kVar4;
                                                            }
                                                            Object A8 = r9.A(kVar, i17, andIncrement2, e5);
                                                            R5.k kVar5 = kVar;
                                                            if (A8 == R5.e.f4022m) {
                                                                e5.a(kVar5, i17);
                                                            } else if (A8 == R5.e.f4024o) {
                                                                if (andIncrement2 < r9.p()) {
                                                                    kVar5.a();
                                                                }
                                                                kVar4 = kVar5;
                                                            } else if (A8 != R5.e.f4023n) {
                                                                kVar5.a();
                                                                e5.z(A8, null);
                                                            } else {
                                                                throw new IllegalStateException("unexpected");
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    kVar3.a();
                                                    e5.z(A7, null);
                                                }
                                                obj2 = e5.r();
                                                EnumC1877a enumC1877a10 = EnumC1877a.COROUTINE_SUSPENDED;
                                                break;
                                            } catch (Throwable th) {
                                                e5.y();
                                                throw th;
                                            }
                                        } else {
                                            kVar3.a();
                                            obj2 = A6;
                                            break;
                                        }
                                    }
                                } else {
                                    throw new IllegalStateException("unexpected");
                                }
                            }
                            Throwable n8 = r9.n();
                            int i18 = t.f4531a;
                            throw n8;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    dVar = (d) this.f4272Z;
                    J7.b(obj);
                    obj2 = obj;
                    c1686n = c1686n2;
                    this.f4272Z = null;
                    this.f4271Y = 2;
                    break;
                } else {
                    J7.b(obj);
                    if (((C1643a) yVar.f3287Q).f12667a.get() <= 0) {
                        throw new IllegalStateException("Check failed.");
                    }
                    AbstractC0603x.b(((InterfaceC0599t) yVar.f3284H).e());
                    dVar = (d) yVar.f3285L;
                    r9 = (R5.c) yVar.f3286M;
                    this.f4272Z = dVar;
                    this.f4271Y = r7;
                    r9.getClass();
                    atomicLongFieldUpdater = R5.c.f4000L;
                    AtomicLongFieldUpdater atomicLongFieldUpdater22 = R5.c.f4001M;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = R5.c.f4005Z;
                    R5.k kVar22 = (R5.k) atomicReferenceFieldUpdater3.get(r9);
                    while (!r9.r(atomicLongFieldUpdater.get(r9), r7)) {
                    }
                    Throwable n82 = r9.n();
                    int i182 = t.f4531a;
                    throw n82;
                }
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f4270X) {
            case 0:
                return ((d) e((r) obj, (v5.e) obj2)).h(C1686n.f12852a);
            case 1:
                return ((d) e((S5.e) obj, (v5.e) obj2)).h(C1686n.f12852a);
            case 2:
                return ((d) e(obj, (v5.e) obj2)).h(C1686n.f12852a);
            case 3:
                return ((d) e((InterfaceC0599t) obj, (v5.e) obj2)).h(C1686n.f12852a);
            case 4:
                return ((d) e((C1654l) obj, (v5.e) obj2)).h(C1686n.f12852a);
            case 5:
                return ((d) e((InterfaceC0599t) obj, (v5.e) obj2)).h(C1686n.f12852a);
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                return ((d) e((InterfaceC0599t) obj, (v5.e) obj2)).h(C1686n.f12852a);
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                return ((d) e((N) obj, (v5.e) obj2)).h(C1686n.f12852a);
            default:
                return ((d) e((InterfaceC0599t) obj, (v5.e) obj2)).h(C1686n.f12852a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(Object obj, v5.e eVar, int i6) {
        super(2, eVar);
        this.f4270X = i6;
        this.f4273a0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public d(Function2 function2, C1646d c1646d, v5.e eVar) {
        super(2, eVar);
        this.f4270X = 6;
        this.f4272Z = (AbstractC1907g) function2;
        this.f4273a0 = c1646d;
    }
}
