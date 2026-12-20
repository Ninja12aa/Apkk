package androidx.camera.camera2.pipe.compat;

import E.C0575p;
import E.InterfaceC0574o;
import G.C0628f;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.os.Build;
import android.os.Trace;
import android.util.ArrayMap;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.LazyThreadSafetyMode;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.EmptyList;
import p174kotlin.collections.EmptySet;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Camera2CameraMetadata.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0018\u0010\r\u001a\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\n\u0012\u0010\u0010\u0010\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000f0\u000e¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Landroidx/camera/camera2/pipe/compat/X;", "Landroidx/camera/camera2/pipe/g;", "LE/p;", "camera", "", "isRedacted", "Landroid/hardware/camera2/CameraCharacteristics;", "characteristics", "Landroidx/camera/camera2/pipe/compat/y0;", "metadataProvider", "", "Landroidx/camera/camera2/pipe/q$a;", "", "metadata", "", "Landroid/hardware/camera2/CameraCharacteristics$Key;", "cacheBlocklist", "<init>", "(Ljava/lang/String;ZLandroid/hardware/camera2/CameraCharacteristics;Landroidx/camera/camera2/pipe/compat/y0;Ljava/util/Map;Ljava/util/Set;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class X implements androidx.camera.camera2.pipe.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f12756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final CameraCharacteristics f12757b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final InterfaceC1408y0 f12758c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Map<androidx.camera.camera2.pipe.q.a<?>, Object> f12759d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final Set<CameraCharacteristics.Key<?>> f12760e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final ArrayMap<CameraCharacteristics.Key<?>, Object> f12761f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final ArrayMap<Integer, InterfaceC0574o> f12762g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final Object f12763h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final Object f12764i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final Object f12765j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final Object f12766k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final Object f12767l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public final Object f12768m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public final Object f12769n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public final Object f12770o;

    /* JADX WARN: Multi-variable type inference failed */
    private X(String camera, boolean z10, CameraCharacteristics characteristics, InterfaceC1408y0 metadataProvider, Map<androidx.camera.camera2.pipe.q.a<?>, ? extends Object> metadata, Set<? extends CameraCharacteristics.Key<?>> cacheBlocklist) {
        Intrinsics.checkNotNullParameter(camera, "camera");
        Intrinsics.checkNotNullParameter(characteristics, "characteristics");
        Intrinsics.checkNotNullParameter(metadataProvider, "metadataProvider");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        Intrinsics.checkNotNullParameter(cacheBlocklist, "cacheBlocklist");
        this.f12756a = camera;
        this.f12757b = characteristics;
        this.f12758c = metadataProvider;
        this.f12759d = metadata;
        this.f12760e = cacheBlocklist;
        this.f12761f = new ArrayMap<>();
        this.f12762g = new ArrayMap<>();
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        final int i10 = 0;
        this.f12763h = kotlin.m.a(lazyThreadSafetyMode, new Function0(this) { // from class: androidx.camera.camera2.pipe.compat.U

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ X f12744b;

            {
                this.f12744b = this;
            }

            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() {
                X x10 = this.f12744b;
                switch (i10) {
                    case 0:
                        try {
                            C0628f c0628f = C0628f.f2334a;
                            try {
                                Trace.beginSection("Camera-" + ((Object) C0575p.c(x10.f12756a)) + "#supportedExtensions");
                                return x10.f12758c.c(x10.f12756a);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e10) {
                            G.i.f2339a.getClass();
                            if (G.i.f2342d) {
                                Log.w("CXCP", "Failed to getSupportedExtensions from Camera-" + ((Object) C0575p.c(x10.f12756a)), e10);
                            }
                            return EmptySet.f31178a;
                        }
                    case 1:
                        try {
                            C0628f c0628f2 = C0628f.f2334a;
                            try {
                                Trace.beginSection(((Object) C0575p.c(x10.f12756a)) + "#availableCaptureResultKeys");
                                List<CaptureResult.Key<?>> availableCaptureResultKeys = x10.f12757b.getAvailableCaptureResultKeys();
                                if (availableCaptureResultKeys == null) {
                                    availableCaptureResultKeys = EmptyList.f31207a;
                                }
                                return CollectionsKt.l0(availableCaptureResultKeys);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e11) {
                            G.i.f2339a.getClass();
                            if (G.i.f2342d) {
                                Log.w("CXCP", "Failed to getAvailableCaptureResultKeys from " + ((Object) C0575p.c(x10.f12756a)), e11);
                            }
                            return EmptySet.f31178a;
                        }
                    default:
                        if (Build.VERSION.SDK_INT < 35) {
                            return EmptySet.f31178a;
                        }
                        try {
                            C0628f c0628f3 = C0628f.f2334a;
                            try {
                                Trace.beginSection("Camera-" + x10.f12756a + "#getAvailableSessionCharacteristicsKeys");
                                CameraCharacteristics cameraCharacteristics = x10.f12757b;
                                int i11 = E.f12543a;
                                Intrinsics.checkNotNullParameter(cameraCharacteristics, "cameraCharacteristics");
                                Iterable availableSessionCharacteristicsKeys = cameraCharacteristics.getAvailableSessionCharacteristicsKeys();
                                if (availableSessionCharacteristicsKeys == null) {
                                    availableSessionCharacteristicsKeys = EmptyList.f31207a;
                                }
                                return CollectionsKt.l0(availableSessionCharacteristicsKeys);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e12) {
                            G.i.f2339a.getClass();
                            if (G.i.f2342d) {
                                Log.w("CXCP", "Failed to getAvailableSessionCharacteristicsKeys from Camera-" + x10.f12756a, e12);
                            }
                            return EmptySet.f31178a;
                        }
                }
            }
        });
        this.f12764i = kotlin.m.a(lazyThreadSafetyMode, new Function0(this) { // from class: androidx.camera.camera2.pipe.compat.V

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ X f12751b;

            {
                this.f12751b = this;
            }

            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() {
                X x10 = this.f12751b;
                switch (i10) {
                    case 0:
                        try {
                            C0628f c0628f = C0628f.f2334a;
                            try {
                                Trace.beginSection(((Object) C0575p.c(x10.f12756a)) + "#keys");
                                List<CameraCharacteristics.Key<?>> keys = x10.f12757b.getKeys();
                                if (keys == null) {
                                    keys = EmptyList.f31207a;
                                }
                                return CollectionsKt.l0(keys);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e10) {
                            G.i.f2339a.getClass();
                            if (G.i.f2342d) {
                                Log.w("CXCP", "Failed to getKeys from " + ((Object) C0575p.c(x10.f12756a)) + '}', e10);
                            }
                            return EmptySet.f31178a;
                        }
                    case 1:
                        if (Build.VERSION.SDK_INT < 28) {
                            return EmptySet.f31178a;
                        }
                        try {
                            C0628f c0628f2 = C0628f.f2334a;
                            try {
                                Trace.beginSection(((Object) C0575p.c(x10.f12756a)) + "#physicalCameraIds");
                                CameraCharacteristics cameraCharacteristics = x10.f12757b;
                                int i11 = C1403w.f13083a;
                                Intrinsics.checkNotNullParameter(cameraCharacteristics, "cameraCharacteristics");
                                Iterable<String> physicalCameraIds = cameraCharacteristics.getPhysicalCameraIds();
                                Intrinsics.checkNotNullExpressionValue(physicalCameraIds, "getPhysicalCameraIds(...)");
                                G.i.f2339a.getClass();
                                if (G.i.f2341c) {
                                    Log.i("CXCP", "Loaded physicalCameraIds from " + ((Object) C0575p.c(x10.f12756a)) + ": " + physicalCameraIds);
                                }
                                if (physicalCameraIds == null) {
                                    physicalCameraIds = EmptySet.f31178a;
                                }
                                ArrayList arrayList = new ArrayList(p174kotlin.collections.q.m(physicalCameraIds, 10));
                                for (String str : physicalCameraIds) {
                                    C0575p.b(str);
                                    arrayList.add(C0575p.a(str));
                                }
                                return CollectionsKt.l0(arrayList);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e11) {
                            G.i.f2339a.getClass();
                            if (G.i.f2342d) {
                                Log.w("CXCP", "Failed to getPhysicalCameraIds from " + ((Object) C0575p.c(x10.f12756a)), e11);
                            }
                            return EmptySet.f31178a;
                        } catch (NullPointerException e12) {
                            G.i.f2339a.getClass();
                            if (G.i.f2342d) {
                                Log.w("CXCP", "Failed to getPhysicalCameraIds from " + ((Object) C0575p.c(x10.f12756a)), e12);
                            }
                            return EmptySet.f31178a;
                        }
                    default:
                        if (Build.VERSION.SDK_INT < 28) {
                            return EmptySet.f31178a;
                        }
                        try {
                            C0628f c0628f3 = C0628f.f2334a;
                            try {
                                Trace.beginSection("Camera-" + x10.f12756a + "#availableSessionKeys");
                                CameraCharacteristics cameraCharacteristics2 = x10.f12757b;
                                int i12 = C1403w.f13083a;
                                Intrinsics.checkNotNullParameter(cameraCharacteristics2, "cameraCharacteristics");
                                Iterable availableSessionKeys = cameraCharacteristics2.getAvailableSessionKeys();
                                if (availableSessionKeys == null) {
                                    availableSessionKeys = EmptyList.f31207a;
                                }
                                return CollectionsKt.l0(availableSessionKeys);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e13) {
                            G.i.f2339a.getClass();
                            if (G.i.f2342d) {
                                Log.w("CXCP", "Failed to getAvailableSessionKeys from Camera-" + x10.f12756a, e13);
                            }
                            return EmptySet.f31178a;
                        }
                }
            }
        });
        this.f12765j = kotlin.m.a(lazyThreadSafetyMode, new Function0(this) { // from class: androidx.camera.camera2.pipe.compat.W

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ X f12754b;

            {
                this.f12754b = this;
            }

            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() {
                X x10 = this.f12754b;
                switch (i10) {
                    case 0:
                        try {
                            C0628f c0628f = C0628f.f2334a;
                            try {
                                Trace.beginSection(((Object) C0575p.c(x10.f12756a)) + "#availableCaptureRequestKeys");
                                List<CaptureRequest.Key<?>> availableCaptureRequestKeys = x10.f12757b.getAvailableCaptureRequestKeys();
                                if (availableCaptureRequestKeys == null) {
                                    availableCaptureRequestKeys = EmptyList.f31207a;
                                }
                                return CollectionsKt.l0(availableCaptureRequestKeys);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e10) {
                            G.i.f2339a.getClass();
                            if (G.i.f2342d) {
                                Log.w("CXCP", "Failed to getAvailableCaptureRequestKeys from " + ((Object) C0575p.c(x10.f12756a)), e10);
                            }
                            return EmptySet.f31178a;
                        }
                    default:
                        if (Build.VERSION.SDK_INT < 28) {
                            return EmptySet.f31178a;
                        }
                        try {
                            C0628f c0628f2 = C0628f.f2334a;
                            try {
                                Trace.beginSection("Camera-" + x10.f12756a + "#availablePhysicalCameraRequestKeys");
                                CameraCharacteristics cameraCharacteristics = x10.f12757b;
                                int i11 = C1403w.f13083a;
                                Intrinsics.checkNotNullParameter(cameraCharacteristics, "cameraCharacteristics");
                                Iterable availablePhysicalCameraRequestKeys = cameraCharacteristics.getAvailablePhysicalCameraRequestKeys();
                                if (availablePhysicalCameraRequestKeys == null) {
                                    availablePhysicalCameraRequestKeys = EmptyList.f31207a;
                                }
                                return CollectionsKt.l0(availablePhysicalCameraRequestKeys);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e11) {
                            G.i.f2339a.getClass();
                            if (G.i.f2342d) {
                                Log.w("CXCP", "Failed to getAvailablePhysicalCameraRequestKeys from Camera-" + x10.f12756a, e11);
                            }
                            return EmptySet.f31178a;
                        }
                }
            }
        });
        final int i11 = 1;
        this.f12766k = kotlin.m.a(lazyThreadSafetyMode, new Function0(this) { // from class: androidx.camera.camera2.pipe.compat.U

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ X f12744b;

            {
                this.f12744b = this;
            }

            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() {
                X x10 = this.f12744b;
                switch (i11) {
                    case 0:
                        try {
                            C0628f c0628f = C0628f.f2334a;
                            try {
                                Trace.beginSection("Camera-" + ((Object) C0575p.c(x10.f12756a)) + "#supportedExtensions");
                                return x10.f12758c.c(x10.f12756a);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e10) {
                            G.i.f2339a.getClass();
                            if (G.i.f2342d) {
                                Log.w("CXCP", "Failed to getSupportedExtensions from Camera-" + ((Object) C0575p.c(x10.f12756a)), e10);
                            }
                            return EmptySet.f31178a;
                        }
                    case 1:
                        try {
                            C0628f c0628f2 = C0628f.f2334a;
                            try {
                                Trace.beginSection(((Object) C0575p.c(x10.f12756a)) + "#availableCaptureResultKeys");
                                List<CaptureResult.Key<?>> availableCaptureResultKeys = x10.f12757b.getAvailableCaptureResultKeys();
                                if (availableCaptureResultKeys == null) {
                                    availableCaptureResultKeys = EmptyList.f31207a;
                                }
                                return CollectionsKt.l0(availableCaptureResultKeys);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e11) {
                            G.i.f2339a.getClass();
                            if (G.i.f2342d) {
                                Log.w("CXCP", "Failed to getAvailableCaptureResultKeys from " + ((Object) C0575p.c(x10.f12756a)), e11);
                            }
                            return EmptySet.f31178a;
                        }
                    default:
                        if (Build.VERSION.SDK_INT < 35) {
                            return EmptySet.f31178a;
                        }
                        try {
                            C0628f c0628f3 = C0628f.f2334a;
                            try {
                                Trace.beginSection("Camera-" + x10.f12756a + "#getAvailableSessionCharacteristicsKeys");
                                CameraCharacteristics cameraCharacteristics = x10.f12757b;
                                int i12 = E.f12543a;
                                Intrinsics.checkNotNullParameter(cameraCharacteristics, "cameraCharacteristics");
                                Iterable availableSessionCharacteristicsKeys = cameraCharacteristics.getAvailableSessionCharacteristicsKeys();
                                if (availableSessionCharacteristicsKeys == null) {
                                    availableSessionCharacteristicsKeys = EmptyList.f31207a;
                                }
                                return CollectionsKt.l0(availableSessionCharacteristicsKeys);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e12) {
                            G.i.f2339a.getClass();
                            if (G.i.f2342d) {
                                Log.w("CXCP", "Failed to getAvailableSessionCharacteristicsKeys from Camera-" + x10.f12756a, e12);
                            }
                            return EmptySet.f31178a;
                        }
                }
            }
        });
        this.f12767l = kotlin.m.a(lazyThreadSafetyMode, new Function0(this) { // from class: androidx.camera.camera2.pipe.compat.V

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ X f12751b;

            {
                this.f12751b = this;
            }

            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() {
                X x10 = this.f12751b;
                switch (i11) {
                    case 0:
                        try {
                            C0628f c0628f = C0628f.f2334a;
                            try {
                                Trace.beginSection(((Object) C0575p.c(x10.f12756a)) + "#keys");
                                List<CameraCharacteristics.Key<?>> keys = x10.f12757b.getKeys();
                                if (keys == null) {
                                    keys = EmptyList.f31207a;
                                }
                                return CollectionsKt.l0(keys);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e10) {
                            G.i.f2339a.getClass();
                            if (G.i.f2342d) {
                                Log.w("CXCP", "Failed to getKeys from " + ((Object) C0575p.c(x10.f12756a)) + '}', e10);
                            }
                            return EmptySet.f31178a;
                        }
                    case 1:
                        if (Build.VERSION.SDK_INT < 28) {
                            return EmptySet.f31178a;
                        }
                        try {
                            C0628f c0628f2 = C0628f.f2334a;
                            try {
                                Trace.beginSection(((Object) C0575p.c(x10.f12756a)) + "#physicalCameraIds");
                                CameraCharacteristics cameraCharacteristics = x10.f12757b;
                                int i12 = C1403w.f13083a;
                                Intrinsics.checkNotNullParameter(cameraCharacteristics, "cameraCharacteristics");
                                Iterable<String> physicalCameraIds = cameraCharacteristics.getPhysicalCameraIds();
                                Intrinsics.checkNotNullExpressionValue(physicalCameraIds, "getPhysicalCameraIds(...)");
                                G.i.f2339a.getClass();
                                if (G.i.f2341c) {
                                    Log.i("CXCP", "Loaded physicalCameraIds from " + ((Object) C0575p.c(x10.f12756a)) + ": " + physicalCameraIds);
                                }
                                if (physicalCameraIds == null) {
                                    physicalCameraIds = EmptySet.f31178a;
                                }
                                ArrayList arrayList = new ArrayList(p174kotlin.collections.q.m(physicalCameraIds, 10));
                                for (String str : physicalCameraIds) {
                                    C0575p.b(str);
                                    arrayList.add(C0575p.a(str));
                                }
                                return CollectionsKt.l0(arrayList);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e11) {
                            G.i.f2339a.getClass();
                            if (G.i.f2342d) {
                                Log.w("CXCP", "Failed to getPhysicalCameraIds from " + ((Object) C0575p.c(x10.f12756a)), e11);
                            }
                            return EmptySet.f31178a;
                        } catch (NullPointerException e12) {
                            G.i.f2339a.getClass();
                            if (G.i.f2342d) {
                                Log.w("CXCP", "Failed to getPhysicalCameraIds from " + ((Object) C0575p.c(x10.f12756a)), e12);
                            }
                            return EmptySet.f31178a;
                        }
                    default:
                        if (Build.VERSION.SDK_INT < 28) {
                            return EmptySet.f31178a;
                        }
                        try {
                            C0628f c0628f3 = C0628f.f2334a;
                            try {
                                Trace.beginSection("Camera-" + x10.f12756a + "#availableSessionKeys");
                                CameraCharacteristics cameraCharacteristics2 = x10.f12757b;
                                int i13 = C1403w.f13083a;
                                Intrinsics.checkNotNullParameter(cameraCharacteristics2, "cameraCharacteristics");
                                Iterable availableSessionKeys = cameraCharacteristics2.getAvailableSessionKeys();
                                if (availableSessionKeys == null) {
                                    availableSessionKeys = EmptyList.f31207a;
                                }
                                return CollectionsKt.l0(availableSessionKeys);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e13) {
                            G.i.f2339a.getClass();
                            if (G.i.f2342d) {
                                Log.w("CXCP", "Failed to getAvailableSessionKeys from Camera-" + x10.f12756a, e13);
                            }
                            return EmptySet.f31178a;
                        }
                }
            }
        });
        this.f12768m = kotlin.m.a(lazyThreadSafetyMode, new Function0(this) { // from class: androidx.camera.camera2.pipe.compat.W

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ X f12754b;

            {
                this.f12754b = this;
            }

            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() {
                X x10 = this.f12754b;
                switch (i11) {
                    case 0:
                        try {
                            C0628f c0628f = C0628f.f2334a;
                            try {
                                Trace.beginSection(((Object) C0575p.c(x10.f12756a)) + "#availableCaptureRequestKeys");
                                List<CaptureRequest.Key<?>> availableCaptureRequestKeys = x10.f12757b.getAvailableCaptureRequestKeys();
                                if (availableCaptureRequestKeys == null) {
                                    availableCaptureRequestKeys = EmptyList.f31207a;
                                }
                                return CollectionsKt.l0(availableCaptureRequestKeys);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e10) {
                            G.i.f2339a.getClass();
                            if (G.i.f2342d) {
                                Log.w("CXCP", "Failed to getAvailableCaptureRequestKeys from " + ((Object) C0575p.c(x10.f12756a)), e10);
                            }
                            return EmptySet.f31178a;
                        }
                    default:
                        if (Build.VERSION.SDK_INT < 28) {
                            return EmptySet.f31178a;
                        }
                        try {
                            C0628f c0628f2 = C0628f.f2334a;
                            try {
                                Trace.beginSection("Camera-" + x10.f12756a + "#availablePhysicalCameraRequestKeys");
                                CameraCharacteristics cameraCharacteristics = x10.f12757b;
                                int i12 = C1403w.f13083a;
                                Intrinsics.checkNotNullParameter(cameraCharacteristics, "cameraCharacteristics");
                                Iterable availablePhysicalCameraRequestKeys = cameraCharacteristics.getAvailablePhysicalCameraRequestKeys();
                                if (availablePhysicalCameraRequestKeys == null) {
                                    availablePhysicalCameraRequestKeys = EmptyList.f31207a;
                                }
                                return CollectionsKt.l0(availablePhysicalCameraRequestKeys);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e11) {
                            G.i.f2339a.getClass();
                            if (G.i.f2342d) {
                                Log.w("CXCP", "Failed to getAvailablePhysicalCameraRequestKeys from Camera-" + x10.f12756a, e11);
                            }
                            return EmptySet.f31178a;
                        }
                }
            }
        });
        final int i12 = 2;
        this.f12769n = kotlin.m.a(lazyThreadSafetyMode, new Function0(this) { // from class: androidx.camera.camera2.pipe.compat.U

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ X f12744b;

            {
                this.f12744b = this;
            }

            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() {
                X x10 = this.f12744b;
                switch (i12) {
                    case 0:
                        try {
                            C0628f c0628f = C0628f.f2334a;
                            try {
                                Trace.beginSection("Camera-" + ((Object) C0575p.c(x10.f12756a)) + "#supportedExtensions");
                                return x10.f12758c.c(x10.f12756a);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e10) {
                            G.i.f2339a.getClass();
                            if (G.i.f2342d) {
                                Log.w("CXCP", "Failed to getSupportedExtensions from Camera-" + ((Object) C0575p.c(x10.f12756a)), e10);
                            }
                            return EmptySet.f31178a;
                        }
                    case 1:
                        try {
                            C0628f c0628f2 = C0628f.f2334a;
                            try {
                                Trace.beginSection(((Object) C0575p.c(x10.f12756a)) + "#availableCaptureResultKeys");
                                List<CaptureResult.Key<?>> availableCaptureResultKeys = x10.f12757b.getAvailableCaptureResultKeys();
                                if (availableCaptureResultKeys == null) {
                                    availableCaptureResultKeys = EmptyList.f31207a;
                                }
                                return CollectionsKt.l0(availableCaptureResultKeys);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e11) {
                            G.i.f2339a.getClass();
                            if (G.i.f2342d) {
                                Log.w("CXCP", "Failed to getAvailableCaptureResultKeys from " + ((Object) C0575p.c(x10.f12756a)), e11);
                            }
                            return EmptySet.f31178a;
                        }
                    default:
                        if (Build.VERSION.SDK_INT < 35) {
                            return EmptySet.f31178a;
                        }
                        try {
                            C0628f c0628f3 = C0628f.f2334a;
                            try {
                                Trace.beginSection("Camera-" + x10.f12756a + "#getAvailableSessionCharacteristicsKeys");
                                CameraCharacteristics cameraCharacteristics = x10.f12757b;
                                int i13 = E.f12543a;
                                Intrinsics.checkNotNullParameter(cameraCharacteristics, "cameraCharacteristics");
                                Iterable availableSessionCharacteristicsKeys = cameraCharacteristics.getAvailableSessionCharacteristicsKeys();
                                if (availableSessionCharacteristicsKeys == null) {
                                    availableSessionCharacteristicsKeys = EmptyList.f31207a;
                                }
                                return CollectionsKt.l0(availableSessionCharacteristicsKeys);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e12) {
                            G.i.f2339a.getClass();
                            if (G.i.f2342d) {
                                Log.w("CXCP", "Failed to getAvailableSessionCharacteristicsKeys from Camera-" + x10.f12756a, e12);
                            }
                            return EmptySet.f31178a;
                        }
                }
            }
        });
        this.f12770o = kotlin.m.a(lazyThreadSafetyMode, new Function0(this) { // from class: androidx.camera.camera2.pipe.compat.V

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ X f12751b;

            {
                this.f12751b = this;
            }

            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() {
                X x10 = this.f12751b;
                switch (i12) {
                    case 0:
                        try {
                            C0628f c0628f = C0628f.f2334a;
                            try {
                                Trace.beginSection(((Object) C0575p.c(x10.f12756a)) + "#keys");
                                List<CameraCharacteristics.Key<?>> keys = x10.f12757b.getKeys();
                                if (keys == null) {
                                    keys = EmptyList.f31207a;
                                }
                                return CollectionsKt.l0(keys);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e10) {
                            G.i.f2339a.getClass();
                            if (G.i.f2342d) {
                                Log.w("CXCP", "Failed to getKeys from " + ((Object) C0575p.c(x10.f12756a)) + '}', e10);
                            }
                            return EmptySet.f31178a;
                        }
                    case 1:
                        if (Build.VERSION.SDK_INT < 28) {
                            return EmptySet.f31178a;
                        }
                        try {
                            C0628f c0628f2 = C0628f.f2334a;
                            try {
                                Trace.beginSection(((Object) C0575p.c(x10.f12756a)) + "#physicalCameraIds");
                                CameraCharacteristics cameraCharacteristics = x10.f12757b;
                                int i13 = C1403w.f13083a;
                                Intrinsics.checkNotNullParameter(cameraCharacteristics, "cameraCharacteristics");
                                Iterable<String> physicalCameraIds = cameraCharacteristics.getPhysicalCameraIds();
                                Intrinsics.checkNotNullExpressionValue(physicalCameraIds, "getPhysicalCameraIds(...)");
                                G.i.f2339a.getClass();
                                if (G.i.f2341c) {
                                    Log.i("CXCP", "Loaded physicalCameraIds from " + ((Object) C0575p.c(x10.f12756a)) + ": " + physicalCameraIds);
                                }
                                if (physicalCameraIds == null) {
                                    physicalCameraIds = EmptySet.f31178a;
                                }
                                ArrayList arrayList = new ArrayList(p174kotlin.collections.q.m(physicalCameraIds, 10));
                                for (String str : physicalCameraIds) {
                                    C0575p.b(str);
                                    arrayList.add(C0575p.a(str));
                                }
                                return CollectionsKt.l0(arrayList);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e11) {
                            G.i.f2339a.getClass();
                            if (G.i.f2342d) {
                                Log.w("CXCP", "Failed to getPhysicalCameraIds from " + ((Object) C0575p.c(x10.f12756a)), e11);
                            }
                            return EmptySet.f31178a;
                        } catch (NullPointerException e12) {
                            G.i.f2339a.getClass();
                            if (G.i.f2342d) {
                                Log.w("CXCP", "Failed to getPhysicalCameraIds from " + ((Object) C0575p.c(x10.f12756a)), e12);
                            }
                            return EmptySet.f31178a;
                        }
                    default:
                        if (Build.VERSION.SDK_INT < 28) {
                            return EmptySet.f31178a;
                        }
                        try {
                            C0628f c0628f3 = C0628f.f2334a;
                            try {
                                Trace.beginSection("Camera-" + x10.f12756a + "#availableSessionKeys");
                                CameraCharacteristics cameraCharacteristics2 = x10.f12757b;
                                int i14 = C1403w.f13083a;
                                Intrinsics.checkNotNullParameter(cameraCharacteristics2, "cameraCharacteristics");
                                Iterable availableSessionKeys = cameraCharacteristics2.getAvailableSessionKeys();
                                if (availableSessionKeys == null) {
                                    availableSessionKeys = EmptyList.f31207a;
                                }
                                return CollectionsKt.l0(availableSessionKeys);
                            } finally {
                                Trace.endSection();
                            }
                        } catch (AssertionError e13) {
                            G.i.f2339a.getClass();
                            if (G.i.f2342d) {
                                Log.w("CXCP", "Failed to getAvailableSessionKeys from Camera-" + x10.f12756a, e13);
                            }
                            return EmptySet.f31178a;
                        }
                }
            }
        });
    }

    public /* synthetic */ X(String str, boolean z10, CameraCharacteristics cameraCharacteristics, InterfaceC1408y0 interfaceC1408y0, Map map, Set set, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z10, cameraCharacteristics, interfaceC1408y0, map, set);
    }

    public static Object e(CameraCharacteristics cameraCharacteristics, CameraCharacteristics.Key key) {
        try {
            return cameraCharacteristics.get(key);
        } catch (AssertionError unused) {
            throw new IllegalStateException("Failed to get characteristic for " + key + ": Framework throw an AssertionError");
        }
    }

    @Override // androidx.camera.camera2.pipe.g
    public final <T> T B0(@NotNull CameraCharacteristics.Key<T> key, T t10) {
        Intrinsics.checkNotNullParameter(key, "key");
        T t11 = (T) l0(key);
        return t11 == null ? t10 : t11;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Zc.l, java.lang.Object] */
    @Override // androidx.camera.camera2.pipe.g
    @NotNull
    public final Set<CaptureRequest.Key<?>> G0() {
        return (Set) this.f12770o.getValue();
    }

    @Override // androidx.camera.camera2.pipe.g
    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getF12756a() {
        return this.f12756a;
    }

    @Override // androidx.camera.camera2.pipe.g
    @NotNull
    public final InterfaceC0574o i0(int i10) {
        InterfaceC0574o interfaceC0574oB;
        synchronized (this.f12762g) {
            interfaceC0574oB = this.f12762g.get(Integer.valueOf(i10));
        }
        if (interfaceC0574oB == null) {
            interfaceC0574oB = this.f12758c.b(i10, this.f12756a);
            synchronized (this.f12762g) {
                this.f12762g.put(Integer.valueOf(i10), interfaceC0574oB);
                Unit unit = Unit.f31176a;
            }
        }
        return interfaceC0574oB;
    }

    @Override // androidx.camera.camera2.pipe.g
    @NotNull
    public final androidx.camera.camera2.pipe.g j(@NotNull String cameraId) {
        Intrinsics.checkNotNullParameter(cameraId, "cameraId");
        if (r().contains(C0575p.a(cameraId))) {
            return this.f12758c.a(cameraId);
        }
        throw new IllegalStateException((((Object) C0575p.c(cameraId)) + " is not a valid physical camera on " + this).toString());
    }

    @Override // E.U
    @Nullable
    public final <T> T l(@NotNull p174kotlin.reflect.c<T> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (!Intrinsics.a(type, p174kotlin.jvm.internal.J.f31221a.b(CameraCharacteristics.class))) {
            return null;
        }
        T t10 = (T) this.f12757b;
        Intrinsics.d(t10, "null cannot be cast to non-null type T of androidx.camera.camera2.pipe.compat.Camera2CameraMetadata.unwrapAs");
        return t10;
    }

    @Override // androidx.camera.camera2.pipe.g
    @Nullable
    public final <T> T l0(@NotNull CameraCharacteristics.Key<T> key) {
        T t10;
        Intrinsics.checkNotNullParameter(key, "key");
        if (this.f12760e.contains(key)) {
            return (T) e(this.f12757b, key);
        }
        synchronized (this.f12761f) {
            t10 = (T) this.f12761f.get(key);
        }
        if (t10 == null && (t10 = (T) e(this.f12757b, key)) != null) {
            synchronized (this.f12761f) {
                this.f12761f.put((CameraCharacteristics.Key<?>) key, t10);
                Unit unit = Unit.f31176a;
            }
        }
        return t10;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Zc.l, java.lang.Object] */
    @Override // androidx.camera.camera2.pipe.g
    @NotNull
    public final Set<Integer> o0() {
        return (Set) this.f12763h.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Zc.l, java.lang.Object] */
    @Override // androidx.camera.camera2.pipe.g
    @NotNull
    public final Set<C0575p> r() {
        return (Set) this.f12767l.getValue();
    }
}
