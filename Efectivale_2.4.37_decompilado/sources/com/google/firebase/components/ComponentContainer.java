package com.google.firebase.components;

import com.google.firebase.inject.Deferred;
import com.google.firebase.inject.Provider;
import java.util.Set;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public interface ComponentContainer {
    Object a(Class cls);

    Provider b(Class cls);

    Provider c(Class cls);

    Set d(Class cls);

    Deferred e(Class cls);
}
