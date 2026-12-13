package E;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* loaded from: classes.dex */
public final class p extends View {
    public p(Context context) {
        super(context);
        super.setVisibility(8);
    }

    @Override // android.view.View
    public final void onMeasure(int i9, int i10) {
        setMeasuredDimension(0, 0);
    }

    public void setGuidelineBegin(int i9) {
        e eVar = (e) getLayoutParams();
        eVar.f1640a = i9;
        setLayoutParams(eVar);
    }

    public void setGuidelineEnd(int i9) {
        e eVar = (e) getLayoutParams();
        eVar.f1642b = i9;
        setLayoutParams(eVar);
    }

    public void setGuidelinePercent(float f9) {
        e eVar = (e) getLayoutParams();
        eVar.f1644c = f9;
        setLayoutParams(eVar);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
    }

    @Override // android.view.View
    public void setVisibility(int i9) {
    }
}
