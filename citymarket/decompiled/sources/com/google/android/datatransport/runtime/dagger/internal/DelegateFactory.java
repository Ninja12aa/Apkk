package com.google.android.datatransport.runtime.dagger.internal;

import g9.a;

/* loaded from: classes.dex */
public final class DelegateFactory<T> implements Factory<T> {
    private a delegate;

    public static <T> void setDelegate(a aVar, a aVar2) {
        Preconditions.checkNotNull(aVar2);
        DelegateFactory delegateFactory = (DelegateFactory) aVar;
        if (delegateFactory.delegate != null) {
            throw new IllegalStateException();
        }
        delegateFactory.delegate = aVar2;
    }

    @Override // com.google.android.datatransport.runtime.dagger.internal.Factory, g9.a
    public T get() {
        a aVar = this.delegate;
        if (aVar != null) {
            return (T) aVar.get();
        }
        throw new IllegalStateException();
    }

    a getDelegate() {
        return (a) Preconditions.checkNotNull(this.delegate);
    }

    @Deprecated
    public void setDelegatedProvider(a aVar) {
        setDelegate(this, aVar);
    }
}
