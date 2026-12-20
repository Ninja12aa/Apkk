package p371x6;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import p253q.d0;
import p270r0.a;

/* JADX INFO: compiled from: MaterialResources.java */
/* JADX INFO: loaded from: classes.dex */
public class c {
    private c() {
    }

    public static ColorStateList a(@NonNull Context context, @NonNull TypedArray typedArray, int i10) {
        int resourceId;
        ColorStateList colorStateListB;
        return (!typedArray.hasValue(i10) || (resourceId = typedArray.getResourceId(i10, 0)) == 0 || (colorStateListB = a.b(context, resourceId)) == null) ? typedArray.getColorStateList(i10) : colorStateListB;
    }

    public static ColorStateList b(@NonNull Context context, @NonNull d0 d0Var, int i10) {
        int resourceId;
        ColorStateList colorStateListB;
        return (!d0Var.f34760b.hasValue(i10) || (resourceId = d0Var.f34760b.getResourceId(i10, 0)) == 0 || (colorStateListB = a.b(context, resourceId)) == null) ? d0Var.a(i10) : colorStateListB;
    }

    public static Drawable c(@NonNull Context context, @NonNull TypedArray typedArray, int i10) {
        int resourceId;
        Drawable drawableA;
        return (!typedArray.hasValue(i10) || (resourceId = typedArray.getResourceId(i10, 0)) == 0 || (drawableA = p175l.a.a(context, resourceId)) == null) ? typedArray.getDrawable(i10) : drawableA;
    }

    public static boolean d(@NonNull Context context) {
        return context.getResources().getConfiguration().fontScale >= 1.3f;
    }
}
