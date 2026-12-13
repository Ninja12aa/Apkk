package p7;

import android.content.Context;
import c0.InterfaceC0494h;
import f0.C0714d;
import o0.C1022c;
import x7.C1502k;
import z7.InterfaceC1572f;

/* renamed from: p7.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1093q extends B7.i implements I7.p {

    /* renamed from: a, reason: collision with root package name */
    public kotlin.jvm.internal.r f15061a;

    /* renamed from: b, reason: collision with root package name */
    public int f15062b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f15063c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1071I f15064d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.r f15065e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1093q(String str, C1071I c1071i, kotlin.jvm.internal.r rVar, InterfaceC1572f interfaceC1572f) {
        super(2, interfaceC1572f);
        this.f15063c = str;
        this.f15064d = c1071i;
        this.f15065e = rVar;
    }

    @Override // B7.a
    public final InterfaceC1572f create(Object obj, InterfaceC1572f interfaceC1572f) {
        return new C1093q(this.f15063c, this.f15064d, this.f15065e, interfaceC1572f);
    }

    @Override // I7.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C1093q) create((Q7.C) obj, (InterfaceC1572f) obj2)).invokeSuspend(C1502k.f17666a);
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        kotlin.jvm.internal.r rVar;
        A7.a aVar = A7.a.f168a;
        int i9 = this.f15062b;
        if (i9 == 0) {
            p8.a.B(obj);
            C0714d c0714d = new C0714d(this.f15063c);
            C1071I c1071i = this.f15064d;
            Context context = c1071i.f15006a;
            if (context == null) {
                kotlin.jvm.internal.k.k("context");
                throw null;
            }
            C1022c c1022c = new C1022c(((InterfaceC0494h) AbstractC1072J.a(context).f9048b).getData(), c0714d, c1071i);
            kotlin.jvm.internal.r rVar2 = this.f15065e;
            this.f15061a = rVar2;
            this.f15062b = 1;
            Object c3 = T7.t.c(c1022c, this);
            if (c3 == aVar) {
                return aVar;
            }
            rVar = rVar2;
            obj = c3;
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            rVar = this.f15061a;
            p8.a.B(obj);
        }
        rVar.f13730a = obj;
        return C1502k.f17666a;
    }
}
