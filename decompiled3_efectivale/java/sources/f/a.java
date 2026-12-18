package f;

import android.content.res.Resources;
import android.util.TypedValue;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class a {
    @DoNotInline
    public static void a(@NonNull Resources resources, int i6, int i7, @NonNull TypedValue typedValue, boolean z6) {
        resources.getValueForDensity(i6, i7, typedValue, z6);
    }
}
