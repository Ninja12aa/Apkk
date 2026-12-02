package d;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.ResourceManagerInternal;
import androidx.core.content.ContextCompat;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class a {
    public static ColorStateList a(Context context, int i6) {
        return ContextCompat.d(context, i6);
    }

    public static Drawable b(Context context, int i6) {
        return ResourceManagerInternal.h().j(context, i6);
    }
}
