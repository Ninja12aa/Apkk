package p7;

import x7.C1502k;
import z7.InterfaceC1572f;

/* renamed from: p7.E, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1067E extends B7.i implements I7.p {

    /* renamed from: a, reason: collision with root package name */
    public int f14991a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1071I f14992b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f14993c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f14994d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1067E(C1071I c1071i, String str, String str2, InterfaceC1572f interfaceC1572f) {
        super(2, interfaceC1572f);
        this.f14992b = c1071i;
        this.f14993c = str;
        this.f14994d = str2;
    }

    @Override // B7.a
    public final InterfaceC1572f create(Object obj, InterfaceC1572f interfaceC1572f) {
        return new C1067E(this.f14992b, this.f14993c, this.f14994d, interfaceC1572f);
    }

    @Override // I7.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C1067E) create((Q7.C) obj, (InterfaceC1572f) obj2)).invokeSuspend(C1502k.f17666a);
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        A7.a aVar = A7.a.f168a;
        int i9 = this.f14991a;
        if (i9 == 0) {
            p8.a.B(obj);
            this.f14991a = 1;
            if (C1071I.p(this.f14992b, this.f14993c, this.f14994d, this) == aVar) {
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
