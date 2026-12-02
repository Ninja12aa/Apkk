package O2;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import com.google.android.libraries.barhopper.RecognitionOptions;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class L5 {
    public static boolean a(Context context) {
        Bundle bundle;
        Context applicationContext = context.getApplicationContext();
        try {
            bundle = applicationContext.getPackageManager().getApplicationInfo(applicationContext.getPackageName(), RecognitionOptions.ITF).metaData;
        } catch (PackageManager.NameNotFoundException e5) {
            Log.e("ContentSizingFlag", "Could not get metadata", e5);
            bundle = null;
        }
        if (bundle == null) {
            return false;
        }
        return bundle.getBoolean("io.flutter.embedding.android.EnableContentSizing", false);
    }
}
