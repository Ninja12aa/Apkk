package com.onesignal.features;

import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import p092fd.a;
import p092fd.b;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'SDK_IDENTITY_VERIFICATION' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: FeatureFlag.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\"\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0014\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nj\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lcom/onesignal/features/FeatureFlag;", "", Constants.KEY, "", "activationMode", "Lcom/onesignal/features/FeatureActivationMode;", "(Ljava/lang/String;ILjava/lang/String;Lcom/onesignal/features/FeatureActivationMode;)V", "getActivationMode", "()Lcom/onesignal/features/FeatureActivationMode;", "getKey", "()Ljava/lang/String;", "isEnabledIn", "", "enabledKeys", "", "SDK_IDENTITY_VERIFICATION", "SDK_CUSTOM_LOGGING", "SDK_EVENT_DEVICE_GESTURE", "SDK_DEVICE_GESTURE_DISABLED", "SDK_DISPATCHER_BOOTSTRAP", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class FeatureFlag {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ FeatureFlag[] $VALUES;
    public static final FeatureFlag SDK_CUSTOM_LOGGING;
    public static final FeatureFlag SDK_DEVICE_GESTURE_DISABLED;
    public static final FeatureFlag SDK_DISPATCHER_BOOTSTRAP;
    public static final FeatureFlag SDK_EVENT_DEVICE_GESTURE;
    public static final FeatureFlag SDK_IDENTITY_VERIFICATION;

    @NotNull
    private final FeatureActivationMode activationMode;

    @NotNull
    private final String key;

    private static final /* synthetic */ FeatureFlag[] $values() {
        return new FeatureFlag[]{SDK_IDENTITY_VERIFICATION, SDK_CUSTOM_LOGGING, SDK_EVENT_DEVICE_GESTURE, SDK_DEVICE_GESTURE_DISABLED, SDK_DISPATCHER_BOOTSTRAP};
    }

    static {
        FeatureActivationMode featureActivationMode = FeatureActivationMode.IMMEDIATE;
        SDK_IDENTITY_VERIFICATION = new FeatureFlag("SDK_IDENTITY_VERIFICATION", 0, "sdk_identity_verification", featureActivationMode);
        FeatureActivationMode featureActivationMode2 = FeatureActivationMode.APP_STARTUP;
        SDK_CUSTOM_LOGGING = new FeatureFlag("SDK_CUSTOM_LOGGING", 1, "sdk_custom_logging", featureActivationMode2);
        SDK_EVENT_DEVICE_GESTURE = new FeatureFlag("SDK_EVENT_DEVICE_GESTURE", 2, "sdk_event_device_gesture", featureActivationMode);
        SDK_DEVICE_GESTURE_DISABLED = new FeatureFlag("SDK_DEVICE_GESTURE_DISABLED", 3, "sdk_device_gesture_disabled", featureActivationMode);
        SDK_DISPATCHER_BOOTSTRAP = new FeatureFlag("SDK_DISPATCHER_BOOTSTRAP", 4, "sdk_dispatcher_bootstrap", featureActivationMode2);
        FeatureFlag[] featureFlagArr$values = $values();
        $VALUES = featureFlagArr$values;
        $ENTRIES = b.a(featureFlagArr$values);
    }

    private FeatureFlag(String str, int i10, String str2, FeatureActivationMode featureActivationMode) {
        super(str, i10);
        this.key = str2;
        this.activationMode = featureActivationMode;
    }

    @NotNull
    public static a<FeatureFlag> getEntries() {
        return $ENTRIES;
    }

    public static FeatureFlag valueOf(String str) {
        return (FeatureFlag) Enum.valueOf(FeatureFlag.class, str);
    }

    public static FeatureFlag[] values() {
        return (FeatureFlag[]) $VALUES.clone();
    }

    @NotNull
    public final FeatureActivationMode getActivationMode() {
        return this.activationMode;
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }

    public final boolean isEnabledIn(@NotNull Set<String> enabledKeys) {
        Intrinsics.checkNotNullParameter(enabledKeys, "enabledKeys");
        return enabledKeys.contains(this.key);
    }
}
