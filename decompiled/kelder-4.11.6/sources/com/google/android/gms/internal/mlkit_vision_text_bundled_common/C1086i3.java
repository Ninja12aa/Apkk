package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.i3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1086i3 extends AbstractC1102k3 {

    /* renamed from: S, reason: collision with root package name */
    public static final C1086i3 f7884S = new C1086i3();

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1102k3
    public final Object a() {
        throw new IllegalStateException("Optional.get() cannot be called on an absent value");
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1102k3
    public final Object b() {
        return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1102k3
    public final boolean c() {
        return false;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1102k3
    public final boolean equals(Object obj) {
        return obj == this;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1102k3
    public final int hashCode() {
        return 2040732332;
    }

    public final String toString() {
        return "Optional.absent()";
    }
}
