package com.onesignal.features;

import io.sentry.protocol.SentryStackFrame;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;

/* compiled from: FeatureManager.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\u000e\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0005J\"\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0012\u001a\u00020\u0006J0\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0012\u001a\u00020\u00062\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u000bR\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/onesignal/features/FeatureManager;", "", "()V", "featureStates", "", "Lcom/onesignal/features/FeatureFlag;", "", "hasCompletedFirstRefresh", SentryStackFrame.JsonKeys.LOCK, "Lcom/onesignal/features/PlatformLock;", "enabledFeatureKeys", "", "", "isEnabled", "feature", "refresh", "Lcom/onesignal/features/DeferredFeatureActivation;", "remoteKeys", "applyAppStartupFlags", "localOverrides", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class FeatureManager {
    private boolean hasCompletedFirstRefresh;
    private final PlatformLock lock = new PlatformLock();
    private Map<FeatureFlag, Boolean> featureStates = MapsKt.emptyMap();

    public final boolean isEnabled(final FeatureFlag feature) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        return ((Boolean) this.lock.withLock(new Function0<Boolean>() { // from class: com.onesignal.features.FeatureManager$isEnabled$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                Map map;
                map = FeatureManager.this.featureStates;
                Boolean bool = (Boolean) map.get(feature);
                return Boolean.valueOf(bool != null ? bool.booleanValue() : false);
            }
        })).booleanValue();
    }

    public final List<String> enabledFeatureKeys() {
        return (List) this.lock.withLock(new Function0<List<? extends String>>() { // from class: com.onesignal.features.FeatureManager$enabledFeatureKeys$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final List<? extends String> invoke() {
                Map map;
                map = FeatureManager.this.featureStates;
                EnumEntries<FeatureFlag> entries = FeatureFlag.getEntries();
                ArrayList arrayList = new ArrayList();
                for (FeatureFlag featureFlag : entries) {
                    String key = Intrinsics.areEqual(map.get(featureFlag), (Object) true) ? featureFlag.getKey() : null;
                    if (key != null) {
                        arrayList.add(key);
                    }
                }
                return arrayList;
            }
        });
    }

    public final List<DeferredFeatureActivation> refresh(List<String> remoteKeys, boolean applyAppStartupFlags) {
        Intrinsics.checkNotNullParameter(remoteKeys, "remoteKeys");
        return refresh(remoteKeys, applyAppStartupFlags, CollectionsKt.emptyList());
    }

    public final List<DeferredFeatureActivation> refresh(final List<String> remoteKeys, final boolean applyAppStartupFlags, final List<String> localOverrides) {
        Intrinsics.checkNotNullParameter(remoteKeys, "remoteKeys");
        Intrinsics.checkNotNullParameter(localOverrides, "localOverrides");
        return (List) this.lock.withLock(new Function0<List<DeferredFeatureActivation>>() { // from class: com.onesignal.features.FeatureManager$refresh$1

            /* compiled from: FeatureManager.kt */
            @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[FeatureActivationMode.values().length];
                    try {
                        iArr[FeatureActivationMode.IMMEDIATE.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[FeatureActivationMode.APP_STARTUP.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final List<DeferredFeatureActivation> invoke() {
                Map map;
                boolean z;
                Set<String> set = SequencesKt.toSet(SequencesKt.map(SequencesKt.plus(CollectionsKt.asSequence(remoteKeys), CollectionsKt.asSequence(localOverrides)), new Function1<String, String>() { // from class: com.onesignal.features.FeatureManager$refresh$1$enabledKeys$1
                    @Override // kotlin.jvm.functions.Function1
                    public final String invoke(String it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        return FeatureFlagKt.canonicalizeFeatureFlagId(it);
                    }
                }));
                map = this.featureStates;
                Map mutableMap = MapsKt.toMutableMap(map);
                ArrayList arrayList = new ArrayList();
                for (FeatureFlag featureFlag : FeatureFlag.getEntries()) {
                    boolean isEnabledIn = featureFlag.isEnabledIn(set);
                    int i = WhenMappings.$EnumSwitchMapping$0[featureFlag.getActivationMode().ordinal()];
                    if (i == 1) {
                        mutableMap.put(featureFlag, Boolean.valueOf(isEnabledIn));
                    } else if (i == 2) {
                        if (mutableMap.containsKey(featureFlag)) {
                            if (applyAppStartupFlags) {
                                z = this.hasCompletedFirstRefresh;
                                if (!z) {
                                }
                            }
                            Boolean bool = (Boolean) mutableMap.get(featureFlag);
                            boolean booleanValue = bool != null ? bool.booleanValue() : false;
                            if (booleanValue != isEnabledIn) {
                                arrayList.add(new DeferredFeatureActivation(featureFlag.getKey(), isEnabledIn, booleanValue));
                            }
                        }
                        mutableMap.put(featureFlag, Boolean.valueOf(isEnabledIn));
                    }
                }
                this.featureStates = mutableMap;
                this.hasCompletedFirstRefresh = true;
                return arrayList;
            }
        });
    }
}
