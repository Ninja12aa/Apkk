package T1;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* loaded from: classes.dex */
public final class n extends Drawable.ConstantState {

    /* renamed from: a, reason: collision with root package name */
    public int f6487a;

    /* renamed from: b, reason: collision with root package name */
    public m f6488b;

    /* renamed from: c, reason: collision with root package name */
    public ColorStateList f6489c;

    /* renamed from: d, reason: collision with root package name */
    public PorterDuff.Mode f6490d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f6491e;

    /* renamed from: f, reason: collision with root package name */
    public Bitmap f6492f;

    /* renamed from: g, reason: collision with root package name */
    public ColorStateList f6493g;

    /* renamed from: h, reason: collision with root package name */
    public PorterDuff.Mode f6494h;

    /* renamed from: i, reason: collision with root package name */
    public int f6495i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f6496j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f6497k;
    public Paint l;

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        return this.f6487a;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        return new p(this);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        return new p(this);
    }
}
