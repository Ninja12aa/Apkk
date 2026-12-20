package androidx.camera.camera2.impl;

import A.C0525j;
import E.C0575p;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.DynamicRangeProfiles;
import android.media.MediaCodec;
import android.os.Build;
import android.util.Log;
import android.util.Range;
import android.util.Size;
import android.view.SurfaceHolder;
import androidx.camera.camera2.compat.quirk.CaptureSessionStuckQuirk;
import androidx.camera.camera2.compat.quirk.CloseCameraDeviceOnCameraGraphCloseQuirk;
import androidx.camera.camera2.compat.quirk.DisableAbortCapturesOnStopQuirk;
import androidx.camera.camera2.compat.quirk.DisableAbortCapturesOnStopWithSessionProcessorQuirk;
import androidx.camera.camera2.compat.quirk.FinalizeSessionOnCloseQuirk;
import androidx.camera.camera2.compat.quirk.QuickSuccessiveImageCaptureFailsRepeatingRequestQuirk;
import androidx.camera.camera2.pipe.CameraGraph;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.SessionConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.C2978n;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.camera.camera2.impl.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraGraphConfigProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0016B[\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Landroidx/camera/camera2/impl/m;", "", "Landroidx/camera/camera2/impl/k;", "callbackMap", "Landroidx/camera/camera2/impl/a0;", "requestListener", "LB/d;", "cameraConfig", "Landroidx/camera/camera2/compat/quirk/a;", "cameraQuirks", "Lx/F;", "zslControl", "LA/G;", "templateParamsOverride", "Landroidx/camera/camera2/pipe/g;", "cameraMetadata", "Landroidx/camera/core/B;", "cameraXConfig", "Landroidx/camera/camera2/impl/n;", "cameraInteropStateCallbackRepository", "<init>", "(Landroidx/camera/camera2/impl/k;Landroidx/camera/camera2/impl/a0;LB/d;Landroidx/camera/camera2/compat/quirk/a;Lx/F;LA/G;Landroidx/camera/camera2/pipe/g;Landroidx/camera/core/B;Landroidx/camera/camera2/impl/n;)V", "a", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1326m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final C1322k f12253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final C1303a0 f12254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final B.d f12255c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final androidx.camera.camera2.compat.quirk.a f12256d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final p364x.F f12257e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final A.G f12258f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public final androidx.camera.camera2.pipe.g f12259g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public final androidx.camera.core.B f12260h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public final C1328n f12261i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final C0525j f12262j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public final DynamicRangeProfiles f12263k;

    /* JADX INFO: renamed from: androidx.camera.camera2.impl.m$a */
    /* JADX INFO: compiled from: CameraGraphConfigProvider.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/camera/camera2/impl/m$a;", "", "Landroidx/camera/camera2/pipe/CameraGraph$a;", "config", "", "Landroidx/camera/camera2/pipe/k$a;", "LO/K;", "streamConfigMap", "<init>", "(Landroidx/camera/camera2/pipe/CameraGraph$a;Ljava/util/Map;)V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final CameraGraph.a f12264a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final Map<androidx.camera.camera2.pipe.k.a, O.K> f12265b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(@NotNull CameraGraph.a config, @NotNull Map<androidx.camera.camera2.pipe.k.a, ? extends O.K> streamConfigMap) {
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(streamConfigMap, "streamConfigMap");
            this.f12264a = config;
            this.f12265b = streamConfigMap;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.a(this.f12264a, aVar.f12264a) && Intrinsics.a(this.f12265b, aVar.f12265b);
        }

        public final int hashCode() {
            return this.f12265b.hashCode() + (this.f12264a.hashCode() * 31);
        }

        @NotNull
        public final String toString() {
            return "CameraGraphCreationResult(config=" + this.f12264a + ", streamConfigMap=" + this.f12265b + ')';
        }
    }

    public C1326m(@NotNull C1322k callbackMap, @NotNull C1303a0 requestListener, @NotNull B.d cameraConfig, @NotNull androidx.camera.camera2.compat.quirk.a cameraQuirks, @NotNull p364x.F zslControl, @NotNull A.G templateParamsOverride, @Nullable androidx.camera.camera2.pipe.g gVar, @Nullable androidx.camera.core.B b10, @Nullable C1328n c1328n) {
        Intrinsics.checkNotNullParameter(callbackMap, "callbackMap");
        Intrinsics.checkNotNullParameter(requestListener, "requestListener");
        Intrinsics.checkNotNullParameter(cameraConfig, "cameraConfig");
        Intrinsics.checkNotNullParameter(cameraQuirks, "cameraQuirks");
        Intrinsics.checkNotNullParameter(zslControl, "zslControl");
        Intrinsics.checkNotNullParameter(templateParamsOverride, "templateParamsOverride");
        this.f12253a = callbackMap;
        this.f12254b = requestListener;
        this.f12255c = cameraConfig;
        this.f12256d = cameraQuirks;
        this.f12257e = zslControl;
        this.f12258f = templateParamsOverride;
        this.f12259g = gVar;
        this.f12260h = b10;
        this.f12261i = c1328n;
        this.f12262j = new C0525j();
        int i10 = Build.VERSION.SDK_INT;
        DynamicRangeProfiles f37607a = null;
        if (i10 >= 33 && gVar != null) {
            p380y.h.f37605b.getClass();
            p380y.h hVarA = y.h.a.a(gVar);
            if (hVarA != null) {
                if (i10 < 33) {
                    throw new IllegalStateException(p183l7.i.h("DynamicRangesCompat can only be converted to DynamicRangeProfiles on API 33 or higher. is not supported on API ", i10, " (requires API 33)").toString());
                }
                f37607a = hVarA.f37606a.getF37607a();
            }
        }
        this.f12263k = f37607a;
    }

    public /* synthetic */ C1326m(C1322k c1322k, C1303a0 c1303a0, B.d dVar, androidx.camera.camera2.compat.quirk.a aVar, p364x.F f10, A.G g10, androidx.camera.camera2.pipe.g gVar, androidx.camera.core.B b10, C1328n c1328n, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(c1322k, c1303a0, dVar, aVar, f10, g10, gVar, (i10 & 128) != 0 ? null : b10, (i10 & 256) != 0 ? null : c1328n);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0305  */
    /* JADX WARN: Code duplicated, block: B:137:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:138:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:156:0x0464  */
    /* JADX WARN: Code duplicated, block: B:32:0x015f  */
    /* JADX WARN: Code duplicated, block: B:73:0x0218  */
    /* JADX WARN: Code duplicated, block: B:75:0x0221  */
    /* JADX WARN: Instruction removed from duplicated block: B:75:0x0221, please report this as an issue */
    @NotNull
    public final a a(int i10, @Nullable SessionConfig sessionConfig, boolean z10, @Nullable p364x.w wVar, @Nullable Integer num, @NotNull Map<O.K, Long> map, @NotNull Map<O.K, Long> surfaceToStreamUseHintMap) {
        String str;
        LinkedHashMap linkedHashMap;
        ArrayList arrayList;
        String str2;
        String str3;
        LinkedHashMap linkedHashMap2;
        int i11;
        int i12;
        boolean z11;
        boolean z12;
        Integer num2;
        androidx.camera.camera2.pipe.k.a aVar;
        ArrayList arrayList2;
        androidx.camera.camera2.pipe.k.a aVar2;
        String str4;
        androidx.camera.camera2.pipe.s.c cVarA;
        String str5;
        String strD;
        androidx.camera.camera2.pipe.s.b bVarA;
        String str6;
        androidx.camera.camera2.pipe.s.c cVarA2;
        androidx.camera.camera2.pipe.s.d dVar;
        androidx.camera.camera2.pipe.s.f fVar;
        androidx.camera.camera2.pipe.s.g gVarA;
        androidx.camera.camera2.pipe.g gVar;
        Map<O.K, Long> surfaceToStreamUseCaseMap = map;
        Intrinsics.checkNotNullParameter(surfaceToStreamUseCaseMap, "surfaceToStreamUseCaseMap");
        Intrinsics.checkNotNullParameter(surfaceToStreamUseHintMap, "surfaceToStreamUseHintMap");
        CameraGraph.d.f12474b.getClass();
        int i13 = CameraGraph.d.f12476d;
        boolean zA = CameraGraph.d.a(i10, i13);
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        ArrayList arrayList3 = new ArrayList();
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        LinkedHashMap linkedHashMap5 = new LinkedHashMap();
        String str7 = "output";
        String str8 = "getImplementationOptions(...)";
        String str9 = "getSurface(...)";
        if (sessionConfig != null) {
            C1328n c1328n = this.f12261i;
            LinkedHashMap linkedHashMap6 = linkedHashMap3;
            if (c1328n != null) {
                Intrinsics.checkNotNullParameter(sessionConfig, "sessionConfig");
                C1328n.a aVar3 = c1328n.f12276a;
                aVar3.getClass();
                Intrinsics.checkNotNullParameter(sessionConfig, "sessionConfig");
                List<CameraDevice.StateCallback> list = sessionConfig.f13648c;
                Intrinsics.checkNotNullExpressionValue(list, "getDeviceStateCallbacks(...)");
                aVar3.f12278a.c(CollectionsKt.i0(list));
                C1328n.b bVar = c1328n.f12277b;
                bVar.getClass();
                Intrinsics.checkNotNullParameter(sessionConfig, "sessionConfig");
                List<CameraCaptureSession.StateCallback> list2 = sessionConfig.f13649d;
                Intrinsics.checkNotNullExpressionValue(list2, "getSessionStateCallbacks(...)");
                bVar.f12280b.c(CollectionsKt.i0(list2));
            }
            androidx.camera.core.impl.i iVar = sessionConfig.f13652g;
            int i14 = iVar.f13737c;
            if (i14 == -1) {
                i14 = 1;
            }
            linkedHashMap4.putAll(this.f12258f.a(E.N.a(i14)));
            Config config = iVar.f13736b;
            Intrinsics.checkNotNullExpressionValue(config, "getImplementationOptions(...)");
            linkedHashMap4.putAll(C1304b.b(config));
            if (CameraGraph.d.a(i10, i13)) {
                androidx.camera.camera2.pipe.compat.H0.f12566a.getClass();
                androidx.camera.camera2.pipe.q.a<Integer> aVar4 = androidx.camera.camera2.pipe.compat.H0.f12567b;
                Intrinsics.c(num);
                linkedHashMap4.put(aVar4, num);
            }
            Config config2 = iVar.f13736b;
            Intrinsics.checkNotNullExpressionValue(config2, "getImplementationOptions(...)");
            String str10 = (String) new C1302a(config2).f1124P.e(C1302a.f12033W, null);
            Iterator<SessionConfig.f> it = sessionConfig.f13646a.iterator();
            androidx.camera.camera2.pipe.k.a aVar5 = null;
            while (it.hasNext()) {
                SessionConfig.f next = it.next();
                O.K kF = next.f();
                Intrinsics.checkNotNullExpressionValue(kF, str9);
                if (str10 == null) {
                    strD = next.d();
                    str5 = str10;
                } else {
                    str5 = str10;
                    strD = str5;
                }
                androidx.camera.core.F fB = next.b();
                Iterator<SessionConfig.f> it2 = it;
                Intrinsics.checkNotNullExpressionValue(fB, "getDynamicRange(...)");
                int iC = next.c();
                androidx.camera.camera2.pipe.s.a.C0177a c0177a = androidx.camera.camera2.pipe.s.a.f13366j;
                int i15 = Build.VERSION.SDK_INT;
                int i16 = i14;
                if (i15 >= 33) {
                    androidx.camera.camera2.pipe.s.b.f13378b.getClass();
                    androidx.camera.camera2.pipe.s.b bVarA2 = androidx.camera.camera2.pipe.s.b.a(androidx.camera.camera2.pipe.s.b.f13379c);
                    DynamicRangeProfiles dynamicRangeProfiles = this.f12263k;
                    if (dynamicRangeProfiles != null) {
                        C.d.f887a.getClass();
                        Long lA = C.d.a(fB, dynamicRangeProfiles);
                        if (lA != null) {
                            bVarA = androidx.camera.camera2.pipe.s.b.a(lA.longValue());
                            str9 = str9;
                            str8 = str8;
                        } else {
                            String str11 = C1306c.f12063a;
                            if (androidx.camera.core.h0.e(6, "CXCP")) {
                                Log.e(C1306c.f12063a, "Requested dynamic range is not supported. Defaulting to STANDARD dynamic range profile.\nRequested dynamic range:\n " + fB);
                            }
                            bVarA = bVarA2;
                        }
                    } else {
                        bVarA = bVarA2;
                    }
                } else {
                    str9 = str9;
                    str8 = str8;
                    bVarA = null;
                }
                Size size = kF.f5301h;
                Intrinsics.checkNotNullExpressionValue(size, "getPrescribedSize(...)");
                E.P.a aVar6 = E.P.f1359b;
                if (strD == null) {
                    str6 = null;
                } else {
                    C0575p.b(strD);
                    str6 = strD;
                }
                if (iC != 0) {
                    cVarA2 = iC != 1 ? null : androidx.camera.camera2.pipe.s.c.a(2);
                } else {
                    cVarA2 = androidx.camera.camera2.pipe.s.c.a(1);
                }
                if (z10) {
                    Class<?> cls = next.f().f5303j;
                    if (Intrinsics.a(cls, MediaCodec.class)) {
                        androidx.camera.camera2.pipe.s.d.f13383a.getClass();
                        dVar = androidx.camera.camera2.pipe.s.d.f13388f;
                    } else if (Intrinsics.a(cls, SurfaceHolder.class)) {
                        androidx.camera.camera2.pipe.s.d.f13383a.getClass();
                        dVar = androidx.camera.camera2.pipe.s.d.f13385c;
                    } else if (Intrinsics.a(cls, SurfaceTexture.class)) {
                        androidx.camera.camera2.pipe.s.d.f13383a.getClass();
                        dVar = androidx.camera.camera2.pipe.s.d.f13386d;
                    } else {
                        androidx.camera.camera2.pipe.s.d.f13383a.getClass();
                        dVar = androidx.camera.camera2.pipe.s.d.f13384b;
                    }
                } else {
                    androidx.camera.camera2.pipe.s.d.f13383a.getClass();
                    dVar = androidx.camera.camera2.pipe.s.d.f13384b;
                }
                androidx.camera.camera2.pipe.s.d dVar2 = dVar;
                if (zA) {
                    fVar = null;
                } else {
                    Long l9 = surfaceToStreamUseCaseMap.get(kF);
                    androidx.camera.camera2.pipe.s.f fVarA = l9 != null ? androidx.camera.camera2.pipe.s.f.a(l9.longValue()) : null;
                    if (i15 < 33 || fVarA == null || (gVar = this.f12259g) == null) {
                        String str12 = C1306c.f12063a;
                        if (androidx.camera.core.h0.e(5, "CXCP")) {
                            Log.w(C1306c.f12063a, "Expected stream use case for " + kF + ", " + fVarA + " cannot be set!");
                        }
                        fVarA = null;
                    } else {
                        CameraCharacteristics.Key SCALER_AVAILABLE_STREAM_USE_CASES = CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES;
                        Intrinsics.checkNotNullExpressionValue(SCALER_AVAILABLE_STREAM_USE_CASES, "SCALER_AVAILABLE_STREAM_USE_CASES");
                        long[] jArr = (long[]) gVar.l0(SCALER_AVAILABLE_STREAM_USE_CASES);
                        if (jArr == null || !C2978n.p(jArr, fVarA.f13394a)) {
                            String str13 = C1306c.f12063a;
                            if (androidx.camera.core.h0.e(5, "CXCP")) {
                                Log.w(C1306c.f12063a, "Expected stream use case for " + kF + ", " + fVarA + " cannot be set!");
                            }
                            fVarA = null;
                        }
                    }
                    fVar = fVarA;
                }
                if (zA) {
                    gVarA = null;
                } else {
                    Long l10 = surfaceToStreamUseHintMap.get(kF);
                    gVarA = l10 != null ? androidx.camera.camera2.pipe.s.g.a(l10.longValue()) : null;
                }
                androidx.camera.camera2.pipe.s.a aVarA = androidx.camera.camera2.pipe.s.a.C0177a.a(c0177a, size, kF.f5302i, str6, dVar2, cVarA2, bVarA, fVar, gVarA, 544);
                List<O.K> listE = next.e();
                Intrinsics.checkNotNullExpressionValue(listE, "getSharedSurfaces(...)");
                Iterator it3 = CollectionsKt.W(kF, listE).iterator();
                while (it3.hasNext()) {
                    O.K k10 = (O.K) it3.next();
                    androidx.camera.camera2.pipe.k.a.f13291c.getClass();
                    String str14 = str7;
                    Intrinsics.checkNotNullParameter(aVarA, str14);
                    androidx.camera.camera2.pipe.s.a aVar7 = aVarA;
                    androidx.camera.camera2.pipe.k.a aVar8 = new androidx.camera.camera2.pipe.k.a(C2979o.c(aVarA), null);
                    LinkedHashMap linkedHashMap7 = linkedHashMap5;
                    linkedHashMap7.put(aVar8, k10);
                    if (next.g() != -1) {
                        linkedHashMap6 = linkedHashMap6;
                        List list3 = (List) linkedHashMap6.get(Integer.valueOf(next.g()));
                        if (list3 == null) {
                            linkedHashMap6.put(Integer.valueOf(next.g()), p174kotlin.collections.p.i(aVar8));
                        } else {
                            list3.add(aVar8);
                        }
                    } else {
                        linkedHashMap6 = linkedHashMap6;
                    }
                    if (Intrinsics.a(k10, kF)) {
                        Intrinsics.c(k10);
                        if (this.f12257e.f(k10, sessionConfig)) {
                            aVar5 = aVar8;
                        }
                    }
                    it3 = it3;
                    aVarA = aVar7;
                    linkedHashMap5 = linkedHashMap7;
                    str7 = str14;
                }
                str10 = str5;
                surfaceToStreamUseCaseMap = map;
                it = it2;
                i14 = i16;
                str9 = str9;
                str8 = str8;
            }
            str = str9;
            i11 = i14;
            str3 = str8;
            linkedHashMap = linkedHashMap6;
            linkedHashMap2 = linkedHashMap5;
            str2 = str7;
            if (sessionConfig.f13654i == null || aVar5 == null) {
                arrayList = arrayList3;
            } else {
                arrayList = arrayList3;
                arrayList.add(new androidx.camera.camera2.pipe.p.a(aVar5, 1, ((androidx.camera.camera2.pipe.s.a) CollectionsKt.Z(aVar5.f13292a)).f13368b, null));
            }
        } else {
            str = "getSurface(...)";
            linkedHashMap = linkedHashMap3;
            arrayList = arrayList3;
            str2 = "output";
            str3 = "getImplementationOptions(...)";
            linkedHashMap2 = linkedHashMap5;
            i11 = 1;
        }
        androidx.camera.camera2.compat.quirk.a aVar9 = this.f12256d;
        if (aVar9.a().a(CaptureSessionStuckQuirk.class)) {
            String str15 = C1306c.f12063a;
            if (androidx.camera.core.h0.e(3, "CXCP")) {
                Log.d(C1306c.f12063a, "CameraPipe should be enabling CaptureSessionStuckQuirk by default");
            }
        }
        FinalizeSessionOnCloseQuirk.f11627b.getClass();
        String MODEL = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = MODEL.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (p174kotlin.text.n.q(lowerCase, "cph", false)) {
            CameraGraph.c.a.f12470b.getClass();
            i12 = CameraGraph.c.a.f12471c;
        } else {
            CameraGraph.c.a.f12470b.getClass();
            i12 = 0;
        }
        if (this.f12262j.f47a != null) {
            z11 = (CloseCameraDeviceOnCameraGraphCloseQuirk.f11605e || !(!CloseCameraDeviceOnCameraGraphCloseQuirk.f11607g || CloseCameraDeviceOnCameraGraphCloseQuirk.f11603c || CloseCameraDeviceOnCameraGraphCloseQuirk.f11604d)) ? zA : true;
        } else {
            z11 = false;
        }
        if (zA) {
            p396z.c.f38130a.getClass();
            if (p396z.c.a(DisableAbortCapturesOnStopWithSessionProcessorQuirk.class) != null) {
                z12 = false;
            } else {
                p396z.c.f38130a.getClass();
                if (p396z.c.a(DisableAbortCapturesOnStopQuirk.class) != null && Build.VERSION.SDK_INT >= 30) {
                    z12 = true;
                } else {
                    z12 = false;
                }
            }
        } else {
            p396z.c.f38130a.getClass();
            if (p396z.c.a(DisableAbortCapturesOnStopQuirk.class) != null) {
                z12 = false;
            } else {
                z12 = true;
            }
        }
        CameraGraph.c cVar = new CameraGraph.c(false, z12, new CameraGraph.RepeatingRequestRequirementsBeforeCapture(aVar9.a().a(QuickSuccessiveImageCaptureFailsRepeatingRequestQuirk.class) ? 1 : 0, CameraGraph.RepeatingRequestRequirementsBeforeCapture.CompletionBehavior.AT_LEAST, null), null, i12, true, z11, true, 9, null);
        if (sessionConfig != null) {
            androidx.camera.core.impl.i iVar2 = sessionConfig.f13652g;
            Intrinsics.checkNotNullExpressionValue(iVar2, "getRepeatingCaptureConfig(...)");
            iVar2.getClass();
            androidx.camera.core.impl.d dVar3 = androidx.camera.core.impl.v.f13846K;
            Config config3 = iVar2.f13736b;
            Integer num3 = (Integer) config3.e(dVar3, 0);
            Objects.requireNonNull(num3);
            int iIntValue = num3.intValue();
            Integer num4 = (Integer) config3.e(androidx.camera.core.impl.v.f13847L, 0);
            Objects.requireNonNull(num4);
            int iIntValue2 = num4.intValue();
            if (iIntValue == 1 || iIntValue2 == 1) {
                num2 = 0;
            } else if (iIntValue == 2) {
                num2 = 2;
            } else if (iIntValue2 == 2) {
                num2 = 1;
            } else {
                num2 = null;
            }
        } else {
            num2 = null;
        }
        Range<Integer> rangeA = sessionConfig != null ? sessionConfig.f13652g.a() : null;
        if (Intrinsics.a(rangeA, androidx.camera.core.impl.u.f13788a)) {
            rangeA = null;
        }
        p013ad.d builder = new p013ad.d();
        if (zA) {
            androidx.camera.camera2.pipe.compat.H0.f12566a.getClass();
            builder.put(androidx.camera.camera2.pipe.compat.H0.f12569d, Boolean.TRUE);
        }
        if (num2 != null) {
            builder.put(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, Integer.valueOf(num2.intValue()));
        }
        androidx.camera.camera2.pipe.compat.H0.f12566a.getClass();
        builder.put(androidx.camera.camera2.pipe.compat.H0.f12568c, "android.hardware.camera2.CaptureRequest.setTag.CX");
        if (rangeA != null) {
            builder.put(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, rangeA);
        }
        Intrinsics.checkNotNullParameter(builder, "builder");
        p013ad.d dVarC = builder.c();
        if (rangeA != null) {
            linkedHashMap4.put(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, rangeA);
        }
        if (num2 != null) {
            linkedHashMap4.put(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, num2);
        }
        if (sessionConfig != null) {
            Config config4 = sessionConfig.f13652g.f13736b;
            Intrinsics.checkNotNullExpressionValue(config4, str3);
            String strD2 = (String) new C1302a(config4).f1124P.e(C1302a.f12033W, null);
            SessionConfig.f fVar2 = sessionConfig.f13647b;
            if (fVar2 != null) {
                O.K kF2 = fVar2.f();
                Intrinsics.checkNotNullExpressionValue(kF2, str);
                if (strD2 == null) {
                    strD2 = fVar2.d();
                }
                int iC2 = fVar2.c();
                androidx.camera.camera2.pipe.s.a.C0177a c0177a2 = androidx.camera.camera2.pipe.s.a.f13366j;
                Size size2 = kF2.f5301h;
                Intrinsics.checkNotNullExpressionValue(size2, "getPrescribedSize(...)");
                E.P.a aVar10 = E.P.f1359b;
                if (strD2 == null) {
                    str4 = null;
                } else {
                    C0575p.b(strD2);
                    str4 = strD2;
                }
                if (iC2 != 0) {
                    cVarA = iC2 != 1 ? null : androidx.camera.camera2.pipe.s.c.a(2);
                } else {
                    cVarA = androidx.camera.camera2.pipe.s.c.a(1);
                }
                androidx.camera.camera2.pipe.s.a aVarA2 = androidx.camera.camera2.pipe.s.a.C0177a.a(c0177a2, size2, kF2.f5302i, str4, null, cVarA, null, null, null, 1000);
                androidx.camera.camera2.pipe.k.a.f13291c.getClass();
                Intrinsics.checkNotNullParameter(aVarA2, str2);
                aVar2 = new androidx.camera.camera2.pipe.k.a(C2979o.c(aVarA2), null);
                linkedHashMap2.put(aVar2, fVar2.f());
            } else {
                aVar2 = null;
            }
            aVar = aVar2;
        } else {
            aVar = null;
        }
        androidx.camera.core.B b10 = this.f12260h;
        if (b10 != null) {
            androidx.camera.core.impl.d dVar4 = D.d.f1120a;
            Intrinsics.checkNotNullParameter(b10, "<this>");
            arrayList2 = null;
            D.c cVar2 = (D.c) b10.f13428P.e(D.d.f1120a, null);
            if (cVar2 != null) {
                D.d.a(cVar2, linkedHashMap4);
            }
        } else {
            arrayList2 = null;
        }
        String str16 = this.f12255c.f213a;
        List listI0 = CollectionsKt.i0(linkedHashMap2.keySet());
        List listI1 = CollectionsKt.i0(linkedHashMap.values());
        if (arrayList.isEmpty()) {
            arrayList = arrayList2;
        }
        return new a(new CameraGraph.a(str16, listI0, listI1, arrayList, aVar, i11, linkedHashMap4, i10, 0, dVarC, p174kotlin.collections.p.g(this.f12253a, this.f12254b), p174kotlin.collections.p.h(wVar), null, null, null, null, cVar, null, 192768, null), p174kotlin.collections.I.o(linkedHashMap2));
    }

    @NotNull
    public final String toString() {
        return "CameraGraphConfigProvider<" + ((Object) C0575p.c(this.f12255c.f213a)) + '>';
    }
}
