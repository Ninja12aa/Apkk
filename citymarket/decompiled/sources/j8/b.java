package j8;

import android.content.Context;
import android.view.Display;
import android.view.WindowManager;
import n9.r;

/* loaded from: classes3.dex */
public abstract class b {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Display b(Context context) {
        Object systemService = context.getSystemService("window");
        if (systemService != null) {
            return ((WindowManager) systemService).getDefaultDisplay();
        }
        throw new r("null cannot be cast to non-null type android.view.WindowManager");
    }
}
