package e;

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
import androidx.appcompat.widget.ResourceManagerInternal;
import androidx.core.content.res.j;
import androidx.core.graphics.drawable.TintAwareDrawable;
import e.b;
import e.d;
import k.h;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class a extends e.d implements TintAwareDrawable {

    /* renamed from: r, reason: collision with root package name */
    private c f11631r;

    /* renamed from: s, reason: collision with root package name */
    private g f11632s;

    /* renamed from: t, reason: collision with root package name */
    private int f11633t;

    /* renamed from: u, reason: collision with root package name */
    private int f11634u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f11635v;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public static class b extends g {

        /* renamed from: a, reason: collision with root package name */
        private final Animatable f11636a;

        b(Animatable animatable) {
            super();
            this.f11636a = animatable;
        }

        @Override // e.a.g
        public void c() {
            this.f11636a.start();
        }

        @Override // e.a.g
        public void d() {
            this.f11636a.stop();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public static class c extends d.a {
        k.d K;
        h L;

        c(c cVar, a aVar, Resources resources) {
            super(cVar, aVar, resources);
            if (cVar != null) {
                this.K = cVar.K;
                this.L = cVar.L;
            } else {
                this.K = new k.d();
                this.L = new h();
            }
        }

        private static long D(int i6, int i7) {
            return i7 | (i6 << 32);
        }

        int B(int[] iArr, Drawable drawable, int i6) {
            int z6 = super.z(iArr, drawable);
            this.L.i(z6, Integer.valueOf(i6));
            return z6;
        }

        int C(int i6, int i7, Drawable drawable, boolean z6) {
            long j6;
            int a7 = super.a(drawable);
            long D = D(i6, i7);
            if (z6) {
                j6 = 8589934592L;
            } else {
                j6 = 0;
            }
            long j7 = a7;
            this.K.a(D, Long.valueOf(j7 | j6));
            if (z6) {
                this.K.a(D(i7, i6), Long.valueOf(4294967296L | j7 | j6));
            }
            return a7;
        }

        int E(int i6) {
            if (i6 < 0) {
                return 0;
            }
            return ((Integer) this.L.f(i6, 0)).intValue();
        }

        int F(int[] iArr) {
            int A = super.A(iArr);
            if (A >= 0) {
                return A;
            }
            return super.A(StateSet.WILD_CARD);
        }

        int G(int i6, int i7) {
            return (int) ((Long) this.K.f(D(i6, i7), -1L)).longValue();
        }

        boolean H(int i6, int i7) {
            if ((((Long) this.K.f(D(i6, i7), -1L)).longValue() & 4294967296L) != 0) {
                return true;
            }
            return false;
        }

        boolean I(int i6, int i7) {
            if ((((Long) this.K.f(D(i6, i7), -1L)).longValue() & 8589934592L) != 0) {
                return true;
            }
            return false;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new a(this, null);
        }

        @Override // e.d.a, e.b.d
        void r() {
            this.K = this.K.clone();
            this.L = this.L.clone();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new a(this, resources);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public static class d extends g {

        /* renamed from: a, reason: collision with root package name */
        private final androidx.vectordrawable.graphics.drawable.b f11637a;

        d(androidx.vectordrawable.graphics.drawable.b bVar) {
            super();
            this.f11637a = bVar;
        }

        @Override // e.a.g
        public void c() {
            this.f11637a.start();
        }

        @Override // e.a.g
        public void d() {
            this.f11637a.stop();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public static class e extends g {

        /* renamed from: a, reason: collision with root package name */
        private final ObjectAnimator f11638a;

        /* renamed from: b, reason: collision with root package name */
        private final boolean f11639b;

        e(AnimationDrawable animationDrawable, boolean z6, boolean z7) {
            super();
            int i6;
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            if (z6) {
                i6 = numberOfFrames - 1;
            } else {
                i6 = 0;
            }
            int i7 = z6 ? 0 : numberOfFrames - 1;
            f fVar = new f(animationDrawable, z6);
            ObjectAnimator ofInt = ObjectAnimator.ofInt(animationDrawable, "currentIndex", i6, i7);
            f.b.a(ofInt, true);
            ofInt.setDuration(fVar.a());
            ofInt.setInterpolator(fVar);
            this.f11639b = z7;
            this.f11638a = ofInt;
        }

        @Override // e.a.g
        public boolean a() {
            return this.f11639b;
        }

        @Override // e.a.g
        public void b() {
            this.f11638a.reverse();
        }

        @Override // e.a.g
        public void c() {
            this.f11638a.start();
        }

        @Override // e.a.g
        public void d() {
            this.f11638a.cancel();
        }
    }

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    private static class f implements TimeInterpolator {

        /* renamed from: a, reason: collision with root package name */
        private int[] f11640a;

        /* renamed from: b, reason: collision with root package name */
        private int f11641b;

        /* renamed from: c, reason: collision with root package name */
        private int f11642c;

        f(AnimationDrawable animationDrawable, boolean z6) {
            b(animationDrawable, z6);
        }

        int a() {
            return this.f11642c;
        }

        int b(AnimationDrawable animationDrawable, boolean z6) {
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            this.f11641b = numberOfFrames;
            int[] iArr = this.f11640a;
            if (iArr == null || iArr.length < numberOfFrames) {
                this.f11640a = new int[numberOfFrames];
            }
            int[] iArr2 = this.f11640a;
            int i6 = 0;
            for (int i7 = 0; i7 < numberOfFrames; i7++) {
                int duration = animationDrawable.getDuration(z6 ? (numberOfFrames - i7) - 1 : i7);
                iArr2[i7] = duration;
                i6 += duration;
            }
            this.f11642c = i6;
            return i6;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f6) {
            float f7;
            int i6 = (int) ((f6 * this.f11642c) + 0.5f);
            int i7 = this.f11641b;
            int[] iArr = this.f11640a;
            int i8 = 0;
            while (i8 < i7) {
                int i9 = iArr[i8];
                if (i6 < i9) {
                    break;
                }
                i6 -= i9;
                i8++;
            }
            if (i8 < i7) {
                f7 = i6 / this.f11642c;
            } else {
                f7 = 0.0f;
            }
            return (i8 / i7) + f7;
        }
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
            if (next != 1) {
                int depth2 = xmlPullParser.getDepth();
                if (depth2 >= depth || next != 3) {
                    if (next == 2 && depth2 <= depth) {
                        if (xmlPullParser.getName().equals("item")) {
                            p(context, resources, xmlPullParser, attributeSet, theme);
                        } else if (xmlPullParser.getName().equals("transition")) {
                            q(context, resources, xmlPullParser, attributeSet, theme);
                        }
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }

    private void o() {
        onStateChange(getState());
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0034, code lost:
    
        if (r5 != 2) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0040, code lost:
    
        if (r7.getName().equals("vector") == false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0042, code lost:
    
        r5 = androidx.vectordrawable.graphics.drawable.g.c(r6, r7, r8, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0047, code lost:
    
        r5 = f.c.a(r6, r7, r8, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0064, code lost:
    
        throw new org.xmlpull.v1.XmlPullParserException(r7.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0065, code lost:
    
        if (r5 == null) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006d, code lost:
    
        return r4.f11631r.B(r0, r5, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0086, code lost:
    
        throw new org.xmlpull.v1.XmlPullParserException(r7.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0029, code lost:
    
        if (r5 == null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x002b, code lost:
    
        r5 = r7.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0030, code lost:
    
        if (r5 != 4) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int p(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        Drawable drawable;
        TypedArray k6 = j.k(resources, theme, attributeSet, f.e.f11750h);
        int resourceId = k6.getResourceId(f.e.f11751i, 0);
        int resourceId2 = k6.getResourceId(f.e.f11752j, -1);
        if (resourceId2 > 0) {
            drawable = ResourceManagerInternal.h().j(context, resourceId2);
        } else {
            drawable = null;
        }
        k6.recycle();
        int[] j6 = j(attributeSet);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x003c, code lost:
    
        if (r4 != 2) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0048, code lost:
    
        if (r10.getName().equals("animated-vector") == false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x004a, code lost:
    
        r4 = androidx.vectordrawable.graphics.drawable.b.b(r8, r9, r10, r11, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x004f, code lost:
    
        r4 = f.c.a(r9, r10, r11, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x006c, code lost:
    
        throw new org.xmlpull.v1.XmlPullParserException(r10.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x006d, code lost:
    
        if (r4 == null) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006f, code lost:
    
        if (r1 == (-1)) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0071, code lost:
    
        if (r3 == (-1)) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0079, code lost:
    
        return r7.f11631r.C(r1, r3, r4, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0094, code lost:
    
        throw new org.xmlpull.v1.XmlPullParserException(r10.getPositionDescription() + ": <transition> tag requires 'fromId' & 'toId' attributes");
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00ad, code lost:
    
        throw new org.xmlpull.v1.XmlPullParserException(r10.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0031, code lost:
    
        if (r4 == null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0033, code lost:
    
        r4 = r10.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0038, code lost:
    
        if (r4 != 4) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int q(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        Drawable drawable;
        TypedArray k6 = j.k(resources, theme, attributeSet, f.e.f11753k);
        int resourceId = k6.getResourceId(f.e.f11756n, -1);
        int resourceId2 = k6.getResourceId(f.e.f11755m, -1);
        int resourceId3 = k6.getResourceId(f.e.f11754l, -1);
        if (resourceId3 > 0) {
            drawable = ResourceManagerInternal.h().j(context, resourceId3);
        } else {
            drawable = null;
        }
        boolean z6 = k6.getBoolean(f.e.f11757o, false);
        k6.recycle();
    }

    private boolean r(int i6) {
        int c7;
        int G;
        g bVar;
        g gVar = this.f11632s;
        if (gVar != null) {
            if (i6 == this.f11633t) {
                return true;
            }
            if (i6 == this.f11634u && gVar.a()) {
                gVar.b();
                this.f11633t = this.f11634u;
                this.f11634u = i6;
                return true;
            }
            c7 = this.f11633t;
            gVar.d();
        } else {
            c7 = c();
        }
        this.f11632s = null;
        this.f11634u = -1;
        this.f11633t = -1;
        c cVar = this.f11631r;
        int E = cVar.E(c7);
        int E2 = cVar.E(i6);
        if (E2 == 0 || E == 0 || (G = cVar.G(E, E2)) < 0) {
            return false;
        }
        boolean I = cVar.I(E, E2);
        g(G);
        Object current = getCurrent();
        if (current instanceof AnimationDrawable) {
            bVar = new e((AnimationDrawable) current, cVar.H(E, E2), I);
        } else if (current instanceof androidx.vectordrawable.graphics.drawable.b) {
            bVar = new d((androidx.vectordrawable.graphics.drawable.b) current);
        } else {
            if (current instanceof Animatable) {
                bVar = new b((Animatable) current);
            }
            return false;
        }
        bVar.c();
        this.f11632s = bVar;
        this.f11634u = c7;
        this.f11633t = i6;
        return true;
    }

    private void s(TypedArray typedArray) {
        c cVar = this.f11631r;
        cVar.f11660d |= f.c.b(typedArray);
        cVar.x(typedArray.getBoolean(f.e.f11746d, cVar.f11665i));
        cVar.t(typedArray.getBoolean(f.e.f11747e, cVar.f11668l));
        cVar.u(typedArray.getInt(f.e.f11748f, cVar.A));
        cVar.v(typedArray.getInt(f.e.f11749g, cVar.B));
        setDither(typedArray.getBoolean(f.e.f11744b, cVar.f11680x));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // e.d, e.b
    public void h(b.d dVar) {
        super.h(dVar);
        if (dVar instanceof c) {
            this.f11631r = (c) dVar;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // e.b, android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        super.jumpToCurrentState();
        g gVar = this.f11632s;
        if (gVar != null) {
            gVar.d();
            this.f11632s = null;
            g(this.f11633t);
            this.f11633t = -1;
            this.f11634u = -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // e.b
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public c b() {
        return new c(this.f11631r, this, null);
    }

    public void m(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        TypedArray k6 = j.k(resources, theme, attributeSet, f.e.f11743a);
        setVisible(k6.getBoolean(f.e.f11745c, true), true);
        s(k6);
        i(resources);
        k6.recycle();
        n(context, resources, xmlPullParser, attributeSet, theme);
        o();
    }

    @Override // e.d, e.b, android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f11635v && super.mutate() == this) {
            this.f11631r.r();
            this.f11635v = true;
        }
        return this;
    }

    @Override // e.d, android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        boolean z6;
        int F = this.f11631r.F(iArr);
        if (F != c() && (r(F) || g(F))) {
            z6 = true;
        } else {
            z6 = false;
        }
        Drawable current = getCurrent();
        if (current != null) {
            return current.setState(iArr) | z6;
        }
        return z6;
    }

    @Override // e.b, android.graphics.drawable.Drawable
    public boolean setVisible(boolean z6, boolean z7) {
        boolean visible = super.setVisible(z6, z7);
        g gVar = this.f11632s;
        if (gVar != null && (visible || z7)) {
            if (z6) {
                gVar.c();
                return visible;
            }
            jumpToCurrentState();
        }
        return visible;
    }

    a(c cVar, Resources resources) {
        super(null);
        this.f11633t = -1;
        this.f11634u = -1;
        h(new c(cVar, this, resources));
        onStateChange(getState());
        jumpToCurrentState();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public static abstract class g {
        private g() {
        }

        public boolean a() {
            return false;
        }

        public abstract void c();

        public abstract void d();

        public void b() {
        }
    }
}
