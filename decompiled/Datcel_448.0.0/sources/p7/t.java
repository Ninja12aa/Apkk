package p7;

import java.util.List;
import x7.C1502k;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
public final class t extends B7.i implements I7.p {

    /* renamed from: a, reason: collision with root package name */
    public int f15074a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1071I f15075b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f15076c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(C1071I c1071i, List list, InterfaceC1572f interfaceC1572f) {
        super(2, interfaceC1572f);
        this.f15075b = c1071i;
        this.f15076c = list;
    }

    @Override // B7.a
    public final InterfaceC1572f create(Object obj, InterfaceC1572f interfaceC1572f) {
        return new t(this.f15075b, this.f15076c, interfaceC1572f);
    }

    @Override // I7.p
    public final Object invoke(Object obj, Object obj2) {
        return ((t) create((Q7.C) obj, (InterfaceC1572f) obj2)).invokeSuspend(C1502k.f17666a);
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        A7.a aVar = A7.a.f168a;
        int i9 = this.f15074a;
        if (i9 != 0) {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p8.a.B(obj);
            return obj;
        }
        p8.a.B(obj);
        this.f15074a = 1;
        Object q4 = C1071I.q(this.f15075b, this.f15076c, this);
        return q4 == aVar ? aVar : q4;
    }
}
