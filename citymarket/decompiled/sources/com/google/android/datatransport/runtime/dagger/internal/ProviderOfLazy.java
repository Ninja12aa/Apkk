package com.google.android.datatransport.runtime.dagger.internal;

import com.google.android.datatransport.runtime.dagger.Lazy;
import g9.a;

/* loaded from: classes.dex */
public final class ProviderOfLazy<T> implements a {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final a provider;

    private ProviderOfLazy(a aVar) {
        this.provider = aVar;
    }

    public static <T> a create(a aVar) {
        return new ProviderOfLazy((a) Preconditions.checkNotNull(aVar));
    }

    @Override // g9.a
    public Lazy<T> get() {
        return DoubleCheck.lazy(this.provider);
    }
}
