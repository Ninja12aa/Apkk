package com.google.firebase.sessions.dagger.internal;

import E4.a;

/* loaded from: classes.dex */
public final class Providers {
    private Providers() {
    }

    public static <T> Provider<T> asDaggerProvider(final a aVar) {
        Preconditions.checkNotNull(aVar);
        return aVar instanceof Provider ? (Provider) aVar : new Provider<T>() { // from class: com.google.firebase.sessions.dagger.internal.Providers.1
            @Override // com.google.firebase.sessions.dagger.internal.Provider, E4.a
            public T get() {
                return (T) a.this.get();
            }
        };
    }
}
