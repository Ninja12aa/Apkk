package b2;

import I7.p;
import S7.r;
import android.app.Activity;
import c2.InterfaceC0519a;
import x7.C1502k;
import z7.InterfaceC1572f;

/* renamed from: b2.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0431j extends B7.i implements p {

    /* renamed from: a, reason: collision with root package name */
    public int f9384a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f9385b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0423b f9386c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f9387d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0431j(C0423b c0423b, Activity activity, InterfaceC1572f interfaceC1572f) {
        super(2, interfaceC1572f);
        this.f9386c = c0423b;
        this.f9387d = activity;
    }

    @Override // B7.a
    public final InterfaceC1572f create(Object obj, InterfaceC1572f interfaceC1572f) {
        C0431j c0431j = new C0431j(this.f9386c, this.f9387d, interfaceC1572f);
        c0431j.f9385b = obj;
        return c0431j;
    }

    @Override // I7.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0431j) create((r) obj, (InterfaceC1572f) obj2)).invokeSuspend(C1502k.f17666a);
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        A7.a aVar = A7.a.f168a;
        int i9 = this.f9384a;
        if (i9 == 0) {
            p8.a.B(obj);
            r rVar = (r) this.f9385b;
            O6.r rVar2 = new O6.r(rVar, 1);
            C0423b c0423b = this.f9386c;
            ((InterfaceC0519a) c0423b.f9368b).b(this.f9387d, new L1.b(0), rVar2);
            C0430i c0430i = new C0430i(0, c0423b, rVar2);
            this.f9384a = 1;
            if (S7.j.b(rVar, c0430i, this) == aVar) {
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
