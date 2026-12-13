package c0;

import java.util.List;
import x7.C1502k;
import z7.InterfaceC1572f;

/* renamed from: c0.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0486d extends B7.i implements I7.p {

    /* renamed from: a, reason: collision with root package name */
    public int f9607a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f9608b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f9609c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0486d(List list, InterfaceC1572f interfaceC1572f) {
        super(2, interfaceC1572f);
        this.f9609c = list;
    }

    @Override // B7.a
    public final InterfaceC1572f create(Object obj, InterfaceC1572f interfaceC1572f) {
        C0486d c0486d = new C0486d(this.f9609c, interfaceC1572f);
        c0486d.f9608b = obj;
        return c0486d;
    }

    @Override // I7.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0486d) create((C0500k) obj, (InterfaceC1572f) obj2)).invokeSuspend(C1502k.f17666a);
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        A7.a aVar = A7.a.f168a;
        int i9 = this.f9607a;
        if (i9 == 0) {
            p8.a.B(obj);
            C0500k c0500k = (C0500k) this.f9608b;
            this.f9607a = 1;
            if (u2.i.a(this.f9609c, c0500k, this) == aVar) {
                return aVar;
            }
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p8.a.B(obj);
        }
        return C1502k.f17666a;
    }
}
