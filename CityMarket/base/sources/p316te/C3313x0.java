package p316te;

import Be.f;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.internal.C2986p;
import p203md.n;
import p316te.C3311w0.d;

/* JADX INFO: renamed from: te.x0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
public final /* synthetic */ class C3313x0 extends C2986p implements n<C3311w0, f<?>, Object, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3313x0 f36368a = new C3313x0();

    public C3313x0() {
        super(3, C3311w0.class, "onAwaitInternalRegFunc", "onAwaitInternalRegFunc(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
    }

    @Override // p203md.n
    public final Unit a(C3311w0 c3311w0, f<?> fVar, Object obj) {
        Object objA;
        C3311w0 c3311w1 = c3311w0;
        f<?> fVar2 = fVar;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C3311w0.f36352a;
        c3311w1.getClass();
        do {
            objA = C3311w0.f36352a.get(c3311w1);
            if (!(objA instanceof InterfaceC3292m0)) {
                if (!(objA instanceof C3308v)) {
                    objA = C3317z0.a(objA);
                }
                fVar2.e(objA);
            }
            return Unit.f31176a;
        } while (c3311w1.j0(objA) < 0);
        fVar2.d(J.f(c3311w1, true, c3311w1.new d(fVar2)));
        return Unit.f31176a;
    }
}
