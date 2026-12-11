package n;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.ActionBarContainer;

/* renamed from: n.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1589a extends Drawable {

    /* renamed from: a, reason: collision with root package name */
    public final ActionBarContainer f11105a;

    public C1589a(ActionBarContainer actionBarContainer) {
        this.f11105a = actionBarContainer;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        ActionBarContainer actionBarContainer = this.f11105a;
        if (actionBarContainer.f5360b0) {
            Drawable drawable = actionBarContainer.f5359a0;
            if (drawable != null) {
                drawable.draw(canvas);
                return;
            }
            return;
        }
        Drawable drawable2 = actionBarContainer.f5357V;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        Drawable drawable3 = actionBarContainer.f5358W;
        if (drawable3 == null || !actionBarContainer.f5361c0) {
            return;
        }
        drawable3.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        ActionBarContainer actionBarContainer = this.f11105a;
        if (actionBarContainer.f5360b0) {
            if (actionBarContainer.f5359a0 != null) {
                actionBarContainer.f5357V.getOutline(outline);
            }
        } else {
            Drawable drawable = actionBarContainer.f5357V;
            if (drawable != null) {
                drawable.getOutline(outline);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i5) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
