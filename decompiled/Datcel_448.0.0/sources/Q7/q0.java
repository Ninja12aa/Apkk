package Q7;

import x7.C1502k;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
public final class q0 extends B7.h implements I7.p {

    /* renamed from: b, reason: collision with root package name */
    public v0 f5600b;

    /* renamed from: c, reason: collision with root package name */
    public V7.k f5601c;

    /* renamed from: d, reason: collision with root package name */
    public int f5602d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f5603e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u0 f5604f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(u0 u0Var, InterfaceC1572f interfaceC1572f) {
        super(interfaceC1572f);
        this.f5604f = u0Var;
    }

    @Override // B7.a
    public final InterfaceC1572f create(Object obj, InterfaceC1572f interfaceC1572f) {
        q0 q0Var = new q0(this.f5604f, interfaceC1572f);
        q0Var.f5603e = obj;
        return q0Var;
    }

    @Override // I7.p
    public final Object invoke(Object obj, Object obj2) {
        return ((q0) create((O7.f) obj, (InterfaceC1572f) obj2)).invokeSuspend(C1502k.f17666a);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0060  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0062 -> B:6:0x0077). Please report as a decompilation issue!!! */
    @Override // B7.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        v0 d4;
        v0 v0Var;
        V7.k kVar;
        O7.f fVar;
        A7.a aVar = A7.a.f168a;
        int i9 = this.f5602d;
        if (i9 == 0) {
            p8.a.B(obj);
            O7.f fVar2 = (O7.f) this.f5603e;
            Object w9 = this.f5604f.w();
            if (w9 instanceof C0238q) {
                r rVar = ((C0238q) w9).f5599e;
                this.f5602d = 1;
                fVar2.b(rVar, this);
                return aVar;
            }
            if ((w9 instanceof InterfaceC0216b0) && (d4 = ((InterfaceC0216b0) w9).d()) != null) {
                Object g2 = d4.g();
                kotlin.jvm.internal.k.d(g2, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
                V7.k kVar2 = (V7.k) g2;
                v0Var = d4;
                kVar = kVar2;
                fVar = fVar2;
                if (!kVar.equals(v0Var)) {
                }
            }
        } else if (i9 == 1) {
            p8.a.B(obj);
        } else {
            if (i9 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kVar = this.f5601c;
            v0Var = this.f5600b;
            fVar = (O7.f) this.f5603e;
            p8.a.B(obj);
            kVar = kVar.h();
            if (!kVar.equals(v0Var)) {
                if (kVar instanceof C0238q) {
                    this.f5603e = fVar;
                    this.f5600b = v0Var;
                    this.f5601c = kVar;
                    this.f5602d = 2;
                    fVar.b(((C0238q) kVar).f5599e, this);
                    A7.a aVar2 = A7.a.f168a;
                    return aVar;
                }
                kVar = kVar.h();
                if (!kVar.equals(v0Var)) {
                }
            }
        }
        return C1502k.f17666a;
    }
}
