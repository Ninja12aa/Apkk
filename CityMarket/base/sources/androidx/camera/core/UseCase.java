package androidx.camera.core;

import O.InterfaceC0969u;
import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Range;
import android.util.Size;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.impl.stabilization.VideoStabilization;
import androidx.camera.core.internal.compat.quirk.AeFpsRangeQuirk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class UseCase {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.camera.core.impl.v<?> f13572e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.camera.core.impl.v<?> f13573f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public HashSet f13574g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public androidx.camera.core.impl.v<?> f13575h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public androidx.camera.core.impl.u f13576i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public androidx.camera.core.impl.v<?> f13577j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Rect f13578k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public CameraInternal f13580m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public CameraInternal f13581n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public AbstractC1428o f13582o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public SessionConfig f13583p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public SessionConfig f13584q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashSet f13568a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f13569b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f13570c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public State f13571d = State.INACTIVE;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Matrix f13579l = new Matrix();

    public enum State {
        ACTIVE,
        INACTIVE
    }

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f13585a;

        static {
            int[] iArr = new int[VideoStabilization.values().length];
            f13585a = iArr;
            try {
                iArr[VideoStabilization.UNSPECIFIED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13585a[VideoStabilization.OFF.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13585a[VideoStabilization.ON.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13585a[VideoStabilization.PREVIEW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public interface b {
        void b(UseCase useCase);

        void d(UseCase useCase);

        void f(UseCase useCase);

        void q(UseCase useCase);
    }

    public UseCase(androidx.camera.core.impl.v<?> vVar) {
        new I9.a(this, 7);
        this.f13583p = SessionConfig.a();
        this.f13584q = SessionConfig.a();
        this.f13573f = vVar;
        this.f13575h = vVar;
    }

    public void A() {
    }

    public androidx.camera.core.impl.u B(Config config) {
        androidx.camera.core.impl.u uVar = this.f13576i;
        if (uVar == null) {
            throw new UnsupportedOperationException("Attempt to update the implementation options for a use case without attached stream specifications.");
        }
        androidx.camera.core.impl.f.b bVarI = uVar.i();
        bVarI.f13722f = config;
        return bVarI.a();
    }

    public androidx.camera.core.impl.u C(androidx.camera.core.impl.u uVar, androidx.camera.core.impl.u uVar2) {
        return uVar;
    }

    public void D() {
    }

    public void E(Matrix matrix) {
        this.f13579l = new Matrix(matrix);
    }

    public final boolean F(int i10) {
        Size sizeC;
        int iS = ((androidx.camera.core.impl.o) this.f13575h).S(-1);
        if (iS != -1 && iS == i10) {
            return false;
        }
        androidx.camera.core.impl.v.b<?, ?, ?> bVarN = n(this.f13573f);
        androidx.camera.core.impl.o oVar = (androidx.camera.core.impl.o) bVarN.c();
        int iS2 = oVar.S(-1);
        if (iS2 == -1 || iS2 != i10) {
            ((androidx.camera.core.impl.o.a) bVarN).d(i10);
        }
        if (iS2 != -1 && i10 != -1 && iS2 != i10) {
            if (Math.abs(Q.c.b(i10) - Q.c.b(iS2)) % 180 == 90 && (sizeC = oVar.C()) != null) {
                ((androidx.camera.core.impl.o.a) bVarN).a(new Size(sizeC.getHeight(), sizeC.getWidth()));
            }
        }
        this.f13573f = bVarN.c();
        CameraInternal cameraInternalD = d();
        if (cameraInternalD == null) {
            this.f13575h = this.f13573f;
            return true;
        }
        this.f13575h = r(cameraInternalD.p(), this.f13572e, this.f13577j);
        return true;
    }

    public void G(Rect rect) {
        this.f13578k = rect;
    }

    public final void H(CameraInternal cameraInternal) {
        D();
        synchronized (this.f13569b) {
            try {
                CameraInternal cameraInternal2 = this.f13580m;
                if (cameraInternal == cameraInternal2) {
                    this.f13568a.remove(cameraInternal2);
                    this.f13580m = null;
                }
                CameraInternal cameraInternal3 = this.f13581n;
                if (cameraInternal == cameraInternal3) {
                    this.f13568a.remove(cameraInternal3);
                    this.f13581n = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.f13570c) {
        }
        this.f13576i = null;
        this.f13578k = null;
        this.f13575h = this.f13573f;
        this.f13572e = null;
        this.f13577j = null;
    }

    public final void I(List<SessionConfig> list) {
        if (list.isEmpty()) {
            return;
        }
        this.f13583p = list.get(0);
        if (list.size() > 1) {
            this.f13584q = list.get(1);
        }
        Iterator<SessionConfig> it = list.iterator();
        while (it.hasNext()) {
            for (O.K k10 : it.next().b()) {
                if (k10.f5303j == null) {
                    k10.f5303j = getClass();
                }
            }
        }
    }

    public final void J(androidx.camera.core.impl.u uVar, androidx.camera.core.impl.u uVar2) {
        this.f13576i = C(uVar, uVar2);
    }

    public final void a(SessionConfig.b bVar, androidx.camera.core.impl.u uVar) {
        if (!androidx.camera.core.impl.u.f13788a.equals(uVar.c())) {
            Range<Integer> rangeC = uVar.c();
            androidx.camera.core.impl.i.a aVar = bVar.f13656b;
            aVar.getClass();
            aVar.f13743b.s(androidx.camera.core.impl.i.f13734j, rangeC);
            return;
        }
        synchronized (this.f13569b) {
            try {
                CameraInternal cameraInternal = this.f13580m;
                cameraInternal.getClass();
                ArrayList arrayListC = cameraInternal.p().B().c(AeFpsRangeQuirk.class);
                boolean z10 = true;
                if (arrayListC.size() > 1) {
                    z10 = false;
                }
                D0.f.a("There should not have more than one AeFpsRangeQuirk.", z10);
                if (!arrayListC.isEmpty()) {
                    Range<Integer> rangeA = ((AeFpsRangeQuirk) arrayListC.get(0)).a();
                    androidx.camera.core.impl.i.a aVar2 = bVar.f13656b;
                    aVar2.getClass();
                    aVar2.f13743b.s(androidx.camera.core.impl.i.f13734j, rangeA);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @SuppressLint({"WrongConstant"})
    public final void b(CameraInternal cameraInternal, CameraInternal cameraInternal2, androidx.camera.core.impl.v<?> vVar, androidx.camera.core.impl.v<?> vVar2) {
        synchronized (this.f13569b) {
            this.f13580m = cameraInternal;
            this.f13581n = cameraInternal2;
            this.f13568a.add(cameraInternal);
            if (cameraInternal2 != null) {
                this.f13568a.add(cameraInternal2);
            }
        }
        this.f13572e = vVar;
        this.f13577j = vVar2;
        this.f13575h = r(cameraInternal.p(), this.f13572e, this.f13577j);
        synchronized (this.f13570c) {
        }
        v();
    }

    public final Size c() {
        androidx.camera.core.impl.u uVar = this.f13576i;
        if (uVar != null) {
            return uVar.f();
        }
        return null;
    }

    public final CameraInternal d() {
        CameraInternal cameraInternal;
        synchronized (this.f13569b) {
            cameraInternal = this.f13580m;
        }
        return cameraInternal;
    }

    public final androidx.camera.core.impl.h e() {
        synchronized (this.f13569b) {
            try {
                CameraInternal cameraInternal = this.f13580m;
                if (cameraInternal == null) {
                    return androidx.camera.core.impl.h.f13731a;
                }
                return cameraInternal.g();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String f() {
        CameraInternal cameraInternalD = d();
        D0.f.f(cameraInternalD, "No camera attached to use case: " + this);
        return cameraInternalD.p().g();
    }

    public abstract androidx.camera.core.impl.v<?> g(boolean z10, UseCaseConfigFactory useCaseConfigFactory);

    public final String h() {
        String strY = this.f13575h.y("<UnknownUseCase-" + hashCode() + ">");
        Objects.requireNonNull(strY);
        return strY;
    }

    public final int i(CameraInternal cameraInternal, boolean z10) {
        int iV = cameraInternal.p().v(m());
        return (cameraInternal.n() || !z10) ? iV : Q.r.j(-iV);
    }

    public final CameraInternal j() {
        CameraInternal cameraInternal;
        synchronized (this.f13569b) {
            cameraInternal = this.f13581n;
        }
        return cameraInternal;
    }

    public Set<F> k(InterfaceC0969u interfaceC0969u) {
        return null;
    }

    public Set<Integer> l() {
        return Collections.emptySet();
    }

    @SuppressLint({"WrongConstant"})
    public final int m() {
        return ((androidx.camera.core.impl.o) this.f13575h).S(0);
    }

    public abstract androidx.camera.core.impl.v.b<?, ?, ?> n(Config config);

    public boolean o() {
        return this instanceof L;
    }

    public final boolean p(int i10) {
        Iterator<Integer> it = l().iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            if ((i10 & iIntValue) == iIntValue) {
                return true;
            }
        }
        return false;
    }

    public final boolean q(CameraInternal cameraInternal) {
        int iN = ((androidx.camera.core.impl.o) this.f13575h).n();
        if (iN == -1 || iN == 0) {
            return false;
        }
        if (iN == 1) {
            return true;
        }
        if (iN == 2) {
            return cameraInternal.c();
        }
        throw new AssertionError(Dc.a.k(iN, "Unknown mirrorMode: "));
    }

    public final androidx.camera.core.impl.v<?> r(InterfaceC0969u interfaceC0969u, androidx.camera.core.impl.v<?> vVar, androidx.camera.core.impl.v<?> vVar2) {
        androidx.camera.core.impl.q qVarW;
        if (vVar2 != null) {
            qVarW = androidx.camera.core.impl.q.X(vVar2);
            qVarW.Z(S.o.f6715b);
        } else {
            qVarW = androidx.camera.core.impl.q.W();
        }
        boolean zB = this.f13573f.b(androidx.camera.core.impl.o.f13773o);
        TreeMap<Config.a<?>, Map<Config.OptionPriority, Object>> treeMap = qVarW.f13786P;
        if (zB || this.f13573f.b(androidx.camera.core.impl.o.f13777s)) {
            androidx.camera.core.impl.d dVar = androidx.camera.core.impl.o.f13781w;
            if (treeMap.containsKey(dVar)) {
                qVarW.Z(dVar);
            }
        }
        androidx.camera.core.impl.v<?> vVar3 = this.f13573f;
        androidx.camera.core.impl.d dVar2 = androidx.camera.core.impl.o.f13781w;
        if (vVar3.b(dVar2)) {
            androidx.camera.core.impl.d dVar3 = androidx.camera.core.impl.o.f13779u;
            if (treeMap.containsKey(dVar3) && ((Z.c) this.f13573f.a(dVar2)).f10139b != null) {
                qVarW.Z(dVar3);
            }
        }
        Iterator<Config.a<?>> it = this.f13573f.d().iterator();
        while (it.hasNext()) {
            Config.T(qVarW, qVarW, this.f13573f, it.next());
        }
        if (vVar != null) {
            for (Config.a<?> aVar : vVar.d()) {
                if (!aVar.b().equals(S.o.f6715b.f13696a)) {
                    Config.T(qVarW, qVarW, vVar, aVar);
                }
            }
        }
        if (treeMap.containsKey(androidx.camera.core.impl.o.f13777s)) {
            androidx.camera.core.impl.d dVar4 = androidx.camera.core.impl.o.f13773o;
            if (treeMap.containsKey(dVar4)) {
                qVarW.Z(dVar4);
            }
        }
        androidx.camera.core.impl.d dVar5 = androidx.camera.core.impl.o.f13781w;
        if (treeMap.containsKey(dVar5) && ((Z.c) qVarW.a(dVar5)).f10140c != 0) {
            qVarW.s(androidx.camera.core.impl.v.f13843H, Boolean.TRUE);
        }
        h0.a("UseCase", "applyFeaturesToConfig: mFeatureGroup = " + this.f13574g + ", this = " + this);
        HashSet<J.a> hashSet = this.f13574g;
        if (hashSet != null) {
            F f10 = L.a.f4506d;
            Range<Integer> range = androidx.camera.core.impl.u.f13788a;
            VideoStabilization videoStabilization = L.d.f4515d;
            for (J.a aVar2 : hashSet) {
                if (aVar2 instanceof L.a) {
                    f10 = ((L.a) aVar2).f4507b;
                } else if (aVar2 instanceof L.b) {
                    L.b bVar = (L.b) aVar2;
                    range = new Range<>(Integer.valueOf(bVar.f4510b), Integer.valueOf(bVar.f4511c));
                } else if (aVar2 instanceof L.d) {
                    videoStabilization = ((L.d) aVar2).f4516b;
                }
            }
            if ((this instanceof l0) || Q.s.c(this)) {
                qVarW.s(androidx.camera.core.impl.n.f13772n, f10);
            }
            qVarW.s(androidx.camera.core.impl.v.f13840E, range);
            int i10 = a.f13585a[videoStabilization.ordinal()];
            if (i10 == 1) {
                qVarW.s(androidx.camera.core.impl.v.f13846K, 0);
                qVarW.s(androidx.camera.core.impl.v.f13847L, 0);
            } else if (i10 == 2) {
                qVarW.s(androidx.camera.core.impl.v.f13846K, 1);
                qVarW.s(androidx.camera.core.impl.v.f13847L, 1);
            } else if (i10 == 3) {
                qVarW.s(androidx.camera.core.impl.v.f13846K, 0);
                qVarW.s(androidx.camera.core.impl.v.f13847L, 2);
            } else if (i10 == 4) {
                qVarW.s(androidx.camera.core.impl.v.f13846K, 2);
                qVarW.s(androidx.camera.core.impl.v.f13847L, 0);
            }
        }
        return x(interfaceC0969u, n(qVarW));
    }

    public final void s() {
        this.f13571d = State.ACTIVE;
        u();
    }

    public final void t() {
        Iterator it = this.f13568a.iterator();
        while (it.hasNext()) {
            ((b) it.next()).d(this);
        }
    }

    public final void u() {
        int iOrdinal = this.f13571d.ordinal();
        HashSet hashSet = this.f13568a;
        if (iOrdinal == 0) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ((b) it.next()).b(this);
            }
        } else {
            if (iOrdinal != 1) {
                return;
            }
            Iterator it2 = hashSet.iterator();
            while (it2.hasNext()) {
                ((b) it2.next()).q(this);
            }
        }
    }

    public void v() {
    }

    public void w() {
    }

    public androidx.camera.core.impl.v<?> x(InterfaceC0969u interfaceC0969u, androidx.camera.core.impl.v.b<?, ?, ?> bVar) {
        return bVar.c();
    }

    public void y(int i10) {
        F(i10);
    }

    public void z() {
    }
}
