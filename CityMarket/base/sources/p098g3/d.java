package p098g3;

import G2.b;
import R2.a;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.collections.I;
import p174kotlin.jvm.internal.Intrinsics;
import p193m3.j;

/* JADX INFO: compiled from: InAppLog.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0006\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nR \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\r0\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/emarsys/core/util/log/entry/InAppLog;", "Lcom/emarsys/core/util/log/entry/LogEntry;", "inAppLoadingTime", "Lcom/emarsys/core/util/log/entry/InAppLoadingTime;", "onScreenTime", "Lcom/emarsys/core/util/log/entry/OnScreenTime;", "campaignId", "", "requestId", "<init>", "(Lcom/emarsys/core/util/log/entry/InAppLoadingTime;Lcom/emarsys/core/util/log/entry/OnScreenTime;Ljava/lang/String;Ljava/lang/String;)V", "data", "", "", "getData", "()Ljava/util/Map;", "topic", "getTopic", "()Ljava/lang/String;", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class d implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f27496a;

    public d(@NotNull c inAppLoadingTime, @NotNull i onScreenTime, @NotNull String campaignId, @Nullable String str) {
        Intrinsics.checkNotNullParameter(inAppLoadingTime, "inAppLoadingTime");
        Intrinsics.checkNotNullParameter(onScreenTime, "onScreenTime");
        Intrinsics.checkNotNullParameter(campaignId, "campaignId");
        Pair pair = new Pair("loadingTimeStart", Long.valueOf(inAppLoadingTime.f27494a));
        long j10 = inAppLoadingTime.f27495b;
        LinkedHashMap linkedHashMapI = I.i(pair, new Pair("loadingTimeEnd", Long.valueOf(j10)), new Pair("loadingTimeDuration", Long.valueOf(j10 - inAppLoadingTime.f27494a)), new Pair("onScreenTimeStart", Long.valueOf(onScreenTime.f27500b)), new Pair("onScreenTimeEnd", Long.valueOf(onScreenTime.f27501c)), new Pair("onScreenTimeDuration", Long.valueOf(onScreenTime.f27499a)), new Pair("campaignId", campaignId));
        this.f27496a = linkedHashMapI;
        if (str != null) {
            linkedHashMapI.put("requestId", str);
            linkedHashMapI.put("source", "customEvent");
        } else {
            ((j) b.a()).O().getClass();
            linkedHashMapI.put("requestId", a.a());
            linkedHashMapI.put("source", "push");
        }
    }

    @Override // p098g3.e
    @NotNull
    public final String a() {
        return "log_inapp_metrics";
    }

    @Override // p098g3.e
    @NotNull
    public final Map<String, Object> getData() {
        return this.f27496a;
    }
}
