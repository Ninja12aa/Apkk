package f;

import android.content.res.Resources;
import android.util.TypedValue;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class a {
    @DoNotInline
    public static void a(@NonNull Resources resources, int i6, int i7, @NonNull TypedValue typedValue, boolean z6) {
        resources.getValueForDensity(i6, i7, typedValue, z6);
    }
}
