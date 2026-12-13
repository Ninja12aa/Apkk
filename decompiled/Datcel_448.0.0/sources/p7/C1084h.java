package p7;

import f0.C0712b;
import f0.C0714d;
import java.util.List;
import x7.C1502k;
import z7.InterfaceC1572f;

/* renamed from: p7.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1084h extends B7.i implements I7.p {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f15033a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f15034b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1084h(List list, InterfaceC1572f interfaceC1572f) {
        super(2, interfaceC1572f);
        this.f15034b = list;
    }

    @Override // B7.a
    public final InterfaceC1572f create(Object obj, InterfaceC1572f interfaceC1572f) {
        C1084h c1084h = new C1084h(this.f15034b, interfaceC1572f);
        c1084h.f15033a = obj;
        return c1084h;
    }

    @Override // I7.p
    public final Object invoke(Object obj, Object obj2) {
        C1084h c1084h = (C1084h) create((C0712b) obj, (InterfaceC1572f) obj2);
        C1502k c1502k = C1502k.f17666a;
        c1084h.invokeSuspend(c1502k);
        return c1502k;
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        C0712b c0712b = (C0712b) this.f15033a;
        A7.a aVar = A7.a.f168a;
        p8.a.B(obj);
        List<String> list = this.f15034b;
        if (list != null) {
            for (String name : list) {
                kotlin.jvm.internal.k.f(name, "name");
                C0714d c0714d = new C0714d(name);
                c0712b.b();
                c0712b.f11916a.remove(c0714d);
            }
        } else {
            c0712b.b();
            c0712b.f11916a.clear();
        }
        return C1502k.f17666a;
    }
}
