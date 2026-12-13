package c0;

import java.io.Serializable;
import x7.C1502k;
import z7.InterfaceC1572f;

/* renamed from: c0.F, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0460F extends B7.i implements I7.l {

    /* renamed from: a, reason: collision with root package name */
    public Serializable f9511a;

    /* renamed from: b, reason: collision with root package name */
    public int f9512b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.r f9513c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0468N f9514d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.q f9515e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0460F(kotlin.jvm.internal.r rVar, C0468N c0468n, kotlin.jvm.internal.q qVar, InterfaceC1572f interfaceC1572f) {
        super(1, interfaceC1572f);
        this.f9513c = rVar;
        this.f9514d = c0468n;
        this.f9515e = qVar;
    }

    @Override // B7.a
    public final InterfaceC1572f create(InterfaceC1572f interfaceC1572f) {
        return new C0460F(this.f9513c, this.f9514d, this.f9515e, interfaceC1572f);
    }

    @Override // I7.l
    public final Object invoke(Object obj) {
        return ((C0460F) create((InterfaceC1572f) obj)).invokeSuspend(C1502k.f17666a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x006a, code lost:
    
        if (r9 != r0) goto L30;
     */
    @Override // B7.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        kotlin.jvm.internal.r rVar;
        kotlin.jvm.internal.q qVar;
        A7.a aVar = A7.a.f168a;
        int i9 = this.f9512b;
        kotlin.jvm.internal.q qVar2 = this.f9515e;
        kotlin.jvm.internal.r rVar2 = this.f9513c;
        C0468N c0468n = this.f9514d;
        try {
        } catch (C0482b unused) {
            Object obj2 = rVar2.f13730a;
            this.f9511a = qVar2;
            this.f9512b = 3;
            obj = c0468n.j(obj2, true, this);
        }
        if (i9 == 0) {
            p8.a.B(obj);
            this.f9511a = rVar2;
            this.f9512b = 1;
            obj = c0468n.i(this);
            if (obj == aVar) {
                return aVar;
            }
            rVar = rVar2;
        } else {
            if (i9 != 1) {
                if (i9 == 2) {
                    qVar = (kotlin.jvm.internal.q) this.f9511a;
                    p8.a.B(obj);
                    qVar.f13729a = ((Number) obj).intValue();
                    return C1502k.f17666a;
                }
                if (i9 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                qVar2 = (kotlin.jvm.internal.q) this.f9511a;
                p8.a.B(obj);
                qVar2.f13729a = ((Number) obj).intValue();
                return C1502k.f17666a;
            }
            rVar = (kotlin.jvm.internal.r) this.f9511a;
            p8.a.B(obj);
        }
        rVar.f13730a = obj;
        C0493g0 g2 = c0468n.g();
        this.f9511a = qVar2;
        this.f9512b = 2;
        obj = g2.a();
        if (obj == aVar) {
            return aVar;
        }
        qVar = qVar2;
        qVar.f13729a = ((Number) obj).intValue();
        return C1502k.f17666a;
    }
}
