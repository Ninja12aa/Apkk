package c0;

import x7.C1502k;
import z7.InterfaceC1572f;

/* renamed from: c0.H, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0462H extends B7.i implements I7.p {

    /* renamed from: a, reason: collision with root package name */
    public int f9518a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B7.i f9519b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0484c f9520c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0462H(I7.p pVar, C0484c c0484c, InterfaceC1572f interfaceC1572f) {
        super(2, interfaceC1572f);
        this.f9519b = (B7.i) pVar;
        this.f9520c = c0484c;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [B7.i, I7.p] */
    @Override // B7.a
    public final InterfaceC1572f create(Object obj, InterfaceC1572f interfaceC1572f) {
        return new C0462H(this.f9519b, this.f9520c, interfaceC1572f);
    }

    @Override // I7.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0462H) create((Q7.C) obj, (InterfaceC1572f) obj2)).invokeSuspend(C1502k.f17666a);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [B7.i, I7.p] */
    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        A7.a aVar = A7.a.f168a;
        int i9 = this.f9518a;
        if (i9 != 0) {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p8.a.B(obj);
            return obj;
        }
        p8.a.B(obj);
        Object obj2 = this.f9520c.f9602b;
        this.f9518a = 1;
        Object invoke = this.f9519b.invoke(obj2, this);
        return invoke == aVar ? aVar : invoke;
    }
}
