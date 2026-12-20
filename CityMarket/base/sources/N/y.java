package N;

import O.AbstractC0961l;
import O.C0962m;
import O.T;
import android.hardware.camera2.CameraCharacteristics;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.AbstractC1428o;
import androidx.camera.core.InterfaceC1416c0;
import androidx.camera.core.d0;
import androidx.camera.core.i0;
import androidx.camera.core.r0;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ImagePipeline.java */
/* JADX INFO: loaded from: classes.dex */
public class y {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int f4829f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final U.b f4830g = new U.b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.camera.core.impl.m f4831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.camera.core.impl.i f4832b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0912s f4833c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final H f4834d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0896b f4835e;

    public y(androidx.camera.core.impl.m mVar, Size size, CameraCharacteristics cameraCharacteristics) {
        this(mVar, size, cameraCharacteristics, null, false, null);
    }

    public y(androidx.camera.core.impl.m mVar, Size size, CameraCharacteristics cameraCharacteristics, AbstractC1428o abstractC1428o, boolean z10) {
        this(mVar, size, cameraCharacteristics, abstractC1428o, z10, null);
    }

    public y(androidx.camera.core.impl.m mVar, Size size, CameraCharacteristics cameraCharacteristics, AbstractC1428o abstractC1428o, boolean z10, E e10) {
        int iIntValue;
        D0.a c0909o;
        AbstractC0961l abstractC0961lA;
        i0 i0Var;
        O.S s10;
        final int i10;
        final int i11;
        i0 i0Var2;
        i0 i0Var3;
        Q.q.a();
        this.f4831a = mVar;
        androidx.camera.core.impl.i.b bVar = (androidx.camera.core.impl.i.b) mVar.e(androidx.camera.core.impl.v.f13837B, null);
        if (bVar == null) {
            throw new IllegalStateException("Implementation is missing option unpacker for " + mVar.y(mVar.toString()));
        }
        androidx.camera.core.impl.i.a aVar = new androidx.camera.core.impl.i.a();
        bVar.a(mVar, aVar);
        this.f4832b = aVar.d();
        final C0912s c0912s = new C0912s();
        this.f4833c = c0912s;
        Executor executor = (Executor) mVar.e(S.g.f6693a, androidx.camera.core.impl.utils.executor.a.c());
        Objects.requireNonNull(executor);
        H h10 = new H(executor, cameraCharacteristics, abstractC1428o != null ? new W.k(abstractC1428o) : null);
        this.f4834d = h10;
        ArrayList arrayList = new ArrayList();
        if (((Integer) mVar.e(androidx.camera.core.impl.n.f13771m, 0)).intValue() != 0) {
            arrayList.add(32);
            arrayList.add(256);
        } else {
            Integer num = (Integer) mVar.e(androidx.camera.core.impl.m.f13761T, null);
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                Integer num2 = (Integer) mVar.e(androidx.camera.core.impl.n.f13770l, null);
                iIntValue = (num2 == null || num2.intValue() != 4101) ? (num2 == null || num2.intValue() != 32) ? 256 : 32 : 4101;
            }
            arrayList.add(Integer.valueOf(iIntValue));
        }
        C0896b c0896b = new C0896b(size, mVar.m(), arrayList, z10, (InterfaceC1416c0) mVar.e(androidx.camera.core.impl.m.f13763V, null), e10, new W.i(), new W.i());
        this.f4835e = c0896b;
        D0.f.g("CaptureNode does not support recreation yet.", c0912s.f4818f == null && c0912s.f4814b == null);
        c0912s.f4818f = c0896b;
        AbstractC0961l rVar = new r(c0912s);
        List<Integer> list = c0896b.f4778h;
        boolean z11 = list.size() > 1;
        InterfaceC1416c0 interfaceC1416c0 = c0896b.f4780j;
        Size size2 = c0896b.f4776f;
        int i12 = c0896b.f4777g;
        if (c0896b.f4779i || interfaceC1416c0 != null) {
            D d10 = new D(interfaceC1416c0 != null ? interfaceC1416c0.b() : d0.a(size2.getWidth(), size2.getHeight(), i12, 4));
            c0912s.f4819g = d10;
            c0909o = new C0909o(c0912s, 0);
            abstractC0961lA = null;
            i0Var = null;
            s10 = d10;
        } else {
            if (z11) {
                i0 i0Var4 = new i0(size2.getWidth(), size2.getHeight(), 256, 4);
                AbstractC0961l abstractC0961lA2 = C0962m.a(rVar, i0Var4.f13632b);
                i0 i0Var5 = new i0(size2.getWidth(), size2.getHeight(), 32, 4);
                abstractC0961lA = C0962m.a(rVar, i0Var5.f13632b);
                rVar = abstractC0961lA2;
                i0Var2 = i0Var5;
                i11 = 0;
                i0Var3 = i0Var4;
            } else {
                i0 i0Var6 = new i0(size2.getWidth(), size2.getHeight(), i12, 4);
                i11 = 0;
                rVar = C0962m.a(rVar, i0Var6.f13632b);
                abstractC0961lA = null;
                i0Var2 = null;
                i0Var3 = i0Var6;
            }
            c0909o = new D0.a() { // from class: N.n
                @Override // D0.a
                public final void accept(Object obj) {
                    switch (i11) {
                        case 0:
                            c0912s.c((I) obj);
                            break;
                        default:
                            c0912s.d((O.a) obj);
                            break;
                    }
                }
            };
            i0Var = i0Var2;
            s10 = i0Var3;
        }
        c0896b.f4822a = rVar;
        if (z11 && abstractC0961lA != null) {
            c0896b.f4823b = abstractC0961lA;
        }
        Surface surface = s10.getSurface();
        Objects.requireNonNull(surface);
        D0.f.g("The surface is already set.", c0896b.f4824c == null);
        c0896b.f4824c = new T(surface, size2, i12);
        c0912s.f4814b = new r0(s10);
        s10.e(new I9.a(c0912s, 1), androidx.camera.core.impl.utils.executor.a.d());
        E e11 = c0896b.f4781k;
        if (e11 != null) {
            O.S sB = interfaceC1416c0 != null ? interfaceC1416c0.b() : d0.a(e11.b().getWidth(), e11.b().getHeight(), e11.a(), 4);
            sB.e(new B.q(c0912s, 6), androidx.camera.core.impl.utils.executor.a.d());
            c0912s.f4816d = new r0(sB);
            c0896b.f4826e = new T(sB.getSurface(), e11.b(), e11.a());
        }
        if (!z11 || i0Var == null) {
            i10 = 1;
        } else {
            Surface surface2 = i0Var.getSurface();
            D0.f.g("The secondary surface is already set.", c0896b.f4825d == null);
            c0896b.f4825d = new T(surface2, size2, i12);
            c0912s.f4815c = new r0(i0Var);
            i10 = 1;
            i0Var.e(new I9.a(c0912s, i10), androidx.camera.core.impl.utils.executor.a.d());
        }
        c0896b.f4782l.f8650a = c0909o;
        c0896b.f4783m.f8650a = new D0.a() { // from class: N.n
            @Override // D0.a
            public final void accept(Object obj) {
                switch (i10) {
                    case 0:
                        c0912s.c((I) obj);
                        break;
                    default:
                        c0912s.d((O.a) obj);
                        break;
                }
            }
        };
        C0901g c0901g = new C0901g(new W.i(), new W.i(), i12, list);
        c0912s.f4817e = c0901g;
        h10.f4720e = c0901g;
        c0901g.f4793a.f8650a = new G(h10, 0);
        c0901g.f4794b.f8650a = new H1.k(h10, 1);
        h10.f4721f = new F();
        h10.f4722g = new w(h10.f4730o);
        h10.f4725j = new z();
        h10.f4723h = new C0904j();
        h10.f4724i = new A();
        h10.f4726k = new C();
        h10.f4728m = new v();
        int i13 = c0901g.f4795c;
        W.k kVar = h10.f4717b;
        if (i13 == 35 || kVar != null || h10.f4731p) {
            h10.f4727l = new B();
        }
        if (kVar != null) {
            h10.f4729n = new C0905k(kVar);
        }
    }

    public final void a() {
        T t10;
        Q.q.a();
        C0912s c0912s = this.f4833c;
        c0912s.getClass();
        Q.q.a();
        C0896b c0896b = c0912s.f4818f;
        Objects.requireNonNull(c0896b);
        r0 r0Var = c0912s.f4814b;
        Objects.requireNonNull(r0Var);
        r0 r0Var2 = c0912s.f4815c;
        r0 r0Var3 = c0912s.f4816d;
        T t11 = c0896b.f4824c;
        Objects.requireNonNull(t11);
        t11.a();
        T t12 = c0896b.f4824c;
        Objects.requireNonNull(t12);
        R.g.d(t12.f5298e).c(new F6.m(r0Var, 4), androidx.camera.core.impl.utils.executor.a.d());
        T t13 = c0896b.f4826e;
        if (t13 != null) {
            t13.a();
            R.g.d(c0896b.f4826e.f5298e).c(new RunnableC0910p(r0Var3, 0), androidx.camera.core.impl.utils.executor.a.d());
        }
        if (c0896b.f4778h.size() > 1 && (t10 = c0896b.f4825d) != null) {
            t10.a();
            R.g.d(c0896b.f4825d.f5298e).c(new RunnableC0911q(r0Var2, 0), androidx.camera.core.impl.utils.executor.a.d());
        }
        this.f4834d.getClass();
    }
}
