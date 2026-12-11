package expo.modules.updatesinterface;

import android.net.Uri;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;

/* compiled from: UpdatesInterface.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH&R\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u0006X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u0004\u0018\u00010\nX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\"\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0014R\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\b¨\u0006\u001d"}, d2 = {"Lexpo/modules/updatesinterface/UpdatesInterface;", "", "isEnabled", "", "()Z", "runtimeVersion", "", "getRuntimeVersion", "()Ljava/lang/String;", "updateUrl", "Landroid/net/Uri;", "getUpdateUrl", "()Landroid/net/Uri;", "requestHeaders", "", "getRequestHeaders", "()Ljava/util/Map;", "launchedUpdateId", "Ljava/util/UUID;", "getLaunchedUpdateId", "()Ljava/util/UUID;", "embeddedUpdateId", "getEmbeddedUpdateId", "launchAssetPath", "getLaunchAssetPath", "subscribeToUpdatesStateChanges", "Lexpo/modules/updatesinterface/UpdatesStateChangeSubscription;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lexpo/modules/updatesinterface/UpdatesStateChangeListener;", "expo-updates-interface_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface UpdatesInterface {

    /* compiled from: UpdatesInterface.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static UUID getEmbeddedUpdateId(UpdatesInterface updatesInterface) {
            return null;
        }

        public static String getLaunchAssetPath(UpdatesInterface updatesInterface) {
            return null;
        }

        public static UUID getLaunchedUpdateId(UpdatesInterface updatesInterface) {
            return null;
        }

        public static Map<String, String> getRequestHeaders(UpdatesInterface updatesInterface) {
            return null;
        }

        public static boolean isEnabled(UpdatesInterface updatesInterface) {
            return false;
        }
    }

    UUID getEmbeddedUpdateId();

    String getLaunchAssetPath();

    UUID getLaunchedUpdateId();

    Map<String, String> getRequestHeaders();

    String getRuntimeVersion();

    Uri getUpdateUrl();

    boolean isEnabled();

    UpdatesStateChangeSubscription subscribeToUpdatesStateChanges(UpdatesStateChangeListener listener);
}
