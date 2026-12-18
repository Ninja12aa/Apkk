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

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class a implements Cloneable {
    private boolean A;
    private boolean C;

    /* renamed from: b, reason: collision with root package name */
    private int f15395b;

    /* renamed from: h, reason: collision with root package name */
    private Drawable f15399h;

    /* renamed from: i, reason: collision with root package name */
    private int f15400i;

    /* renamed from: j, reason: collision with root package name */
    private Drawable f15401j;

    /* renamed from: k, reason: collision with root package name */
    private int f15402k;

    /* renamed from: p, reason: collision with root package name */
    private boolean f15407p;

    /* renamed from: r, reason: collision with root package name */
    private Drawable f15409r;

    /* renamed from: s, reason: collision with root package name */
    private int f15410s;

    /* renamed from: w, reason: collision with root package name */
    private boolean f15414w;

    /* renamed from: x, reason: collision with root package name */
    private Resources.Theme f15415x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f15416y;

    /* renamed from: z, reason: collision with root package name */
    private boolean f15417z;

    /* renamed from: e, reason: collision with root package name */
    private float f15396e = 1.0f;

    /* renamed from: f, reason: collision with root package name */
    private f f15397f = f.f6253e;

    /* renamed from: g, reason: collision with root package name */
    private e f15398g = e.NORMAL;

    /* renamed from: l, reason: collision with root package name */
    private boolean f15403l = true;

    /* renamed from: m, reason: collision with root package name */
    private int f15404m = -1;

    /* renamed from: n, reason: collision with root package name */
    private int f15405n = -1;

    /* renamed from: o, reason: collision with root package name */
    private Key f15406o = z0.a.c();

    /* renamed from: q, reason: collision with root package name */
    private boolean f15408q = true;

    /* renamed from: t, reason: collision with root package name */
    private com.bumptech.glide.load.e f15411t = new com.bumptech.glide.load.e();

    /* renamed from: u, reason: collision with root package name */
    private Map f15412u = new a1.b();

    /* renamed from: v, reason: collision with root package name */
    private Class f15413v = Object.class;
    private boolean B = true;

    private boolean E(int i6) {
        return F(this.f15395b, i6);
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
        if (Float.compare(aVar.f15396e, this.f15396e) == 0 && this.f15400i == aVar.f15400i && k.d(this.f15399h, aVar.f15399h) && this.f15402k == aVar.f15402k && k.d(this.f15401j, aVar.f15401j) && this.f15410s == aVar.f15410s && k.d(this.f15409r, aVar.f15409r) && this.f15403l == aVar.f15403l && this.f15404m == aVar.f15404m && this.f15405n == aVar.f15405n && this.f15407p == aVar.f15407p && this.f15408q == aVar.f15408q && this.f15417z == aVar.f15417z && this.A == aVar.A && this.f15397f.equals(aVar.f15397f) && this.f15398g == aVar.f15398g && this.f15411t.equals(aVar.f15411t) && this.f15412u.equals(aVar.f15412u) && this.f15413v.equals(aVar.f15413v) && k.d(this.f15406o, aVar.f15406o) && k.d(this.f15415x, aVar.f15415x)) {
            return true;
        }
        return false;
    }

    public final boolean B() {
        return this.f15403l;
    }

    public final boolean C() {
        return E(8);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean D() {
        return this.B;
    }

    public final boolean G() {
        return this.f15408q;
    }

    public final boolean H() {
        return this.f15407p;
    }

    public final boolean I() {
        return E(2048);
    }

    public final boolean J() {
        return k.t(this.f15405n, this.f15404m);
    }

    public a K() {
        this.f15414w = true;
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
        if (this.f15416y) {
            return clone().P(lVar, transformation);
        }
        f(lVar);
        return a0(transformation, false);
    }

    public a Q(int i6, int i7) {
        if (this.f15416y) {
            return clone().Q(i6, i7);
        }
        this.f15405n = i6;
        this.f15404m = i7;
        this.f15395b |= 512;
        return U();
    }

    public a R(e eVar) {
        if (this.f15416y) {
            return clone().R(eVar);
        }
        this.f15398g = (e) a1.j.e(eVar);
        this.f15395b |= 8;
        return U();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final a U() {
        if (!this.f15414w) {
            return T();
        }
        throw new IllegalStateException("You cannot modify locked T, consider clone()");
    }

    public a V(Option option, Object obj) {
        if (this.f15416y) {
            return clone().V(option, obj);
        }
        a1.j.e(option);
        a1.j.e(obj);
        this.f15411t.e(option, obj);
        return U();
    }

    public a W(Key key) {
        if (this.f15416y) {
            return clone().W(key);
        }
        this.f15406o = (Key) a1.j.e(key);
        this.f15395b |= 1024;
        return U();
    }

    public a X(float f6) {
        if (this.f15416y) {
            return clone().X(f6);
        }
        if (f6 >= 0.0f && f6 <= 1.0f) {
            this.f15396e = f6;
            this.f15395b |= 2;
            return U();
        }
        throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
    }

    public a Y(boolean z6) {
        if (this.f15416y) {
            return clone().Y(true);
        }
        this.f15403l = !z6;
        this.f15395b |= 256;
        return U();
    }

    public a Z(Transformation transformation) {
        return a0(transformation, true);
    }

    public a a(a aVar) {
        if (this.f15416y) {
            return clone().a(aVar);
        }
        if (F(aVar.f15395b, 2)) {
            this.f15396e = aVar.f15396e;
        }
        if (F(aVar.f15395b, 262144)) {
            this.f15417z = aVar.f15417z;
        }
        if (F(aVar.f15395b, 1048576)) {
            this.C = aVar.C;
        }
        if (F(aVar.f15395b, 4)) {
            this.f15397f = aVar.f15397f;
        }
        if (F(aVar.f15395b, 8)) {
            this.f15398g = aVar.f15398g;
        }
        if (F(aVar.f15395b, 16)) {
            this.f15399h = aVar.f15399h;
            this.f15400i = 0;
            this.f15395b &= -33;
        }
        if (F(aVar.f15395b, 32)) {
            this.f15400i = aVar.f15400i;
            this.f15399h = null;
            this.f15395b &= -17;
        }
        if (F(aVar.f15395b, 64)) {
            this.f15401j = aVar.f15401j;
            this.f15402k = 0;
            this.f15395b &= -129;
        }
        if (F(aVar.f15395b, 128)) {
            this.f15402k = aVar.f15402k;
            this.f15401j = null;
            this.f15395b &= -65;
        }
        if (F(aVar.f15395b, 256)) {
            this.f15403l = aVar.f15403l;
        }
        if (F(aVar.f15395b, 512)) {
            this.f15405n = aVar.f15405n;
            this.f15404m = aVar.f15404m;
        }
        if (F(aVar.f15395b, 1024)) {
            this.f15406o = aVar.f15406o;
        }
        if (F(aVar.f15395b, 4096)) {
            this.f15413v = aVar.f15413v;
        }
        if (F(aVar.f15395b, 8192)) {
            this.f15409r = aVar.f15409r;
            this.f15410s = 0;
            this.f15395b &= -16385;
        }
        if (F(aVar.f15395b, Http2.INITIAL_MAX_FRAME_SIZE)) {
            this.f15410s = aVar.f15410s;
            this.f15409r = null;
            this.f15395b &= -8193;
        }
        if (F(aVar.f15395b, 32768)) {
            this.f15415x = aVar.f15415x;
        }
        if (F(aVar.f15395b, 65536)) {
            this.f15408q = aVar.f15408q;
        }
        if (F(aVar.f15395b, 131072)) {
            this.f15407p = aVar.f15407p;
        }
        if (F(aVar.f15395b, 2048)) {
            this.f15412u.putAll(aVar.f15412u);
            this.B = aVar.B;
        }
        if (F(aVar.f15395b, 524288)) {
            this.A = aVar.A;
        }
        if (!this.f15408q) {
            this.f15412u.clear();
            int i6 = this.f15395b;
            this.f15407p = false;
            this.f15395b = i6 & (-133121);
            this.B = true;
        }
        this.f15395b |= aVar.f15395b;
        this.f15411t.d(aVar.f15411t);
        return U();
    }

    a a0(Transformation transformation, boolean z6) {
        if (this.f15416y) {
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
        if (this.f15414w && !this.f15416y) {
            throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
        }
        this.f15416y = true;
        return K();
    }

    final a b0(l lVar, Transformation transformation) {
        if (this.f15416y) {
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
            aVar.f15411t = eVar;
            eVar.d(this.f15411t);
            a1.b bVar = new a1.b();
            aVar.f15412u = bVar;
            bVar.putAll(this.f15412u);
            aVar.f15414w = false;
            aVar.f15416y = false;
            return aVar;
        } catch (CloneNotSupportedException e6) {
            throw new RuntimeException(e6);
        }
    }

    a c0(Class cls, Transformation transformation, boolean z6) {
        if (this.f15416y) {
            return clone().c0(cls, transformation, z6);
        }
        a1.j.e(cls);
        a1.j.e(transformation);
        this.f15412u.put(cls, transformation);
        int i6 = this.f15395b;
        this.f15408q = true;
        this.f15395b = 67584 | i6;
        this.B = false;
        if (z6) {
            this.f15395b = i6 | 198656;
            this.f15407p = true;
        }
        return U();
    }

    public a d(Class cls) {
        if (this.f15416y) {
            return clone().d(cls);
        }
        this.f15413v = (Class) a1.j.e(cls);
        this.f15395b |= 4096;
        return U();
    }

    public a d0(boolean z6) {
        if (this.f15416y) {
            return clone().d0(z6);
        }
        this.C = z6;
        this.f15395b |= 1048576;
        return U();
    }

    public a e(f fVar) {
        if (this.f15416y) {
            return clone().e(fVar);
        }
        this.f15397f = (f) a1.j.e(fVar);
        this.f15395b |= 4;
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
        return this.f15397f;
    }

    public final int h() {
        return this.f15400i;
    }

    public int hashCode() {
        return k.o(this.f15415x, k.o(this.f15406o, k.o(this.f15413v, k.o(this.f15412u, k.o(this.f15411t, k.o(this.f15398g, k.o(this.f15397f, k.p(this.A, k.p(this.f15417z, k.p(this.f15408q, k.p(this.f15407p, k.n(this.f15405n, k.n(this.f15404m, k.p(this.f15403l, k.o(this.f15409r, k.n(this.f15410s, k.o(this.f15401j, k.n(this.f15402k, k.o(this.f15399h, k.n(this.f15400i, k.l(this.f15396e)))))))))))))))))))));
    }

    public final Drawable i() {
        return this.f15399h;
    }

    public final Drawable j() {
        return this.f15409r;
    }

    public final int k() {
        return this.f15410s;
    }

    public final boolean l() {
        return this.A;
    }

    public final com.bumptech.glide.load.e m() {
        return this.f15411t;
    }

    public final int n() {
        return this.f15404m;
    }

    public final int o() {
        return this.f15405n;
    }

    public final Drawable p() {
        return this.f15401j;
    }

    public final int q() {
        return this.f15402k;
    }

    public final e r() {
        return this.f15398g;
    }

    public final Class s() {
        return this.f15413v;
    }

    public final Key t() {
        return this.f15406o;
    }

    public final float u() {
        return this.f15396e;
    }

    public final Resources.Theme v() {
        return this.f15415x;
    }

    public final Map w() {
        return this.f15412u;
    }

    public final boolean x() {
        return this.C;
    }

    public final boolean y() {
        return this.f15417z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean z() {
        return this.f15416y;
    }

    private a T() {
        return this;
    }
}
