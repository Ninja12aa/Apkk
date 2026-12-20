package io.reactivex.internal.operators.maybe;

import Fc.i;
import Ic.n;
import Ue.a;

/* JADX INFO: loaded from: classes3.dex */
public enum MaybeToPublisher implements n<i<Object>, a<Object>> {
    INSTANCE;

    public static <T> n<i<T>, a<T>> instance() {
        return INSTANCE;
    }

    @Override // Ic.n
    public a<Object> apply(i<Object> iVar) {
        return new Oc.a(iVar);
    }
}
