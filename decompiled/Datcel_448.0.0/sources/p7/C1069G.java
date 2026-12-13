package p7;

import android.content.Context;
import f0.C0714d;
import f0.C0718h;
import x7.C1502k;
import z7.InterfaceC1572f;

/* renamed from: p7.G, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1069G extends B7.i implements I7.p {

    /* renamed from: a, reason: collision with root package name */
    public int f14998a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f14999b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1071I f15000c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f15001d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1069G(String str, C1071I c1071i, long j9, InterfaceC1572f interfaceC1572f) {
        super(2, interfaceC1572f);
        this.f14999b = str;
        this.f15000c = c1071i;
        this.f15001d = j9;
    }

    @Override // B7.a
    public final InterfaceC1572f create(Object obj, InterfaceC1572f interfaceC1572f) {
        return new C1069G(this.f14999b, this.f15000c, this.f15001d, interfaceC1572f);
    }

    @Override // I7.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C1069G) create((Q7.C) obj, (InterfaceC1572f) obj2)).invokeSuspend(C1502k.f17666a);
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        A7.a aVar = A7.a.f168a;
        int i9 = this.f14998a;
        if (i9 == 0) {
            p8.a.B(obj);
            C0714d c0714d = new C0714d(this.f14999b);
            Context context = this.f15000c.f15006a;
            if (context == null) {
                kotlin.jvm.internal.k.k("context");
                throw null;
            }
            androidx.lifecycle.G a2 = AbstractC1072J.a(context);
            C1068F c1068f = new C1068F(c0714d, this.f15001d, null);
            this.f14998a = 1;
            if (a2.c(new C0718h(c1068f, null), this) == aVar) {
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
