package com.stripe.android.paymentsheet.model;

import dagger.internal.Factory;

/* loaded from: classes5.dex */
public final class StripeIntentValidator_Factory implements Factory<StripeIntentValidator> {
    @Override // javax.inject.Provider
    public StripeIntentValidator get() {
        return newInstance();
    }

    public static StripeIntentValidator_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static StripeIntentValidator newInstance() {
        return new StripeIntentValidator();
    }

    /* loaded from: classes5.dex */
    private static final class InstanceHolder {
        private static final StripeIntentValidator_Factory INSTANCE = new StripeIntentValidator_Factory();

        private InstanceHolder() {
        }
    }
}
