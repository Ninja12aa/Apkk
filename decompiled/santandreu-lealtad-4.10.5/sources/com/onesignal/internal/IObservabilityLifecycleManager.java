package com.onesignal.internal;

import com.onesignal.core.BuildConfig;
import com.onesignal.core.internal.config.ConfigModelStore;
import kotlin.Metadata;

/* compiled from: IObservabilityLifecycleManager.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0007"}, d2 = {"Lcom/onesignal/internal/IObservabilityLifecycleManager;", "", "initializeFromCachedConfig", "", "subscribeToConfigStore", "configModelStore", "Lcom/onesignal/core/internal/config/ConfigModelStore;", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface IObservabilityLifecycleManager {
    void initializeFromCachedConfig();

    void subscribeToConfigStore(ConfigModelStore configModelStore);
}
