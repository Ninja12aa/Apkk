package c0;

import x7.C1502k;
import z7.InterfaceC1572f;

/* renamed from: c0.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0490f extends B7.i implements I7.l {

    /* renamed from: a, reason: collision with root package name */
    public int f9624a;

    @Override // B7.a
    public final InterfaceC1572f create(InterfaceC1572f interfaceC1572f) {
        return new C0490f(1, interfaceC1572f);
    }

    @Override // I7.l
    public final Object invoke(Object obj) {
        C0490f c0490f = (C0490f) create((InterfaceC1572f) obj);
        C1502k c1502k = C1502k.f17666a;
        c0490f.invokeSuspend(c1502k);
        return c1502k;
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        A7.a aVar = A7.a.f168a;
        int i9 = this.f9624a;
        if (i9 == 0) {
            p8.a.B(obj);
            this.f9624a = 1;
            throw null;
        }
        if (i9 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        p8.a.B(obj);
        return C1502k.f17666a;
    }
}
