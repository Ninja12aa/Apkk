package p7;

import android.content.Context;
import f0.C0714d;
import f0.C0718h;
import x7.C1502k;
import z7.InterfaceC1572f;

/* renamed from: p7.D, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1066D extends B7.i implements I7.p {

    /* renamed from: a, reason: collision with root package name */
    public int f14987a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f14988b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1071I f14989c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ double f14990d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1066D(String str, C1071I c1071i, double d4, InterfaceC1572f interfaceC1572f) {
        super(2, interfaceC1572f);
        this.f14988b = str;
        this.f14989c = c1071i;
        this.f14990d = d4;
    }

    @Override // B7.a
    public final InterfaceC1572f create(Object obj, InterfaceC1572f interfaceC1572f) {
        return new C1066D(this.f14988b, this.f14989c, this.f14990d, interfaceC1572f);
    }

    @Override // I7.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C1066D) create((Q7.C) obj, (InterfaceC1572f) obj2)).invokeSuspend(C1502k.f17666a);
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        A7.a aVar = A7.a.f168a;
        int i9 = this.f14987a;
        if (i9 == 0) {
            p8.a.B(obj);
            C0714d c0714d = new C0714d(this.f14988b);
            Context context = this.f14989c.f15006a;
            if (context == null) {
                kotlin.jvm.internal.k.k("context");
                throw null;
            }
            androidx.lifecycle.G a2 = AbstractC1072J.a(context);
            C1065C c1065c = new C1065C(c0714d, this.f14990d, null);
            this.f14987a = 1;
            if (a2.c(new C0718h(c1065c, null), this) == aVar) {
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
