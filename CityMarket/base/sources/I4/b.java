package I4;

import K8.d;
import android.content.Context;
import java.util.HashMap;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p193m3.j;
import p290s4.f;

/* JADX INFO: compiled from: EmarsysHuaweiMessagingServiceUtils.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0007J\u001c\u0010\r\u001a\u00020\b2\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/emarsys/service/EmarsysHuaweiMessagingServiceUtils;", "", "<init>", "()V", "MESSAGE_FILTER", "", "V2_MESSAGE_FILTER", "handleMessage", "", "context", "Landroid/content/Context;", "remoteMessage", "Lcom/huawei/hms/push/RemoteMessage;", "isMobileEngageMessage", "remoteMessageData", "", "emarsys-huawei_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f2915a = 0;

    static {
        new b();
    }

    private b() {
    }

    public static final void a(@NotNull Context context, @NotNull d remoteMessage) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(remoteMessage, "remoteMessage");
        j jVar = (j) W3.b.a();
        HashMap mapA = remoteMessage.a();
        Intrinsics.checkNotNullExpressionValue(mapA, "getDataOfMap(...)");
        if (f.b(mapA)) {
            jVar.f33307f.f3391a.a(new A3.f(3, context, remoteMessage));
        }
    }
}
