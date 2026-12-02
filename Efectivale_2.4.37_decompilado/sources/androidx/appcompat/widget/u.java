package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RatingBar;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class u extends RatingBar {

    /* renamed from: b, reason: collision with root package name */
    private final s f1634b;

    public u(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, c.a.F);
    }

    @Override // android.widget.RatingBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected synchronized void onMeasure(int i6, int i7) {
        super.onMeasure(i6, i7);
        Bitmap b7 = this.f1634b.b();
        if (b7 != null) {
            setMeasuredDimension(View.resolveSizeAndState(b7.getWidth() * getNumStars(), i6, 0), getMeasuredHeight());
        }
    }

    public u(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        l0.a(this, getContext());
        s sVar = new s(this);
        this.f1634b = sVar;
        sVar.c(attributeSet, i6);
    }
}
