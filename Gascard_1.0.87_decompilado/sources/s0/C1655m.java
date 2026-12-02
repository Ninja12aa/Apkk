package s0;

import O2.J7;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import s5.C1686n;
import w5.EnumC1877a;
import x5.AbstractC1907g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: s0.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1655m extends AbstractC1907g implements Function1 {

    /* renamed from: X, reason: collision with root package name */
    public Object f12701X;

    /* renamed from: Y, reason: collision with root package name */
    public Serializable f12702Y;

    /* renamed from: Z, reason: collision with root package name */
    public Object f12703Z;

    /* renamed from: a0, reason: collision with root package name */
    public Object f12704a0;

    /* renamed from: b0, reason: collision with root package name */
    public Iterator f12705b0;

    /* renamed from: c0, reason: collision with root package name */
    public int f12706c0;

    /* renamed from: d0, reason: collision with root package name */
    public int f12707d0;

    /* renamed from: e0, reason: collision with root package name */
    public final /* synthetic */ D f12708e0;

    /* renamed from: f0, reason: collision with root package name */
    public final /* synthetic */ O3.y f12709f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1655m(D d6, O3.y yVar, v5.e eVar) {
        super(1, eVar);
        this.f12708e0 = d6;
        this.f12709f0 = yVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00db  */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Object, java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r1v2, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v7, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    @Override // x5.AbstractC1901a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(Object obj) {
        X5.a cVar;
        ?? r9;
        G5.o oVar;
        ?? r12;
        Iterator it;
        X5.a aVar;
        G5.o oVar2;
        Ref$ObjectRef ref$ObjectRef;
        C1654l c1654l;
        G5.o oVar3;
        X5.c cVar2;
        Ref$ObjectRef ref$ObjectRef2;
        G5.o oVar4;
        Object obj2;
        Object obj3;
        int i6;
        Integer a6;
        int i7;
        EnumC1877a enumC1877a = EnumC1877a.COROUTINE_SUSPENDED;
        int i8 = this.f12707d0;
        O3.y yVar = this.f12709f0;
        D d6 = this.f12708e0;
        if (i8 != 0) {
            if (i8 != 1) {
                if (i8 != 2) {
                    if (i8 != 3) {
                        if (i8 == 4) {
                            i7 = this.f12706c0;
                            obj3 = this.f12701X;
                            J7.b(obj);
                            return new C1646d(obj3, i7, ((Number) obj).intValue());
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Object obj4 = (X5.a) this.f12703Z;
                    ref$ObjectRef2 = (Ref$ObjectRef) this.f12702Y;
                    oVar4 = (G5.o) this.f12701X;
                    J7.b(obj);
                    obj2 = obj4;
                    try {
                        oVar4.f1130H = true;
                        ((X5.c) obj2).e(null);
                        obj3 = ref$ObjectRef2.f11428H;
                        if (obj3 == null) {
                            i6 = obj3.hashCode();
                        } else {
                            i6 = 0;
                        }
                        W h6 = d6.h();
                        this.f12701X = obj3;
                        this.f12702Y = null;
                        this.f12703Z = null;
                        this.f12706c0 = i6;
                        this.f12707d0 = 4;
                        a6 = h6.a();
                        if (a6 != enumC1877a) {
                            i7 = i6;
                            obj = a6;
                            return new C1646d(obj3, i7, ((Number) obj).intValue());
                        }
                        return enumC1877a;
                    } catch (Throwable th) {
                        ((X5.c) obj2).e(null);
                        throw th;
                    }
                }
                it = this.f12705b0;
                c1654l = (C1654l) this.f12704a0;
                ref$ObjectRef = (Ref$ObjectRef) this.f12703Z;
                oVar2 = (G5.o) this.f12702Y;
                aVar = (X5.a) this.f12701X;
                J7.b(obj);
                while (it.hasNext()) {
                    Function2 function2 = (Function2) it.next();
                    this.f12701X = aVar;
                    this.f12702Y = oVar2;
                    this.f12703Z = ref$ObjectRef;
                    this.f12704a0 = c1654l;
                    this.f12705b0 = it;
                    this.f12707d0 = 2;
                    if (function2.invoke(c1654l, this) == enumC1877a) {
                        break;
                    }
                }
                r9 = ref$ObjectRef;
                oVar3 = oVar2;
                cVar = aVar;
                yVar.f3286M = null;
                this.f12701X = oVar3;
                this.f12702Y = r9;
                this.f12703Z = cVar;
                this.f12704a0 = null;
                this.f12705b0 = null;
                this.f12707d0 = 3;
                cVar2 = (X5.c) cVar;
                if (cVar2.c(this) != enumC1877a) {
                    ref$ObjectRef2 = r9;
                    oVar4 = oVar3;
                    obj2 = cVar2;
                    oVar4.f1130H = true;
                    ((X5.c) obj2).e(null);
                    obj3 = ref$ObjectRef2.f11428H;
                    if (obj3 == null) {
                    }
                    W h62 = d6.h();
                    this.f12701X = obj3;
                    this.f12702Y = null;
                    this.f12703Z = null;
                    this.f12706c0 = i6;
                    this.f12707d0 = 4;
                    a6 = h62.a();
                    if (a6 != enumC1877a) {
                    }
                }
                return enumC1877a;
            }
            Ref$ObjectRef ref$ObjectRef3 = (Ref$ObjectRef) this.f12704a0;
            r9 = (Ref$ObjectRef) this.f12703Z;
            G5.o oVar5 = (G5.o) this.f12702Y;
            cVar = (X5.a) this.f12701X;
            J7.b(obj);
            r12 = ref$ObjectRef3;
            oVar = oVar5;
        } else {
            J7.b(obj);
            cVar = new X5.c();
            ?? obj5 = new Object();
            Object obj6 = new Object();
            this.f12701X = cVar;
            this.f12702Y = obj5;
            this.f12703Z = obj6;
            this.f12704a0 = obj6;
            this.f12707d0 = 1;
            obj = D.f(d6, true, this);
            if (obj != enumC1877a) {
                r9 = obj6;
                r12 = obj6;
                oVar = obj5;
            }
            return enumC1877a;
        }
        r12.f11428H = ((C1646d) obj).f12671b;
        C1654l c1654l2 = new C1654l(cVar, oVar, r9, d6);
        List list = (List) yVar.f3286M;
        oVar3 = oVar;
        if (list != null) {
            it = list.iterator();
            aVar = cVar;
            oVar2 = oVar;
            ref$ObjectRef = r9;
            c1654l = c1654l2;
            while (it.hasNext()) {
            }
            r9 = ref$ObjectRef;
            oVar3 = oVar2;
            cVar = aVar;
        }
        yVar.f3286M = null;
        this.f12701X = oVar3;
        this.f12702Y = r9;
        this.f12703Z = cVar;
        this.f12704a0 = null;
        this.f12705b0 = null;
        this.f12707d0 = 3;
        cVar2 = (X5.c) cVar;
        if (cVar2.c(this) != enumC1877a) {
        }
        return enumC1877a;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return new C1655m(this.f12708e0, this.f12709f0, (v5.e) obj).h(C1686n.f12852a);
    }
}
