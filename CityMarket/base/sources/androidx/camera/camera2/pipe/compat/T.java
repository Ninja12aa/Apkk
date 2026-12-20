package androidx.camera.camera2.pipe.compat;

import E.C0575p;
import E.InterfaceC0574o;
import E0.C0584e;
import G.C0628f;
import android.hardware.camera2.CameraExtensionCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.os.Build;
import android.os.Trace;
import android.util.Log;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.LazyThreadSafetyMode;
import p174kotlin.Metadata;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.EmptySet;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Camera2CameraExtensionMetadata.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0018\u0010\r\u001a\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\n¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/camera/camera2/pipe/compat/T;", "LE/o;", "LE/p;", "camera", "", "isRedacted", "", "cameraExtension", "Landroid/hardware/camera2/CameraExtensionCharacteristics;", "extensionCharacteristics", "", "Landroidx/camera/camera2/pipe/q$a;", "", "metadata", "<init>", "(Ljava/lang/String;ZILandroid/hardware/camera2/CameraExtensionCharacteristics;Ljava/util/Map;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class T implements InterfaceC0574o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f12729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12730b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final CameraExtensionCharacteristics f12731c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Map<androidx.camera.camera2.pipe.q.a<?>, Object> f12732d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final Object f12733e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final Object f12734f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final Object f12735g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final Object f12736h;

    /* JADX INFO: compiled from: Lazy.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a implements Function0<Set<? extends CaptureRequest.Key<Object>>> {
        public a(T t10) {
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final Set<? extends CaptureRequest.Key<Object>> invoke() {
            Set<? extends CaptureRequest.Key<Object>> setL0;
            StringBuilder sb2 = new StringBuilder();
            T t10 = T.this;
            sb2.append((Object) C0575p.c(t10.f12729a));
            sb2.append("#availableCaptureRequestKeys");
            String string = sb2.toString();
            try {
                C0628f c0628f = C0628f.f2334a;
                try {
                    Trace.beginSection(string);
                    if (Build.VERSION.SDK_INT >= 33) {
                        CameraExtensionCharacteristics extensionCharacteristics = t10.f12731c;
                        int i10 = t10.f12730b;
                        A a10 = A.f12482a;
                        Intrinsics.checkNotNullParameter(extensionCharacteristics, "extensionCharacteristics");
                        Set availableCaptureRequestKeys = extensionCharacteristics.getAvailableCaptureRequestKeys(i10);
                        Intrinsics.checkNotNullExpressionValue(availableCaptureRequestKeys, "getAvailableCaptureRequestKeys(...)");
                        setL0 = CollectionsKt.l0(availableCaptureRequestKeys);
                    } else {
                        setL0 = EmptySet.f31178a;
                    }
                    if (setL0 == null) {
                        setL0 = EmptySet.f31178a;
                    }
                    return setL0;
                } finally {
                    Trace.endSection();
                }
            } catch (Throwable th) {
                G.i.f2339a.getClass();
                if (G.i.f2342d) {
                    Log.w("CXCP", "Failed to get " + string + "! Caching {} and ignoring exception.", th);
                }
                return EmptySet.f31178a;
            }
        }
    }

    /* JADX INFO: compiled from: Lazy.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements Function0<Set<? extends CaptureResult.Key<Object>>> {
        public b(T t10) {
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final Set<? extends CaptureResult.Key<Object>> invoke() {
            Set<? extends CaptureResult.Key<Object>> setL0;
            StringBuilder sb2 = new StringBuilder();
            T t10 = T.this;
            sb2.append((Object) C0575p.c(t10.f12729a));
            sb2.append("#availableCaptureResultKeys");
            String string = sb2.toString();
            try {
                C0628f c0628f = C0628f.f2334a;
                try {
                    Trace.beginSection(string);
                    if (Build.VERSION.SDK_INT >= 33) {
                        CameraExtensionCharacteristics extensionCharacteristics = t10.f12731c;
                        int i10 = t10.f12730b;
                        A a10 = A.f12482a;
                        Intrinsics.checkNotNullParameter(extensionCharacteristics, "extensionCharacteristics");
                        Set availableCaptureResultKeys = extensionCharacteristics.getAvailableCaptureResultKeys(i10);
                        Intrinsics.checkNotNullExpressionValue(availableCaptureResultKeys, "getAvailableCaptureResultKeys(...)");
                        setL0 = CollectionsKt.l0(availableCaptureResultKeys);
                    } else {
                        setL0 = EmptySet.f31178a;
                    }
                    if (setL0 == null) {
                        setL0 = EmptySet.f31178a;
                    }
                    return setL0;
                } finally {
                    Trace.endSection();
                }
            } catch (Throwable th) {
                G.i.f2339a.getClass();
                if (G.i.f2342d) {
                    Log.w("CXCP", "Failed to get " + string + "! Caching {} and ignoring exception.", th);
                }
                return EmptySet.f31178a;
            }
        }
    }

    /* JADX INFO: compiled from: Lazy.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c implements Function0<Boolean> {
        public c(T t10) {
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean zIsPostviewAvailable;
            StringBuilder sb2 = new StringBuilder();
            T t10 = T.this;
            sb2.append((Object) C0575p.c(t10.f12729a));
            sb2.append("#isPostviewSupported");
            String string = sb2.toString();
            boolean z10 = false;
            try {
                C0628f c0628f = C0628f.f2334a;
                try {
                    Trace.beginSection(string);
                    if (Build.VERSION.SDK_INT >= 34) {
                        CameraExtensionCharacteristics extensionCharacteristics = t10.f12731c;
                        int i10 = t10.f12730b;
                        int i11 = C.f12497a;
                        Intrinsics.checkNotNullParameter(extensionCharacteristics, "extensionCharacteristics");
                        zIsPostviewAvailable = extensionCharacteristics.isPostviewAvailable(i10);
                    } else {
                        zIsPostviewAvailable = false;
                    }
                    Trace.endSection();
                    z10 = zIsPostviewAvailable;
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            } catch (Throwable th2) {
                G.i.f2339a.getClass();
                if (G.i.f2342d) {
                    Log.w("CXCP", "Failed to get " + string + "! Caching false and ignoring exception.", th2);
                }
            }
            return Boolean.valueOf(z10);
        }
    }

    /* JADX INFO: compiled from: Lazy.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class d implements Function0<Boolean> {
        public d(T t10) {
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean zIsCaptureProcessProgressAvailable;
            StringBuilder sb2 = new StringBuilder();
            T t10 = T.this;
            sb2.append((Object) C0575p.c(t10.f12729a));
            sb2.append("#isCaptureProgressSupported");
            String string = sb2.toString();
            boolean z10 = false;
            try {
                C0628f c0628f = C0628f.f2334a;
                try {
                    Trace.beginSection(string);
                    if (Build.VERSION.SDK_INT >= 34) {
                        CameraExtensionCharacteristics extensionCharacteristics = t10.f12731c;
                        int i10 = t10.f12730b;
                        int i11 = C.f12497a;
                        Intrinsics.checkNotNullParameter(extensionCharacteristics, "extensionCharacteristics");
                        zIsCaptureProcessProgressAvailable = extensionCharacteristics.isCaptureProcessProgressAvailable(i10);
                    } else {
                        zIsCaptureProcessProgressAvailable = false;
                    }
                    Trace.endSection();
                    z10 = zIsCaptureProcessProgressAvailable;
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            } catch (Throwable th2) {
                G.i.f2339a.getClass();
                if (G.i.f2342d) {
                    Log.w("CXCP", "Failed to get " + string + "! Caching false and ignoring exception.", th2);
                }
            }
            return Boolean.valueOf(z10);
        }
    }

    private T(String camera, boolean z10, int i10, CameraExtensionCharacteristics extensionCharacteristics, Map<androidx.camera.camera2.pipe.q.a<?>, ? extends Object> metadata) {
        Intrinsics.checkNotNullParameter(camera, "camera");
        Intrinsics.checkNotNullParameter(extensionCharacteristics, "extensionCharacteristics");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        this.f12729a = camera;
        this.f12730b = i10;
        this.f12731c = extensionCharacteristics;
        this.f12732d = metadata;
        new LinkedHashMap();
        new LinkedHashMap();
        new LinkedHashMap();
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.f12733e = kotlin.m.a(lazyThreadSafetyMode, new a(this));
        this.f12734f = kotlin.m.a(lazyThreadSafetyMode, new b(this));
        this.f12735g = kotlin.m.a(lazyThreadSafetyMode, new c(this));
        this.f12736h = kotlin.m.a(lazyThreadSafetyMode, new d(this));
    }

    public /* synthetic */ T(String str, boolean z10, int i10, CameraExtensionCharacteristics cameraExtensionCharacteristics, Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z10, i10, cameraExtensionCharacteristics, map);
    }

    @Override // E.U
    @Nullable
    public final <T> T l(@NotNull p174kotlin.reflect.c<T> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (!Intrinsics.a(type, p174kotlin.jvm.internal.J.f31221a.b(C0584e.t()))) {
            return null;
        }
        T t10 = (T) this.f12731c;
        Intrinsics.d(t10, "null cannot be cast to non-null type T of androidx.camera.camera2.pipe.compat.Camera2CameraExtensionMetadata.unwrapAs");
        return t10;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Zc.l, java.lang.Object] */
    @Override // E.InterfaceC0574o
    public final boolean u() {
        return ((Boolean) this.f12735g.getValue()).booleanValue();
    }
}
