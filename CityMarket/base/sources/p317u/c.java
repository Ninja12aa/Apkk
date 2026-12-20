package p317u;

import android.os.Build;
import com.google.android.libraries.barhopper.RecognitionOptions;

/* JADX INFO: compiled from: AuthenticatorUtils.java */
/* JADX INFO: loaded from: classes.dex */
public class c {
    private c() {
    }

    public static boolean a(int i10) {
        return (i10 & RecognitionOptions.TEZ_CODE) != 0;
    }

    public static boolean b(int i10) {
        if (i10 == 15 || i10 == 255) {
            return true;
        }
        if (i10 == 32768) {
            return Build.VERSION.SDK_INT >= 30;
        }
        if (i10 != 32783) {
            return i10 == 33023 || i10 == 0;
        }
        int i11 = Build.VERSION.SDK_INT;
        return i11 < 28 || i11 > 29;
    }
}
