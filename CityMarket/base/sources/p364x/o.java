package p364x;

import A.G;
import B.y;
import E.E;
import E.N;
import E.Q;
import E.x;
import O.AbstractC0961l;
import O.InterfaceC0963n;
import O.K;
import S.c;
import android.hardware.camera2.CaptureRequest;
import android.media.Image;
import androidx.camera.camera2.impl.C1302a;
import androidx.camera.camera2.impl.C1304b;
import androidx.camera.camera2.impl.C1322k;
import androidx.camera.camera2.impl.InterfaceC1334q;
import androidx.camera.camera2.impl.O0;
import androidx.camera.camera2.impl.m1;
import androidx.camera.camera2.pipe.g;
import androidx.camera.camera2.pipe.t;
import androidx.camera.core.InterfaceC1414b0;
import androidx.camera.core.W;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.d;
import androidx.camera.core.impl.i;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import org.jetbrains.annotations.NotNull;
import p013ad.b;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.H;
import p174kotlin.collections.I;
import p174kotlin.collections.q;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.J;

/* JADX INFO: compiled from: CaptureConfigAdapter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000eB1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lx/o;", "", "Landroidx/camera/camera2/impl/q;", "cameraProperties", "LB/y;", "useCaseGraphContext", "Lx/F;", "zslControl", "Landroidx/camera/camera2/impl/m1;", "threads", "LA/G;", "templateParamsOverride", "<init>", "(Landroidx/camera/camera2/impl/q;LB/y;Lx/F;Landroidx/camera/camera2/impl/m1;LA/G;)V", "a", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class o {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final a f37266f = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final y f37267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final F f37268b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final m1 f37269c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final G f37270d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f37271e;

    /* JADX INFO: compiled from: CaptureConfigAdapter.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lx/o$a;", "", "<init>", "()V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static int a(@NotNull i getStillCaptureTemplate, int i10, boolean z10) {
            int i11;
            Intrinsics.checkNotNullParameter(getStillCaptureTemplate, "$this$getStillCaptureTemplate");
            if (!(i10 == 3) || z10) {
                int i12 = getStillCaptureTemplate.f13737c;
                i11 = (i12 == -1 || i12 == 5) ? 2 : -1;
            } else {
                i11 = 4;
            }
            return i11 != -1 ? i11 : getStillCaptureTemplate.f13737c;
        }
    }

    public o(@NotNull InterfaceC1334q cameraProperties, @NotNull y useCaseGraphContext, @NotNull F zslControl, @NotNull m1 threads, @NotNull G templateParamsOverride) {
        Intrinsics.checkNotNullParameter(cameraProperties, "cameraProperties");
        Intrinsics.checkNotNullParameter(useCaseGraphContext, "useCaseGraphContext");
        Intrinsics.checkNotNullParameter(zslControl, "zslControl");
        Intrinsics.checkNotNullParameter(threads, "threads");
        Intrinsics.checkNotNullParameter(templateParamsOverride, "templateParamsOverride");
        this.f37267a = useCaseGraphContext;
        this.f37268b = zslControl;
        this.f37269c = threads;
        this.f37270d = templateParamsOverride;
        g.a aVar = g.f13131T2;
        g f12302c = cameraProperties.getF12302c();
        aVar.getClass();
        this.f37271e = g.a.c(f12302c);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0176  */
    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final t a(@NotNull i captureConfig, int i10, @NotNull Config sessionConfigOptions, @NotNull List<? extends t.a> additionalListeners) {
        E e10;
        InterfaceC1414b0 interfaceC1414b0H;
        p pVar;
        Intrinsics.checkNotNullParameter(captureConfig, "captureConfig");
        Intrinsics.checkNotNullParameter(sessionConfigOptions, "sessionConfigOptions");
        Intrinsics.checkNotNullParameter(additionalListeners, "additionalListeners");
        List listUnmodifiableList = Collections.unmodifiableList(captureConfig.f13735a);
        Intrinsics.checkNotNullExpressionValue(listUnmodifiableList, "getSurfaces(...)");
        if (listUnmodifiableList.isEmpty()) {
            throw new IllegalStateException(("Attempted to issue a capture without surfaces using " + captureConfig).toString());
        }
        List<K> list = listUnmodifiableList;
        ArrayList arrayList = new ArrayList(q.m(list, 10));
        for (K k10 : list) {
            Object obj = ((Map) this.f37267a.f311f.getValue()).get(k10);
            if (obj == null) {
                throw new IllegalStateException(("Attempted to issue a capture with an unrecognized surface: " + k10).toString());
            }
            arrayList.add(Q.a(((Q) obj).f1385a));
        }
        C1322k c1322k = new C1322k();
        List<AbstractC0961l> list2 = captureConfig.f13739e;
        Intrinsics.checkNotNullExpressionValue(list2, "getCameraCaptureCallbacks(...)");
        for (AbstractC0961l abstractC0961l : list2) {
            Intrinsics.c(abstractC0961l);
            c1322k.a(abstractC0961l, this.f37269c.f12274e);
        }
        Config config = captureConfig.f13736b;
        Intrinsics.checkNotNullExpressionValue(config, "getImplementationOptions(...)");
        C1302a.C0161a c0161a = new C1302a.C0161a();
        c0161a.d(sessionConfigOptions);
        c0161a.d(config);
        d dVar = i.f13732h;
        if (config.b(dVar)) {
            CaptureRequest.Key JPEG_ORIENTATION = CaptureRequest.JPEG_ORIENTATION;
            Intrinsics.checkNotNullExpressionValue(JPEG_ORIENTATION, "JPEG_ORIENTATION");
            Object objA = config.a(dVar);
            Intrinsics.c(objA);
            c0161a.e(JPEG_ORIENTATION, objA);
        }
        d dVar2 = i.f13733i;
        if (config.b(dVar2)) {
            CaptureRequest.Key JPEG_QUALITY = CaptureRequest.JPEG_QUALITY;
            Intrinsics.checkNotNullExpressionValue(JPEG_QUALITY, "JPEG_QUALITY");
            Object objA2 = config.a(dVar2);
            Intrinsics.c(objA2);
            c0161a.e(JPEG_QUALITY, Byte.valueOf((byte) ((Number) objA2).intValue()));
        }
        Object obj2 = null;
        int iA = captureConfig.f13737c;
        if (iA == 5) {
            F f10 = this.f37268b;
            if (f10.getF37152e() || f10.getF37153f() || (interfaceC1414b0H = f10.h()) == null) {
                e10 = 0;
            } else {
                W wP0 = interfaceC1414b0H.p0();
                InterfaceC0963n interfaceC0963n = wP0 instanceof c ? ((c) wP0).f6670a : null;
                if (interfaceC0963n == null) {
                    pVar = null;
                } else {
                    if (!(interfaceC0963n instanceof q)) {
                        throw new IllegalStateException(("Unexpected capture result type: " + interfaceC0963n.getClass()).toString());
                    }
                    Image imageK0 = interfaceC1414b0H.K0();
                    if (imageK0 == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    androidx.camera.camera2.pipe.media.a aVar = new androidx.camera.camera2.pipe.media.a(imageK0);
                    Object objL = ((q) interfaceC0963n).l(J.f31221a.b(x.class));
                    if (objL == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    E e11 = new E(aVar, (x) objL);
                    pVar = new p(new AtomicReference(interfaceC1414b0H));
                    obj2 = e11;
                }
                e10 = obj2;
                obj2 = pVar;
            }
        } else {
            e10 = 0;
        }
        if (e10 == 0) {
            f37266f.getClass();
            iA = a.a(captureConfig, i10, this.f37271e);
        }
        LinkedHashMap linkedHashMapJ = I.j(this.f37270d.a(N.a(iA)), C1304b.b(c0161a.a()));
        b bVarB = C2979o.b();
        bVarB.add(c1322k);
        if (obj2 != null) {
            bVarB.add(obj2);
        }
        bVarB.addAll(additionalListeners);
        return new t(arrayList, linkedHashMapJ, H.d(new Pair(O0.f11862a, captureConfig.f13741g)), C2979o.a(bVarB), N.a(iA), e10, null);
    }
}
