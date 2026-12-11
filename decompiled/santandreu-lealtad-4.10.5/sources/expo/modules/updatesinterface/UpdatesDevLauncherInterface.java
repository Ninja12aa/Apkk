package expo.modules.updatesinterface;

import expo.modules.updatesinterface.UpdatesInterface;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import org.json.JSONObject;

/* compiled from: UpdatesInterface.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0015\u0016J\b\u0010\t\u001a\u00020\nH&J4\u0010\u000b\u001a\u00020\n2\"\u0010\f\u001a\u001e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rj\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f`\u00102\u0006\u0010\u0011\u001a\u00020\u0012H&J,\u0010\u0013\u001a\u00020\u00142\"\u0010\f\u001a\u001e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rj\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f`\u0010H&R \u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0017"}, d2 = {"Lexpo/modules/updatesinterface/UpdatesDevLauncherInterface;", "Lexpo/modules/updatesinterface/UpdatesInterface;", "updatesInterfaceCallbacks", "Ljava/lang/ref/WeakReference;", "Lexpo/modules/updatesinterface/UpdatesInterfaceCallbacks;", "getUpdatesInterfaceCallbacks", "()Ljava/lang/ref/WeakReference;", "setUpdatesInterfaceCallbacks", "(Ljava/lang/ref/WeakReference;)V", "reset", "", "fetchUpdateWithConfiguration", "configuration", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "callback", "Lexpo/modules/updatesinterface/UpdatesDevLauncherInterface$UpdateCallback;", "isValidUpdatesConfiguration", "", "UpdateCallback", "Update", "expo-updates-interface_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface UpdatesDevLauncherInterface extends UpdatesInterface {

    /* compiled from: UpdatesInterface.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lexpo/modules/updatesinterface/UpdatesDevLauncherInterface$Update;", "", "manifest", "Lorg/json/JSONObject;", "getManifest", "()Lorg/json/JSONObject;", "launchAssetPath", "", "getLaunchAssetPath", "()Ljava/lang/String;", "expo-updates-interface_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Update {
        String getLaunchAssetPath();

        JSONObject getManifest();
    }

    /* compiled from: UpdatesInterface.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006H&J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\tH&J \u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH&J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H&¨\u0006\u0013"}, d2 = {"Lexpo/modules/updatesinterface/UpdatesDevLauncherInterface$UpdateCallback;", "", "onFailure", "", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onSuccess", "update", "Lexpo/modules/updatesinterface/UpdatesDevLauncherInterface$Update;", "onProgress", "successfulAssetCount", "", "failedAssetCount", "totalAssetCount", "onManifestLoaded", "", "manifest", "Lorg/json/JSONObject;", "expo-updates-interface_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface UpdateCallback {
        void onFailure(Exception e);

        boolean onManifestLoaded(JSONObject manifest);

        void onProgress(int successfulAssetCount, int failedAssetCount, int totalAssetCount);

        void onSuccess(Update update);
    }

    void fetchUpdateWithConfiguration(HashMap<String, Object> configuration, UpdateCallback callback);

    WeakReference<UpdatesInterfaceCallbacks> getUpdatesInterfaceCallbacks();

    boolean isValidUpdatesConfiguration(HashMap<String, Object> configuration);

    void reset();

    void setUpdatesInterfaceCallbacks(WeakReference<UpdatesInterfaceCallbacks> weakReference);

    /* compiled from: UpdatesInterface.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static UUID getEmbeddedUpdateId(UpdatesDevLauncherInterface updatesDevLauncherInterface) {
            return UpdatesInterface.DefaultImpls.getEmbeddedUpdateId(updatesDevLauncherInterface);
        }

        public static String getLaunchAssetPath(UpdatesDevLauncherInterface updatesDevLauncherInterface) {
            return UpdatesInterface.DefaultImpls.getLaunchAssetPath(updatesDevLauncherInterface);
        }

        public static UUID getLaunchedUpdateId(UpdatesDevLauncherInterface updatesDevLauncherInterface) {
            return UpdatesInterface.DefaultImpls.getLaunchedUpdateId(updatesDevLauncherInterface);
        }

        public static Map<String, String> getRequestHeaders(UpdatesDevLauncherInterface updatesDevLauncherInterface) {
            return UpdatesInterface.DefaultImpls.getRequestHeaders(updatesDevLauncherInterface);
        }

        public static boolean isEnabled(UpdatesDevLauncherInterface updatesDevLauncherInterface) {
            return UpdatesInterface.DefaultImpls.isEnabled(updatesDevLauncherInterface);
        }
    }
}
