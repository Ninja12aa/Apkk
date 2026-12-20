package p028bc;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PushSubscriptionState.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lbc/g;", "", "", "id", "token", "", "optedIn", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f16388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f16389b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f16390c;

    public g(@NotNull String id2, @NotNull String token, boolean z10) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(token, "token");
        this.f16388a = id2;
        this.f16389b = token;
        this.f16390c = z10;
    }
}
