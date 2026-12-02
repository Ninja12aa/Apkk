package P2;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import io.sentry.SentryBaseEvent;
import java.util.Arrays;
import java.util.Locale;
import o4.C1501b;
import t1.C1693A;
import t1.C1696b;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: P2.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0486k {
    public static C1693A a(String str, C1696b c1696b, String str2) {
        String str3;
        String str4 = C1693A.j;
        int i6 = 1;
        C1693A w6 = C1501b.w(c1696b, String.format(Locale.US, "%s/app_indexing", Arrays.copyOf(new Object[]{str2}, 1)), null, null);
        Bundle bundle = w6.f12879d;
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putString("tree", str);
        Context a6 = t1.s.a();
        try {
            str3 = a6.getPackageManager().getPackageInfo(a6.getPackageName(), 0).versionName;
            G5.i.e("{\n      val packageInfo …ageInfo.versionName\n    }", str3);
        } catch (PackageManager.NameNotFoundException unused) {
            str3 = "";
        }
        bundle.putString("app_version", str3);
        bundle.putString(SentryBaseEvent.JsonKeys.PLATFORM, "android");
        bundle.putString("request_type", "app_indexing");
        bundle.putString("device_session_id", x1.d.a());
        w6.f12879d = bundle;
        w6.j(new w1.e(i6));
        return w6;
    }
}
