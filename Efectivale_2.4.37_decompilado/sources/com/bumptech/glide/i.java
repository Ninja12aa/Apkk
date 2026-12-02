package com.bumptech.glide;

import android.content.Context;
import android.widget.ImageView;
import com.bumptech.glide.request.Request;
import com.bumptech.glide.request.RequestCoordinator;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class i extends x0.a implements Cloneable, ModelTypes {
    protected static final x0.b R = (x0.b) ((x0.b) ((x0.b) new x0.b().e(com.bumptech.glide.load.engine.f.f6251c)).R(e.LOW)).Y(true);
    private final Context D;
    private final j E;
    private final Class F;
    private final Glide G;
    private final c H;
    private k I;
    private Object J;
    private List K;
    private i L;
    private i M;
    private Float N;
    private boolean O = true;
    private boolean P;
    private boolean Q;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f5947a;

        /* renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f5948b;

        static {
            int[] iArr = new int[e.values().length];
            f5948b = iArr;
            try {
                iArr[e.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5948b[e.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5948b[e.HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5948b[e.IMMEDIATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ImageView.ScaleType.values().length];
            f5947a = iArr2;
            try {
                iArr2[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f5947a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f5947a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f5947a[ImageView.ScaleType.FIT_START.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f5947a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f5947a[ImageView.ScaleType.FIT_XY.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f5947a[ImageView.ScaleType.CENTER.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f5947a[ImageView.ScaleType.MATRIX.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public i(Glide glide, j jVar, Class cls, Context context) {
        this.G = glide;
        this.E = jVar;
        this.F = cls;
        this.D = context;
        this.I = jVar.r(cls);
        this.H = glide.i();
        l0(jVar.p());
        a(jVar.q());
    }

    private Request g0(Target target, RequestListener requestListener, x0.a aVar, Executor executor) {
        return h0(new Object(), target, requestListener, null, this.I, aVar.r(), aVar.o(), aVar.n(), aVar, executor);
    }

    private Request h0(Object obj, Target target, RequestListener requestListener, RequestCoordinator requestCoordinator, k kVar, e eVar, int i6, int i7, x0.a aVar, Executor executor) {
        com.bumptech.glide.request.a aVar2;
        RequestCoordinator requestCoordinator2;
        Object obj2;
        Target target2;
        RequestListener requestListener2;
        k kVar2;
        e eVar2;
        int i8;
        int i9;
        x0.a aVar3;
        Executor executor2;
        i iVar;
        if (this.M != null) {
            aVar2 = new com.bumptech.glide.request.a(obj, requestCoordinator);
            requestCoordinator2 = aVar2;
            iVar = this;
            obj2 = obj;
            target2 = target;
            requestListener2 = requestListener;
            kVar2 = kVar;
            eVar2 = eVar;
            i8 = i6;
            i9 = i7;
            aVar3 = aVar;
            executor2 = executor;
        } else {
            aVar2 = null;
            requestCoordinator2 = requestCoordinator;
            obj2 = obj;
            target2 = target;
            requestListener2 = requestListener;
            kVar2 = kVar;
            eVar2 = eVar;
            i8 = i6;
            i9 = i7;
            aVar3 = aVar;
            executor2 = executor;
            iVar = this;
        }
        Request i02 = iVar.i0(obj2, target2, requestListener2, requestCoordinator2, kVar2, eVar2, i8, i9, aVar3, executor2);
        if (aVar2 == null) {
            return i02;
        }
        int o6 = this.M.o();
        int n6 = this.M.n();
        if (a1.k.t(i6, i7) && !this.M.J()) {
            o6 = aVar.o();
            n6 = aVar.n();
        }
        i iVar2 = this.M;
        com.bumptech.glide.request.a aVar4 = aVar2;
        aVar4.p(i02, iVar2.h0(obj, target, requestListener, aVar4, iVar2.I, iVar2.r(), o6, n6, this.M, executor));
        return aVar4;
    }

    private Request i0(Object obj, Target target, RequestListener requestListener, RequestCoordinator requestCoordinator, k kVar, e eVar, int i6, int i7, x0.a aVar, Executor executor) {
        k kVar2;
        e k02;
        i iVar = this.L;
        if (iVar != null) {
            if (!this.Q) {
                k kVar3 = iVar.I;
                if (iVar.O) {
                    kVar2 = kVar;
                } else {
                    kVar2 = kVar3;
                }
                if (iVar.C()) {
                    k02 = this.L.r();
                } else {
                    k02 = k0(eVar);
                }
                e eVar2 = k02;
                int o6 = this.L.o();
                int n6 = this.L.n();
                if (a1.k.t(i6, i7) && !this.L.J()) {
                    o6 = aVar.o();
                    n6 = aVar.n();
                }
                com.bumptech.glide.request.b bVar = new com.bumptech.glide.request.b(obj, requestCoordinator);
                Request u02 = u0(obj, target, requestListener, aVar, bVar, kVar, eVar, i6, i7, executor);
                this.Q = true;
                i iVar2 = this.L;
                Request h02 = iVar2.h0(obj, target, requestListener, bVar, kVar2, eVar2, o6, n6, iVar2, executor);
                this.Q = false;
                bVar.o(u02, h02);
                return bVar;
            }
            throw new IllegalStateException("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
        }
        if (this.N != null) {
            com.bumptech.glide.request.b bVar2 = new com.bumptech.glide.request.b(obj, requestCoordinator);
            bVar2.o(u0(obj, target, requestListener, aVar, bVar2, kVar, eVar, i6, i7, executor), u0(obj, target, requestListener, aVar.clone().X(this.N.floatValue()), bVar2, kVar, k0(eVar), i6, i7, executor));
            return bVar2;
        }
        return u0(obj, target, requestListener, aVar, requestCoordinator, kVar, eVar, i6, i7, executor);
    }

    private e k0(e eVar) {
        int i6 = a.f5948b[eVar.ordinal()];
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3 && i6 != 4) {
                    throw new IllegalArgumentException("unknown priority: " + r());
                }
                return e.IMMEDIATE;
            }
            return e.HIGH;
        }
        return e.NORMAL;
    }

    private void l0(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            e0((RequestListener) it.next());
        }
    }

    private Target o0(Target target, RequestListener requestListener, x0.a aVar, Executor executor) {
        a1.j.e(target);
        if (this.P) {
            Request g02 = g0(target, requestListener, aVar, executor);
            Request h6 = target.h();
            if (g02.d(h6) && !q0(aVar, h6)) {
                if (!((Request) a1.j.e(h6)).isRunning()) {
                    h6.i();
                }
                return target;
            }
            this.E.n(target);
            target.d(g02);
            this.E.y(target, g02);
            return target;
        }
        throw new IllegalArgumentException("You must call #load() before calling #into()");
    }

    private boolean q0(x0.a aVar, Request request) {
        if (!aVar.B() && request.j()) {
            return true;
        }
        return false;
    }

    private i t0(Object obj) {
        if (z()) {
            return clone().t0(obj);
        }
        this.J = obj;
        this.P = true;
        return (i) U();
    }

    private Request u0(Object obj, Target target, RequestListener requestListener, x0.a aVar, RequestCoordinator requestCoordinator, k kVar, e eVar, int i6, int i7, Executor executor) {
        Context context = this.D;
        c cVar = this.H;
        return x0.c.z(context, cVar, obj, this.J, this.F, aVar, i6, i7, eVar, target, requestListener, this.K, requestCoordinator, cVar.f(), kVar.b(), executor);
    }

    public i e0(RequestListener requestListener) {
        if (z()) {
            return clone().e0(requestListener);
        }
        if (requestListener != null) {
            if (this.K == null) {
                this.K = new ArrayList();
            }
            this.K.add(requestListener);
        }
        return (i) U();
    }

    @Override // x0.a
    public boolean equals(Object obj) {
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (super.equals(iVar) && Objects.equals(this.F, iVar.F) && this.I.equals(iVar.I) && Objects.equals(this.J, iVar.J) && Objects.equals(this.K, iVar.K) && Objects.equals(this.L, iVar.L) && Objects.equals(this.M, iVar.M) && Objects.equals(this.N, iVar.N) && this.O == iVar.O && this.P == iVar.P) {
                return true;
            }
        }
        return false;
    }

    @Override // x0.a
    /* renamed from: f0, reason: merged with bridge method [inline-methods] */
    public i a(x0.a aVar) {
        a1.j.e(aVar);
        return (i) super.a(aVar);
    }

    @Override // x0.a
    public int hashCode() {
        return a1.k.p(this.P, a1.k.p(this.O, a1.k.o(this.N, a1.k.o(this.M, a1.k.o(this.L, a1.k.o(this.K, a1.k.o(this.J, a1.k.o(this.I, a1.k.o(this.F, super.hashCode())))))))));
    }

    @Override // x0.a
    /* renamed from: j0, reason: merged with bridge method [inline-methods] */
    public i clone() {
        i iVar = (i) super.clone();
        iVar.I = iVar.I.clone();
        if (iVar.K != null) {
            iVar.K = new ArrayList(iVar.K);
        }
        i iVar2 = iVar.L;
        if (iVar2 != null) {
            iVar.L = iVar2.clone();
        }
        i iVar3 = iVar.M;
        if (iVar3 != null) {
            iVar.M = iVar3.clone();
        }
        return iVar;
    }

    public Target m0(Target target) {
        return n0(target, null, a1.e.b());
    }

    public Target n0(Target target, RequestListener requestListener, Executor executor) {
        return o0(target, requestListener, this, executor);
    }

    public y0.g p0(ImageView imageView) {
        x0.a aVar;
        a1.k.a();
        a1.j.e(imageView);
        if (!I() && G() && imageView.getScaleType() != null) {
            switch (a.f5947a[imageView.getScaleType().ordinal()]) {
                case 1:
                    aVar = clone().L();
                    break;
                case 2:
                    aVar = clone().M();
                    break;
                case 3:
                case 4:
                case 5:
                    aVar = clone().N();
                    break;
                case 6:
                    aVar = clone().M();
                    break;
            }
            return (y0.g) o0(this.H.a(imageView, this.F), null, aVar, a1.e.b());
        }
        aVar = this;
        return (y0.g) o0(this.H.a(imageView, this.F), null, aVar, a1.e.b());
    }

    public i r0(Object obj) {
        return t0(obj);
    }

    public i s0(String str) {
        return t0(str);
    }
}
