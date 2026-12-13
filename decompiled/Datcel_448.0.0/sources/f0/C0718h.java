package f0;

import B7.i;
import I7.p;
import x7.C1502k;
import y7.s;
import z7.InterfaceC1572f;

/* renamed from: f0.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0718h extends i implements p {

    /* renamed from: a, reason: collision with root package name */
    public int f11924a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f11925b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f11926c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0718h(p pVar, InterfaceC1572f interfaceC1572f) {
        super(2, interfaceC1572f);
        this.f11926c = (i) pVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [B7.i, I7.p] */
    @Override // B7.a
    public final InterfaceC1572f create(Object obj, InterfaceC1572f interfaceC1572f) {
        C0718h c0718h = new C0718h(this.f11926c, interfaceC1572f);
        c0718h.f11925b = obj;
        return c0718h;
    }

    @Override // I7.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0718h) create((C0712b) obj, (InterfaceC1572f) obj2)).invokeSuspend(C1502k.f17666a);
    }

    /* JADX WARN: Type inference failed for: r5v5, types: [B7.i, I7.p] */
    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        A7.a aVar = A7.a.f168a;
        int i9 = this.f11924a;
        if (i9 != 0) {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C0712b c0712b = (C0712b) this.f11925b;
            p8.a.B(obj);
            return c0712b;
        }
        p8.a.B(obj);
        C0712b c0712b2 = new C0712b(s.J(((C0712b) this.f11925b).a()), false);
        this.f11925b = c0712b2;
        this.f11924a = 1;
        return this.f11926c.invoke(c0712b2, this) == aVar ? aVar : c0712b2;
    }
}
