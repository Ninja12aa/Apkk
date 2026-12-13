package p7;

import x7.C1502k;
import z7.InterfaceC1572f;

/* renamed from: p7.B, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1064B extends B7.i implements I7.p {

    /* renamed from: a, reason: collision with root package name */
    public int f14980a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1071I f14981b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f14982c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f14983d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1064B(C1071I c1071i, String str, String str2, InterfaceC1572f interfaceC1572f) {
        super(2, interfaceC1572f);
        this.f14981b = c1071i;
        this.f14982c = str;
        this.f14983d = str2;
    }

    @Override // B7.a
    public final InterfaceC1572f create(Object obj, InterfaceC1572f interfaceC1572f) {
        return new C1064B(this.f14981b, this.f14982c, this.f14983d, interfaceC1572f);
    }

    @Override // I7.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C1064B) create((Q7.C) obj, (InterfaceC1572f) obj2)).invokeSuspend(C1502k.f17666a);
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        A7.a aVar = A7.a.f168a;
        int i9 = this.f14980a;
        if (i9 == 0) {
            p8.a.B(obj);
            this.f14980a = 1;
            if (C1071I.p(this.f14981b, this.f14982c, this.f14983d, this) == aVar) {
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
