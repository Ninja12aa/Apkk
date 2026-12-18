package company.codeman.efectivale.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import r4.b;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class EfectivaleTextView extends AppCompatTextView {
    public EfectivaleTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        r(context, attributeSet);
    }

    private void r(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.f14525a);
        s(context, obtainStyledAttributes.getString(0));
        obtainStyledAttributes.recycle();
    }

    private void s(Context context, String str) {
        if (str != null) {
            setTypeface(Typeface.createFromAsset(context.getAssets(), str));
        }
    }
}
