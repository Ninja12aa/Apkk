package T1;

import a.AbstractC0345a;
import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import x.C1427e;

/* loaded from: classes.dex */
public final class f extends g implements Animatable {

    /* renamed from: c, reason: collision with root package name */
    public final Context f6445c;

    /* renamed from: d, reason: collision with root package name */
    public R3.a f6446d = null;

    /* renamed from: e, reason: collision with root package name */
    public ArrayList f6447e = null;

    /* renamed from: f, reason: collision with root package name */
    public final c f6448f = new c(this);

    /* renamed from: b, reason: collision with root package name */
    public final d f6444b = new d();

    public f(Context context) {
        this.f6445c = context;
    }

    @Override // T1.g, android.graphics.drawable.Drawable
    public final void applyTheme(Resources.Theme theme) {
        Drawable drawable = this.f6449a;
        if (drawable != null) {
            drawable.applyTheme(theme);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.f6449a;
        if (drawable != null) {
            return drawable.canApplyTheme();
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Drawable drawable = this.f6449a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        d dVar = this.f6444b;
        dVar.f6439a.draw(canvas);
        if (dVar.f6440b.isStarted()) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.f6449a;
        return drawable != null ? drawable.getAlpha() : this.f6444b.f6439a.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = this.f6449a;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        int changingConfigurations = super.getChangingConfigurations();
        this.f6444b.getClass();
        return changingConfigurations;
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = this.f6449a;
        return drawable != null ? drawable.getColorFilter() : this.f6444b.f6439a.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.f6449a != null) {
            return new e(this.f6449a.getConstantState());
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.f6449a;
        return drawable != null ? drawable.getIntrinsicHeight() : this.f6444b.f6439a.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.f6449a;
        return drawable != null ? drawable.getIntrinsicWidth() : this.f6444b.f6439a.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.f6449a;
        return drawable != null ? drawable.getOpacity() : this.f6444b.f6439a.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        d dVar;
        Drawable drawable = this.f6449a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
            return;
        }
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            dVar = this.f6444b;
            if (eventType == 1 || (xmlPullParser.getDepth() < depth && eventType == 3)) {
                break;
            }
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if ("animated-vector".equals(name)) {
                    TypedArray g2 = K.b.g(resources, theme, attributeSet, a.f6435e);
                    int resourceId = g2.getResourceId(0, 0);
                    if (resourceId != 0) {
                        p pVar = new p();
                        ThreadLocal threadLocal = K.k.f4012a;
                        pVar.f6449a = resources.getDrawable(resourceId, theme);
                        new o(pVar.f6449a.getConstantState());
                        pVar.f6504f = false;
                        pVar.setCallback(this.f6448f);
                        p pVar2 = dVar.f6439a;
                        if (pVar2 != null) {
                            pVar2.setCallback(null);
                        }
                        dVar.f6439a = pVar;
                    }
                    g2.recycle();
                } else if ("target".equals(name)) {
                    TypedArray obtainAttributes = resources.obtainAttributes(attributeSet, a.f6436f);
                    String string = obtainAttributes.getString(0);
                    int resourceId2 = obtainAttributes.getResourceId(1, 0);
                    if (resourceId2 != 0) {
                        Context context = this.f6445c;
                        if (context == null) {
                            obtainAttributes.recycle();
                            throw new IllegalStateException("Context can't be null when inflating animators");
                        }
                        Animator loadAnimator = AnimatorInflater.loadAnimator(context, resourceId2);
                        loadAnimator.setTarget(dVar.f6439a.f6500b.f6488b.f6486o.get(string));
                        if (dVar.f6441c == null) {
                            dVar.f6441c = new ArrayList();
                            dVar.f6442d = new C1427e(0);
                        }
                        dVar.f6441c.add(loadAnimator);
                        dVar.f6442d.put(loadAnimator, string);
                    }
                    obtainAttributes.recycle();
                } else {
                    continue;
                }
            }
            eventType = xmlPullParser.next();
        }
        if (dVar.f6440b == null) {
            dVar.f6440b = new AnimatorSet();
        }
        dVar.f6440b.playTogether(dVar.f6441c);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.f6449a;
        return drawable != null ? drawable.isAutoMirrored() : this.f6444b.f6439a.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        Drawable drawable = this.f6449a;
        return drawable != null ? ((AnimatedVectorDrawable) drawable).isRunning() : this.f6444b.f6440b.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable drawable = this.f6449a;
        return drawable != null ? drawable.isStateful() : this.f6444b.f6439a.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.f6449a;
        if (drawable != null) {
            drawable.mutate();
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f6449a;
        if (drawable != null) {
            drawable.setBounds(rect);
        } else {
            this.f6444b.f6439a.setBounds(rect);
        }
    }

    @Override // T1.g, android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i9) {
        Drawable drawable = this.f6449a;
        return drawable != null ? drawable.setLevel(i9) : this.f6444b.f6439a.setLevel(i9);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f6449a;
        return drawable != null ? drawable.setState(iArr) : this.f6444b.f6439a.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i9) {
        Drawable drawable = this.f6449a;
        if (drawable != null) {
            drawable.setAlpha(i9);
        } else {
            this.f6444b.f6439a.setAlpha(i9);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z8) {
        Drawable drawable = this.f6449a;
        if (drawable != null) {
            drawable.setAutoMirrored(z8);
        } else {
            this.f6444b.f6439a.setAutoMirrored(z8);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f6449a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f6444b.f6439a.setColorFilter(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i9) {
        Drawable drawable = this.f6449a;
        if (drawable != null) {
            AbstractC0345a.r(drawable, i9);
        } else {
            this.f6444b.f6439a.setTint(i9);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f6449a;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
        } else {
            this.f6444b.f6439a.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f6449a;
        if (drawable != null) {
            drawable.setTintMode(mode);
        } else {
            this.f6444b.f6439a.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z8, boolean z9) {
        Drawable drawable = this.f6449a;
        if (drawable != null) {
            return drawable.setVisible(z8, z9);
        }
        this.f6444b.f6439a.setVisible(z8, z9);
        return super.setVisible(z8, z9);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        Drawable drawable = this.f6449a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).start();
            return;
        }
        d dVar = this.f6444b;
        if (dVar.f6440b.isStarted()) {
            return;
        }
        dVar.f6440b.start();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        Drawable drawable = this.f6449a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).stop();
        } else {
            this.f6444b.f6440b.end();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        inflate(resources, xmlPullParser, attributeSet, null);
    }
}
