package c0;

import java.util.concurrent.atomic.AtomicInteger;
import x7.C1502k;
import z7.InterfaceC1572f;

/* renamed from: c0.M, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0467M extends B7.i implements I7.p {

    /* renamed from: a, reason: collision with root package name */
    public kotlin.jvm.internal.q f9537a;

    /* renamed from: b, reason: collision with root package name */
    public int f9538b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f9539c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.q f9540d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0468N f9541e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f9542f;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ boolean f9543t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0467M(kotlin.jvm.internal.q qVar, C0468N c0468n, Object obj, boolean z8, InterfaceC1572f interfaceC1572f) {
        super(2, interfaceC1572f);
        this.f9540d = qVar;
        this.f9541e = c0468n;
        this.f9542f = obj;
        this.f9543t = z8;
    }

    @Override // B7.a
    public final InterfaceC1572f create(Object obj, InterfaceC1572f interfaceC1572f) {
        C0467M c0467m = new C0467M(this.f9540d, this.f9541e, this.f9542f, this.f9543t, interfaceC1572f);
        c0467m.f9539c = obj;
        return c0467m;
    }

    @Override // I7.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0467M) create((C0477X) obj, (InterfaceC1572f) obj2)).invokeSuspend(C1502k.f17666a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0062, code lost:
    
        if (r6.b(r3, r7) == r0) goto L16;
     */
    @Override // B7.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C0477X c0477x;
        kotlin.jvm.internal.q qVar;
        A7.a aVar = A7.a.f168a;
        int i9 = this.f9538b;
        kotlin.jvm.internal.q qVar2 = this.f9540d;
        Object obj2 = this.f9542f;
        C0468N c0468n = this.f9541e;
        if (i9 == 0) {
            p8.a.B(obj);
            C0477X c0477x2 = (C0477X) this.f9539c;
            C0493g0 g2 = c0468n.g();
            this.f9539c = c0477x2;
            this.f9537a = qVar2;
            this.f9538b = 1;
            Integer num = new Integer(((AtomicInteger) g2.f9632b.f9048b).incrementAndGet());
            if (num != aVar) {
                c0477x = c0477x2;
                obj = num;
                qVar = qVar2;
            }
            return aVar;
        }
        if (i9 != 1) {
            if (i9 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p8.a.B(obj);
            if (this.f9543t) {
                c0468n.f9551u.A(new C0484c(obj2, obj2 != null ? obj2.hashCode() : 0, qVar2.f13729a));
            }
            return C1502k.f17666a;
        }
        qVar = this.f9537a;
        c0477x = (C0477X) this.f9539c;
        p8.a.B(obj);
        qVar.f13729a = ((Number) obj).intValue();
        this.f9539c = null;
        this.f9537a = null;
        this.f9538b = 2;
    }
}
