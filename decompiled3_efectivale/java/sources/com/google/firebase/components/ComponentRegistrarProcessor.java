package com.google.firebase.components;

import java.util.List;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public interface ComponentRegistrarProcessor {

    /* renamed from: a, reason: collision with root package name */
    public static final ComponentRegistrarProcessor f10293a = new ComponentRegistrarProcessor() { // from class: com.google.firebase.components.f
        @Override // com.google.firebase.components.ComponentRegistrarProcessor
        public final List a(ComponentRegistrar componentRegistrar) {
            return componentRegistrar.getComponents();
        }
    };

    List a(ComponentRegistrar componentRegistrar);
}
