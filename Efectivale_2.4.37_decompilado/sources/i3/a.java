package i3;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import t2.b;
import t2.k;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class a extends AppCompatTextView {
    public a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    private void r(Resources.Theme theme, int i6) {
        TypedArray obtainStyledAttributes = theme.obtainStyledAttributes(i6, k.N3);
        int v6 = v(getContext(), obtainStyledAttributes, k.P3, k.Q3);
        obtainStyledAttributes.recycle();
        if (v6 >= 0) {
            setLineHeight(v6);
        }
    }

    private static boolean s(Context context) {
        return e3.a.b(context, b.W, true);
    }

    private static int t(Resources.Theme theme, AttributeSet attributeSet, int i6, int i7) {
        TypedArray obtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, k.R3, i6, i7);
        int resourceId = obtainStyledAttributes.getResourceId(k.S3, -1);
        obtainStyledAttributes.recycle();
        return resourceId;
    }

    private void u(AttributeSet attributeSet, int i6, int i7) {
        int t6;
        Context context = getContext();
        if (s(context)) {
            Resources.Theme theme = context.getTheme();
            if (!w(context, theme, attributeSet, i6, i7) && (t6 = t(theme, attributeSet, i6, i7)) != -1) {
                r(theme, t6);
            }
        }
    }

    private static int v(Context context, TypedArray typedArray, int... iArr) {
        int i6 = -1;
        for (int i7 = 0; i7 < iArr.length && i6 < 0; i7++) {
            i6 = e3.b.c(context, typedArray, iArr[i7], -1);
        }
        return i6;
    }

    private static boolean w(Context context, Resources.Theme theme, AttributeSet attributeSet, int i6, int i7) {
        TypedArray obtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, k.R3, i6, i7);
        int v6 = v(context, obtainStyledAttributes, k.T3, k.U3);
        obtainStyledAttributes.recycle();
        if (v6 != -1) {
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public void setTextAppearance(Context context, int i6) {
        super.setTextAppearance(context, i6);
        if (s(context)) {
            r(context.getTheme(), i6);
        }
    }

    public a(Context context, AttributeSet attributeSet, int i6) {
        super(j3.a.c(context, attributeSet, i6, 0), attributeSet, i6);
        u(attributeSet, i6, 0);
    }
}
