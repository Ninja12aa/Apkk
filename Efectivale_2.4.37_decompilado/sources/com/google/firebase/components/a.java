package com.google.firebase.components;

import com.google.firebase.inject.Provider;
import java.util.Set;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
abstract class a implements ComponentContainer {
    @Override // com.google.firebase.components.ComponentContainer
    public Object a(Class cls) {
        Provider b7 = b(cls);
        if (b7 == null) {
            return null;
        }
        return b7.get();
    }

    @Override // com.google.firebase.components.ComponentContainer
    public Set d(Class cls) {
        return (Set) c(cls).get();
    }
}
