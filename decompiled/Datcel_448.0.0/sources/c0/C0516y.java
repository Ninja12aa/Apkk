package c0;

import Q7.C0240t;
import x7.C1502k;
import z7.InterfaceC1572f;

/* renamed from: c0.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0516y extends B7.i implements I7.p {

    /* renamed from: a, reason: collision with root package name */
    public int f9702a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0468N f9703b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0516y(C0468N c0468n, InterfaceC1572f interfaceC1572f) {
        super(2, interfaceC1572f);
        this.f9703b = c0468n;
    }

    @Override // B7.a
    public final InterfaceC1572f create(Object obj, InterfaceC1572f interfaceC1572f) {
        return new C0516y(this.f9703b, interfaceC1572f);
    }

    @Override // I7.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0516y) create((Q7.C) obj, (InterfaceC1572f) obj2)).invokeSuspend(C1502k.f17666a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0033, code lost:
    
        if (r9 == r0) goto L23;
     */
    @Override // B7.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        A7.a aVar = A7.a.f168a;
        int i9 = this.f9702a;
        C1502k c1502k = C1502k.f17666a;
        C0468N c0468n = this.f9703b;
        if (i9 == 0) {
            p8.a.B(obj);
            this.f9702a = 1;
            Object i10 = ((C0240t) c0468n.f9552v.f3831c).i(this);
            if (i10 != aVar) {
                i10 = c1502k;
            }
        } else {
            if (i9 != 1) {
                if (i9 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p8.a.B(obj);
                return c1502k;
            }
            p8.a.B(obj);
        }
        T7.d dVar = c0468n.g().f9633c;
        S7.a aVar2 = S7.a.f6303b;
        T7.d a2 = dVar instanceof U7.i ? U7.k.a((U7.i) dVar, null, 0, aVar2, 1) : new U7.g(dVar, z7.l.f18074a, 0, aVar2);
        T7.o oVar = new T7.o(c0468n, 2);
        this.f9702a = 2;
        return a2.E(oVar, this) == aVar ? aVar : c1502k;
    }
}
