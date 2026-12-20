package io.reactivex.internal.subscriptions;

import Kc.c;
import Ue.b;

/* JADX INFO: loaded from: classes3.dex */
public enum EmptySubscription implements c, Ue.c {
    INSTANCE;

    public static void complete(b<?> bVar) {
        bVar.onSubscribe(INSTANCE);
        bVar.onComplete();
    }

    public static void error(Throwable th, b<?> bVar) {
        bVar.onSubscribe(INSTANCE);
        bVar.onError(th);
    }

    @Override // Ue.c
    public void cancel() {
    }

    @Override // Kc.f
    public void clear() {
    }

    @Override // Kc.f
    public boolean isEmpty() {
        return true;
    }

    @Override // Kc.f
    public boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    public boolean offer(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // Kc.f
    public Object poll() {
        return null;
    }

    @Override // Ue.c
    public void request(long j10) {
        SubscriptionHelper.validate(j10);
    }

    @Override // Kc.c
    public int requestFusion(int i10) {
        return i10 & 2;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "EmptySubscription";
    }
}
