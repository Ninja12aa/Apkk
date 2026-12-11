package Y2;

import android.os.Build;
import android.text.TextUtils;
import android.view.View;

/* loaded from: classes.dex */
public abstract class P {
    public static void a(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            n.B0.a(view, charSequence);
            return;
        }
        n.D0 d02 = n.D0.f11023c0;
        if (d02 != null && d02.f11025S == view) {
            n.D0.b(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new n.D0(view, charSequence);
            return;
        }
        n.D0 d03 = n.D0.f11024d0;
        if (d03 != null && d03.f11025S == view) {
            d03.a();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }
}
