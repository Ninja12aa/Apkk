package p7;

import android.content.Context;
import f0.C0718h;
import java.util.List;
import x7.C1502k;
import z7.InterfaceC1572f;

/* renamed from: p7.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1085i extends B7.i implements I7.p {

    /* renamed from: a, reason: collision with root package name */
    public int f15035a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1071I f15036b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f15037c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1085i(C1071I c1071i, List list, InterfaceC1572f interfaceC1572f) {
        super(2, interfaceC1572f);
        this.f15036b = c1071i;
        this.f15037c = list;
    }

    @Override // B7.a
    public final InterfaceC1572f create(Object obj, InterfaceC1572f interfaceC1572f) {
        return new C1085i(this.f15036b, this.f15037c, interfaceC1572f);
    }

    @Override // I7.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C1085i) create((Q7.C) obj, (InterfaceC1572f) obj2)).invokeSuspend(C1502k.f17666a);
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        A7.a aVar = A7.a.f168a;
        int i9 = this.f15035a;
        if (i9 != 0) {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p8.a.B(obj);
            return obj;
        }
        p8.a.B(obj);
        Context context = this.f15036b.f15006a;
        if (context == null) {
            kotlin.jvm.internal.k.k("context");
            throw null;
        }
        androidx.lifecycle.G a2 = AbstractC1072J.a(context);
        C1084h c1084h = new C1084h(this.f15037c, null);
        this.f15035a = 1;
        Object c3 = a2.c(new C0718h(c1084h, null), this);
        return c3 == aVar ? aVar : c3;
    }
}
