package androidx.camera.core;

import N.C0896b;
import N.C0900f;
import N.C0912s;
import O.C0953d;
import O.InterfaceC0969u;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.net.Uri;
import android.util.Log;
import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.StreamUseCase;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.internal.compat.quirk.SoftwareJpegEncodingPreferredQuirk;
import androidx.camera.core.internal.utils.ImageUtil;
import java.io.File;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;
import p174kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ImageCapture.java */
/* JADX INFO: loaded from: classes.dex */
public final class U extends UseCase {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final c f13546C = new c();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public SessionConfig.c f13547A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final a f13548B;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f13549r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final AtomicReference<Integer> f13550s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f13551t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f13552u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Rational f13553v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final S.h f13554w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public SessionConfig.b f13555x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public N.y f13556y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public N.O f13557z;

    /* JADX INFO: compiled from: ImageCapture.java */
    public class a implements N.x {
        public a() {
        }

        public final void a() {
            U u10 = U.this;
            synchronized (u10.f13550s) {
                try {
                    Integer andSet = u10.f13550s.getAndSet(null);
                    if (andSet == null) {
                        return;
                    }
                    if (andSet.intValue() != u10.M()) {
                        u10.P();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: compiled from: ImageCapture.java */
    public static final class b implements androidx.camera.core.impl.v.b<U, androidx.camera.core.impl.m, b>, androidx.camera.core.impl.o.a<b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.camera.core.impl.q f13559a;

        public b() {
            this(androidx.camera.core.impl.q.W());
        }

        private b(androidx.camera.core.impl.q qVar) {
            this.f13559a = qVar;
            androidx.camera.core.impl.d dVar = S.o.f6716c;
            Class cls = (Class) qVar.e(dVar, null);
            if (cls != null && !cls.equals(U.class)) {
                throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
            }
            qVar.s(androidx.camera.core.impl.v.f13845J, UseCaseConfigFactory.CaptureType.IMAGE_CAPTURE);
            qVar.s(dVar, U.class);
            androidx.camera.core.impl.d dVar2 = S.o.f6715b;
            if (qVar.e(dVar2, null) == null) {
                qVar.s(dVar2, U.class.getCanonicalName() + "-" + UUID.randomUUID());
            }
        }

        public static b e(Config config) {
            return new b(androidx.camera.core.impl.q.X(config));
        }

        @Override // androidx.camera.core.impl.o.a
        @Deprecated
        public final b a(Size size) {
            this.f13559a.s(androidx.camera.core.impl.o.f13777s, size);
            return this;
        }

        @Override // androidx.camera.core.G
        public final androidx.camera.core.impl.p b() {
            return this.f13559a;
        }

        @Override // androidx.camera.core.impl.v.b
        public final androidx.camera.core.impl.v c() {
            return new androidx.camera.core.impl.m(androidx.camera.core.impl.r.V(this.f13559a));
        }

        @Override // androidx.camera.core.impl.o.a
        public final b d(int i10) {
            this.f13559a.s(androidx.camera.core.impl.o.f13774p, Integer.valueOf(i10));
            return this;
        }
    }

    /* JADX INFO: compiled from: ImageCapture.java */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final androidx.camera.core.impl.m f13560a;

        static {
            StreamUseCase streamUseCase = StreamUseCase.STILL_CAPTURE;
            Z.c.a aVar = new Z.c.a();
            aVar.f10141a = Z.a.f10135c;
            aVar.f10142b = Z.d.f10144c;
            Z.c cVarA = aVar.a();
            F f10 = F.f13462d;
            b bVar = new b();
            androidx.camera.core.impl.d dVar = androidx.camera.core.impl.v.f13838C;
            androidx.camera.core.impl.q qVar = bVar.f13559a;
            qVar.s(dVar, 4);
            qVar.s(androidx.camera.core.impl.v.f13850O, streamUseCase);
            qVar.s(androidx.camera.core.impl.o.f13773o, 0);
            qVar.s(androidx.camera.core.impl.o.f13781w, cVarA);
            qVar.s(androidx.camera.core.impl.m.f13762U, 0);
            qVar.s(androidx.camera.core.impl.n.f13772n, f10);
            f13560a = new androidx.camera.core.impl.m(androidx.camera.core.impl.r.V(qVar));
        }
    }

    /* JADX INFO: compiled from: ImageCapture.java */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final InterfaceC1433u f13561a;

        public d(InterfaceC1433u interfaceC1433u) {
            this.f13561a = interfaceC1433u;
        }
    }

    /* JADX INFO: compiled from: ImageCapture.java */
    public static final class e {
        public final String toString() {
            return "Metadata{mIsReversedHorizontal=false, mIsReversedVertical=false, mLocation=null}";
        }
    }

    /* JADX INFO: compiled from: ImageCapture.java */
    public static abstract class f {
    }

    /* JADX INFO: compiled from: ImageCapture.java */
    public interface g {
        void a();

        void b();
    }

    /* JADX INFO: compiled from: ImageCapture.java */
    public static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final File f13562a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ContentResolver f13563b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Uri f13564c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final ContentValues f13565d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final OutputStream f13566e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final e f13567f;

        public h(File file, ContentResolver contentResolver, Uri uri, ContentValues contentValues, OutputStream outputStream, e eVar) {
            this.f13562a = file;
            this.f13563b = contentResolver;
            this.f13564c = uri;
            this.f13565d = contentValues;
            this.f13566e = outputStream;
            this.f13567f = eVar == null ? new e() : eVar;
        }

        public final String toString() {
            return "OutputFileOptions{mFile=" + this.f13562a + ", mContentResolver=" + this.f13563b + ", mSaveCollection=" + this.f13564c + ", mContentValues=" + this.f13565d + ", mOutputStream=" + this.f13566e + ", mMetadata=" + this.f13567f + "}";
        }
    }

    /* JADX INFO: compiled from: ImageCapture.java */
    public static class i {
        public i(Uri uri) {
            this(uri, 256);
        }

        public i(Uri uri, int i10) {
        }
    }

    /* JADX INFO: compiled from: ImageCapture.java */
    public interface j {
        void a(long j10, k kVar);

        void clear();
    }

    /* JADX INFO: compiled from: ImageCapture.java */
    public interface k {
        void a();
    }

    static {
        new U.b();
    }

    public U(androidx.camera.core.impl.m mVar) {
        super(mVar);
        DefaultConstructorMarker defaultConstructorMarker = null;
        this.f13550s = new AtomicReference<>(null);
        this.f13552u = -1;
        this.f13553v = null;
        this.f13548B = new a();
        androidx.camera.core.impl.m mVar2 = (androidx.camera.core.impl.m) this.f13575h;
        androidx.camera.core.impl.d dVar = androidx.camera.core.impl.m.f13758Q;
        if (mVar2.b(dVar)) {
            this.f13549r = ((Integer) mVar2.a(dVar)).intValue();
        } else {
            this.f13549r = 1;
        }
        this.f13551t = ((Integer) mVar2.e(androidx.camera.core.impl.m.f13765X, 0)).intValue();
        j jVar = (j) mVar2.e(androidx.camera.core.impl.m.f13766Y, null);
        S.h.f6694e.getClass();
        this.f13554w = new S.h(jVar, defaultConstructorMarker);
    }

    public static boolean N(int i10, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((Integer) ((Pair) it.next()).first).equals(Integer.valueOf(i10))) {
                return true;
            }
        }
        return false;
    }

    public static boolean O(Map map, int i10) {
        return map.containsKey(Integer.valueOf(i10)) && !((List) map.get(Integer.valueOf(i10))).isEmpty();
    }

    @Override // androidx.camera.core.UseCase
    public final void A() {
        S.h hVar = this.f13554w;
        hVar.c();
        hVar.b();
        N.O o10 = this.f13557z;
        if (o10 != null) {
            ((N.Q) o10).b();
        }
    }

    @Override // androidx.camera.core.UseCase
    public final androidx.camera.core.impl.u B(Config config) {
        this.f13555x.f13656b.c(config);
        Object[] objArr = {this.f13555x.c()};
        ArrayList arrayList = new ArrayList(1);
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        I(Collections.unmodifiableList(arrayList));
        androidx.camera.core.impl.f.b bVarI = this.f13576i.i();
        bVarI.f13722f = config;
        return bVarI.a();
    }

    @Override // androidx.camera.core.UseCase
    public final androidx.camera.core.impl.u C(androidx.camera.core.impl.u uVar, androidx.camera.core.impl.u uVar2) {
        h0.a("ImageCapture", "onSuggestedStreamSpecUpdated: primaryStreamSpec = " + uVar + ", secondaryStreamSpec " + uVar2);
        SessionConfig.b bVarL = L(f(), (androidx.camera.core.impl.m) this.f13575h, uVar);
        this.f13555x = bVarL;
        Object[] objArr = {bVarL.c()};
        ArrayList arrayList = new ArrayList(1);
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        I(Collections.unmodifiableList(arrayList));
        s();
        return uVar;
    }

    @Override // androidx.camera.core.UseCase
    public final void D() {
        S.h hVar = this.f13554w;
        hVar.c();
        hVar.b();
        N.O o10 = this.f13557z;
        if (o10 != null) {
            ((N.Q) o10).b();
        }
        K(false);
        e().j(null);
    }

    public final void K(boolean z10) {
        N.O o10;
        Log.d("ImageCapture", "clearPipeline");
        Q.q.a();
        SessionConfig.c cVar = this.f13547A;
        if (cVar != null) {
            cVar.b();
            this.f13547A = null;
        }
        N.y yVar = this.f13556y;
        if (yVar != null) {
            yVar.a();
            this.f13556y = null;
        }
        if (!z10 && (o10 = this.f13557z) != null) {
            ((N.Q) o10).b();
            this.f13557z = null;
        }
        e().a();
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:40:0x0168  */
    /* JADX WARN: Code duplicated, block: B:7:0x0047  */
    public final SessionConfig.b L(String str, androidx.camera.core.impl.m mVar, androidx.camera.core.impl.u uVar) {
        HashSet hashSet;
        C0900f c0900f;
        O.T t10;
        C0900f c0900f2;
        boolean zContains;
        Q.q.a();
        Log.d("ImageCapture", String.format("createPipeline(cameraId: %s, streamSpec: %s)", str, uVar));
        Size sizeF = uVar.f();
        CameraInternal cameraInternalD = d();
        Objects.requireNonNull(cameraInternalD);
        boolean z10 = !cameraInternalD.n();
        CameraCharacteristics cameraCharacteristics = null;
        if (this.f13556y != null) {
            D0.f.g(null, z10);
            this.f13556y.a();
        }
        InterfaceC1433u interfaceC1433u = new d(d().a()).f13561a;
        if (interfaceC1433u instanceof C0953d) {
            androidx.camera.core.impl.g gVar = ((C0953d) interfaceC1433u).f5336d;
            gVar.getClass();
            Config configA = ((UseCaseConfigFactory) gVar.e(androidx.camera.core.impl.g.f13724e, UseCaseConfigFactory.f13682a)).a(UseCaseConfigFactory.CaptureType.IMAGE_CAPTURE, 1);
            if (configA != null) {
                androidx.camera.core.impl.d dVar = androidx.camera.core.impl.o.f13780v;
                androidx.camera.core.impl.r rVar = (androidx.camera.core.impl.r) configA;
                if (rVar.f13786P.containsKey(dVar)) {
                    hashSet = new HashSet();
                    hashSet.add(0);
                    Iterator it = ((List) rVar.a(dVar)).iterator();
                    while (it.hasNext()) {
                        if (((Integer) ((Pair) it.next()).first).intValue() == 4101) {
                            hashSet.add(1);
                            break;
                        }
                    }
                } else {
                    hashSet = null;
                }
            } else {
                hashSet = null;
            }
        } else {
            hashSet = null;
        }
        if (hashSet == null) {
            hashSet = new HashSet();
            hashSet.add(0);
            boolean z11 = interfaceC1433u instanceof InterfaceC0969u;
            if (z11 ? ((InterfaceC0969u) interfaceC1433u).J().contains(4101) : false) {
                hashSet.add(1);
            }
            if (z11) {
                InterfaceC0969u interfaceC0969u = (InterfaceC0969u) interfaceC1433u;
                if (interfaceC0969u.I().contains(3)) {
                    zContains = interfaceC0969u.J().contains(32);
                } else {
                    zContains = false;
                }
            } else {
                zContains = false;
            }
            if (zContains) {
                hashSet.add(2);
                hashSet.add(3);
            }
        }
        androidx.camera.core.impl.v<?> vVar = this.f13575h;
        androidx.camera.core.impl.d dVar2 = androidx.camera.core.impl.m.f13762U;
        Integer num = (Integer) vVar.e(dVar2, 0);
        num.getClass();
        boolean zContains2 = hashSet.contains(num);
        StringBuilder sb2 = new StringBuilder("The specified output format (");
        Integer num2 = (Integer) this.f13575h.e(dVar2, 0);
        num2.getClass();
        sb2.append(num2.intValue());
        sb2.append(") is not supported by current configuration. Supported output formats: ");
        sb2.append(hashSet);
        D0.f.a(sb2.toString(), zContains2);
        if (((Boolean) this.f13575h.e(androidx.camera.core.impl.m.f13768a0, Boolean.FALSE)).booleanValue()) {
            mVar.m();
            if (d().h().F() == null) {
                c0900f2 = null;
            } else {
                Map mapEmptyMap = Collections.emptyMap();
                ArrayList arrayList = new ArrayList();
                if (O(mapEmptyMap, 35)) {
                    arrayList.add(35);
                }
                if (O(mapEmptyMap, 256)) {
                    arrayList.add(256);
                }
                if (O(mapEmptyMap, 4101)) {
                    arrayList.add(4101);
                }
                int iA = !arrayList.isEmpty() ? ((androidx.camera.core.impl.g.a) d().h().e(androidx.camera.core.impl.g.f13728i, androidx.camera.core.impl.g.f13730k)).a(arrayList) : 0;
                if (iA == 0) {
                    c0900f2 = null;
                } else {
                    List list = (List) mapEmptyMap.get(Integer.valueOf(iA));
                    Z.c cVar = (Z.c) this.f13575h.e(androidx.camera.core.impl.m.f13767Z, null);
                    if (cVar != null) {
                        Collections.sort(list, new Q.d(true));
                        CameraInternal cameraInternalD2 = d();
                        Rect rectP = cameraInternalD2.p().p();
                        InterfaceC0969u interfaceC0969uP = cameraInternalD2.p();
                        Rational rational = new Rational(rectP.width(), rectP.height());
                        m();
                        interfaceC0969uP.d();
                        interfaceC0969uP.s();
                        ArrayList arrayListE = S.m.e(cVar, list, null, rational);
                        if (arrayListE.isEmpty()) {
                            throw new IllegalArgumentException("The postview ResolutionSelector cannot select a valid size for the postview.");
                        }
                        c0900f2 = new C0900f((Size) arrayListE.get(0), iA);
                    } else {
                        c0900f2 = new C0900f((Size) Collections.max(list, new Q.d()), iA);
                    }
                }
            }
            c0900f = c0900f2;
        } else {
            c0900f = null;
        }
        if (d() != null) {
            try {
                Object objZ = d().p().z();
                if (objZ instanceof CameraCharacteristics) {
                    cameraCharacteristics = (CameraCharacteristics) objZ;
                }
            } catch (Exception e10) {
                Log.e("ImageCapture", "getCameraCharacteristics failed", e10);
            }
        }
        this.f13556y = new N.y(mVar, sizeF, cameraCharacteristics, this.f13582o, z10, c0900f);
        if (this.f13557z == null) {
            this.f13557z = this.f13575h.o().a(this.f13548B);
        }
        N.O o10 = this.f13557z;
        N.y yVar = this.f13556y;
        N.Q q10 = (N.Q) o10;
        q10.getClass();
        Q.q.a();
        q10.f4768c = yVar;
        yVar.getClass();
        Q.q.a();
        C0912s c0912s = yVar.f4833c;
        c0912s.getClass();
        Q.q.a();
        D0.f.g("The ImageReader is not initialized.", c0912s.f4814b != null);
        r0 r0Var = c0912s.f4814b;
        synchronized (r0Var.f13940a) {
            r0Var.f13945f = q10;
        }
        N.y yVar2 = this.f13556y;
        SessionConfig.b bVarD = SessionConfig.b.d(yVar2.f4831a, uVar.f());
        C0896b c0896b = yVar2.f4835e;
        O.T t11 = c0896b.f4824c;
        Objects.requireNonNull(t11);
        F f10 = F.f13462d;
        androidx.camera.core.impl.e.b bVarA = SessionConfig.f.a(t11);
        if (f10 == null) {
            throw new NullPointerException("Null dynamicRange");
        }
        bVarA.f13709e = f10;
        bVarD.f13655a.add(bVarA.a());
        if (c0896b.f4778h.size() > 1 && (t10 = c0896b.f4825d) != null) {
            androidx.camera.core.impl.e.b bVarA2 = SessionConfig.f.a(t10);
            if (f10 == null) {
                throw new NullPointerException("Null dynamicRange");
            }
            bVarA2.f13709e = f10;
            bVarD.f13655a.add(bVarA2.a());
        }
        O.T t12 = c0896b.f4826e;
        if (t12 != null) {
            bVarD.f13663i = SessionConfig.f.a(t12).a();
        }
        bVarD.f13662h = uVar.g();
        if (this.f13549r == 2 && !uVar.h()) {
            e().b(bVarD);
        }
        if (uVar.d() != null) {
            bVarD.a(uVar.d());
        }
        SessionConfig.c cVar2 = this.f13547A;
        if (cVar2 != null) {
            cVar2.b();
        }
        SessionConfig.c cVar3 = new SessionConfig.c(new T(this, 0));
        this.f13547A = cVar3;
        bVarD.f13660f = cVar3;
        return bVarD;
    }

    public final int M() {
        int iIntValue;
        synchronized (this.f13550s) {
            iIntValue = this.f13552u;
            if (iIntValue == -1) {
                iIntValue = ((Integer) ((androidx.camera.core.impl.m) this.f13575h).e(androidx.camera.core.impl.m.f13759R, 2)).intValue();
            }
        }
        return iIntValue;
    }

    public final void P() {
        synchronized (this.f13550s) {
            try {
                if (this.f13550s.get() != null) {
                    return;
                }
                e().f(M());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.camera.core.UseCase
    public final androidx.camera.core.impl.v<?> g(boolean z10, UseCaseConfigFactory useCaseConfigFactory) {
        f13546C.getClass();
        androidx.camera.core.impl.m mVar = c.f13560a;
        Config configA = useCaseConfigFactory.a(mVar.D(), this.f13549r);
        if (z10) {
            configA = Config.I(configA, mVar);
        }
        if (configA == null) {
            return null;
        }
        return new androidx.camera.core.impl.m(androidx.camera.core.impl.r.V(b.e(configA).f13559a));
    }

    @Override // androidx.camera.core.UseCase
    public final Set<Integer> l() {
        HashSet hashSet = new HashSet();
        hashSet.add(4);
        return hashSet;
    }

    @Override // androidx.camera.core.UseCase
    public final androidx.camera.core.impl.v.b<?, ?, ?> n(Config config) {
        return b.e(config);
    }

    @Override // androidx.camera.core.UseCase
    public final boolean o() {
        return true;
    }

    public final String toString() {
        return "ImageCapture:".concat(h());
    }

    @Override // androidx.camera.core.UseCase
    public final void v() {
        D0.f.f(d(), "Attached camera cannot be null");
        if (M() == 3) {
            CameraInternal cameraInternalD = d();
            if ((cameraInternalD != null ? cameraInternalD.a().s() : -1) != 0) {
                throw new IllegalArgumentException("Not a front camera despite setting FLASH_MODE_SCREEN in ImageCapture");
            }
        }
    }

    @Override // androidx.camera.core.UseCase
    public final void w() {
        h0.a("ImageCapture", "onCameraControlReady");
        P();
        e().j(this.f13554w);
    }

    @Override // androidx.camera.core.UseCase
    public final androidx.camera.core.impl.v<?> x(InterfaceC0969u interfaceC0969u, androidx.camera.core.impl.v.b<?, ?, ?> bVar) {
        boolean z10;
        HashSet<J.a> hashSet = this.f13574g;
        if (hashSet != null) {
            int i10 = 0;
            for (J.a aVar : hashSet) {
                if (aVar instanceof L.c) {
                    i10 = ((L.c) aVar).f4513b;
                }
            }
            bVar.b().s(androidx.camera.core.impl.m.f13762U, Integer.valueOf(i10));
        }
        if (interfaceC0969u.B().a(SoftwareJpegEncodingPreferredQuirk.class)) {
            Boolean bool = Boolean.FALSE;
            androidx.camera.core.impl.p pVarB = bVar.b();
            androidx.camera.core.impl.d dVar = androidx.camera.core.impl.m.f13764W;
            Boolean bool2 = Boolean.TRUE;
            if (bool.equals(pVarB.e(dVar, bool2))) {
                h0.f("ImageCapture", "Device quirk suggests software JPEG encoder, but it has been explicitly disabled.");
            } else {
                h0.d("ImageCapture", "Requesting software JPEG due to device quirk.");
                bVar.b().s(dVar, bool2);
            }
        }
        androidx.camera.core.impl.p pVarB2 = bVar.b();
        Boolean bool3 = Boolean.TRUE;
        androidx.camera.core.impl.d dVar2 = androidx.camera.core.impl.m.f13764W;
        Boolean bool4 = Boolean.FALSE;
        if (bool3.equals(pVarB2.e(dVar2, bool4))) {
            if (d() == null || d().h().F() == null) {
                z10 = true;
            } else {
                h0.f("ImageCapture", "Software JPEG cannot be used with Extensions.");
                z10 = false;
            }
            Integer num = (Integer) pVarB2.e(androidx.camera.core.impl.m.f13761T, null);
            if (num != null && num.intValue() != 256) {
                h0.f("ImageCapture", "Software JPEG cannot be used with non-JPEG output buffer format.");
                z10 = false;
            }
            if (!z10) {
                h0.f("ImageCapture", "Unable to support software JPEG. Disabling.");
                pVarB2.s(dVar2, bool4);
            }
        } else {
            z10 = false;
        }
        Integer num2 = (Integer) bVar.b().e(androidx.camera.core.impl.m.f13761T, null);
        if (num2 != null) {
            D0.f.a("Cannot set non-JPEG buffer format with Extensions enabled.", d() == null || d().h().F() == null || num2.intValue() == 256);
            bVar.b().s(androidx.camera.core.impl.n.f13770l, Integer.valueOf(z10 ? 35 : num2.intValue()));
        } else {
            androidx.camera.core.impl.p pVarB3 = bVar.b();
            androidx.camera.core.impl.d dVar3 = androidx.camera.core.impl.m.f13762U;
            if (Objects.equals(pVarB3.e(dVar3, null), 2)) {
                bVar.b().s(androidx.camera.core.impl.n.f13770l, 32);
            } else if (Objects.equals(bVar.b().e(dVar3, null), 3)) {
                bVar.b().s(androidx.camera.core.impl.n.f13770l, 32);
                bVar.b().s(androidx.camera.core.impl.n.f13771m, 256);
            } else if (Objects.equals(bVar.b().e(dVar3, null), 1)) {
                bVar.b().s(androidx.camera.core.impl.n.f13770l, 4101);
                bVar.b().s(androidx.camera.core.impl.n.f13772n, F.f13461c);
            } else if (z10) {
                bVar.b().s(androidx.camera.core.impl.n.f13770l, 35);
            } else {
                List list = (List) bVar.b().e(androidx.camera.core.impl.o.f13780v, null);
                if (list == null || N(256, list)) {
                    bVar.b().s(androidx.camera.core.impl.n.f13770l, 256);
                } else if (N(35, list)) {
                    bVar.b().s(androidx.camera.core.impl.n.f13770l, 35);
                }
            }
        }
        return bVar.c();
    }

    @Override // androidx.camera.core.UseCase
    public final void y(int i10) {
        int iM = m();
        if (!F(i10) || this.f13553v == null) {
            return;
        }
        this.f13553v = ImageUtil.b(Math.abs(Q.c.b(i10) - Q.c.b(iM)), this.f13553v);
    }
}
