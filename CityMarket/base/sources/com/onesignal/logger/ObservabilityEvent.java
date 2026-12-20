package com.onesignal.logger;

import U9.l;
import com.onesignal.features.FeatureFlag;
import io.flutter.plugins.firebase.analytics.Constants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p092fd.b;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'DEVICE_GESTURE' uses external variables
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
/* JADX INFO: compiled from: ObservabilityEvent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B'\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0012\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0011R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0007\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aj\u0002\b\u001b¨\u0006\u001c"}, d2 = {"Lcom/onesignal/logger/ObservabilityEvent;", "", "", Constants.EVENT_NAME, "Lcom/onesignal/features/FeatureFlag;", "flag", "Lcom/onesignal/logger/FlagEffect;", "flagEffect", "<init>", "(Ljava/lang/String;ILjava/lang/String;Lcom/onesignal/features/FeatureFlag;Lcom/onesignal/logger/FlagEffect;)V", "LU9/l;", "flags", "", "allows$kmp_release", "(LU9/l;)Z", "allows", "blockedBy$kmp_release", "()Ljava/lang/String;", "blockedBy", "Ljava/lang/String;", "getEventName", "Lcom/onesignal/features/FeatureFlag;", "getFlag$kmp_release", "()Lcom/onesignal/features/FeatureFlag;", "Lcom/onesignal/logger/FlagEffect;", "getFlagEffect$kmp_release", "()Lcom/onesignal/logger/FlagEffect;", "DEVICE_GESTURE", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ObservabilityEvent {
    private static final /* synthetic */ p092fd.a $ENTRIES;
    private static final /* synthetic */ ObservabilityEvent[] $VALUES;
    public static final ObservabilityEvent DEVICE_GESTURE;

    @NotNull
    private final String eventName;

    @Nullable
    private final FeatureFlag flag;

    @NotNull
    private final FlagEffect flagEffect;

    private static final /* synthetic */ ObservabilityEvent[] $values() {
        return new ObservabilityEvent[]{DEVICE_GESTURE};
    }

    static {
        String str = "DEVICE_GESTURE";
        int i10 = 0;
        DEVICE_GESTURE = new ObservabilityEvent(str, i10, "sdk.device_gesture", FeatureFlag.SDK_EVENT_DEVICE_GESTURE, null, 4, null);
        ObservabilityEvent[] observabilityEventArr$values = $values();
        $VALUES = observabilityEventArr$values;
        $ENTRIES = b.a(observabilityEventArr$values);
    }

    private ObservabilityEvent(String str, int i10, String str2, FeatureFlag featureFlag, FlagEffect flagEffect) {
        super(str, i10);
        this.eventName = str2;
        this.flag = featureFlag;
        this.flagEffect = flagEffect;
    }

    public /* synthetic */ ObservabilityEvent(String str, int i10, String str2, FeatureFlag featureFlag, FlagEffect flagEffect, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i10, str2, (i11 & 2) != 0 ? null : featureFlag, (i11 & 4) != 0 ? FlagEffect.ENABLES : flagEffect);
    }

    @NotNull
    public static p092fd.a<ObservabilityEvent> getEntries() {
        return $ENTRIES;
    }

    public static ObservabilityEvent valueOf(String str) {
        return (ObservabilityEvent) Enum.valueOf(ObservabilityEvent.class, str);
    }

    public static ObservabilityEvent[] values() {
        return (ObservabilityEvent[]) $VALUES.clone();
    }

    public final boolean allows$kmp_release(@NotNull l flags) {
        Intrinsics.checkNotNullParameter(flags, "flags");
        return this.flagEffect.allows(this.flag, flags);
    }

    @NotNull
    public final String blockedBy$kmp_release() {
        return this.flagEffect.blockedBy(this.flag);
    }

    @NotNull
    public final String getEventName() {
        return this.eventName;
    }

    @Nullable
    /* JADX INFO: renamed from: getFlag$kmp_release, reason: from getter */
    public final FeatureFlag getFlag() {
        return this.flag;
    }

    @NotNull
    /* JADX INFO: renamed from: getFlagEffect$kmp_release, reason: from getter */
    public final FlagEffect getFlagEffect() {
        return this.flagEffect;
    }
}
