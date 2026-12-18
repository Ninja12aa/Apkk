package d;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.ResourceManagerInternal;
import androidx.core.content.ContextCompat;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class a {
    public static ColorStateList a(Context context, int i6) {
        return ContextCompat.d(context, i6);
    }

    public static Drawable b(Context context, int i6) {
        return ResourceManagerInternal.h().j(context, i6);
    }
}
