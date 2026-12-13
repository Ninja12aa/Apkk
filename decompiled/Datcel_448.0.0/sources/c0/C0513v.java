package c0;

import x7.C1502k;
import z7.InterfaceC1572f;

/* renamed from: c0.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0513v extends B7.i implements I7.l {

    /* renamed from: a, reason: collision with root package name */
    public int f9689a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0460F f9690b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0513v(C0460F c0460f, InterfaceC1572f interfaceC1572f) {
        super(1, interfaceC1572f);
        this.f9690b = c0460f;
    }

    @Override // B7.a
    public final InterfaceC1572f create(InterfaceC1572f interfaceC1572f) {
        return new C0513v(this.f9690b, interfaceC1572f);
    }

    @Override // I7.l
    public final Object invoke(Object obj) {
        return ((C0513v) create((InterfaceC1572f) obj)).invokeSuspend(C1502k.f17666a);
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        A7.a aVar = A7.a.f168a;
        int i9 = this.f9689a;
        if (i9 != 0) {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p8.a.B(obj);
            return obj;
        }
        p8.a.B(obj);
        this.f9689a = 1;
        Object invoke = this.f9690b.invoke(this);
        return invoke == aVar ? aVar : invoke;
    }
}
