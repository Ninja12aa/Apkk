package q;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.ActionBarContainer;

/* renamed from: q.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1102b extends Drawable {

    /* renamed from: a, reason: collision with root package name */
    public final ActionBarContainer f15244a;

    public C1102b(ActionBarContainer actionBarContainer) {
        this.f15244a = actionBarContainer;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        ActionBarContainer actionBarContainer = this.f15244a;
        if (actionBarContainer.f8588t) {
            Drawable drawable = actionBarContainer.f8587f;
            if (drawable != null) {
                drawable.draw(canvas);
                return;
            }
            return;
        }
        Drawable drawable2 = actionBarContainer.f8585d;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        Drawable drawable3 = actionBarContainer.f8586e;
        if (drawable3 == null || !actionBarContainer.f8589u) {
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
        ActionBarContainer actionBarContainer = this.f15244a;
        if (actionBarContainer.f8588t) {
            if (actionBarContainer.f8587f != null) {
                actionBarContainer.f8585d.getOutline(outline);
            }
        } else {
            Drawable drawable = actionBarContainer.f8585d;
            if (drawable != null) {
                drawable.getOutline(outline);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i9) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
