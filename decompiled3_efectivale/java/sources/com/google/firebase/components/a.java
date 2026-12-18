package com.google.firebase.components;

import com.google.firebase.inject.Provider;
import java.util.Set;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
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
