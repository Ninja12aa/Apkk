package Y2;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import p051d3.b;

/* JADX INFO: compiled from: MetaDataReader.java */
/* JADX INFO: loaded from: classes.dex */
public class a {
    public static int a(Context context, String str) {
        b.b(context, "Context must not be null!");
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            if (applicationInfo.metaData.containsKey(str)) {
                return applicationInfo.metaData.getInt(str);
            }
            return 0;
        } catch (PackageManager.NameNotFoundException unused) {
            return 0;
        }
    }
}
