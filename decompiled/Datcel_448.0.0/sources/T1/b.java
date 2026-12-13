package T1;

import android.content.res.ColorStateList;
import android.graphics.drawable.Animatable2;
import android.graphics.drawable.Drawable;

/* loaded from: classes.dex */
public final class b extends Animatable2.AnimationCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ W3.a f6437a;

    public b(W3.a aVar) {
        this.f6437a = aVar;
    }

    @Override // android.graphics.drawable.Animatable2.AnimationCallback
    public final void onAnimationEnd(Drawable drawable) {
        ColorStateList colorStateList = this.f6437a.f7269b.f7276B;
        if (colorStateList != null) {
            drawable.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Animatable2.AnimationCallback
    public final void onAnimationStart(Drawable drawable) {
        W3.c cVar = this.f6437a.f7269b;
        ColorStateList colorStateList = cVar.f7276B;
        if (colorStateList != null) {
            drawable.setTint(colorStateList.getColorForState(cVar.f7280F, colorStateList.getDefaultColor()));
        }
    }
}
