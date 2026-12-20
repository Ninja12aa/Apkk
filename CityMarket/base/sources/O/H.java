package O;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.camera.core.C1432t;
import androidx.camera.core.C1435w;
import androidx.camera.core.impl.CameraInternal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CameraValidator.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0003\b\t\nB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, d2 = {"LO/H;", "LO/G;", "Landroid/content/Context;", "context", "Landroidx/camera/core/w;", "availableCamerasSelector", "<init>", "(Landroid/content/Context;Landroidx/camera/core/w;)V", "c", "a", "b", "camera-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class H implements G {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f5281b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final c f5282c;

    /* JADX INFO: compiled from: CameraValidator.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LO/H$a;", "", "<init>", "()V", "camera-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final a f5283a = new a();

        private a() {
        }
    }

    /* JADX INFO: compiled from: CameraValidator.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LO/H$b;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "camera-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: CameraValidator.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LO/H$c;", "", "", "checkBack", "checkFront", "<init>", "(ZZ)V", "camera-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f5284a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f5285b;

        public c(boolean z10, boolean z11) {
            this.f5284a = z10;
            this.f5285b = z11;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f5284a == cVar.f5284a && this.f5285b == cVar.f5285b;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.f5285b) + (Boolean.hashCode(this.f5284a) * 31);
        }

        @NotNull
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("ValidationCriteria(checkBack=");
            sb2.append(this.f5284a);
            sb2.append(", checkFront=");
            return p183l7.i.j(sb2, this.f5285b, ')');
        }
    }

    static {
        new b(null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0020  */
    public H(@NotNull Context context, @Nullable C1435w c1435w) {
        boolean z10;
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z11 = false;
        if (Build.VERSION.SDK_INT >= 34) {
            a.f5283a.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            if (context.getDeviceId() != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        this.f5281b = z10;
        PackageManager packageManager = context.getPackageManager();
        Integer numB = c1435w != null ? c1435w.b() : null;
        boolean zHasSystemFeature = packageManager.hasSystemFeature("android.hardware.camera");
        boolean zHasSystemFeature2 = packageManager.hasSystemFeature("android.hardware.camera.front");
        boolean z12 = zHasSystemFeature && (numB == null || numB.intValue() == 1);
        if (zHasSystemFeature2 && (numB == null || numB.intValue() == 0)) {
            z11 = true;
        }
        this.f5282c = new c(z12, z11);
    }

    public static boolean b(Set set, C1435w c1435w) {
        try {
            c1435w.c(new LinkedHashSet<>(set));
            return true;
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }

    public final boolean c(@NotNull LinkedHashSet currentCameras, @NotNull Set removedCameras) {
        Intrinsics.checkNotNullParameter(currentCameras, "currentCameras");
        Intrinsics.checkNotNullParameter(removedCameras, "removedCameras");
        if (this.f5281b) {
            return false;
        }
        c cVar = this.f5282c;
        boolean z10 = cVar.f5284a;
        boolean z11 = cVar.f5285b;
        if (!z10 && !z11) {
            return false;
        }
        C1435w DEFAULT_BACK_CAMERA = C1435w.f13969d;
        Intrinsics.checkNotNullExpressionValue(DEFAULT_BACK_CAMERA, "DEFAULT_BACK_CAMERA");
        boolean zB = b(currentCameras, DEFAULT_BACK_CAMERA);
        C1435w DEFAULT_FRONT_CAMERA = C1435w.f13968c;
        Intrinsics.checkNotNullExpressionValue(DEFAULT_FRONT_CAMERA, "DEFAULT_FRONT_CAMERA");
        boolean zB2 = b(currentCameras, DEFAULT_FRONT_CAMERA);
        ArrayList arrayList = new ArrayList(p174kotlin.collections.q.m(removedCameras, 10));
        Iterator it = removedCameras.iterator();
        while (it.hasNext()) {
            arrayList.add(((C1432t) it.next()).a());
        }
        Set setL0 = CollectionsKt.l0(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : currentCameras) {
            if (!setL0.contains(((CameraInternal) obj).p().g())) {
                arrayList2.add(obj);
            }
        }
        Set setL1 = CollectionsKt.l0(arrayList2);
        C1435w DEFAULT_BACK_CAMERA2 = C1435w.f13969d;
        Intrinsics.checkNotNullExpressionValue(DEFAULT_BACK_CAMERA2, "DEFAULT_BACK_CAMERA");
        boolean zB3 = b(setL1, DEFAULT_BACK_CAMERA2);
        C1435w DEFAULT_FRONT_CAMERA2 = C1435w.f13968c;
        Intrinsics.checkNotNullExpressionValue(DEFAULT_FRONT_CAMERA2, "DEFAULT_FRONT_CAMERA");
        return (cVar.f5284a && zB && !zB3) || (z11 && zB2 && !b(setL1, DEFAULT_FRONT_CAMERA2));
    }

    public final void d(@NotNull D cameraRepository) throws G.a {
        Intrinsics.checkNotNullParameter(cameraRepository, "cameraRepository");
        if (this.f5281b) {
            androidx.camera.core.h0.a("CameraValidator", "Virtual device with " + cameraRepository.h().size() + " cameras. Skipping validation.");
            return;
        }
        androidx.camera.core.h0.a("CameraValidator", "Verifying camera lens facing on " + Build.DEVICE);
        c cVar = this.f5282c;
        if (cVar.f5284a) {
            try {
                Intrinsics.c(C1435w.f13969d.c(cameraRepository.h()));
            } catch (RuntimeException e10) {
                e = e10;
                androidx.camera.core.h0.g("CameraValidator", "Camera LENS_FACING_BACK verification failed", e);
            }
        }
        e = null;
        if (cVar.f5285b) {
            try {
                Intrinsics.c(C1435w.f13968c.c(cameraRepository.h()));
            } catch (RuntimeException e11) {
                androidx.camera.core.h0.g("CameraValidator", "Camera LENS_FACING_FRONT verification failed", e11);
                if (e == null) {
                    e = e11;
                }
            }
        }
        if (e != null) {
            throw new G.a("Expected camera missing from device.", cameraRepository.h().size(), e);
        }
    }
}
