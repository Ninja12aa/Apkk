package androidx.vectordrawable.graphics.drawable;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import androidx.core.content.res.j;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class b extends f implements Animatable2Compat {

    /* renamed from: e, reason: collision with root package name */
    private c f4681e;

    /* renamed from: f, reason: collision with root package name */
    private Context f4682f;

    /* renamed from: g, reason: collision with root package name */
    private ArgbEvaluator f4683g;

    /* renamed from: h, reason: collision with root package name */
    d f4684h;

    /* renamed from: i, reason: collision with root package name */
    private Animator.AnimatorListener f4685i;

    /* renamed from: j, reason: collision with root package name */
    ArrayList f4686j;

    /* renamed from: k, reason: collision with root package name */
    final Drawable.Callback f4687k;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements Drawable.Callback {
        a() {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
            b.this.invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j6) {
            b.this.scheduleSelf(runnable, j6);
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            b.this.unscheduleSelf(runnable);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: androidx.vectordrawable.graphics.drawable.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0062b extends AnimatorListenerAdapter {
        C0062b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ArrayList arrayList = new ArrayList(b.this.f4686j);
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                ((Animatable2Compat.a) arrayList.get(i6)).b(b.this);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            ArrayList arrayList = new ArrayList(b.this.f4686j);
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                ((Animatable2Compat.a) arrayList.get(i6)).c(b.this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class c extends Drawable.ConstantState {

        /* renamed from: a, reason: collision with root package name */
        int f4690a;

        /* renamed from: b, reason: collision with root package name */
        g f4691b;

        /* renamed from: c, reason: collision with root package name */
        AnimatorSet f4692c;

        /* renamed from: d, reason: collision with root package name */
        ArrayList f4693d;

        /* renamed from: e, reason: collision with root package name */
        k.a f4694e;

        public c(Context context, c cVar, Drawable.Callback callback, Resources resources) {
            if (cVar != null) {
                this.f4690a = cVar.f4690a;
                g gVar = cVar.f4691b;
                if (gVar != null) {
                    Drawable.ConstantState constantState = gVar.getConstantState();
                    if (resources != null) {
                        this.f4691b = (g) constantState.newDrawable(resources);
                    } else {
                        this.f4691b = (g) constantState.newDrawable();
                    }
                    g gVar2 = (g) this.f4691b.mutate();
                    this.f4691b = gVar2;
                    gVar2.setCallback(callback);
                    this.f4691b.setBounds(cVar.f4691b.getBounds());
                    this.f4691b.h(false);
                }
                ArrayList arrayList = cVar.f4693d;
                if (arrayList != null) {
                    int size = arrayList.size();
                    this.f4693d = new ArrayList(size);
                    this.f4694e = new k.a(size);
                    for (int i6 = 0; i6 < size; i6++) {
                        Animator animator = (Animator) cVar.f4693d.get(i6);
                        Animator clone = animator.clone();
                        String str = (String) cVar.f4694e.get(animator);
                        clone.setTarget(this.f4691b.d(str));
                        this.f4693d.add(clone);
                        this.f4694e.put(clone, str);
                    }
                    a();
                }
            }
        }

        public void a() {
            if (this.f4692c == null) {
                this.f4692c = new AnimatorSet();
            }
            this.f4692c.playTogether(this.f4693d);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f4690a;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }
    }

    b() {
        this(null, null, null);
    }

    public static b a(Context context, int i6) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            b bVar = new b(context);
            Drawable e6 = androidx.core.content.res.g.e(context.getResources(), i6, context.getTheme());
            bVar.f4698b = e6;
            e6.setCallback(bVar.f4687k);
            bVar.f4684h = new d(bVar.f4698b.getConstantState());
            return bVar;
        }
        try {
            XmlResourceParser xml = context.getResources().getXml(i6);
            AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    break;
                }
            } while (next != 1);
            if (next == 2) {
                return b(context, context.getResources(), xml, asAttributeSet, context.getTheme());
            }
            throw new XmlPullParserException("No start tag found");
        } catch (IOException e7) {
            Log.e("AnimatedVDCompat", "parser error", e7);
            return null;
        } catch (XmlPullParserException e8) {
            Log.e("AnimatedVDCompat", "parser error", e8);
            return null;
        }
    }

    public static b b(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        b bVar = new b(context);
        bVar.inflate(resources, xmlPullParser, attributeSet, theme);
        return bVar;
    }

    private static void d(AnimatedVectorDrawable animatedVectorDrawable, Animatable2Compat.a aVar) {
        animatedVectorDrawable.registerAnimationCallback(aVar.a());
    }

    private void e() {
        Animator.AnimatorListener animatorListener = this.f4685i;
        if (animatorListener != null) {
            this.f4681e.f4692c.removeListener(animatorListener);
            this.f4685i = null;
        }
    }

    private void f(String str, Animator animator) {
        animator.setTarget(this.f4681e.f4691b.d(str));
        c cVar = this.f4681e;
        if (cVar.f4693d == null) {
            cVar.f4693d = new ArrayList();
            this.f4681e.f4694e = new k.a();
        }
        this.f4681e.f4693d.add(animator);
        this.f4681e.f4694e.put(animator, str);
    }

    private static boolean h(AnimatedVectorDrawable animatedVectorDrawable, Animatable2Compat.a aVar) {
        return animatedVectorDrawable.unregisterAnimationCallback(aVar.a());
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        Drawable drawable = this.f4698b;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.a(drawable, theme);
        }
    }

    public void c(Animatable2Compat.a aVar) {
        Drawable drawable = this.f4698b;
        if (drawable != null) {
            d((AnimatedVectorDrawable) drawable, aVar);
            return;
        }
        if (aVar != null) {
            if (this.f4686j == null) {
                this.f4686j = new ArrayList();
            }
            if (this.f4686j.contains(aVar)) {
                return;
            }
            this.f4686j.add(aVar);
            if (this.f4685i == null) {
                this.f4685i = new C0062b();
            }
            this.f4681e.f4692c.addListener(this.f4685i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f4698b;
        if (drawable != null) {
            return androidx.core.graphics.drawable.a.b(drawable);
        }
        return false;
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f4698b;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        this.f4681e.f4691b.draw(canvas);
        if (this.f4681e.f4692c.isStarted()) {
            invalidateSelf();
        }
    }

    public boolean g(Animatable2Compat.a aVar) {
        Drawable drawable = this.f4698b;
        if (drawable != null) {
            h((AnimatedVectorDrawable) drawable, aVar);
        }
        ArrayList arrayList = this.f4686j;
        if (arrayList != null && aVar != null) {
            boolean remove = arrayList.remove(aVar);
            if (this.f4686j.size() == 0) {
                e();
            }
            return remove;
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f4698b;
        if (drawable != null) {
            return androidx.core.graphics.drawable.a.d(drawable);
        }
        return this.f4681e.f4691b.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f4698b;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        return super.getChangingConfigurations() | this.f4681e.f4690a;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f4698b;
        if (drawable != null) {
            return androidx.core.graphics.drawable.a.e(drawable);
        }
        return this.f4681e.f4691b.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f4698b != null && Build.VERSION.SDK_INT >= 24) {
            return new d(this.f4698b.getConstantState());
        }
        return null;
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f4698b;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return this.f4681e.f4691b.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f4698b;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return this.f4681e.f4691b.getIntrinsicWidth();
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f4698b;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return this.f4681e.f4691b.getOpacity();
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        Drawable drawable = this.f4698b;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.g(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if ("animated-vector".equals(name)) {
                    TypedArray k6 = j.k(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f4673e);
                    int resourceId = k6.getResourceId(0, 0);
                    if (resourceId != 0) {
                        g b7 = g.b(resources, resourceId, theme);
                        b7.h(false);
                        b7.setCallback(this.f4687k);
                        g gVar = this.f4681e.f4691b;
                        if (gVar != null) {
                            gVar.setCallback(null);
                        }
                        this.f4681e.f4691b = b7;
                    }
                    k6.recycle();
                } else if ("target".equals(name)) {
                    TypedArray obtainAttributes = resources.obtainAttributes(attributeSet, androidx.vectordrawable.graphics.drawable.a.f4674f);
                    String string = obtainAttributes.getString(0);
                    int resourceId2 = obtainAttributes.getResourceId(1, 0);
                    if (resourceId2 != 0) {
                        Context context = this.f4682f;
                        if (context != null) {
                            f(string, androidx.vectordrawable.graphics.drawable.d.i(context, resourceId2));
                        } else {
                            obtainAttributes.recycle();
                            throw new IllegalStateException("Context can't be null when inflating animators");
                        }
                    }
                    obtainAttributes.recycle();
                } else {
                    continue;
                }
            }
            eventType = xmlPullParser.next();
        }
        this.f4681e.a();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f4698b;
        if (drawable != null) {
            return androidx.core.graphics.drawable.a.h(drawable);
        }
        return this.f4681e.f4691b.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        Drawable drawable = this.f4698b;
        if (drawable != null) {
            return ((AnimatedVectorDrawable) drawable).isRunning();
        }
        return this.f4681e.f4692c.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        Drawable drawable = this.f4698b;
        if (drawable != null) {
            return drawable.isStateful();
        }
        return this.f4681e.f4691b.isStateful();
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.f4698b;
        if (drawable != null) {
            drawable.mutate();
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f4698b;
        if (drawable != null) {
            drawable.setBounds(rect);
        } else {
            this.f4681e.f4691b.setBounds(rect);
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i6) {
        Drawable drawable = this.f4698b;
        if (drawable != null) {
            return drawable.setLevel(i6);
        }
        return this.f4681e.f4691b.setLevel(i6);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f4698b;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        return this.f4681e.f4691b.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i6) {
        Drawable drawable = this.f4698b;
        if (drawable != null) {
            drawable.setAlpha(i6);
        } else {
            this.f4681e.f4691b.setAlpha(i6);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z6) {
        Drawable drawable = this.f4698b;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.j(drawable, z6);
        } else {
            this.f4681e.f4691b.setAutoMirrored(z6);
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i6) {
        super.setChangingConfigurations(i6);
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i6, PorterDuff.Mode mode) {
        super.setColorFilter(i6, mode);
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z6) {
        super.setFilterBitmap(z6);
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f6, float f7) {
        super.setHotspot(f6, f7);
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i6, int i7, int i8, int i9) {
        super.setHotspotBounds(i6, i7, i8, i9);
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i6) {
        Drawable drawable = this.f4698b;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.n(drawable, i6);
        } else {
            this.f4681e.f4691b.setTint(i6);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f4698b;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.o(drawable, colorStateList);
        } else {
            this.f4681e.f4691b.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f4698b;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.p(drawable, mode);
        } else {
            this.f4681e.f4691b.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z6, boolean z7) {
        Drawable drawable = this.f4698b;
        if (drawable != null) {
            return drawable.setVisible(z6, z7);
        }
        this.f4681e.f4691b.setVisible(z6, z7);
        return super.setVisible(z6, z7);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        Drawable drawable = this.f4698b;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).start();
        } else {
            if (this.f4681e.f4692c.isStarted()) {
                return;
            }
            this.f4681e.f4692c.start();
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        Drawable drawable = this.f4698b;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).stop();
        } else {
            this.f4681e.f4692c.end();
        }
    }

    private b(Context context) {
        this(context, null, null);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f4698b;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f4681e.f4691b.setColorFilter(colorFilter);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static class d extends Drawable.ConstantState {

        /* renamed from: a, reason: collision with root package name */
        private final Drawable.ConstantState f4695a;

        public d(Drawable.ConstantState constantState) {
            this.f4695a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f4695a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f4695a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            b bVar = new b();
            Drawable newDrawable = this.f4695a.newDrawable();
            bVar.f4698b = newDrawable;
            newDrawable.setCallback(bVar.f4687k);
            return bVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            b bVar = new b();
            Drawable newDrawable = this.f4695a.newDrawable(resources);
            bVar.f4698b = newDrawable;
            newDrawable.setCallback(bVar.f4687k);
            return bVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            b bVar = new b();
            Drawable newDrawable = this.f4695a.newDrawable(resources, theme);
            bVar.f4698b = newDrawable;
            newDrawable.setCallback(bVar.f4687k);
            return bVar;
        }
    }

    private b(Context context, c cVar, Resources resources) {
        this.f4683g = null;
        this.f4685i = null;
        this.f4686j = null;
        a aVar = new a();
        this.f4687k = aVar;
        this.f4682f = context;
        if (cVar != null) {
            this.f4681e = cVar;
        } else {
            this.f4681e = new c(context, cVar, aVar, resources);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        inflate(resources, xmlPullParser, attributeSet, null);
    }
}
