package androidx.camera.camera2.pipe.compat;

import E.C0573n;
import E.C0575p;
import E.C0579u;
import E.InterfaceC0574o;
import E0.C0585f;
import G.C0628f;
import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraExtensionCharacteristics;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import android.os.Trace;
import android.util.ArrayMap;
import android.util.Log;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.EmptySet;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3279g;

/* JADX INFO: renamed from: androidx.camera.camera2.pipe.compat.x0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Camera2MetadataCache.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B3\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/camera/camera2/pipe/compat/x0;", "Landroidx/camera/camera2/pipe/compat/y0;", "Landroid/content/Context;", "cameraPipeContext", "LG/y;", "threads", "LG/n;", "permissions", "Landroidx/camera/camera2/pipe/h$c;", "cameraMetadataConfig", "LG/z;", "timeSource", "<init>", "(Landroid/content/Context;LG/y;LG/n;Landroidx/camera/camera2/pipe/h$c;LG/z;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1406x0 implements InterfaceC1408y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Context f13097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final G.y f13098b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final G.n f13099c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final androidx.camera.camera2.pipe.h.c f13100d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final G.z f13101e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final ArrayMap<String, androidx.camera.camera2.pipe.g> f13102f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final ArrayMap<String, InterfaceC0574o> f13103g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final ArrayMap<String, CameraExtensionCharacteristics> f13104h;

    public C1406x0(@NotNull Context cameraPipeContext, @NotNull G.y threads, @NotNull G.n permissions, @NotNull androidx.camera.camera2.pipe.h.c cameraMetadataConfig, @NotNull G.z timeSource) {
        Intrinsics.checkNotNullParameter(cameraPipeContext, "cameraPipeContext");
        Intrinsics.checkNotNullParameter(threads, "threads");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(cameraMetadataConfig, "cameraMetadataConfig");
        Intrinsics.checkNotNullParameter(timeSource, "timeSource");
        this.f13097a = cameraPipeContext;
        this.f13098b = threads;
        this.f13099c = permissions;
        this.f13100d = cameraMetadataConfig;
        this.f13101e = timeSource;
        this.f13102f = new ArrayMap<>();
        this.f13103g = new ArrayMap<>();
        this.f13104h = new ArrayMap<>();
    }

    public static final T e(C1406x0 c1406x0, String str, boolean z10, int i10) {
        String str2;
        c1406x0.getClass();
        int i11 = G.B.f2310a;
        G.z zVar = c1406x0.f13101e;
        long jA = zVar.a();
        C0628f c0628f = C0628f.f2334a;
        try {
            Trace.beginSection(((Object) C0575p.c(str)) + "#readCameraExtensionMetadata");
            try {
                G.i.f2339a.getClass();
                if (G.i.f2340b) {
                    Log.d("CXCP", "Loading extension metadata for " + ((Object) C0575p.c(str)));
                }
                T t10 = new T(str, z10, i10, c1406x0.h(str), p174kotlin.collections.I.f(), null);
                if (G.i.f2341c) {
                    long jA2 = zVar.a() - jA;
                    int i12 = G.g.f2336b;
                    if (!z10) {
                        str2 = "";
                    } else {
                        if (!z10) {
                            throw new NoWhenBranchMatchedException();
                        }
                        str2 = " (redacted)";
                    }
                    StringBuilder sb2 = new StringBuilder("Loaded extension metadata for ");
                    sb2.append((Object) C0575p.c(str));
                    sb2.append(" in ");
                    String str3 = String.format(null, "%.3f ms", Arrays.copyOf(new Object[]{Double.valueOf(jA2 / 1000000.0d)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                    sb2.append(str3);
                    sb2.append(str2);
                    Log.i("CXCP", sb2.toString());
                }
                Trace.endSection();
                return t10;
            } catch (Throwable th) {
                throw new IllegalStateException("Failed to load extension metadata for " + ((Object) C0575p.c(str)) + '!', th);
            }
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    public static final X f(C1406x0 c1406x0, String str, boolean z10) {
        Set<CameraCharacteristics.Key<?>> setG;
        String str2;
        c1406x0.getClass();
        int i10 = G.B.f2310a;
        G.z zVar = c1406x0.f13101e;
        long jA = zVar.a();
        C0628f c0628f = C0628f.f2334a;
        try {
            Trace.beginSection(((Object) C0575p.c(str)) + "#readCameraMetadata");
            try {
                G.i.f2339a.getClass();
                if (G.i.f2340b) {
                    Log.d("CXCP", "Loading metadata for " + ((Object) C0575p.c(str)));
                }
                Object systemService = c1406x0.f13097a.getSystemService("camera");
                Intrinsics.d(systemService, "null cannot be cast to non-null type android.hardware.camera2.CameraManager");
                CameraCharacteristics cameraCharacteristics = ((CameraManager) systemService).getCameraCharacteristics(str);
                Intrinsics.checkNotNullExpressionValue(cameraCharacteristics, "getCameraCharacteristics(...)");
                if (cameraCharacteristics == null) {
                    throw new IllegalStateException(("Failed to get CameraCharacteristics for " + ((Object) C0575p.c(str)) + '!').toString());
                }
                boolean z11 = Build.VERSION.SDK_INT >= 32 && cameraCharacteristics.get(CameraCharacteristics.INFO_DEVICE_STATE_SENSOR_ORIENTATION_MAP) != null;
                androidx.camera.camera2.pipe.h.c cVar = c1406x0.f13100d;
                if (z11) {
                    Set<CameraCharacteristics.Key<?>> set = cVar.f13142b.get(C0575p.a(str));
                    if (set == null) {
                        set = EmptySet.f31178a;
                    }
                    setG = p174kotlin.collections.O.g(set, CameraCharacteristics.SENSOR_ORIENTATION);
                } else {
                    setG = cVar.f13142b.get(C0575p.a(str));
                }
                X x10 = new X(str, z10, cameraCharacteristics, c1406x0, p174kotlin.collections.I.f(), setG == null ? cVar.f13141a : p174kotlin.collections.O.f(cVar.f13141a, setG), null);
                if (G.i.f2341c) {
                    long jA2 = zVar.a() - jA;
                    int i11 = G.g.f2336b;
                    if (!z10) {
                        str2 = "";
                    } else {
                        if (!z10) {
                            throw new NoWhenBranchMatchedException();
                        }
                        str2 = " (redacted)";
                    }
                    StringBuilder sb2 = new StringBuilder("Loaded metadata for ");
                    sb2.append((Object) C0575p.c(str));
                    sb2.append(" in ");
                    String str3 = String.format(null, "%.3f ms", Arrays.copyOf(new Object[]{Double.valueOf(jA2 / 1000000.0d)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                    sb2.append(str3);
                    sb2.append(str2);
                    Log.i("CXCP", sb2.toString());
                }
                Trace.endSection();
                return x10;
            } catch (Throwable th) {
                C0573n.f1426b.getClass();
                if (C0573n.a.c(th)) {
                    throw new C0579u("Failed to load metadata: Do Not Disturb mode is on!");
                }
                throw new IllegalStateException("Failed to load metadata for " + ((Object) C0575p.c(str)) + '!', th);
            }
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    public static final boolean g(C1406x0 c1406x0) {
        boolean z10;
        G.n nVar = c1406x0.f13099c;
        nVar.getClass();
        if (Intrinsics.a(Build.FINGERPRINT, "robolectric")) {
            z10 = true;
        } else {
            if (!nVar.f2353b) {
                C0628f c0628f = C0628f.f2334a;
                Trace.beginSection("CXCP#checkCameraPermission");
                if (nVar.f2352a.checkSelfPermission("android.permission.CAMERA") == 0) {
                    nVar.f2353b = true;
                }
                Trace.endSection();
            }
            z10 = nVar.f2353b;
        }
        return !z10;
    }

    @Override // androidx.camera.camera2.pipe.compat.InterfaceC1408y0
    @NotNull
    public final androidx.camera.camera2.pipe.g a(@NotNull String cameraId) {
        androidx.camera.camera2.pipe.g gVarF;
        Intrinsics.checkNotNullParameter(cameraId, "cameraId");
        C0628f c0628f = C0628f.f2334a;
        try {
            Trace.beginSection(((Object) C0575p.c(cameraId)) + "#awaitMetadata");
            synchronized (this.f13102f) {
                try {
                    gVarF = this.f13102f.get(cameraId);
                    if (gVarF == null) {
                        if (g(this)) {
                            Unit unit = Unit.f31176a;
                            gVarF = f(this, cameraId, true);
                        } else {
                            gVarF = f(this, cameraId, false);
                            this.f13102f.put(cameraId, gVarF);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            Trace.endSection();
            return gVarF;
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    @Override // androidx.camera.camera2.pipe.compat.InterfaceC1408y0
    @NotNull
    public final InterfaceC0574o b(int i10, @NotNull String cameraId) throws Exception {
        InterfaceC0574o interfaceC0574oE;
        Intrinsics.checkNotNullParameter(cameraId, "cameraId");
        int i11 = Build.VERSION.SDK_INT;
        if (i11 < 31) {
            throw new Exception(Dc.a.k(i11, "Extension sessions are only supported on Android S or higher. Device SDK is "));
        }
        C0628f c0628f = C0628f.f2334a;
        try {
            Trace.beginSection(((Object) C0575p.c(cameraId)) + "#awaitExtensionMetadata");
            synchronized (this.f13103g) {
                try {
                    interfaceC0574oE = this.f13103g.get(cameraId);
                    if (interfaceC0574oE == null) {
                        if (g(this)) {
                            Unit unit = Unit.f31176a;
                            interfaceC0574oE = e(this, cameraId, true, i10);
                        } else {
                            interfaceC0574oE = e(this, cameraId, false, i10);
                            this.f13103g.put(cameraId, interfaceC0574oE);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            Trace.endSection();
            return interfaceC0574oE;
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    @Override // androidx.camera.camera2.pipe.compat.InterfaceC1408y0
    @NotNull
    public final Set<Integer> c(@NotNull String cameraId) throws CameraAccessException {
        Intrinsics.checkNotNullParameter(cameraId, "cameraId");
        if (Build.VERSION.SDK_INT < 31) {
            return EmptySet.f31178a;
        }
        CameraExtensionCharacteristics extensionCharacteristics = h(cameraId);
        int i10 = C1409z.f13117a;
        Intrinsics.checkNotNullParameter(extensionCharacteristics, "extensionCharacteristics");
        List supportedExtensions = extensionCharacteristics.getSupportedExtensions();
        Intrinsics.checkNotNullExpressionValue(supportedExtensions, "getSupportedExtensions(...)");
        return CollectionsKt.l0(supportedExtensions);
    }

    @Override // androidx.camera.camera2.pipe.compat.InterfaceC1408y0
    @Nullable
    public final Object d(@NotNull String str, @NotNull O0 o10) {
        synchronized (this.f13102f) {
            androidx.camera.camera2.pipe.g gVar = this.f13102f.get(str);
            if (gVar != null) {
                return gVar;
            }
            Unit unit = Unit.f31176a;
            return C3279g.h(this.f13098b.f2395f, new C1404w0(this, str, null), o10);
        }
    }

    public final CameraExtensionCharacteristics h(String cameraId) throws CameraAccessException {
        synchronized (this.f13104h) {
            CameraExtensionCharacteristics cameraExtensionCharacteristicsF = C0585f.f(this.f13104h.get(cameraId));
            if (cameraExtensionCharacteristicsF != null) {
                return cameraExtensionCharacteristicsF;
            }
            Unit unit = Unit.f31176a;
            G.i.f2339a.getClass();
            if (G.i.f2340b) {
                Log.d("CXCP", "Retrieving CameraExtensionCharacteristics for " + ((Object) C0575p.c(cameraId)));
            }
            Object systemService = this.f13097a.getSystemService("camera");
            Intrinsics.d(systemService, "null cannot be cast to non-null type android.hardware.camera2.CameraManager");
            CameraManager cameraManager = (CameraManager) systemService;
            int i10 = C1409z.f13117a;
            Intrinsics.checkNotNullParameter(cameraManager, "cameraManager");
            Intrinsics.checkNotNullParameter(cameraId, "cameraId");
            CameraExtensionCharacteristics cameraExtensionCharacteristics = cameraManager.getCameraExtensionCharacteristics(cameraId);
            Intrinsics.checkNotNullExpressionValue(cameraExtensionCharacteristics, "getCameraExtensionCharacteristics(...)");
            if (cameraExtensionCharacteristics != null) {
                return cameraExtensionCharacteristics;
            }
            throw new IllegalStateException(("Failed to get CameraExtensionCharacteristics for " + ((Object) C0575p.c(cameraId)) + '!').toString());
        }
    }
}
