package I4;

import A3.d;
import android.content.Context;
import com.google.firebase.messaging.y;
import java.util.HashMap;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p193m3.j;
import p290s4.f;

/* JADX INFO: compiled from: EmarsysFirebaseMessagingServiceUtils.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0007J\u001c\u0010\u0013\u001a\u00020\u000e2\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0015R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/emarsys/service/EmarsysFirebaseMessagingServiceUtils;", "", "<init>", "()V", "MESSAGE_FILTER", "", "getMESSAGE_FILTER", "()Ljava/lang/String;", "setMESSAGE_FILTER", "(Ljava/lang/String;)V", "V2_MESSAGE_FILTER", "getV2_MESSAGE_FILTER", "setV2_MESSAGE_FILTER", "handleMessage", "", "context", "Landroid/content/Context;", "remoteMessage", "Lcom/google/firebase/messaging/RemoteMessage;", "isMobileEngageMessage", "remoteMessageData", "", "emarsys-firebase_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f2914a = 0;

    static {
        new a();
    }

    private a() {
    }

    public static final boolean a(@NotNull Context context, @NotNull y remoteMessage) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(remoteMessage, "remoteMessage");
        j jVar = (j) W3.b.a();
        HashMap mapT = remoteMessage.t();
        Intrinsics.checkNotNullExpressionValue(mapT, "getData(...)");
        boolean zB = f.b(mapT);
        if (zB) {
            jVar.f33307f.f3391a.a(new d(3, context, remoteMessage));
        }
        return zB;
    }
}
