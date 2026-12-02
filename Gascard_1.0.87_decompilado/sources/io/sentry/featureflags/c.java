package io.sentry.featureflags;

import io.sentry.protocol.FeatureFlags;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c implements IFeatureFlagBuffer {

    /* renamed from: H, reason: collision with root package name */
    public static final c f9898H = new Object();

    /* renamed from: clone, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ Object m16clone() {
        return f9898H;
    }

    @Override // io.sentry.featureflags.IFeatureFlagBuffer
    public final FeatureFlags getFeatureFlags() {
        return null;
    }

    @Override // io.sentry.featureflags.IFeatureFlagBuffer
    public final IFeatureFlagBuffer clone() {
        return f9898H;
    }

    @Override // io.sentry.featureflags.IFeatureFlagBuffer
    public final void clear() {
    }

    @Override // io.sentry.featureflags.IFeatureFlagBuffer
    public final void F(String str, Boolean bool) {
    }
}
