package com.google.firebase.components;

import com.google.firebase.inject.Deferred;
import com.google.firebase.inject.Provider;
import java.util.Set;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public interface ComponentContainer {
    Object a(Class cls);

    Provider b(Class cls);

    Provider c(Class cls);

    Set d(Class cls);

    Deferred e(Class cls);
}
