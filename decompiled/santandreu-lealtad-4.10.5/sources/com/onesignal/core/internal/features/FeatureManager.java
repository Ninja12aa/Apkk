package com.onesignal.core.internal.features;

import com.onesignal.common.modeling.ISingletonModelStoreChangeHandler;
import com.onesignal.common.modeling.ModelChangeTags;
import com.onesignal.common.modeling.ModelChangedArgs;
import com.onesignal.core.BuildConfig;
import com.onesignal.core.internal.config.ConfigModel;
import com.onesignal.core.internal.config.ConfigModelStore;
import com.onesignal.debug.internal.logging.Logging;
import com.onesignal.features.DeferredFeatureActivation;
import com.onesignal.features.FeatureFlag;
import com.onesignal.features.FeatureFlagMetadata;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: FeatureManager.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\b\u0000\u0018\u0000 \u001b2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001\u001bB\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u000bH\u0016J\u0018\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u000bH\u0016J\u0018\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\rH\u0002J\u0016\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u001aH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/onesignal/core/internal/features/FeatureManager;", "Lcom/onesignal/core/internal/features/IFeatureManager;", "Lcom/onesignal/common/modeling/ISingletonModelStoreChangeHandler;", "Lcom/onesignal/core/internal/config/ConfigModel;", "configModelStore", "Lcom/onesignal/core/internal/config/ConfigModelStore;", "(Lcom/onesignal/core/internal/config/ConfigModelStore;)V", "latch", "Lcom/onesignal/features/FeatureManager;", "enabledFeatureKeys", "", "", "isEnabled", "", "feature", "Lcom/onesignal/features/FeatureFlag;", "onModelReplaced", "", "model", "tag", "onModelUpdated", "args", "Lcom/onesignal/common/modeling/ModelChangedArgs;", "refreshFrom", "applyAppStartupFlags", "remoteFeatureFlagMetadata", "", "Companion", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class FeatureManager implements IFeatureManager, ISingletonModelStoreChangeHandler<ConfigModel> {
    private static final List<String> localFeatureOverrides = CollectionsKt.emptyList();
    private final ConfigModelStore configModelStore;
    private final com.onesignal.features.FeatureManager latch;

    public FeatureManager(ConfigModelStore configModelStore) {
        Intrinsics.checkNotNullParameter(configModelStore, "configModelStore");
        this.configModelStore = configModelStore;
        this.latch = new com.onesignal.features.FeatureManager();
        Logging.debug$default("OneSignal: FeatureManager initializing from cached config features", null, 2, null);
        try {
            refreshFrom(configModelStore.getModel(), true);
        } catch (Throwable th) {
            Logging.error("OneSignal: Failed to initialize feature states from cached config", th);
        }
        this.configModelStore.subscribe((ISingletonModelStoreChangeHandler) this);
    }

    @Override // com.onesignal.core.internal.features.IFeatureManager
    public boolean isEnabled(FeatureFlag feature) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        return this.latch.isEnabled(feature);
    }

    @Override // com.onesignal.core.internal.features.IFeatureManager
    public List<String> enabledFeatureKeys() {
        return this.latch.enabledFeatureKeys();
    }

    @Override // com.onesignal.core.internal.features.IFeatureManager
    public Map<String, String> remoteFeatureFlagMetadata() {
        FeatureFlagMetadata parse = FeatureFlagMetadata.INSTANCE.parse(this.configModelStore.getModel().getSdkRemoteFeatureFlagMetadata());
        if (parse == null) {
            return null;
        }
        List<String> ids = parse.ids();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(ids, 10)), 16));
        for (Object obj : ids) {
            LinkedHashMap linkedHashMap2 = linkedHashMap;
            String jsonObjectForId = parse.jsonObjectForId((String) obj);
            if (jsonObjectForId == null) {
                jsonObjectForId = "";
            }
            linkedHashMap2.put(obj, jsonObjectForId);
        }
        return linkedHashMap;
    }

    @Override // com.onesignal.common.modeling.ISingletonModelStoreChangeHandler
    public void onModelReplaced(ConfigModel model, String tag) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Logging.debug$default("OneSignal: FeatureManager.onModelReplaced(tag=" + tag + ')', null, 2, null);
        if (Intrinsics.areEqual(tag, ModelChangeTags.HYDRATE) || Intrinsics.areEqual(tag, ModelChangeTags.NORMAL)) {
            try {
                refreshFrom(model, false);
            } catch (Throwable th) {
                Logging.error("OneSignal: Failed to refresh features on model replace", th);
            }
        }
    }

    @Override // com.onesignal.common.modeling.ISingletonModelStoreChangeHandler
    public void onModelUpdated(ModelChangedArgs args, String tag) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (Intrinsics.areEqual(args.getProperty(), "sdkRemoteFeatureFlags") || Intrinsics.areEqual(args.getProperty(), "sdkRemoteFeatureFlagMetadata")) {
            Logging.debug$default("OneSignal: FeatureManager.onModelUpdated(property=" + args.getProperty() + ", tag=" + tag + ')', null, 2, null);
            try {
                refreshFrom(this.configModelStore.getModel(), false);
            } catch (Throwable th) {
                Logging.error("OneSignal: Failed to refresh features on model update", th);
            }
        }
    }

    private final void refreshFrom(ConfigModel model, boolean applyAppStartupFlags) {
        List<String> list = localFeatureOverrides;
        if (!list.isEmpty()) {
            Logging.warn$default("OneSignal: Local feature override enabled for testing only: " + list, null, 2, null);
        }
        for (DeferredFeatureActivation deferredFeatureActivation : this.latch.refresh(model.getSdkRemoteFeatureFlags(), applyAppStartupFlags, list)) {
            Logging.info$default("OneSignal: Feature " + deferredFeatureActivation.getKey() + " changed remotely to " + deferredFeatureActivation.getDesiredEnabled() + " but is NEXT_RUN, keeping current run value=" + deferredFeatureActivation.getLatchedEnabled(), null, 2, null);
        }
    }
}
