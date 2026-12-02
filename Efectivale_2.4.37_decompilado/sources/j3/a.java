package j3;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import t2.b;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private static final int[] f12992a = {R.attr.theme, b.Y};

    /* renamed from: b, reason: collision with root package name */
    private static final int[] f12993b = {b.f14734z};

    private static int a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f12992a);
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = obtainStyledAttributes.getResourceId(1, 0);
        obtainStyledAttributes.recycle();
        if (resourceId != 0) {
            return resourceId;
        }
        return resourceId2;
    }

    private static int b(Context context, AttributeSet attributeSet, int i6, int i7) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f12993b, i6, i7);
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        obtainStyledAttributes.recycle();
        return resourceId;
    }

    public static Context c(Context context, AttributeSet attributeSet, int i6, int i7) {
        boolean z6;
        int b7 = b(context, attributeSet, i6, i7);
        if ((context instanceof androidx.appcompat.view.b) && ((androidx.appcompat.view.b) context).c() == b7) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (b7 != 0 && !z6) {
            androidx.appcompat.view.b bVar = new androidx.appcompat.view.b(context, b7);
            int a7 = a(context, attributeSet);
            if (a7 != 0) {
                bVar.getTheme().applyStyle(a7, true);
            }
            return bVar;
        }
        return context;
    }
}
