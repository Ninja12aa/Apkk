package n;

import O2.AbstractC0262k7;
import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.AppCompatImageView;
import com.github.dart_lang.jni.R;
import m.ViewOnTouchListenerC1391a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: n.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1425i extends AppCompatImageView implements InterfaceC1429k {

    /* renamed from: Q, reason: collision with root package name */
    public final /* synthetic */ C1427j f11939Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1425i(C1427j c1427j, Context context) {
        super(context, null, R.attr.actionOverflowButtonStyle);
        this.f11939Q = c1427j;
        setClickable(true);
        setFocusable(true);
        setVisibility(0);
        setEnabled(true);
        AbstractC0262k7.a(this, getContentDescription());
        setOnTouchListener(new ViewOnTouchListenerC1391a(this, this));
    }

    @Override // n.InterfaceC1429k
    public final boolean b() {
        return false;
    }

    @Override // n.InterfaceC1429k
    public final boolean c() {
        return false;
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (super.performClick()) {
            return true;
        }
        playSoundEffect(0);
        this.f11939Q.i();
        return true;
    }

    @Override // android.widget.ImageView
    public final boolean setFrame(int i6, int i7, int i8, int i9) {
        boolean frame = super.setFrame(i6, i7, i8, i9);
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
