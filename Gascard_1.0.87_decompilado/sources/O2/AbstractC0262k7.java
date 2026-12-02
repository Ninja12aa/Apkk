package O2;

import android.os.Build;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.k7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0262k7 {
    public static void a(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            n.E0.a(view, charSequence);
            return;
        }
        n.G0 g02 = n.G0.f11835d0;
        if (g02 != null && g02.f11837H == view) {
            n.G0.b(null);
        }
        if (TextUtils.isEmpty(charSequence)) {
            n.G0 g03 = n.G0.f11836e0;
            if (g03 != null && g03.f11837H == view) {
                g03.a();
            }
            view.setOnLongClickListener(null);
            view.setLongClickable(false);
            view.setOnHoverListener(null);
            return;
        }
        new n.G0(view, charSequence);
    }
}
