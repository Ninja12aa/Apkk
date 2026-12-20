package h;

import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.StateSet;
import androidx.appcompat.widget.a1;
import androidx.collection.h;
import androidx.core.content.res.k;
import h.b;
import h.e;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public class a extends h.e implements androidx.core.graphics.drawable.b {

    /* renamed from: o, reason: collision with root package name */
    private c f28258o;

    /* renamed from: p, reason: collision with root package name */
    private g f28259p;

    /* renamed from: q, reason: collision with root package name */
    private int f28260q;

    /* renamed from: r, reason: collision with root package name */
    private int f28261r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f28262s;

    private static class b extends g {

        /* renamed from: a, reason: collision with root package name */
        private final Animatable f28263a;

        b(Animatable animatable) {
            super();
            this.f28263a = animatable;
        }

        @Override // h.a.g
        public void c() {
            this.f28263a.start();
        }

        @Override // h.a.g
        public void d() {
            this.f28263a.stop();
        }
    }

    static class c extends e.a {
        androidx.collection.d K;
        h L;

        c(c cVar, a aVar, Resources resources) {
            super(cVar, aVar, resources);
            h hVar;
            if (cVar != null) {
                this.K = cVar.K;
                hVar = cVar.L;
            } else {
                this.K = new androidx.collection.d();
                hVar = new h();
            }
            this.L = hVar;
        }

        private static long D(int i10, int i11) {
            return i11 | (i10 << 32);
        }

        int B(int[] iArr, Drawable drawable, int i10) {
            int z10 = super.z(iArr, drawable);
            this.L.i(z10, Integer.valueOf(i10));
            return z10;
        }

        int C(int i10, int i11, Drawable drawable, boolean z10) {
            int a10 = super.a(drawable);
            long D = D(i10, i11);
            long j10 = z10 ? 8589934592L : 0L;
            long j11 = a10;
            this.K.a(D, Long.valueOf(j11 | j10));
            if (z10) {
                this.K.a(D(i11, i10), Long.valueOf(4294967296L | j11 | j10));
            }
            return a10;
        }

        int E(int i10) {
            if (i10 < 0) {
                return 0;
            }
            return ((Integer) this.L.f(i10, 0)).intValue();
        }

        int F(int[] iArr) {
            int A = super.A(iArr);
            return A >= 0 ? A : super.A(StateSet.WILD_CARD);
        }

        int G(int i10, int i11) {
            return (int) ((Long) this.K.g(D(i10, i11), -1L)).longValue();
        }

        boolean H(int i10, int i11) {
            return (((Long) this.K.g(D(i10, i11), -1L)).longValue() & 4294967296L) != 0;
        }

        boolean I(int i10, int i11) {
            return (((Long) this.K.g(D(i10, i11), -1L)).longValue() & 8589934592L) != 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new a(this, null);
        }

        @Override // h.e.a, h.b.d
        void r() {
            this.K = this.K.clone();
            this.L = this.L.clone();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new a(this, resources);
        }
    }

    private static class d extends g {

        /* renamed from: a, reason: collision with root package name */
        private final androidx.vectordrawable.graphics.drawable.c f28264a;

        d(androidx.vectordrawable.graphics.drawable.c cVar) {
            super();
            this.f28264a = cVar;
        }

        @Override // h.a.g
        public void c() {
            this.f28264a.start();
        }

        @Override // h.a.g
        public void d() {
            this.f28264a.stop();
        }
    }

    private static class e extends g {

        /* renamed from: a, reason: collision with root package name */
        private final ObjectAnimator f28265a;

        /* renamed from: b, reason: collision with root package name */
        private final boolean f28266b;

        e(AnimationDrawable animationDrawable, boolean z10, boolean z11) {
            super();
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            int i10 = z10 ? numberOfFrames - 1 : 0;
            int i11 = z10 ? 0 : numberOfFrames - 1;
            f fVar = new f(animationDrawable, z10);
            ObjectAnimator ofInt = ObjectAnimator.ofInt(animationDrawable, "currentIndex", i10, i11);
            i.b.a(ofInt, true);
            ofInt.setDuration(fVar.a());
            ofInt.setInterpolator(fVar);
            this.f28266b = z11;
            this.f28265a = ofInt;
        }

        @Override // h.a.g
        public boolean a() {
            return this.f28266b;
        }

        @Override // h.a.g
        public void b() {
            this.f28265a.reverse();
        }

        @Override // h.a.g
        public void c() {
            this.f28265a.start();
        }

        @Override // h.a.g
        public void d() {
            this.f28265a.cancel();
        }
    }

    private static class f implements TimeInterpolator {

        /* renamed from: a, reason: collision with root package name */
        private int[] f28267a;

        /* renamed from: b, reason: collision with root package name */
        private int f28268b;

        /* renamed from: c, reason: collision with root package name */
        private int f28269c;

        f(AnimationDrawable animationDrawable, boolean z10) {
            b(animationDrawable, z10);
        }

        int a() {
            return this.f28269c;
        }

        int b(AnimationDrawable animationDrawable, boolean z10) {
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            this.f28268b = numberOfFrames;
            int[] iArr = this.f28267a;
            if (iArr == null || iArr.length < numberOfFrames) {
                this.f28267a = new int[numberOfFrames];
            }
            int[] iArr2 = this.f28267a;
            int i10 = 0;
            for (int i11 = 0; i11 < numberOfFrames; i11++) {
                int duration = animationDrawable.getDuration(z10 ? (numberOfFrames - i11) - 1 : i11);
                iArr2[i11] = duration;
                i10 += duration;
            }
            this.f28269c = i10;
            return i10;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            int i10 = (int) ((f10 * this.f28269c) + 0.5f);
            int i11 = this.f28268b;
            int[] iArr = this.f28267a;
            int i12 = 0;
            while (i12 < i11) {
                int i13 = iArr[i12];
                if (i10 < i13) {
                    break;
                }
                i10 -= i13;
                i12++;
            }
            return (i12 / i11) + (i12 < i11 ? i10 / this.f28269c : 0.0f);
        }
    }

    private static abstract class g {
        private g() {
        }

        public boolean a() {
            return false;
        }

        public void b() {
        }

        public abstract void c();

        public abstract void d();
    }

    public a() {
        this(null, null);
    }

    public static a l(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        String name = xmlPullParser.getName();
        if (name.equals("animated-selector")) {
            a aVar = new a();
            aVar.m(context, resources, xmlPullParser, attributeSet, theme);
            return aVar;
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid animated-selector tag " + name);
    }

    private void n(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1) {
                return;
            }
            int depth2 = xmlPullParser.getDepth();
            if (depth2 < depth && next == 3) {
                return;
            }
            if (next == 2 && depth2 <= depth) {
                if (xmlPullParser.getName().equals("item")) {
                    p(context, resources, xmlPullParser, attributeSet, theme);
                } else if (xmlPullParser.getName().equals("transition")) {
                    q(context, resources, xmlPullParser, attributeSet, theme);
                }
            }
        }
    }

    private void o() {
        onStateChange(getState());
    }

    private int p(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        int next;
        TypedArray s10 = k.s(resources, theme, attributeSet, i.e.f28869h);
        int resourceId = s10.getResourceId(i.e.f28870i, 0);
        int resourceId2 = s10.getResourceId(i.e.f28871j, -1);
        Drawable j10 = resourceId2 > 0 ? a1.h().j(context, resourceId2) : null;
        s10.recycle();
        int[] j11 = j(attributeSet);
        if (j10 == null) {
            do {
                next = xmlPullParser.next();
            } while (next == 4);
            if (next != 2) {
                throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
            }
            j10 = xmlPullParser.getName().equals("vector") ? androidx.vectordrawable.graphics.drawable.h.c(resources, xmlPullParser, attributeSet, theme) : i.c.a(resources, xmlPullParser, attributeSet, theme);
        }
        if (j10 != null) {
            return this.f28258o.B(j11, j10, resourceId);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
    }

    private int q(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        int next;
        TypedArray s10 = k.s(resources, theme, attributeSet, i.e.f28872k);
        int resourceId = s10.getResourceId(i.e.f28875n, -1);
        int resourceId2 = s10.getResourceId(i.e.f28874m, -1);
        int resourceId3 = s10.getResourceId(i.e.f28873l, -1);
        Drawable j10 = resourceId3 > 0 ? a1.h().j(context, resourceId3) : null;
        boolean z10 = s10.getBoolean(i.e.f28876o, false);
        s10.recycle();
        if (j10 == null) {
            do {
                next = xmlPullParser.next();
            } while (next == 4);
            if (next != 2) {
                throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
            }
            j10 = xmlPullParser.getName().equals("animated-vector") ? androidx.vectordrawable.graphics.drawable.c.a(context, resources, xmlPullParser, attributeSet, theme) : i.c.a(resources, xmlPullParser, attributeSet, theme);
        }
        if (j10 == null) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
        }
        if (resourceId != -1 && resourceId2 != -1) {
            return this.f28258o.C(resourceId, resourceId2, j10, z10);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires 'fromId' & 'toId' attributes");
    }

    private boolean r(int i10) {
        int c10;
        int G;
        g bVar;
        g gVar = this.f28259p;
        if (gVar == null) {
            c10 = c();
        } else {
            if (i10 == this.f28260q) {
                return true;
            }
            if (i10 == this.f28261r && gVar.a()) {
                gVar.b();
                this.f28260q = this.f28261r;
                this.f28261r = i10;
                return true;
            }
            c10 = this.f28260q;
            gVar.d();
        }
        this.f28259p = null;
        this.f28261r = -1;
        this.f28260q = -1;
        c cVar = this.f28258o;
        int E = cVar.E(c10);
        int E2 = cVar.E(i10);
        if (E2 == 0 || E == 0 || (G = cVar.G(E, E2)) < 0) {
            return false;
        }
        boolean I = cVar.I(E, E2);
        g(G);
        Object current = getCurrent();
        if (current instanceof AnimationDrawable) {
            bVar = new e((AnimationDrawable) current, cVar.H(E, E2), I);
        } else {
            if (!(current instanceof androidx.vectordrawable.graphics.drawable.c)) {
                if (current instanceof Animatable) {
                    bVar = new b((Animatable) current);
                }
                return false;
            }
            bVar = new d((androidx.vectordrawable.graphics.drawable.c) current);
        }
        bVar.c();
        this.f28259p = bVar;
        this.f28261r = c10;
        this.f28260q = i10;
        return true;
    }

    private void s(TypedArray typedArray) {
        c cVar = this.f28258o;
        cVar.f28287d |= i.c.b(typedArray);
        cVar.x(typedArray.getBoolean(i.e.f28865d, cVar.f28292i));
        cVar.t(typedArray.getBoolean(i.e.f28866e, cVar.f28295l));
        cVar.u(typedArray.getInt(i.e.f28867f, cVar.A));
        cVar.v(typedArray.getInt(i.e.f28868g, cVar.B));
        setDither(typedArray.getBoolean(i.e.f28863b, cVar.f28307x));
    }

    @Override // h.e, h.b
    void h(b.d dVar) {
        super.h(dVar);
        if (dVar instanceof c) {
            this.f28258o = (c) dVar;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // h.b, android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        super.jumpToCurrentState();
        g gVar = this.f28259p;
        if (gVar != null) {
            gVar.d();
            this.f28259p = null;
            g(this.f28260q);
            this.f28260q = -1;
            this.f28261r = -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // h.b
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public c b() {
        return new c(this.f28258o, this, null);
    }

    public void m(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        TypedArray s10 = k.s(resources, theme, attributeSet, i.e.f28862a);
        setVisible(s10.getBoolean(i.e.f28864c, true), true);
        s(s10);
        i(resources);
        s10.recycle();
        n(context, resources, xmlPullParser, attributeSet, theme);
        o();
    }

    @Override // h.e, h.b, android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f28262s && super.mutate() == this) {
            this.f28258o.r();
            this.f28262s = true;
        }
        return this;
    }

    @Override // h.e, android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        int F = this.f28258o.F(iArr);
        boolean z10 = F != c() && (r(F) || g(F));
        Drawable current = getCurrent();
        return current != null ? z10 | current.setState(iArr) : z10;
    }

    @Override // h.b, android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        boolean visible = super.setVisible(z10, z11);
        g gVar = this.f28259p;
        if (gVar != null && (visible || z11)) {
            if (z10) {
                gVar.c();
            } else {
                jumpToCurrentState();
            }
        }
        return visible;
    }

    a(c cVar, Resources resources) {
        super(null);
        this.f28260q = -1;
        this.f28261r = -1;
        h(new c(cVar, this, resources));
        onStateChange(getState());
        jumpToCurrentState();
    }
}
