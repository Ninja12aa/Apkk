package Db;

import com.appsflyer.AppsFlyerProperties;
import com.onesignal.session.internal.influence.InfluenceChannel;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Db.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CachedUniqueOutcome.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LDb/a;", "", "", "influenceId", "Lcom/onesignal/session/internal/influence/InfluenceChannel;", AppsFlyerProperties.CHANNEL, "<init>", "(Ljava/lang/String;Lcom/onesignal/session/internal/influence/InfluenceChannel;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class C0558a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f1202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final InfluenceChannel f1203b;

    public C0558a(@NotNull String influenceId, @NotNull InfluenceChannel channel) {
        Intrinsics.checkNotNullParameter(influenceId, "influenceId");
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.f1202a = influenceId;
        this.f1203b = channel;
    }
}
