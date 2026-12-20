package p402z5;

import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Context f38252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Boolean f38253b;

    public static synchronized boolean a(@NonNull Context context) {
        Boolean bool;
        Context applicationContext = context.getApplicationContext();
        Context context2 = f38252a;
        if (context2 != null && (bool = f38253b) != null && context2 == applicationContext) {
            return bool.booleanValue();
        }
        f38253b = null;
        Boolean boolValueOf = Boolean.valueOf(applicationContext.getPackageManager().isInstantApp());
        f38253b = boolValueOf;
        f38252a = applicationContext;
        return boolValueOf.booleanValue();
    }
}
