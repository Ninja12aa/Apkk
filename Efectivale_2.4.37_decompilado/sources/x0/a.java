package x0;

import a1.k;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.e;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Option;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.f;
import com.bumptech.glide.load.resource.bitmap.j;
import com.bumptech.glide.load.resource.bitmap.l;
import com.bumptech.glide.load.resource.bitmap.s;
import com.bumptech.glide.load.resource.bitmap.u;
import java.util.Map;
import okhttp3.internal.http2.Http2;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class a implements Cloneable {
    private boolean A;
    private boolean C;

    /* renamed from: b, reason: collision with root package name */
    private int f15409b;

    /* renamed from: h, reason: collision with root package name */
    private Drawable f15413h;

    /* renamed from: i, reason: collision with root package name */
    private int f15414i;

    /* renamed from: j, reason: collision with root package name */
    private Drawable f15415j;

    /* renamed from: k, reason: collision with root package name */
    private int f15416k;

    /* renamed from: p, reason: collision with root package name */
    private boolean f15421p;

    /* renamed from: r, reason: collision with root package name */
    private Drawable f15423r;

    /* renamed from: s, reason: collision with root package name */
    private int f15424s;

    /* renamed from: w, reason: collision with root package name */
    private boolean f15428w;

    /* renamed from: x, reason: collision with root package name */
    private Resources.Theme f15429x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f15430y;

    /* renamed from: z, reason: collision with root package name */
    private boolean f15431z;

    /* renamed from: e, reason: collision with root package name */
    private float f15410e = 1.0f;

    /* renamed from: f, reason: collision with root package name */
    private f f15411f = f.f6253e;

    /* renamed from: g, reason: collision with root package name */
    private e f15412g = e.NORMAL;

    /* renamed from: l, reason: collision with root package name */
    private boolean f15417l = true;

    /* renamed from: m, reason: collision with root package name */
    private int f15418m = -1;

    /* renamed from: n, reason: collision with root package name */
    private int f15419n = -1;

    /* renamed from: o, reason: collision with root package name */
    private Key f15420o = z0.a.c();

    /* renamed from: q, reason: collision with root package name */
    private boolean f15422q = true;

    /* renamed from: t, reason: collision with root package name */
    private com.bumptech.glide.load.e f15425t = new com.bumptech.glide.load.e();

    /* renamed from: u, reason: collision with root package name */
    private Map f15426u = new a1.b();

    /* renamed from: v, reason: collision with root package name */
    private Class f15427v = Object.class;
    private boolean B = true;

    private boolean E(int i6) {
        return F(this.f15409b, i6);
    }

    private static boolean F(int i6, int i7) {
        if ((i6 & i7) != 0) {
            return true;
        }
        return false;
    }

    private a O(l lVar, Transformation transformation) {
        return S(lVar, transformation, false);
    }

    private a S(l lVar, Transformation transformation, boolean z6) {
        a P;
        if (z6) {
            P = b0(lVar, transformation);
        } else {
            P = P(lVar, transformation);
        }
        P.B = true;
        return P;
    }

    public final boolean A(a aVar) {
        if (Float.compare(aVar.f15410e, this.f15410e) == 0 && this.f15414i == aVar.f15414i && k.d(this.f15413h, aVar.f15413h) && this.f15416k == aVar.f15416k && k.d(this.f15415j, aVar.f15415j) && this.f15424s == aVar.f15424s && k.d(this.f15423r, aVar.f15423r) && this.f15417l == aVar.f15417l && this.f15418m == aVar.f15418m && this.f15419n == aVar.f15419n && this.f15421p == aVar.f15421p && this.f15422q == aVar.f15422q && this.f15431z == aVar.f15431z && this.A == aVar.A && this.f15411f.equals(aVar.f15411f) && this.f15412g == aVar.f15412g && this.f15425t.equals(aVar.f15425t) && this.f15426u.equals(aVar.f15426u) && this.f15427v.equals(aVar.f15427v) && k.d(this.f15420o, aVar.f15420o) && k.d(this.f15429x, aVar.f15429x)) {
            return true;
        }
        return false;
    }

    public final boolean B() {
        return this.f15417l;
    }

    public final boolean C() {
        return E(8);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean D() {
        return this.B;
    }

    public final boolean G() {
        return this.f15422q;
    }

    public final boolean H() {
        return this.f15421p;
    }

    public final boolean I() {
        return E(2048);
    }

    public final boolean J() {
        return k.t(this.f15419n, this.f15418m);
    }

    public a K() {
        this.f15428w = true;
        return T();
    }

    public a L() {
        return P(l.f6560e, new j());
    }

    public a M() {
        return O(l.f6559d, new com.bumptech.glide.load.resource.bitmap.k());
    }

    public a N() {
        return O(l.f6558c, new u());
    }

    final a P(l lVar, Transformation transformation) {
        if (this.f15430y) {
            return clone().P(lVar, transformation);
        }
        f(lVar);
        return a0(transformation, false);
    }

    public a Q(int i6, int i7) {
        if (this.f15430y) {
            return clone().Q(i6, i7);
        }
        this.f15419n = i6;
        this.f15418m = i7;
        this.f15409b |= 512;
        return U();
    }

    public a R(e eVar) {
        if (this.f15430y) {
            return clone().R(eVar);
        }
        this.f15412g = (e) a1.j.e(eVar);
        this.f15409b |= 8;
        return U();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final a U() {
        if (!this.f15428w) {
            return T();
        }
        throw new IllegalStateException("You cannot modify locked T, consider clone()");
    }

    public a V(Option option, Object obj) {
        if (this.f15430y) {
            return clone().V(option, obj);
        }
        a1.j.e(option);
        a1.j.e(obj);
        this.f15425t.e(option, obj);
        return U();
    }

    public a W(Key key) {
        if (this.f15430y) {
            return clone().W(key);
        }
        this.f15420o = (Key) a1.j.e(key);
        this.f15409b |= 1024;
        return U();
    }

    public a X(float f6) {
        if (this.f15430y) {
            return clone().X(f6);
        }
        if (f6 >= 0.0f && f6 <= 1.0f) {
            this.f15410e = f6;
            this.f15409b |= 2;
            return U();
        }
        throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
    }

    public a Y(boolean z6) {
        if (this.f15430y) {
            return clone().Y(true);
        }
        this.f15417l = !z6;
        this.f15409b |= 256;
        return U();
    }

    public a Z(Transformation transformation) {
        return a0(transformation, true);
    }

    public a a(a aVar) {
        if (this.f15430y) {
            return clone().a(aVar);
        }
        if (F(aVar.f15409b, 2)) {
            this.f15410e = aVar.f15410e;
        }
        if (F(aVar.f15409b, 262144)) {
            this.f15431z = aVar.f15431z;
        }
        if (F(aVar.f15409b, 1048576)) {
            this.C = aVar.C;
        }
        if (F(aVar.f15409b, 4)) {
            this.f15411f = aVar.f15411f;
        }
        if (F(aVar.f15409b, 8)) {
            this.f15412g = aVar.f15412g;
        }
        if (F(aVar.f15409b, 16)) {
            this.f15413h = aVar.f15413h;
            this.f15414i = 0;
            this.f15409b &= -33;
        }
        if (F(aVar.f15409b, 32)) {
            this.f15414i = aVar.f15414i;
            this.f15413h = null;
            this.f15409b &= -17;
        }
        if (F(aVar.f15409b, 64)) {
            this.f15415j = aVar.f15415j;
            this.f15416k = 0;
            this.f15409b &= -129;
        }
        if (F(aVar.f15409b, 128)) {
            this.f15416k = aVar.f15416k;
            this.f15415j = null;
            this.f15409b &= -65;
        }
        if (F(aVar.f15409b, 256)) {
            this.f15417l = aVar.f15417l;
        }
        if (F(aVar.f15409b, 512)) {
            this.f15419n = aVar.f15419n;
            this.f15418m = aVar.f15418m;
        }
        if (F(aVar.f15409b, 1024)) {
            this.f15420o = aVar.f15420o;
        }
        if (F(aVar.f15409b, 4096)) {
            this.f15427v = aVar.f15427v;
        }
        if (F(aVar.f15409b, 8192)) {
            this.f15423r = aVar.f15423r;
            this.f15424s = 0;
            this.f15409b &= -16385;
        }
        if (F(aVar.f15409b, Http2.INITIAL_MAX_FRAME_SIZE)) {
            this.f15424s = aVar.f15424s;
            this.f15423r = null;
            this.f15409b &= -8193;
        }
        if (F(aVar.f15409b, 32768)) {
            this.f15429x = aVar.f15429x;
        }
        if (F(aVar.f15409b, 65536)) {
            this.f15422q = aVar.f15422q;
        }
        if (F(aVar.f15409b, 131072)) {
            this.f15421p = aVar.f15421p;
        }
        if (F(aVar.f15409b, 2048)) {
            this.f15426u.putAll(aVar.f15426u);
            this.B = aVar.B;
        }
        if (F(aVar.f15409b, 524288)) {
            this.A = aVar.A;
        }
        if (!this.f15422q) {
            this.f15426u.clear();
            int i6 = this.f15409b;
            this.f15421p = false;
            this.f15409b = i6 & (-133121);
            this.B = true;
        }
        this.f15409b |= aVar.f15409b;
        this.f15425t.d(aVar.f15425t);
        return U();
    }

    a a0(Transformation transformation, boolean z6) {
        if (this.f15430y) {
            return clone().a0(transformation, z6);
        }
        s sVar = new s(transformation, z6);
        c0(Bitmap.class, transformation, z6);
        c0(Drawable.class, sVar, z6);
        c0(BitmapDrawable.class, sVar.c(), z6);
        c0(com.bumptech.glide.load.resource.gif.c.class, new com.bumptech.glide.load.resource.gif.f(transformation), z6);
        return U();
    }

    public a b() {
        if (this.f15428w && !this.f15430y) {
            throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
        }
        this.f15430y = true;
        return K();
    }

    final a b0(l lVar, Transformation transformation) {
        if (this.f15430y) {
            return clone().b0(lVar, transformation);
        }
        f(lVar);
        return Z(transformation);
    }

    @Override // 
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public a clone() {
        try {
            a aVar = (a) super.clone();
            com.bumptech.glide.load.e eVar = new com.bumptech.glide.load.e();
            aVar.f15425t = eVar;
            eVar.d(this.f15425t);
            a1.b bVar = new a1.b();
            aVar.f15426u = bVar;
            bVar.putAll(this.f15426u);
            aVar.f15428w = false;
            aVar.f15430y = false;
            return aVar;
        } catch (CloneNotSupportedException e6) {
            throw new RuntimeException(e6);
        }
    }

    a c0(Class cls, Transformation transformation, boolean z6) {
        if (this.f15430y) {
            return clone().c0(cls, transformation, z6);
        }
        a1.j.e(cls);
        a1.j.e(transformation);
        this.f15426u.put(cls, transformation);
        int i6 = this.f15409b;
        this.f15422q = true;
        this.f15409b = 67584 | i6;
        this.B = false;
        if (z6) {
            this.f15409b = i6 | 198656;
            this.f15421p = true;
        }
        return U();
    }

    public a d(Class cls) {
        if (this.f15430y) {
            return clone().d(cls);
        }
        this.f15427v = (Class) a1.j.e(cls);
        this.f15409b |= 4096;
        return U();
    }

    public a d0(boolean z6) {
        if (this.f15430y) {
            return clone().d0(z6);
        }
        this.C = z6;
        this.f15409b |= 1048576;
        return U();
    }

    public a e(f fVar) {
        if (this.f15430y) {
            return clone().e(fVar);
        }
        this.f15411f = (f) a1.j.e(fVar);
        this.f15409b |= 4;
        return U();
    }

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            return A((a) obj);
        }
        return false;
    }

    public a f(l lVar) {
        return V(l.f6563h, (l) a1.j.e(lVar));
    }

    public final f g() {
        return this.f15411f;
    }

    public final int h() {
        return this.f15414i;
    }

    public int hashCode() {
        return k.o(this.f15429x, k.o(this.f15420o, k.o(this.f15427v, k.o(this.f15426u, k.o(this.f15425t, k.o(this.f15412g, k.o(this.f15411f, k.p(this.A, k.p(this.f15431z, k.p(this.f15422q, k.p(this.f15421p, k.n(this.f15419n, k.n(this.f15418m, k.p(this.f15417l, k.o(this.f15423r, k.n(this.f15424s, k.o(this.f15415j, k.n(this.f15416k, k.o(this.f15413h, k.n(this.f15414i, k.l(this.f15410e)))))))))))))))))))));
    }

    public final Drawable i() {
        return this.f15413h;
    }

    public final Drawable j() {
        return this.f15423r;
    }

    public final int k() {
        return this.f15424s;
    }

    public final boolean l() {
        return this.A;
    }

    public final com.bumptech.glide.load.e m() {
        return this.f15425t;
    }

    public final int n() {
        return this.f15418m;
    }

    public final int o() {
        return this.f15419n;
    }

    public final Drawable p() {
        return this.f15415j;
    }

    public final int q() {
        return this.f15416k;
    }

    public final e r() {
        return this.f15412g;
    }

    public final Class s() {
        return this.f15427v;
    }

    public final Key t() {
        return this.f15420o;
    }

    public final float u() {
        return this.f15410e;
    }

    public final Resources.Theme v() {
        return this.f15429x;
    }

    public final Map w() {
        return this.f15426u;
    }

    public final boolean x() {
        return this.C;
    }

    public final boolean y() {
        return this.f15431z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean z() {
        return this.f15430y;
    }

    private a T() {
        return this;
    }
}
