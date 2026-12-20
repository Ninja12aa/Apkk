package I8;

import android.annotation.SuppressLint;
import android.content.Context;
import com.huawei.hms.framework.common.BundleUtil;
import java.io.File;

/* JADX INFO: renamed from: I8.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0639g {
    @SuppressLint({"DefaultLocale"})
    public static boolean a(Context context, int i10, String str) {
        String str2 = C0642j.f(context, str) + ".xml";
        File file = new File(context.getFilesDir(), B.l.k("../shared_prefs/", str2));
        if (!file.exists()) {
            file = new File(context.getFilesDir(), B.l.k("../../shared_prefs/", context.getPackageName() + BundleUtil.UNDERLINE_TAG + str2));
        }
        long length = file.length();
        if (length <= i10) {
            return false;
        }
        W.c("hmsSdk", String.format("reach local file limited size - file len: %d limitedSize: %d", Long.valueOf(length), Integer.valueOf(i10)));
        return true;
    }
}
