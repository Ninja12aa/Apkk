package c0;

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import x7.C1502k;
import z7.InterfaceC1572f;

/* renamed from: c0.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0502l extends B7.i implements I7.l {

    /* renamed from: a, reason: collision with root package name */
    public Object f9654a;

    /* renamed from: b, reason: collision with root package name */
    public Serializable f9655b;

    /* renamed from: c, reason: collision with root package name */
    public Object f9656c;

    /* renamed from: d, reason: collision with root package name */
    public Object f9657d;

    /* renamed from: e, reason: collision with root package name */
    public Iterator f9658e;

    /* renamed from: f, reason: collision with root package name */
    public int f9659f;

    /* renamed from: t, reason: collision with root package name */
    public int f9660t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ C0468N f9661u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ J5.B f9662v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0502l(C0468N c0468n, J5.B b9, InterfaceC1572f interfaceC1572f) {
        super(1, interfaceC1572f);
        this.f9661u = c0468n;
        this.f9662v = b9;
    }

    @Override // B7.a
    public final InterfaceC1572f create(InterfaceC1572f interfaceC1572f) {
        return new C0502l(this.f9661u, this.f9662v, interfaceC1572f);
    }

    @Override // I7.l
    public final Object invoke(Object obj) {
        return ((C0502l) create((InterfaceC1572f) obj)).invokeSuspend(C1502k.f17666a);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00db  */
    @Override // B7.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Z7.a dVar;
        kotlin.jvm.internal.p pVar;
        kotlin.jvm.internal.r rVar;
        kotlin.jvm.internal.r rVar2;
        Iterator it;
        Z7.a aVar;
        kotlin.jvm.internal.p pVar2;
        kotlin.jvm.internal.r rVar3;
        C0500k c0500k;
        Z7.d dVar2;
        kotlin.jvm.internal.r rVar4;
        kotlin.jvm.internal.p pVar3;
        Object obj2;
        Object obj3;
        Integer a2;
        int i9;
        A7.a aVar2 = A7.a.f168a;
        int i10 = this.f9660t;
        J5.B b9 = this.f9662v;
        C0468N c0468n = this.f9661u;
        if (i10 == 0) {
            p8.a.B(obj);
            dVar = new Z7.d();
            pVar = new kotlin.jvm.internal.p();
            rVar = new kotlin.jvm.internal.r();
            this.f9654a = dVar;
            this.f9655b = pVar;
            this.f9656c = rVar;
            this.f9657d = rVar;
            this.f9660t = 1;
            obj = C0468N.f(c0468n, true, this);
            if (obj != aVar2) {
                rVar2 = rVar;
            }
            return aVar2;
        }
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i9 = this.f9659f;
                    obj3 = this.f9654a;
                    p8.a.B(obj);
                    return new C0484c(obj3, i9, ((Number) obj).intValue());
                }
                Object obj4 = (Z7.a) this.f9656c;
                rVar4 = (kotlin.jvm.internal.r) this.f9655b;
                pVar3 = (kotlin.jvm.internal.p) this.f9654a;
                p8.a.B(obj);
                obj2 = obj4;
                try {
                    pVar3.f13728a = true;
                    ((Z7.d) obj2).e(null);
                    obj3 = rVar4.f13730a;
                    int hashCode = obj3 == null ? obj3.hashCode() : 0;
                    C0493g0 g2 = c0468n.g();
                    this.f9654a = obj3;
                    this.f9655b = null;
                    this.f9656c = null;
                    this.f9659f = hashCode;
                    this.f9660t = 4;
                    a2 = g2.a();
                    if (a2 != aVar2) {
                        i9 = hashCode;
                        obj = a2;
                        return new C0484c(obj3, i9, ((Number) obj).intValue());
                    }
                    return aVar2;
                } catch (Throwable th) {
                    ((Z7.d) obj2).e(null);
                    throw th;
                }
            }
            it = this.f9658e;
            c0500k = (C0500k) this.f9657d;
            rVar3 = (kotlin.jvm.internal.r) this.f9656c;
            pVar2 = (kotlin.jvm.internal.p) this.f9655b;
            aVar = (Z7.a) this.f9654a;
            p8.a.B(obj);
            while (it.hasNext()) {
                I7.p pVar4 = (I7.p) it.next();
                this.f9654a = aVar;
                this.f9655b = pVar2;
                this.f9656c = rVar3;
                this.f9657d = c0500k;
                this.f9658e = it;
                this.f9660t = 2;
                if (pVar4.invoke(c0500k, this) == aVar2) {
                    break;
                }
            }
            rVar2 = rVar3;
            pVar = pVar2;
            dVar = aVar;
            b9.f3832d = null;
            this.f9654a = pVar;
            this.f9655b = rVar2;
            this.f9656c = dVar;
            this.f9657d = null;
            this.f9658e = null;
            this.f9660t = 3;
            dVar2 = (Z7.d) dVar;
            if (dVar2.c(this) != aVar2) {
                rVar4 = rVar2;
                pVar3 = pVar;
                obj2 = dVar2;
                pVar3.f13728a = true;
                ((Z7.d) obj2).e(null);
                obj3 = rVar4.f13730a;
                if (obj3 == null) {
                }
                C0493g0 g22 = c0468n.g();
                this.f9654a = obj3;
                this.f9655b = null;
                this.f9656c = null;
                this.f9659f = hashCode;
                this.f9660t = 4;
                a2 = g22.a();
                if (a2 != aVar2) {
                }
            }
            return aVar2;
        }
        rVar = (kotlin.jvm.internal.r) this.f9657d;
        rVar2 = (kotlin.jvm.internal.r) this.f9656c;
        pVar = (kotlin.jvm.internal.p) this.f9655b;
        dVar = (Z7.a) this.f9654a;
        p8.a.B(obj);
        rVar.f13730a = ((C0484c) obj).f9602b;
        C0500k c0500k2 = new C0500k(dVar, pVar, rVar2, c0468n);
        List list = (List) b9.f3832d;
        if (list != null) {
            it = list.iterator();
            aVar = dVar;
            pVar2 = pVar;
            rVar3 = rVar2;
            c0500k = c0500k2;
            while (it.hasNext()) {
            }
            rVar2 = rVar3;
            pVar = pVar2;
            dVar = aVar;
        }
        b9.f3832d = null;
        this.f9654a = pVar;
        this.f9655b = rVar2;
        this.f9656c = dVar;
        this.f9657d = null;
        this.f9658e = null;
        this.f9660t = 3;
        dVar2 = (Z7.d) dVar;
        if (dVar2.c(this) != aVar2) {
        }
        return aVar2;
    }
}
