package androidx.core.view;

import android.os.Build;

/* loaded from: classes.dex */
public abstract class HapticFeedbackConstantsCompat {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0028, code lost:
    
        if (r6 != 17) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0044 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int getFeedbackConstantOrFallback(int i) {
        int i2 = -1;
        if (i == -1) {
            return -1;
        }
        int i3 = Build.VERSION.SDK_INT;
        int i4 = 0;
        if (i3 < 34) {
            switch (i) {
                case 21:
                case 23:
                case 26:
                    i = 6;
                    break;
                case 22:
                case 24:
                case 27:
                    i = 4;
                    break;
                case 25:
                    i = 0;
                    break;
            }
        }
        if (i3 < 30) {
            if (i != 12) {
                if (i == 13) {
                    i4 = 6;
                } else if (i != 16) {
                }
                if (i3 < 27 || (i4 != 7 && i4 != 8 && i4 != 9)) {
                    i2 = i4;
                }
                if (i3 < 23 || i2 != 6) {
                    return i2;
                }
                return 4;
            }
            i4 = 1;
            if (i3 < 27) {
            }
            i2 = i4;
            if (i3 < 23) {
            }
            return i2;
        }
        i4 = i;
        if (i3 < 27) {
        }
        i2 = i4;
        if (i3 < 23) {
        }
        return i2;
    }
}
