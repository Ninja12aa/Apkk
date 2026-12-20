package p364x;

import A.C0521f;
import N.RunnableC0910p;
import N.RunnableC0911q;
import O.K;
import O.T;
import V.d;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.InputConfiguration;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Log;
import android.util.Size;
import android.view.Surface;
import androidx.camera.camera2.compat.quirk.ZslDisablerQuirk;
import androidx.camera.camera2.impl.C1306c;
import androidx.camera.camera2.impl.InterfaceC1334q;
import androidx.camera.camera2.pipe.g;
import androidx.camera.core.F;
import androidx.camera.core.InterfaceC1414b0;
import androidx.camera.core.h0;
import androidx.camera.core.i0;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.r0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.SynchronizedLazyImpl;
import kotlin.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.C2978n;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.i;
import p396z.c;

/* JADX INFO: compiled from: ZslControl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0006B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lx/G;", "Lx/F;", "Landroidx/camera/camera2/impl/q;", "cameraProperties", "<init>", "(Landroidx/camera/camera2/impl/q;)V", "a", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class G implements F {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f37147j = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final InterfaceC1334q f37148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final g f37149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f37150c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final d f37151d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f37152e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f37153f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f37154g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public r0 f37155h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public T f37156i;

    /* JADX INFO: compiled from: ZslControl.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lx/G$a;", "", "<init>", "()V", "", "FORMAT", "I", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
    }

    public G(@NotNull InterfaceC1334q cameraProperties) {
        Intrinsics.checkNotNullParameter(cameraProperties, "cameraProperties");
        this.f37148a = cameraProperties;
        this.f37149b = cameraProperties.getF12302c();
        this.f37150c = m.b(new C0521f(this, 16));
        this.f37151d = new d(3, new i(16));
        c.f38130a.getClass();
        this.f37154g = c.a(ZslDisablerQuirk.class) != null;
    }

    @Override // p364x.F
    public final void a() throws Exception {
        j();
    }

    @Override // p364x.F
    public final void b(@NotNull SessionConfig.b sessionConfigBuilder) throws Exception {
        Intrinsics.checkNotNullParameter(sessionConfigBuilder, "sessionConfigBuilder");
        j();
        boolean z10 = this.f37152e;
        androidx.camera.core.impl.i.a aVar = sessionConfigBuilder.f13656b;
        if (z10) {
            aVar.f13744c = 1;
            return;
        }
        if (this.f37154g) {
            aVar.f13744c = 1;
            return;
        }
        g.f13131T2.getClass();
        g gVar = this.f37149b;
        Intrinsics.checkNotNullParameter(gVar, "<this>");
        Intrinsics.checkNotNullParameter(gVar, "<this>");
        CameraCharacteristics.Key REQUEST_AVAILABLE_CAPABILITIES = CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES;
        Intrinsics.checkNotNullExpressionValue(REQUEST_AVAILABLE_CAPABILITIES, "REQUEST_AVAILABLE_CAPABILITIES");
        int[] iArr = (int[]) gVar.l0(REQUEST_AVAILABLE_CAPABILITIES);
        if (iArr == null) {
            iArr = g.a.f13133b;
        }
        if (!C2978n.o(iArr, 4)) {
            String str = C1306c.f12063a;
            if (h0.e(4, "CXCP")) {
                Log.i(C1306c.f12063a, "ZslControlImpl: Private reprocessing isn't supported");
            }
            aVar.f13744c = 1;
            return;
        }
        SynchronizedLazyImpl synchronizedLazyImpl = this.f37150c;
        Size[] inputSizes = ((StreamConfigurationMap) synchronizedLazyImpl.getValue()).getInputSizes(34);
        Intrinsics.checkNotNullExpressionValue(inputSizes, "getInputSizes(...)");
        Iterator it = C2978n.H(inputSizes).iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            Size size = (Size) next;
            Intrinsics.c(size);
            Intrinsics.checkNotNullParameter(size, "<this>");
            int height = size.getHeight() * size.getWidth();
            do {
                Object next2 = it.next();
                Size size2 = (Size) next2;
                Intrinsics.c(size2);
                Intrinsics.checkNotNullParameter(size2, "<this>");
                int height2 = size2.getHeight() * size2.getWidth();
                if (height < height2) {
                    next = next2;
                    height = height2;
                }
            } while (it.hasNext());
        }
        Size size3 = (Size) next;
        if (size3 == null) {
            String str2 = C1306c.f12063a;
            if (h0.e(5, "CXCP")) {
                Log.w(C1306c.f12063a, "ZslControlImpl: Unable to find a supported size for ZSL");
                return;
            }
            return;
        }
        String str3 = C1306c.f12063a;
        if (h0.e(3, "CXCP")) {
            Log.d(C1306c.f12063a, "ZslControlImpl: Selected ZSL size: " + size3);
        }
        int[] validOutputFormatsForInput = ((StreamConfigurationMap) synchronizedLazyImpl.getValue()).getValidOutputFormatsForInput(34);
        Intrinsics.checkNotNullExpressionValue(validOutputFormatsForInput, "getValidOutputFormatsForInput(...)");
        if (!C2978n.o(validOutputFormatsForInput, 256)) {
            if (h0.e(5, "CXCP")) {
                Log.w(C1306c.f12063a, "ZslControlImpl: JPEG isn't valid output for ZSL format");
                return;
            }
            return;
        }
        i0 i0Var = new i0(size3.getWidth(), size3.getHeight(), 34, 9);
        i0.a aVar2 = i0Var.f13632b;
        Intrinsics.checkNotNullExpressionValue(aVar2, "getCameraCaptureCallback(...)");
        r0 r0Var = new r0(i0Var);
        i0Var.e(new I9.a(this, 25), androidx.camera.core.impl.utils.executor.a.c());
        Surface surface = r0Var.getSurface();
        if (surface == null) {
            throw new IllegalStateException("Required value was null.");
        }
        T t10 = new T(surface, new Size(r0Var.getWidth(), r0Var.getHeight()), 34);
        R.g.d(t10.f5298e).c(new RunnableC0910p(r0Var, 1), androidx.camera.core.impl.utils.executor.a.d());
        sessionConfigBuilder.b(t10, F.f13462d, -1);
        aVar.b(aVar2);
        ArrayList arrayList = sessionConfigBuilder.f13659e;
        if (!arrayList.contains(aVar2)) {
            arrayList.add(aVar2);
        }
        sessionConfigBuilder.f13661g = new InputConfiguration(r0Var.getWidth(), r0Var.getHeight(), r0Var.c());
        this.f37155h = r0Var;
        this.f37156i = t10;
    }

    @Override // p364x.F
    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getF37152e() {
        return this.f37152e;
    }

    @Override // p364x.F
    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getF37153f() {
        return this.f37153f;
    }

    @Override // p364x.F
    public final void e(boolean z10) {
        this.f37153f = z10;
    }

    @Override // p364x.F
    public final boolean f(@NotNull K surface, @NotNull SessionConfig sessionConfig) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        Intrinsics.checkNotNullParameter(sessionConfig, "sessionConfig");
        InputConfiguration inputConfiguration = sessionConfig.f13654i;
        if (inputConfiguration != null) {
            if (surface.f5302i == inputConfiguration.getFormat()) {
                Size size = surface.f5301h;
                if (size.getWidth() == inputConfiguration.getWidth() && size.getHeight() == inputConfiguration.getHeight()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p364x.F
    public final void g(boolean z10) throws Exception {
        if (this.f37152e != z10 && z10) {
            i();
        }
        this.f37152e = z10;
    }

    @Override // p364x.F
    @Nullable
    public final InterfaceC1414b0 h() {
        try {
            return this.f37151d.a();
        } catch (NoSuchElementException unused) {
            String str = C1306c.f12063a;
            if (h0.e(5, "CXCP")) {
                Log.w(C1306c.f12063a, "ZslControlImpl#dequeueImageFromBuffer: No such element");
            }
            return null;
        }
    }

    public final void i() throws Exception {
        boolean zIsEmpty;
        d dVar = this.f37151d;
        while (true) {
            synchronized (dVar.f8408c) {
                zIsEmpty = dVar.f8407b.isEmpty();
            }
            if (zIsEmpty) {
                return;
            } else {
                dVar.a().close();
            }
        }
    }

    public final void j() throws Exception {
        T t10 = this.f37156i;
        if (t10 != null) {
            r0 r0Var = this.f37155h;
            if (r0Var != null) {
                R.g.d(t10.f5298e).c(new RunnableC0911q(r0Var, 1), androidx.camera.core.impl.utils.executor.a.d());
                r0Var.d();
                this.f37155h = null;
            }
            t10.a();
            this.f37156i = null;
        }
        i();
    }
}
