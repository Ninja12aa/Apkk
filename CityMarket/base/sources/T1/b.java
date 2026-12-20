package T1;

import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BatteryChargingTracker.kt */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final String f7923a;

    static {
        String strG = androidx.work.l.g("BatteryChrgTracker");
        Intrinsics.checkNotNullExpressionValue(strG, "tagWithPrefix(\"BatteryChrgTracker\")");
        f7923a = strG;
    }
}
