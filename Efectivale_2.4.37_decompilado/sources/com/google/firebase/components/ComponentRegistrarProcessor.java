package com.google.firebase.components;

import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
