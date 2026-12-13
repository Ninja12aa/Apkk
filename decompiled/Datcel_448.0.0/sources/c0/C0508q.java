package c0;

import x7.C1502k;
import z7.InterfaceC1572f;

/* renamed from: c0.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0508q extends B7.i implements I7.q {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9672a = 1;

    /* renamed from: b, reason: collision with root package name */
    public int f9673b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f9674c;

    public /* synthetic */ C0508q(int i9, InterfaceC1572f interfaceC1572f) {
        super(i9, interfaceC1572f);
    }

    public final Object b(Object obj, Object obj2, B7.c cVar) {
        switch (this.f9672a) {
            case 0:
                return new C0508q((C0468N) this.f9674c, cVar).invokeSuspend(C1502k.f17666a);
            default:
                ((Boolean) obj2).getClass();
                C0508q c0508q = new C0508q(3, cVar);
                c0508q.f9674c = (C0470P) obj;
                return c0508q.invokeSuspend(C1502k.f17666a);
        }
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f9672a) {
            case 0:
                A7.a aVar = A7.a.f168a;
                int i9 = this.f9673b;
                if (i9 == 0) {
                    p8.a.B(obj);
                    this.f9673b = 1;
                    if (C0468N.a((C0468N) this.f9674c, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p8.a.B(obj);
                }
                return C1502k.f17666a;
            default:
                A7.a aVar2 = A7.a.f168a;
                int i10 = this.f9673b;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p8.a.B(obj);
                    return obj;
                }
                p8.a.B(obj);
                C0470P c0470p = (C0470P) this.f9674c;
                this.f9673b = 1;
                c0470p.getClass();
                Object a2 = C0470P.a(c0470p, this);
                return a2 == aVar2 ? aVar2 : a2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0508q(C0468N c0468n, InterfaceC1572f interfaceC1572f) {
        super(3, interfaceC1572f);
        this.f9674c = c0468n;
    }
}
