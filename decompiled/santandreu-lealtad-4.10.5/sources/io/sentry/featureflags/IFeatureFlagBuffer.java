package io.sentry.featureflags;

import io.sentry.protocol.FeatureFlags;

/* loaded from: classes4.dex */
public interface IFeatureFlagBuffer {
    void add(String str, Boolean bool);

    void clear();

    IFeatureFlagBuffer clone();

    FeatureFlags getFeatureFlags();
}
