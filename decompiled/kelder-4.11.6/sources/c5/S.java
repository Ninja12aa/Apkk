package c5;

import X2.AbstractC0323t;
import com.google.firebase.sessions.api.FirebaseSessionsDependencies;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* loaded from: classes.dex */
public final class S extends K4.h implements R4.p {

    /* renamed from: S, reason: collision with root package name */
    public /* synthetic */ Object f6580S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ com.google.firebase.sessions.api.a f6581T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S(com.google.firebase.sessions.api.a aVar, I4.f fVar) {
        super(2, fVar);
        this.f6581T = aVar;
    }

    @Override // K4.a
    public final I4.f create(Object obj, I4.f fVar) {
        S s6 = new S(this.f6581T, fVar);
        s6.f6580S = obj;
        return s6;
    }

    @Override // R4.p
    public final Object invoke(Object obj, Object obj2) {
        return ((S) create((InterfaceC0765t) obj, (I4.f) obj2)).invokeSuspend(F4.p.f1660a);
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i5;
        F4.p registeredSubscribers$lambda$2$lambda$1;
        J4.a aVar = J4.a.f2168S;
        AbstractC0323t.b(obj);
        I4.k d4 = ((InterfaceC0765t) this.f6580S).d();
        com.google.firebase.sessions.api.a aVar2 = this.f6581T;
        try {
            l0 l0Var = new l0();
            U u3 = (U) d4.f(C0764s.f6636T);
            if (u3 == null) {
                throw new IllegalStateException(("Current context doesn't contain Job in it: " + d4).toString());
            }
            l0Var.f6621X = AbstractC0767v.j(u3, true, l0Var);
            try {
                do {
                    atomicIntegerFieldUpdater = l0.f6619Y;
                    i5 = atomicIntegerFieldUpdater.get(l0Var);
                    if (i5 != 0) {
                        if (i5 != 2 && i5 != 3) {
                            l0.m(i5);
                            throw null;
                        }
                    }
                    registeredSubscribers$lambda$2$lambda$1 = FirebaseSessionsDependencies.getRegisteredSubscribers$lambda$2$lambda$1(aVar2.f8231S);
                    return registeredSubscribers$lambda$2$lambda$1;
                } while (!atomicIntegerFieldUpdater.compareAndSet(l0Var, i5, 0));
                registeredSubscribers$lambda$2$lambda$1 = FirebaseSessionsDependencies.getRegisteredSubscribers$lambda$2$lambda$1(aVar2.f8231S);
                return registeredSubscribers$lambda$2$lambda$1;
            } finally {
                l0Var.l();
            }
        } catch (InterruptedException e6) {
            throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e6);
        }
    }
}
