package io.reactivex.internal.util;

import Fc.b;
import Fc.f;
import Fc.h;
import Fc.q;
import Fc.t;
import Ue.c;
import Vc.a;

/* JADX INFO: loaded from: classes3.dex */
public enum EmptyComponent implements f<Object>, q<Object>, h<Object>, t<Object>, b, c, Gc.b {
    INSTANCE;

    public static <T> q<T> asObserver() {
        return INSTANCE;
    }

    public static <T> Ue.b<T> asSubscriber() {
        return INSTANCE;
    }

    @Override // Ue.c
    public void cancel() {
    }

    @Override // Gc.b
    public void dispose() {
    }

    public boolean isDisposed() {
        return true;
    }

    @Override // Ue.b
    public void onComplete() {
    }

    @Override // Ue.b
    public void onError(Throwable th) {
        a.b(th);
    }

    @Override // Ue.b
    public void onNext(Object obj) {
    }

    @Override // Fc.q
    public void onSubscribe(Gc.b bVar) {
        bVar.dispose();
    }

    @Override // Ue.b
    public void onSubscribe(c cVar) {
        cVar.cancel();
    }

    @Override // Fc.h
    public void onSuccess(Object obj) {
    }

    @Override // Ue.c
    public void request(long j10) {
    }
}
