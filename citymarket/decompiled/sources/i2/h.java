package i2;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import com.google.android.gms.common.GooglePlayServicesUtil;

/* loaded from: classes.dex */
public abstract class h {
    public static boolean a(Activity activity) {
        int isGooglePlayServicesAvailable = GooglePlayServicesUtil.isGooglePlayServicesAvailable(activity);
        if (isGooglePlayServicesAvailable == 0) {
            return true;
        }
        c(activity, isGooglePlayServicesAvailable);
        return false;
    }

    public static boolean b(Context context) {
        return GooglePlayServicesUtil.isGooglePlayServicesAvailable(context) == 0;
    }

    public static void c(Activity activity, int i10) {
        if (GooglePlayServicesUtil.isUserRecoverableError(i10)) {
            d(activity, i10);
        } else {
            e(activity, i10);
        }
    }

    private static void d(Activity activity, int i10) {
        Dialog errorDialog = GooglePlayServicesUtil.getErrorDialog(i10, activity, 1001);
        if (errorDialog != null) {
            errorDialog.show();
        } else {
            e(activity, i10);
        }
    }

    private static void e(Context context, int i10) {
        String errorString = GooglePlayServicesUtil.getErrorString(i10);
        if (!x3.v.d(errorString)) {
            errorString = String.format("Unknown Google Play Services error (%s).", Integer.valueOf(i10));
        }
        u3.g0.f34468m.c(context, errorString);
    }
}
