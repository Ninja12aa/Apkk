package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.widget.SeekBar;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class w extends SeekBar {

    /* renamed from: b, reason: collision with root package name */
    private final x f1636b;

    public w(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, c.a.H);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        this.f1636b.h();
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        this.f1636b.i();
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected synchronized void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f1636b.g(canvas);
    }

    public w(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        l0.a(this, getContext());
        x xVar = new x(this);
        this.f1636b = xVar;
        xVar.c(attributeSet, i6);
    }
}
