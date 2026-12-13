package q;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.AppCompatImageView;
import com.linn.datcel.R;
import p.C1050b;

/* renamed from: q.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1118j extends AppCompatImageView implements InterfaceC1122l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1120k f15299d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1118j(C1120k c1120k, Context context) {
        super(context, null, R.attr.actionOverflowButtonStyle);
        this.f15299d = c1120k;
        setClickable(true);
        setFocusable(true);
        setVisibility(0);
        setEnabled(true);
        D3.c.V(this, getContentDescription());
        setOnTouchListener(new C1050b(this, this));
    }

    @Override // q.InterfaceC1122l
    public final boolean a() {
        return false;
    }

    @Override // q.InterfaceC1122l
    public final boolean c() {
        return false;
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (super.performClick()) {
            return true;
        }
        playSoundEffect(0);
        this.f15299d.l();
        return true;
    }

    @Override // android.widget.ImageView
    public final boolean setFrame(int i9, int i10, int i11, int i12) {
        boolean frame = super.setFrame(i9, i10, i11, i12);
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
