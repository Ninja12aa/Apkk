package com.stripe.android.paymentsheet.injection;

import dagger.internal.Factory;
import java.util.Locale;

/* loaded from: classes5.dex */
public final class FormViewModelModule_Companion_ProvideLocaleFactory implements Factory<Locale> {
    @Override // javax.inject.Provider
    public Locale get() {
        return provideLocale();
    }

    public static FormViewModelModule_Companion_ProvideLocaleFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static Locale provideLocale() {
        return FormViewModelModule.INSTANCE.provideLocale();
    }

    /* loaded from: classes5.dex */
    private static final class InstanceHolder {
        private static final FormViewModelModule_Companion_ProvideLocaleFactory INSTANCE = new FormViewModelModule_Companion_ProvideLocaleFactory();

        private InstanceHolder() {
        }
    }
}
