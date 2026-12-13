package p7;

import android.content.Context;
import c0.InterfaceC0494h;
import f0.C0714d;
import x7.C1502k;
import z7.InterfaceC1572f;

/* renamed from: p7.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1091o extends B7.i implements I7.p {

    /* renamed from: a, reason: collision with root package name */
    public kotlin.jvm.internal.r f15053a;

    /* renamed from: b, reason: collision with root package name */
    public int f15054b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f15055c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1071I f15056d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.r f15057e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1091o(String str, C1071I c1071i, kotlin.jvm.internal.r rVar, InterfaceC1572f interfaceC1572f) {
        super(2, interfaceC1572f);
        this.f15055c = str;
        this.f15056d = c1071i;
        this.f15057e = rVar;
    }

    @Override // B7.a
    public final InterfaceC1572f create(Object obj, InterfaceC1572f interfaceC1572f) {
        return new C1091o(this.f15055c, this.f15056d, this.f15057e, interfaceC1572f);
    }

    @Override // I7.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C1091o) create((Q7.C) obj, (InterfaceC1572f) obj2)).invokeSuspend(C1502k.f17666a);
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        kotlin.jvm.internal.r rVar;
        A7.a aVar = A7.a.f168a;
        int i9 = this.f15054b;
        if (i9 == 0) {
            p8.a.B(obj);
            C0714d c0714d = new C0714d(this.f15055c);
            Context context = this.f15056d.f15006a;
            if (context == null) {
                kotlin.jvm.internal.k.k("context");
                throw null;
            }
            C1090n c1090n = new C1090n(((InterfaceC0494h) AbstractC1072J.a(context).f9048b).getData(), c0714d, 0);
            kotlin.jvm.internal.r rVar2 = this.f15057e;
            this.f15053a = rVar2;
            this.f15054b = 1;
            Object c3 = T7.t.c(c1090n, this);
            if (c3 == aVar) {
                return aVar;
            }
            rVar = rVar2;
            obj = c3;
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            rVar = this.f15053a;
            p8.a.B(obj);
        }
        rVar.f13730a = obj;
        return C1502k.f17666a;
    }
}
