package androidx.camera.camera2.pipe.compat;

import android.os.Build;
import androidx.camera.camera2.pipe.CameraGraph;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.collections.C2978n;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.camera.camera2.pipe.compat.z0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Camera2Quirks.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001:\u0001\bB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Landroidx/camera/camera2/pipe/compat/z0;", "", "Landroidx/camera/camera2/pipe/compat/y0;", "metadataProvider", "LE/S;", "strictMode", "<init>", "(Landroidx/camera/camera2/pipe/compat/y0;LE/S;)V", "a", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1410z0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final a f13118c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final Map<String, Set<String>> f13119d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final Object f13120e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final InterfaceC1408y0 f13121a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final E.S f13122b;

    /* JADX INFO: renamed from: androidx.camera.camera2.pipe.compat.z0$a */
    /* JADX INFO: compiled from: Camera2Quirks.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\"\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R&\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR&\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Landroidx/camera/camera2/pipe/compat/z0$a;", "", "<init>", "()V", "", "", "", "SHOULD_WAIT_FOR_REPEATING_DEVICE_MAP", "Ljava/util/Map;", "SM8150_DEVICES", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: androidx.camera.camera2.pipe.compat.z0$b */
    /* JADX INFO: compiled from: Camera2Quirks.kt */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f13123a;

        static {
            int[] iArr = new int[CameraGraph.RepeatingRequestRequirementsBeforeCapture.CompletionBehavior.values().length];
            try {
                iArr[CameraGraph.RepeatingRequestRequirementsBeforeCapture.CompletionBehavior.AT_LEAST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CameraGraph.RepeatingRequestRequirementsBeforeCapture.CompletionBehavior.EXACT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f13123a = iArr;
        }
    }

    static {
        String[] elements = {"oriole", "raven", "bluejay", "panther", "cheetah", "lynx"};
        Intrinsics.checkNotNullParameter(elements, "elements");
        f13119d = p174kotlin.collections.H.d(new Pair("Google", C2978n.I(elements)));
        String[] elements2 = {"pixel 4", "pixel 4 xl"};
        Intrinsics.checkNotNullParameter(elements2, "elements");
        f13120e = p174kotlin.collections.I.h(new Pair("google", C2978n.I(elements2)), new Pair("samsung", p174kotlin.collections.M.b("sm-g770f")));
    }

    public C1410z0(@NotNull InterfaceC1408y0 metadataProvider, @NotNull E.S strictMode) {
        Intrinsics.checkNotNullParameter(metadataProvider, "metadataProvider");
        Intrinsics.checkNotNullParameter(strictMode, "strictMode");
        this.f13121a = metadataProvider;
        this.f13122b = strictMode;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0027  */
    public final boolean a(@NotNull String cameraId) {
        boolean z10;
        Intrinsics.checkNotNullParameter(cameraId, "cameraId");
        if (this.f13122b.f1386a) {
            return false;
        }
        if (Build.VERSION.SDK_INT <= 32) {
            androidx.camera.camera2.pipe.g.a aVar = androidx.camera.camera2.pipe.g.f13131T2;
            androidx.camera.camera2.pipe.g gVarA = this.f13121a.a(cameraId);
            aVar.getClass();
            if (androidx.camera.camera2.pipe.g.a.c(gVarA)) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        return z10 || ("motorola".equalsIgnoreCase(Build.BRAND) && "moto e20".equalsIgnoreCase(Build.MODEL) && Intrinsics.a(cameraId, "1"));
    }
}
