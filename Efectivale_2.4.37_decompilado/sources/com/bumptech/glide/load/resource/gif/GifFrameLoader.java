package com.bumptech.glide.load.resource.gif;

import a1.k;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.Glide;
import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.j;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.request.transition.Transition;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class GifFrameLoader {

    /* renamed from: a, reason: collision with root package name */
    private final GifDecoder f6583a;

    /* renamed from: b, reason: collision with root package name */
    private final Handler f6584b;

    /* renamed from: c, reason: collision with root package name */
    private final List f6585c;

    /* renamed from: d, reason: collision with root package name */
    final j f6586d;

    /* renamed from: e, reason: collision with root package name */
    private final BitmapPool f6587e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f6588f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f6589g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f6590h;

    /* renamed from: i, reason: collision with root package name */
    private com.bumptech.glide.i f6591i;

    /* renamed from: j, reason: collision with root package name */
    private a f6592j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f6593k;

    /* renamed from: l, reason: collision with root package name */
    private a f6594l;

    /* renamed from: m, reason: collision with root package name */
    private Bitmap f6595m;

    /* renamed from: n, reason: collision with root package name */
    private Transformation f6596n;

    /* renamed from: o, reason: collision with root package name */
    private a f6597o;

    /* renamed from: p, reason: collision with root package name */
    private OnEveryFrameListener f6598p;

    /* renamed from: q, reason: collision with root package name */
    private int f6599q;

    /* renamed from: r, reason: collision with root package name */
    private int f6600r;

    /* renamed from: s, reason: collision with root package name */
    private int f6601s;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface FrameCallback {
        void a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @VisibleForTesting
    /* loaded from: classes.dex */
    public interface OnEveryFrameListener {
        void a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class a extends y0.c {

        /* renamed from: g, reason: collision with root package name */
        private final Handler f6602g;

        /* renamed from: h, reason: collision with root package name */
        final int f6603h;

        /* renamed from: i, reason: collision with root package name */
        private final long f6604i;

        /* renamed from: j, reason: collision with root package name */
        private Bitmap f6605j;

        a(Handler handler, int i6, long j6) {
            this.f6602g = handler;
            this.f6603h = i6;
            this.f6604i = j6;
        }

        @Override // com.bumptech.glide.request.target.Target
        public void i(Drawable drawable) {
            this.f6605j = null;
        }

        Bitmap k() {
            return this.f6605j;
        }

        @Override // com.bumptech.glide.request.target.Target
        /* renamed from: l, reason: merged with bridge method [inline-methods] */
        public void c(Bitmap bitmap, Transition transition) {
            this.f6605j = bitmap;
            this.f6602g.sendMessageAtTime(this.f6602g.obtainMessage(1, this), this.f6604i);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private class b implements Handler.Callback {
        b() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i6 = message.what;
            if (i6 == 1) {
                GifFrameLoader.this.m((a) message.obj);
                return true;
            }
            if (i6 == 2) {
                GifFrameLoader.this.f6586d.n((a) message.obj);
                return false;
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public GifFrameLoader(Glide glide, GifDecoder gifDecoder, int i6, int i7, Transformation transformation, Bitmap bitmap) {
        this(glide.f(), Glide.t(glide.h()), gifDecoder, null, i(Glide.t(glide.h()), i6, i7), transformation, bitmap);
    }

    private static Key g() {
        return new z0.b(Double.valueOf(Math.random()));
    }

    private static com.bumptech.glide.i i(j jVar, int i6, int i7) {
        return jVar.l().a(((x0.b) ((x0.b) x0.b.f0(com.bumptech.glide.load.engine.f.f6250b).d0(true)).Y(true)).Q(i6, i7));
    }

    private void l() {
        boolean z6;
        if (this.f6588f && !this.f6589g) {
            if (this.f6590h) {
                if (this.f6597o == null) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                a1.j.b(z6, "Pending target must be null when starting from the first frame");
                this.f6583a.g();
                this.f6590h = false;
            }
            a aVar = this.f6597o;
            if (aVar != null) {
                this.f6597o = null;
                m(aVar);
                return;
            }
            this.f6589g = true;
            long uptimeMillis = SystemClock.uptimeMillis() + this.f6583a.d();
            this.f6583a.b();
            this.f6594l = new a(this.f6584b, this.f6583a.h(), uptimeMillis);
            this.f6591i.a(x0.b.g0(g())).r0(this.f6583a).m0(this.f6594l);
        }
    }

    private void n() {
        Bitmap bitmap = this.f6595m;
        if (bitmap != null) {
            this.f6587e.c(bitmap);
            this.f6595m = null;
        }
    }

    private void p() {
        if (this.f6588f) {
            return;
        }
        this.f6588f = true;
        this.f6593k = false;
        l();
    }

    private void q() {
        this.f6588f = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        this.f6585c.clear();
        n();
        q();
        a aVar = this.f6592j;
        if (aVar != null) {
            this.f6586d.n(aVar);
            this.f6592j = null;
        }
        a aVar2 = this.f6594l;
        if (aVar2 != null) {
            this.f6586d.n(aVar2);
            this.f6594l = null;
        }
        a aVar3 = this.f6597o;
        if (aVar3 != null) {
            this.f6586d.n(aVar3);
            this.f6597o = null;
        }
        this.f6583a.clear();
        this.f6593k = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ByteBuffer b() {
        return this.f6583a.f().asReadOnlyBuffer();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Bitmap c() {
        a aVar = this.f6592j;
        if (aVar != null) {
            return aVar.k();
        }
        return this.f6595m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int d() {
        a aVar = this.f6592j;
        if (aVar != null) {
            return aVar.f6603h;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Bitmap e() {
        return this.f6595m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int f() {
        return this.f6583a.c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int h() {
        return this.f6601s;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int j() {
        return this.f6583a.i() + this.f6599q;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int k() {
        return this.f6600r;
    }

    void m(a aVar) {
        OnEveryFrameListener onEveryFrameListener = this.f6598p;
        if (onEveryFrameListener != null) {
            onEveryFrameListener.a();
        }
        this.f6589g = false;
        if (this.f6593k) {
            this.f6584b.obtainMessage(2, aVar).sendToTarget();
            return;
        }
        if (!this.f6588f) {
            if (this.f6590h) {
                this.f6584b.obtainMessage(2, aVar).sendToTarget();
                return;
            } else {
                this.f6597o = aVar;
                return;
            }
        }
        if (aVar.k() != null) {
            n();
            a aVar2 = this.f6592j;
            this.f6592j = aVar;
            for (int size = this.f6585c.size() - 1; size >= 0; size--) {
                ((FrameCallback) this.f6585c.get(size)).a();
            }
            if (aVar2 != null) {
                this.f6584b.obtainMessage(2, aVar2).sendToTarget();
            }
        }
        l();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void o(Transformation transformation, Bitmap bitmap) {
        this.f6596n = (Transformation) a1.j.e(transformation);
        this.f6595m = (Bitmap) a1.j.e(bitmap);
        this.f6591i = this.f6591i.a(new x0.b().Z(transformation));
        this.f6599q = k.h(bitmap);
        this.f6600r = bitmap.getWidth();
        this.f6601s = bitmap.getHeight();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void r(FrameCallback frameCallback) {
        if (!this.f6593k) {
            if (!this.f6585c.contains(frameCallback)) {
                boolean isEmpty = this.f6585c.isEmpty();
                this.f6585c.add(frameCallback);
                if (isEmpty) {
                    p();
                    return;
                }
                return;
            }
            throw new IllegalStateException("Cannot subscribe twice in a row");
        }
        throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void s(FrameCallback frameCallback) {
        this.f6585c.remove(frameCallback);
        if (this.f6585c.isEmpty()) {
            q();
        }
    }

    GifFrameLoader(BitmapPool bitmapPool, j jVar, GifDecoder gifDecoder, Handler handler, com.bumptech.glide.i iVar, Transformation transformation, Bitmap bitmap) {
        this.f6585c = new ArrayList();
        this.f6586d = jVar;
        handler = handler == null ? new Handler(Looper.getMainLooper(), new b()) : handler;
        this.f6587e = bitmapPool;
        this.f6584b = handler;
        this.f6591i = iVar;
        this.f6583a = gifDecoder;
        o(transformation, bitmap);
    }
}
