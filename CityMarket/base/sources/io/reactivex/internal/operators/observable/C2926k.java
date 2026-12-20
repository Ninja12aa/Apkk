package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.util.NotificationLite;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableBlockingSubscribe.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2926k {
    private C2926k() {
        throw new IllegalStateException("No instances!");
    }

    public static void a(Fc.k kVar, Fc.q qVar) {
        Object objPoll;
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        Lc.h hVar = new Lc.h(linkedBlockingQueue);
        qVar.onSubscribe(hVar);
        kVar.subscribe(hVar);
        do {
            Gc.b bVar = hVar.get();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (bVar == disposableHelper) {
                return;
            }
            objPoll = linkedBlockingQueue.poll();
            if (objPoll == null) {
                try {
                    objPoll = linkedBlockingQueue.take();
                } catch (InterruptedException e10) {
                    hVar.dispose();
                    qVar.onError(e10);
                    return;
                }
            }
            if (hVar.get() == disposableHelper || kVar == Lc.h.f4599b) {
                return;
            }
        } while (!NotificationLite.acceptFull(objPoll, qVar));
    }

    public static void b(Fc.k kVar, Ic.f fVar, Ic.f fVar2, Ic.a aVar) {
        io.reactivex.internal.functions.a.b(fVar, "onNext is null");
        io.reactivex.internal.functions.a.b(fVar2, "onError is null");
        io.reactivex.internal.functions.a.b(aVar, "onComplete is null");
        a(kVar, new Lc.p(fVar, fVar2, aVar, Functions.f29187d));
    }
}
