package zendesk.chat;

import android.content.Context;
import android.content.pm.PackageManager;

/* loaded from: classes3.dex */
class AndroidUtils {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static String getVersionName(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    private AndroidUtils() {
    }
}
