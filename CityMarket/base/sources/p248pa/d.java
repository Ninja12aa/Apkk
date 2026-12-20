package p248pa;

import B.l;
import S9.a;
import java.util.Timer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DynamicTriggerTimer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lpa/d;", "", "<init>", "()V", "com.onesignal.inAppMessages"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final d f34495a = new d();

    private d() {
    }

    public static void a(@Nullable c cVar, @NotNull String triggerId, long j10) {
        Intrinsics.checkNotNullParameter(triggerId, "triggerId");
        a.b("scheduleTrigger: " + triggerId + " delay: " + j10);
        new Timer(l.k("trigger_timer:", triggerId)).schedule(cVar, j10);
    }
}
