package androidx.camera.camera2.impl;

import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Log;
import android.util.Size;
import android.view.Surface;
import androidx.camera.camera2.compat.quirk.RepeatingStreamConstraintForVideoRecordingQuirk;
import androidx.camera.core.UseCase;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.UseCaseConfigFactory;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.C2979o;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.camera.camera2.impl.z0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MeteringRepeating.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0002\n\u000bB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Landroidx/camera/camera2/impl/z0;", "Landroidx/camera/core/UseCase;", "Landroidx/camera/camera2/impl/q;", "cameraProperties", "Landroidx/camera/camera2/impl/z0$b;", "config", "Landroidx/camera/camera2/impl/g0;", "displayInfoManager", "<init>", "(Landroidx/camera/camera2/impl/q;Landroidx/camera/camera2/impl/z0$b;Landroidx/camera/camera2/impl/g0;)V", "b", "a", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1352z0 extends UseCase {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    public final InterfaceC1334q f12431r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NotNull
    public final C1315g0 f12432s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @NotNull
    public final Size f12433t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @NotNull
    public final Object f12434u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    public SessionConfig.c f12435v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    public O.T f12436w;

    /* JADX INFO: renamed from: androidx.camera.camera2.impl.z0$a */
    /* JADX INFO: compiled from: MeteringRepeating.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/camera/camera2/impl/z0$a;", "Landroidx/camera/core/impl/v$b;", "Landroidx/camera/camera2/impl/z0;", "Landroidx/camera/camera2/impl/z0$b;", "Landroidx/camera/camera2/impl/q;", "cameraProperties", "Landroidx/camera/camera2/impl/g0;", "displayInfoManager", "<init>", "(Landroidx/camera/camera2/impl/q;Landroidx/camera/camera2/impl/g0;)V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements androidx.camera.core.impl.v.b<C1352z0, b, a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final InterfaceC1334q f12437a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final C1315g0 f12438b;

        public a(@NotNull InterfaceC1334q cameraProperties, @NotNull C1315g0 displayInfoManager) {
            Intrinsics.checkNotNullParameter(cameraProperties, "cameraProperties");
            Intrinsics.checkNotNullParameter(displayInfoManager, "displayInfoManager");
            this.f12437a = cameraProperties;
            this.f12438b = displayInfoManager;
        }

        @Override // androidx.camera.core.G
        public final androidx.camera.core.impl.p b() {
            androidx.camera.core.impl.q qVarW = androidx.camera.core.impl.q.W();
            Intrinsics.checkNotNullExpressionValue(qVarW, "create(...)");
            return qVarW;
        }

        @Override // androidx.camera.core.impl.v.b
        public final androidx.camera.core.impl.v c() {
            return new b();
        }
    }

    /* JADX INFO: renamed from: androidx.camera.camera2.impl.z0$b */
    /* JADX INFO: compiled from: MeteringRepeating.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroidx/camera/camera2/impl/z0$b;", "Landroidx/camera/core/impl/v;", "Landroidx/camera/camera2/impl/z0;", "Landroidx/camera/core/impl/n;", "<init>", "()V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements androidx.camera.core.impl.v<C1352z0>, androidx.camera.core.impl.n {

        /* JADX INFO: renamed from: P, reason: collision with root package name */
        @NotNull
        public final androidx.camera.core.impl.q f12439P;

        public b() {
            androidx.camera.core.impl.q qVarW = androidx.camera.core.impl.q.W();
            qVarW.s(androidx.camera.core.impl.v.f13836A, x.n.c.f37262a);
            qVarW.s(S.o.f6715b, "MeteringRepeating");
            qVarW.s(androidx.camera.core.impl.v.f13845J, UseCaseConfigFactory.CaptureType.METERING_REPEATING);
            Intrinsics.checkNotNullExpressionValue(qVarW, "apply(...)");
            this.f12439P = qVarW;
        }

        @Override // androidx.camera.core.impl.v
        @NotNull
        public final UseCaseConfigFactory.CaptureType D() {
            return UseCaseConfigFactory.CaptureType.METERING_REPEATING;
        }

        @Override // androidx.camera.core.impl.t
        /* JADX INFO: renamed from: l */
        public final Config getF1124P() {
            return this.f12439P;
        }

        @Override // androidx.camera.core.impl.n
        public final int m() {
            return 34;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:42:0x00e5  */
    public C1352z0(@NotNull InterfaceC1334q cameraProperties, @NotNull b config, @NotNull C1315g0 displayInfoManager) {
        Size[] outputSizes;
        Size[] sizeArr;
        super(config);
        Intrinsics.checkNotNullParameter(cameraProperties, "cameraProperties");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(displayInfoManager, "displayInfoManager");
        this.f12431r = cameraProperties;
        this.f12432s = displayInfoManager;
        Size size = B0.f11704a;
        Intrinsics.checkNotNullParameter(cameraProperties, "cameraProperties");
        Intrinsics.checkNotNullParameter(displayInfoManager, "displayInfoManager");
        androidx.camera.camera2.pipe.g f12302c = cameraProperties.getF12302c();
        CameraCharacteristics.Key SCALER_STREAM_CONFIGURATION_MAP = CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP;
        Intrinsics.checkNotNullExpressionValue(SCALER_STREAM_CONFIGURATION_MAP, "SCALER_STREAM_CONFIGURATION_MAP");
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) f12302c.l0(SCALER_STREAM_CONFIGURATION_MAP);
        Size size2 = null;
        if (streamConfigurationMap == null) {
            String str = C1306c.f12063a;
            if (androidx.camera.core.h0.e(6, "CXCP")) {
                Log.e(C1306c.f12063a, "Can not retrieve SCALER_STREAM_CONFIGURATION_MAP.");
            }
            outputSizes = null;
        } else {
            outputSizes = streamConfigurationMap.getOutputSizes(34);
        }
        Size size3 = B0.f11704a;
        if (outputSizes != null && outputSizes.length != 0) {
            Size size4 = A.E.f6a;
            Intrinsics.checkNotNullParameter(outputSizes, "<this>");
            p396z.c.f38130a.getClass();
            if (((RepeatingStreamConstraintForVideoRecordingQuirk) p396z.c.a(RepeatingStreamConstraintForVideoRecordingQuirk.class)) == null) {
                sizeArr = outputSizes;
            } else {
                ArrayList arrayList = new ArrayList();
                for (Size size5 : outputSizes) {
                    if (A.E.f7b.compare(size5, A.E.f6a) >= 0) {
                        arrayList.add(size5);
                    }
                }
                sizeArr = (Size[]) arrayList.toArray(new Size[0]);
            }
            if (sizeArr.length == 0) {
                String str2 = C1306c.f12063a;
                if (androidx.camera.core.h0.e(5, "CXCP")) {
                    Log.w(C1306c.f12063a, "No supported output size list, fallback to current list");
                }
            } else {
                outputSizes = sizeArr;
            }
            if (outputSizes.length > 1) {
                p174kotlin.collections.l.k(outputSizes, new A0());
            }
            Size sizeC = displayInfoManager.c();
            long jMin = Math.min(307200L, ((long) sizeC.getWidth()) * ((long) sizeC.getHeight()));
            int length = outputSizes.length;
            int i10 = 0;
            while (true) {
                if (i10 < length) {
                    Size size6 = outputSizes[i10];
                    long width = ((long) size6.getWidth()) * ((long) size6.getHeight());
                    if (width == jMin) {
                        size3 = size6;
                    } else if (width <= jMin) {
                        i10++;
                        size2 = size6;
                    } else if (size2 != null) {
                        size3 = size2;
                    }
                }
                if (size2 == null) {
                    size3 = outputSizes[0];
                } else {
                    size3 = size2;
                }
            }
        }
        this.f12433t = size3;
        this.f12434u = new Object();
    }

    @Override // androidx.camera.core.UseCase
    @NotNull
    public final androidx.camera.core.impl.u C(@NotNull androidx.camera.core.impl.u primaryStreamSpec, @Nullable androidx.camera.core.impl.u uVar) {
        Intrinsics.checkNotNullParameter(primaryStreamSpec, "primaryStreamSpec");
        Size size = this.f12433t;
        I(C2979o.c(L(size).c()));
        androidx.camera.core.impl.f.b bVarI = primaryStreamSpec.i();
        bVarI.f13717a = size;
        androidx.camera.core.impl.f fVarA = bVarI.a();
        Intrinsics.checkNotNullExpressionValue(fVarA, "build(...)");
        return fVarA;
    }

    @Override // androidx.camera.core.UseCase
    public final void D() {
        SessionConfig.c cVar = this.f12435v;
        if (cVar != null) {
            cVar.b();
        }
        this.f12435v = null;
        synchronized (this.f12434u) {
            try {
                O.T t10 = this.f12436w;
                if (t10 != null) {
                    t10.a();
                }
                this.f12436w = null;
                Unit unit = Unit.f31176a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final O.T K(Size size) {
        SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(size.getWidth(), size.getHeight());
        Surface surface = new Surface(surfaceTexture);
        O.T t10 = this.f12436w;
        if (t10 != null) {
            t10.a();
        }
        O.T t11 = new O.T(surface, size, this.f13575h.m());
        this.f12436w = t11;
        R.g.d(t11.f5298e).c(new A3.d(21, surface, surfaceTexture), androidx.camera.core.impl.utils.executor.a.a());
        return t11;
    }

    public final SessionConfig.b L(final Size size) {
        O.T tK;
        synchronized (this.f12434u) {
            tK = K(size);
        }
        SessionConfig.c cVar = this.f12435v;
        if (cVar != null) {
            cVar.b();
        }
        SessionConfig.c cVar2 = new SessionConfig.c(new SessionConfig.d() { // from class: androidx.camera.camera2.impl.y0
            @Override // androidx.camera.core.impl.SessionConfig.d
            public final void a(SessionConfig sessionConfig, SessionConfig.SessionError sessionError) {
                Intrinsics.checkNotNullParameter(sessionConfig, "<unused var>");
                Intrinsics.checkNotNullParameter(sessionError, "<unused var>");
                C1352z0 c1352z0 = this.f12425a;
                c1352z0.I(C2979o.c(c1352z0.L(size).c()));
                c1352z0.t();
            }
        });
        this.f12435v = cVar2;
        SessionConfig.b bVarD = SessionConfig.b.d(new b(), size);
        Intrinsics.checkNotNullExpressionValue(bVarD, "createFrom(...)");
        bVarD.f13656b.f13744c = 1;
        bVarD.b(tK, androidx.camera.core.F.f13462d, -1);
        bVarD.f13660f = cVar2;
        return bVarD;
    }

    @Override // androidx.camera.core.UseCase
    public final androidx.camera.core.impl.v g(boolean z10, UseCaseConfigFactory factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        new a(this.f12431r, this.f12432s);
        return new b();
    }

    @Override // androidx.camera.core.UseCase
    public final androidx.camera.core.impl.v.b n(Config config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return new a(this.f12431r, this.f12432s);
    }
}
