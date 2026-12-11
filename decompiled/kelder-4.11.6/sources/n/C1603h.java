package n;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.AppCompatImageView;
import m.ViewOnTouchListenerC1562a;
import mx.kelder.R;

/* renamed from: n.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1603h extends AppCompatImageView implements InterfaceC1606j {

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ C1605i f11136V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1603h(C1605i c1605i, Context context) {
        super(context, null, R.attr.actionOverflowButtonStyle);
        this.f11136V = c1605i;
        setClickable(true);
        setFocusable(true);
        setVisibility(0);
        setEnabled(true);
        Y2.P.a(this, getContentDescription());
        setOnTouchListener(new ViewOnTouchListenerC1562a(this, this));
    }

    @Override // n.InterfaceC1606j
    public final boolean b() {
        return false;
    }

    @Override // n.InterfaceC1606j
    public final boolean c() {
        return false;
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (super.performClick()) {
            return true;
        }
        playSoundEffect(0);
        this.f11136V.k();
        return true;
    }

    @Override // android.widget.ImageView
    public final boolean setFrame(int i5, int i6, int i7, int i8) {
        boolean frame = super.setFrame(i5, i6, i7, i8);
        Drawable drawable = getDrawable();
        Drawable background = getBackground();
        if (drawable != null && background != null) {
            int width = getWidth();
            int height = getHeight();
            int max = Math.max(width, height) / 2;
            int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
            int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
            background.setHotspotBounds(paddingLeft - max, paddingTop - max, paddingLeft + max, paddingTop + max);
        }
        return frame;
    }
}
