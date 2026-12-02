package com.stripe.android.core.networking;

import dagger.internal.Factory;

/* loaded from: classes5.dex */
public final class RetryDelaySupplier_Factory implements Factory<RetryDelaySupplier> {
    @Override // javax.inject.Provider
    public RetryDelaySupplier get() {
        return newInstance();
    }

    public static RetryDelaySupplier_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static RetryDelaySupplier newInstance() {
        return new RetryDelaySupplier();
    }

    /* loaded from: classes5.dex */
    private static final class InstanceHolder {
        private static final RetryDelaySupplier_Factory INSTANCE = new RetryDelaySupplier_Factory();

        private InstanceHolder() {
        }
    }
}
