package p364x;

import A.B;
import D.f;
import O.AbstractC0961l;
import O.K;
import android.app.Application;
import android.content.Context;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.util.Log;
import android.util.Rational;
import android.util.Size;
import androidx.camera.camera2.compat.quirk.ImageCapturePixelHDRPlusQuirk;
import androidx.camera.camera2.compat.quirk.PreviewPixelHDRnetQuirk;
import androidx.camera.camera2.compat.quirk.PreviewUnderExposureQuirk;
import androidx.camera.camera2.impl.C1302a;
import androidx.camera.camera2.impl.C1306c;
import androidx.camera.camera2.impl.C1315g0;
import androidx.camera.core.h0;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.impl.i;
import androidx.camera.core.impl.m;
import androidx.camera.core.impl.o;
import androidx.camera.core.impl.q;
import androidx.camera.core.impl.r;
import androidx.camera.core.impl.s;
import androidx.camera.core.impl.v;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CameraUseCaseAdapter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\n"}, d2 = {"Lx/n;", "Landroidx/camera/core/impl/UseCaseConfigFactory;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "b", "d", "c", "a", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class n implements UseCaseConfigFactory {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final C1315g0 f37257b;

    /* JADX INFO: compiled from: CameraUseCaseAdapter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0006B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lx/n$a;", "LO/l;", "Landroid/hardware/camera2/CameraCaptureSession$CaptureCallback;", "captureCallback", "<init>", "(Landroid/hardware/camera2/CameraCaptureSession$CaptureCallback;)V", "a", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends AbstractC0961l {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final C0489a f37258b = new C0489a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final CameraCaptureSession.CaptureCallback f37259a;

        /* JADX INFO: renamed from: x.n$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CameraUseCaseAdapter.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lx/n$a$a;", "", "<init>", "()V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class C0489a {
            private C0489a() {
            }

            public /* synthetic */ C0489a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        private a(CameraCaptureSession.CaptureCallback captureCallback) {
            this.f37259a = captureCallback;
        }

        public /* synthetic */ a(CameraCaptureSession.CaptureCallback captureCallback, DefaultConstructorMarker defaultConstructorMarker) {
            this(captureCallback);
        }
    }

    /* JADX INFO: compiled from: CameraUseCaseAdapter.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lx/n$b;", "Landroidx/camera/core/impl/i$b;", "<init>", "()V", "a", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static class b implements i.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final a f37260a = new a(null);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final b f37261b = new b();

        /* JADX INFO: compiled from: CameraUseCaseAdapter.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lx/n$b$a;", "", "<init>", "()V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        @Override // androidx.camera.core.impl.i.b
        public void a(@NotNull m config, @NotNull i.a builder) {
            int i10;
            Map<String, Object> map;
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(builder, "builder");
            DefaultConstructorMarker defaultConstructorMarker = null;
            i iVar = (i) config.e(v.f13852z, null);
            Config config2 = r.f13785R;
            Intrinsics.checkNotNullExpressionValue(config2, "emptyBundle(...)");
            androidx.camera.core.impl.d dVar = i.f13732h;
            i iVarD = new i.a().d();
            if (iVar != null) {
                builder.a(iVar.f13739e);
                config2 = iVar.f13736b;
                Intrinsics.checkNotNullExpressionValue(config2, "getImplementationOptions(...)");
                builder.f13747f = iVar.f13740f;
                Map<String, Object> map2 = builder.f13748g.f5405a;
                if (map2 != null && (map = iVar.f13741g.f5405a) != null) {
                    map2.putAll(map);
                }
                List listUnmodifiableList = Collections.unmodifiableList(iVar.f13735a);
                Intrinsics.checkNotNullExpressionValue(listUnmodifiableList, "getSurfaces(...)");
                Iterator it = listUnmodifiableList.iterator();
                while (it.hasNext()) {
                    builder.f13742a.add((K) it.next());
                }
                i10 = iVar.f13737c;
            } else {
                i10 = iVarD.f13737c;
            }
            builder.f13743b = q.X(config2);
            C1302a c1302a = new C1302a(config);
            Integer numValueOf = Integer.valueOf(i10);
            androidx.camera.core.impl.d dVar2 = C1302a.f12027Q;
            Config config3 = c1302a.f1124P;
            Object objE = config3.e(dVar2, numValueOf);
            Intrinsics.c(objE);
            builder.f13744c = ((Number) objE).intValue();
            CameraCaptureSession.CaptureCallback captureCallback = (CameraCaptureSession.CaptureCallback) config3.e(C1302a.f12030T, null);
            if (captureCallback != null) {
                a.f37258b.getClass();
                Intrinsics.checkNotNullParameter(captureCallback, "captureCallback");
                builder.b(new a(captureCallback, defaultConstructorMarker));
            }
            f.a.f1125b.getClass();
            r rVarV = r.V(f.a.C0014a.a(config3).f1126a);
            Intrinsics.checkNotNullExpressionValue(rVarV, "from(...)");
            builder.c(new f(rVarV));
        }
    }

    /* JADX INFO: compiled from: CameraUseCaseAdapter.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lx/n$c;", "Landroidx/camera/core/impl/SessionConfig$e;", "<init>", "()V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements SessionConfig.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final c f37262a = new c();

        private c() {
        }

        @Override // androidx.camera.core.impl.SessionConfig.e
        public final void a(@NotNull Size resolution, @NotNull v<?> config, @NotNull SessionConfig.b builder) {
            Intrinsics.checkNotNullParameter(resolution, "resolution");
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(builder, "builder");
            SessionConfig sessionConfigQ = config.q();
            Config config2 = r.f13785R;
            Intrinsics.checkNotNullExpressionValue(config2, "emptyBundle(...)");
            int i10 = SessionConfig.a().f13652g.f13737c;
            ArrayList arrayList = builder.f13658d;
            ArrayList arrayList2 = builder.f13657c;
            i.a aVar = builder.f13656b;
            if (sessionConfigQ != null) {
                i iVar = sessionConfigQ.f13652g;
                i10 = iVar.f13737c;
                for (CameraDevice.StateCallback stateCallback : sessionConfigQ.f13648c) {
                    if (!arrayList2.contains(stateCallback)) {
                        arrayList2.add(stateCallback);
                    }
                }
                for (CameraCaptureSession.StateCallback stateCallback2 : sessionConfigQ.f13649d) {
                    if (!arrayList.contains(stateCallback2)) {
                        arrayList.add(stateCallback2);
                    }
                }
                aVar.a(iVar.f13739e);
                config2 = iVar.f13736b;
                Intrinsics.checkNotNullExpressionValue(config2, "getImplementationOptions(...)");
            }
            aVar.getClass();
            aVar.f13743b = q.X(config2);
            if (config instanceof s) {
                Rational rational = B.f4a;
                Intrinsics.checkNotNullParameter(builder, "<this>");
                Intrinsics.checkNotNullParameter(resolution, "resolution");
                p396z.c.f38130a.getClass();
                if (((PreviewPixelHDRnetQuirk) p396z.c.a(PreviewPixelHDRnetQuirk.class)) != null) {
                    if (!Intrinsics.a(B.f4a, new Rational(resolution.getWidth(), resolution.getHeight()))) {
                        C1302a.C0161a c0161a = new C1302a.C0161a();
                        CaptureRequest.Key TONEMAP_MODE = CaptureRequest.TONEMAP_MODE;
                        Intrinsics.checkNotNullExpressionValue(TONEMAP_MODE, "TONEMAP_MODE");
                        c0161a.e(TONEMAP_MODE, 2);
                        aVar.c(c0161a.a());
                    }
                }
            }
            C1302a c1302a = new C1302a(config);
            Integer numValueOf = Integer.valueOf(i10);
            androidx.camera.core.impl.d dVar = C1302a.f12027Q;
            Config config3 = c1302a.f1124P;
            Object objE = config3.e(dVar, numValueOf);
            Intrinsics.c(objE);
            aVar.f13744c = ((Number) objE).intValue();
            DefaultConstructorMarker defaultConstructorMarker = null;
            CameraDevice.StateCallback stateCallback3 = (CameraDevice.StateCallback) config3.e(C1302a.f12028R, null);
            if (stateCallback3 != null && !arrayList2.contains(stateCallback3)) {
                arrayList2.add(stateCallback3);
            }
            CameraCaptureSession.StateCallback stateCallback4 = (CameraCaptureSession.StateCallback) config3.e(C1302a.f12029S, null);
            if (stateCallback4 != null && !arrayList.contains(stateCallback4)) {
                arrayList.add(stateCallback4);
            }
            CameraCaptureSession.CaptureCallback captureCallback = (CameraCaptureSession.CaptureCallback) config3.e(C1302a.f12030T, null);
            if (captureCallback != null) {
                a.f37258b.getClass();
                Intrinsics.checkNotNullParameter(captureCallback, "captureCallback");
                a aVar2 = new a(captureCallback, defaultConstructorMarker);
                aVar.b(aVar2);
                ArrayList arrayList3 = builder.f13659e;
                if (!arrayList3.contains(aVar2)) {
                    arrayList3.add(aVar2);
                }
            }
            int iN = config.N();
            if (iN != 0) {
                aVar.getClass();
                if (iN != 0) {
                    aVar.f13743b.s(v.f13846K, Integer.valueOf(iN));
                }
            }
            int iE = config.E();
            if (iE != 0) {
                aVar.getClass();
                if (iE != 0) {
                    aVar.f13743b.s(v.f13847L, Integer.valueOf(iE));
                }
            }
            q qVarW = q.W();
            androidx.camera.core.impl.d dVar2 = C1302a.f12033W;
            String str = (String) config3.e(dVar2, null);
            if (str != null) {
                qVarW.s(dVar2, str);
            }
            androidx.camera.core.impl.d dVar3 = C1302a.f12031U;
            Long l9 = (Long) config3.e(dVar3, null);
            if (l9 != null) {
                qVarW.s(dVar3, Long.valueOf(l9.longValue()));
            }
            Intrinsics.checkNotNullExpressionValue(qVarW, "apply(...)");
            aVar.c(qVarW);
            f.a.f1125b.getClass();
            r rVarV = r.V(f.a.C0014a.a(config3).f1126a);
            Intrinsics.checkNotNullExpressionValue(rVarV, "from(...)");
            aVar.c(new f(rVarV));
        }
    }

    /* JADX INFO: compiled from: CameraUseCaseAdapter.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lx/n$d;", "Lx/n$b;", "<init>", "()V", "a", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d extends b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final a f37263c = new a(null);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public static final d f37264d = new d();

        /* JADX INFO: compiled from: CameraUseCaseAdapter.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lx/n$d$a;", "", "<init>", "()V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        @Override // x.n.b, androidx.camera.core.impl.i.b
        public final void a(@NotNull m imageCaptureConfig, @NotNull i.a builder) {
            Intrinsics.checkNotNullParameter(imageCaptureConfig, "config");
            Intrinsics.checkNotNullParameter(builder, "builder");
            super.a(imageCaptureConfig, builder);
            if (imageCaptureConfig == null) {
                throw new IllegalArgumentException("config is not ImageCaptureConfig");
            }
            C1302a.C0161a c0161a = new C1302a.C0161a();
            Intrinsics.checkNotNullParameter(c0161a, "<this>");
            Intrinsics.checkNotNullParameter(imageCaptureConfig, "imageCaptureConfig");
            p396z.c.f38130a.getClass();
            if (((ImageCapturePixelHDRPlusQuirk) p396z.c.a(ImageCapturePixelHDRPlusQuirk.class)) != null) {
                androidx.camera.core.impl.d dVar = m.f13758Q;
                if (imageCaptureConfig.b(dVar)) {
                    int iIntValue = ((Integer) imageCaptureConfig.a(dVar)).intValue();
                    if (iIntValue == 0) {
                        CaptureRequest.Key CONTROL_ENABLE_ZSL = CaptureRequest.CONTROL_ENABLE_ZSL;
                        Intrinsics.checkNotNullExpressionValue(CONTROL_ENABLE_ZSL, "CONTROL_ENABLE_ZSL");
                        c0161a.e(CONTROL_ENABLE_ZSL, Boolean.TRUE);
                    } else if (iIntValue == 1) {
                        CaptureRequest.Key CONTROL_ENABLE_ZSL2 = CaptureRequest.CONTROL_ENABLE_ZSL;
                        Intrinsics.checkNotNullExpressionValue(CONTROL_ENABLE_ZSL2, "CONTROL_ENABLE_ZSL");
                        c0161a.e(CONTROL_ENABLE_ZSL2, Boolean.FALSE);
                    }
                }
            }
            builder.c(c0161a.a());
        }
    }

    /* JADX INFO: compiled from: CameraUseCaseAdapter.kt */
    public static final /* synthetic */ class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f37265a;

        static {
            int[] iArr = new int[UseCaseConfigFactory.CaptureType.values().length];
            try {
                iArr[UseCaseConfigFactory.CaptureType.IMAGE_CAPTURE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[UseCaseConfigFactory.CaptureType.PREVIEW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[UseCaseConfigFactory.CaptureType.STREAM_SHARING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[UseCaseConfigFactory.CaptureType.METERING_REPEATING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[UseCaseConfigFactory.CaptureType.IMAGE_ANALYSIS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[UseCaseConfigFactory.CaptureType.VIDEO_CAPTURE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f37265a = iArr;
        }
    }

    public n(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f37257b = C1315g0.f12178g.a(context);
        if (context instanceof Application) {
            String str = C1306c.f12063a;
            if (h0.e(4, "CXCP")) {
                Log.i(C1306c.f12063a, "The provided context (" + context + ") is application scoped and will be used to infer the default display for computing the default preview size, orientation, and default aspect ratio for UseCase outputs.");
            }
        }
        String str2 = C1306c.f12063a;
        if (h0.e(3, "CXCP")) {
            Log.d(C1306c.f12063a, "Created UseCaseConfigurationMap");
        }
    }

    @Override // androidx.camera.core.impl.UseCaseConfigFactory
    @NotNull
    public final Config a(@NotNull UseCaseConfigFactory.CaptureType captureType, int i10) {
        Object obj;
        Intrinsics.checkNotNullParameter(captureType, "captureType");
        String str = C1306c.f12063a;
        if (h0.e(3, "CXCP")) {
            Log.d(C1306c.f12063a, "Creating config for " + captureType);
        }
        q qVarW = q.W();
        Intrinsics.checkNotNullExpressionValue(qVarW, "create(...)");
        SessionConfig.b bVar = new SessionConfig.b();
        int[] iArr = e.f37265a;
        int i11 = iArr[captureType.ordinal()];
        i.a aVar = bVar.f13656b;
        switch (i11) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                aVar.f13744c = 1;
                break;
            case 6:
                p396z.c.f38130a.getClass();
                aVar.f13744c = p396z.c.a(PreviewUnderExposureQuirk.class) != null ? 1 : 3;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        qVarW.s(v.f13851y, bVar.c());
        i.a aVar2 = new i.a();
        switch (iArr[captureType.ordinal()]) {
            case 1:
                aVar2.f13744c = i10 == 2 ? 5 : 2;
                break;
            case 2:
            case 3:
            case 4:
            case 5:
                aVar2.f13744c = 1;
                break;
            case 6:
                p396z.c.f38130a.getClass();
                aVar2.f13744c = p396z.c.a(PreviewUnderExposureQuirk.class) != null ? 1 : 3;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        qVarW.s(v.f13852z, aVar2.d());
        androidx.camera.core.impl.d dVar = v.f13837B;
        if (captureType == UseCaseConfigFactory.CaptureType.IMAGE_CAPTURE) {
            d.f37263c.getClass();
            obj = d.f37264d;
        } else {
            b.f37260a.getClass();
            obj = b.f37261b;
        }
        qVarW.s(dVar, obj);
        qVarW.s(v.f13836A, c.f37262a);
        UseCaseConfigFactory.CaptureType captureType2 = UseCaseConfigFactory.CaptureType.PREVIEW;
        C1315g0 c1315g0 = this.f37257b;
        if (captureType == captureType2) {
            qVarW.s(o.f13779u, c1315g0.c());
        }
        androidx.camera.core.impl.d dVar2 = o.f13774p;
        C1315g0.a aVar3 = C1315g0.f12178g;
        qVarW.s(dVar2, Integer.valueOf(c1315g0.b(true).getRotation()));
        r rVarV = r.V(qVarW);
        Intrinsics.checkNotNullExpressionValue(rVarV, "from(...)");
        return rVarV;
    }
}
