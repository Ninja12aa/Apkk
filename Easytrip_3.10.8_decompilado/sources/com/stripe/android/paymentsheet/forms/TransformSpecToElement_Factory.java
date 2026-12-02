package com.stripe.android.paymentsheet.forms;

import com.stripe.android.paymentsheet.paymentdatacollection.FormFragmentArguments;
import com.stripe.android.ui.core.forms.resources.ResourceRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes5.dex */
public final class TransformSpecToElement_Factory implements Factory<TransformSpecToElement> {
    private final Provider<FormFragmentArguments> formFragmentArgumentsProvider;
    private final Provider<ResourceRepository> resourceRepositoryProvider;

    public TransformSpecToElement_Factory(Provider<ResourceRepository> provider, Provider<FormFragmentArguments> provider2) {
        this.resourceRepositoryProvider = provider;
        this.formFragmentArgumentsProvider = provider2;
    }

    @Override // javax.inject.Provider
    public TransformSpecToElement get() {
        return newInstance(this.resourceRepositoryProvider.get(), this.formFragmentArgumentsProvider.get());
    }

    public static TransformSpecToElement_Factory create(Provider<ResourceRepository> provider, Provider<FormFragmentArguments> provider2) {
        return new TransformSpecToElement_Factory(provider, provider2);
    }

    public static TransformSpecToElement newInstance(ResourceRepository resourceRepository, FormFragmentArguments formFragmentArguments) {
        return new TransformSpecToElement(resourceRepository, formFragmentArguments);
    }
}
