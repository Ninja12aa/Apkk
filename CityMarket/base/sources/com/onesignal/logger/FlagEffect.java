package com.onesignal.logger;

import U9.l;
import com.onesignal.core.CoreModule;
import com.onesignal.features.FeatureFlag;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p092fd.b;
import p155jc.h;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FlagEffect.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/onesignal/logger/FlagEffect;", "", "<init>", "(Ljava/lang/String;I)V", "Lcom/onesignal/features/FeatureFlag;", "flag", "LU9/l;", "flags", "", "allows", "(Lcom/onesignal/features/FeatureFlag;LU9/l;)Z", "", "blockedBy", "(Lcom/onesignal/features/FeatureFlag;)Ljava/lang/String;", "ENABLES", "DISABLES", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public enum FlagEffect {
    ENABLES,
    DISABLES;

    private static final /* synthetic */ p092fd.a $ENTRIES = b.a(values());

    @NotNull
    public static p092fd.a<FlagEffect> getEntries() {
        return $ENTRIES;
    }

    public final boolean allows(@Nullable FeatureFlag flag, @NotNull l flags) {
        Intrinsics.checkNotNullParameter(flags, "flags");
        if (flag == null) {
            return true;
        }
        h hVar = (h) flags;
        hVar.getClass();
        CoreModule.b bVar = CoreModule.b.f25753a;
        p406z9.b featureManager = (p406z9.b) hVar.f30774b;
        Intrinsics.checkNotNullParameter(featureManager, "$featureManager");
        Intrinsics.checkNotNullParameter(flag, "flag");
        return featureManager.b(flag) == (this == ENABLES);
    }

    @NotNull
    public final String blockedBy(@Nullable FeatureFlag flag) {
        if (flag == null) {
            return "nothing";
        }
        if (this == ENABLES) {
            return flag.getKey() + " is off";
        }
        return flag.getKey() + " is on";
    }
}
