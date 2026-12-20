package p398z1;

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
import android.util.TypedValue;
import androidx.annotation.NonNull;
import com.citymarket.nuevaapp.R;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p302t0.g;
import p302t0.j;

/* JADX INFO: compiled from: AnimatedVectorDrawableCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class d extends f implements Animatable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f38140b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f38141c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public e f38142d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList<p398z1.c> f38143e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f38144f;

    /* JADX INFO: compiled from: AnimatedVectorDrawableCompat.java */
    public class a implements Drawable.Callback {
        public a() {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public final void invalidateDrawable(Drawable drawable) {
            d.this.invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j10) {
            d.this.scheduleSelf(runnable, j10);
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            d.this.unscheduleSelf(runnable);
        }
    }

    /* JADX INFO: compiled from: AnimatedVectorDrawableCompat.java */
    public static class b extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public g f38146a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public AnimatorSet f38147b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ArrayList<Animator> f38148c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public p080f0.a<Animator, String> f38149d;

        public b(Context context, b bVar, Drawable.Callback callback, Resources resources) {
            if (bVar != null) {
                g gVar = bVar.f38146a;
                if (gVar != null) {
                    Drawable.ConstantState constantState = gVar.getConstantState();
                    if (resources != null) {
                        this.f38146a = (g) constantState.newDrawable(resources);
                    } else {
                        this.f38146a = (g) constantState.newDrawable();
                    }
                    g gVar2 = this.f38146a;
                    gVar2.mutate();
                    this.f38146a = gVar2;
                    gVar2.setCallback(callback);
                    this.f38146a.setBounds(bVar.f38146a.getBounds());
                    this.f38146a.f38158f = false;
                }
                ArrayList<Animator> arrayList = bVar.f38148c;
                if (arrayList != null) {
                    int size = arrayList.size();
                    this.f38148c = new ArrayList<>(size);
                    this.f38149d = new p080f0.a<>(size);
                    for (int i10 = 0; i10 < size; i10++) {
                        Animator animator = bVar.f38148c.get(i10);
                        Animator animatorClone = animator.clone();
                        String str = bVar.f38149d.get(animator);
                        animatorClone.setTarget(this.f38146a.f38154b.f38204b.f38202o.get(str));
                        this.f38148c.add(animatorClone);
                        this.f38149d.put(animatorClone, str);
                    }
                    if (this.f38147b == null) {
                        this.f38147b = new AnimatorSet();
                    }
                    this.f38147b.playTogether(this.f38148c);
                }
            }
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable() {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources) {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }
    }

    /* JADX INFO: compiled from: AnimatedVectorDrawableCompat.java */
    public static class c extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Drawable.ConstantState f38150a;

        public c(Drawable.ConstantState constantState) {
            this.f38150a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final boolean canApplyTheme() {
            return this.f38150a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final int getChangingConfigurations() {
            return this.f38150a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable() {
            d dVar = new d();
            Drawable drawableNewDrawable = this.f38150a.newDrawable();
            dVar.f38152a = drawableNewDrawable;
            drawableNewDrawable.setCallback(dVar.f38144f);
            return dVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources) {
            d dVar = new d();
            Drawable drawableNewDrawable = this.f38150a.newDrawable(resources);
            dVar.f38152a = drawableNewDrawable;
            drawableNewDrawable.setCallback(dVar.f38144f);
            return dVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
            d dVar = new d();
            Drawable drawableNewDrawable = this.f38150a.newDrawable(resources, theme);
            dVar.f38152a = drawableNewDrawable;
            drawableNewDrawable.setCallback(dVar.f38144f);
            return dVar;
        }
    }

    public d() {
        this(null, null, null);
    }

    private d(Context context) {
        this(context, null, null);
    }

    private d(Context context, b bVar, Resources resources) {
        this.f38142d = null;
        this.f38143e = null;
        a aVar = new a();
        this.f38144f = aVar;
        this.f38141c = context;
        if (bVar != null) {
            this.f38140b = bVar;
        } else {
            this.f38140b = new b(context, bVar, aVar, resources);
        }
    }

    public static d a(@NonNull Context context) {
        d dVar = new d(context);
        Resources resources = context.getResources();
        Resources.Theme theme = context.getTheme();
        ThreadLocal<TypedValue> threadLocal = g.f36002a;
        Drawable drawableA = g.a.a(resources, R.drawable.mtrl_checkbox_button_checked_unchecked, theme);
        dVar.f38152a = drawableA;
        drawableA.setCallback(dVar.f38144f);
        new c(dVar.f38152a.getConstantState());
        return dVar;
    }

    @Override // p398z1.f, android.graphics.drawable.Drawable
    public final void applyTheme(Resources.Theme theme) {
        Drawable drawable = this.f38152a;
        if (drawable != null) {
            p334v0.a.C0478a.a(drawable, theme);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.f38152a;
        if (drawable != null) {
            return p334v0.a.C0478a.b(drawable);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Drawable drawable = this.f38152a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        b bVar = this.f38140b;
        bVar.f38146a.draw(canvas);
        if (bVar.f38147b.isStarted()) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.f38152a;
        return drawable != null ? drawable.getAlpha() : this.f38140b.f38146a.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = this.f38152a;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        int changingConfigurations = super.getChangingConfigurations();
        this.f38140b.getClass();
        return changingConfigurations;
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = this.f38152a;
        return drawable != null ? p334v0.a.C0478a.c(drawable) : this.f38140b.f38146a.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.f38152a != null) {
            return new c(this.f38152a.getConstantState());
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.f38152a;
        return drawable != null ? drawable.getIntrinsicHeight() : this.f38140b.f38146a.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.f38152a;
        return drawable != null ? drawable.getIntrinsicWidth() : this.f38140b.f38146a.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.f38152a;
        return drawable != null ? drawable.getOpacity() : this.f38140b.f38146a.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        inflate(resources, xmlPullParser, attributeSet, null);
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        b bVar;
        Drawable drawable = this.f38152a;
        if (drawable != null) {
            p334v0.a.C0478a.d(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            bVar = this.f38140b;
            if (eventType == 1 || (xmlPullParser.getDepth() < depth && eventType == 3)) {
                break;
            }
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if ("animated-vector".equals(name)) {
                    TypedArray typedArrayF = j.f(resources, theme, attributeSet, p398z1.a.f38136e);
                    int resourceId = typedArrayF.getResourceId(0, 0);
                    if (resourceId != 0) {
                        g gVar = new g();
                        ThreadLocal<TypedValue> threadLocal = g.f36002a;
                        gVar.f38152a = g.a.a(resources, resourceId, theme);
                        new g.i(gVar.f38152a.getConstantState());
                        gVar.f38158f = false;
                        gVar.setCallback(this.f38144f);
                        g gVar2 = bVar.f38146a;
                        if (gVar2 != null) {
                            gVar2.setCallback(null);
                        }
                        bVar.f38146a = gVar;
                    }
                    typedArrayF.recycle();
                } else if ("target".equals(name)) {
                    TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, p398z1.a.f38137f);
                    String string = typedArrayObtainAttributes.getString(0);
                    int resourceId2 = typedArrayObtainAttributes.getResourceId(1, 0);
                    if (resourceId2 != 0) {
                        Context context = this.f38141c;
                        if (context == null) {
                            typedArrayObtainAttributes.recycle();
                            throw new IllegalStateException("Context can't be null when inflating animators");
                        }
                        Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(context, resourceId2);
                        animatorLoadAnimator.setTarget(bVar.f38146a.f38154b.f38204b.f38202o.get(string));
                        if (bVar.f38148c == null) {
                            bVar.f38148c = new ArrayList<>();
                            bVar.f38149d = new p080f0.a<>();
                        }
                        bVar.f38148c.add(animatorLoadAnimator);
                        bVar.f38149d.put(animatorLoadAnimator, string);
                    }
                    typedArrayObtainAttributes.recycle();
                } else {
                    continue;
                }
            }
            eventType = xmlPullParser.next();
        }
        if (bVar.f38147b == null) {
            bVar.f38147b = new AnimatorSet();
        }
        bVar.f38147b.playTogether(bVar.f38148c);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.f38152a;
        return drawable != null ? drawable.isAutoMirrored() : this.f38140b.f38146a.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        Drawable drawable = this.f38152a;
        return drawable != null ? ((AnimatedVectorDrawable) drawable).isRunning() : this.f38140b.f38147b.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable drawable = this.f38152a;
        return drawable != null ? drawable.isStateful() : this.f38140b.f38146a.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.f38152a;
        if (drawable != null) {
            drawable.mutate();
        }
        return this;
    }

    @Override // p398z1.f, android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f38152a;
        if (drawable != null) {
            drawable.setBounds(rect);
        } else {
            this.f38140b.f38146a.setBounds(rect);
        }
    }

    @Override // p398z1.f, android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i10) {
        Drawable drawable = this.f38152a;
        return drawable != null ? drawable.setLevel(i10) : this.f38140b.f38146a.setLevel(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f38152a;
        return drawable != null ? drawable.setState(iArr) : this.f38140b.f38146a.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        Drawable drawable = this.f38152a;
        if (drawable != null) {
            drawable.setAlpha(i10);
        } else {
            this.f38140b.f38146a.setAlpha(i10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z10) {
        Drawable drawable = this.f38152a;
        if (drawable != null) {
            drawable.setAutoMirrored(z10);
        } else {
            this.f38140b.f38146a.setAutoMirrored(z10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f38152a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f38140b.f38146a.setColorFilter(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i10) {
        Drawable drawable = this.f38152a;
        if (drawable != null) {
            p334v0.a.a(drawable, i10);
        } else {
            this.f38140b.f38146a.setTint(i10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f38152a;
        if (drawable != null) {
            p334v0.a.C0478a.h(drawable, colorStateList);
        } else {
            this.f38140b.f38146a.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f38152a;
        if (drawable != null) {
            p334v0.a.C0478a.i(drawable, mode);
        } else {
            this.f38140b.f38146a.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z10, boolean z11) {
        Drawable drawable = this.f38152a;
        if (drawable != null) {
            return drawable.setVisible(z10, z11);
        }
        this.f38140b.f38146a.setVisible(z10, z11);
        return super.setVisible(z10, z11);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        Drawable drawable = this.f38152a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).start();
            return;
        }
        b bVar = this.f38140b;
        if (bVar.f38147b.isStarted()) {
            return;
        }
        bVar.f38147b.start();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        Drawable drawable = this.f38152a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).stop();
        } else {
            this.f38140b.f38147b.end();
        }
    }
}
