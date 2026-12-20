package androidx.camera.camera2.impl;

import A.C0526k;
import A.C0532q;
import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Size;
import android.view.Display;
import androidx.camera.camera2.compat.quirk.ExtraCroppingQuirk;
import androidx.camera.camera2.compat.quirk.SmallDisplaySizeQuirk;
import androidx.camera.core.impl.SurfaceConfig;
import java.util.Arrays;
import java.util.Locale;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.camera.camera2.impl.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DisplayInfoManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0006B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Landroidx/camera/camera2/impl/g0;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "a", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1315g0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public static final a f12178g = new a(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public static final Size f12179h = new Size(1920, 1080);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public static final Size f12180i = new Size(320, 240);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public static final Size f12181j = new Size(640, 480);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public static volatile C1315g0 f12182k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final C0532q f12183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final C0526k f12184b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Object f12185c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public volatile Display[] f12186d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final DisplayManager f12187e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public volatile Size f12188f;

    /* JADX INFO: renamed from: androidx.camera.camera2.impl.g0$a */
    /* JADX INFO: compiled from: DisplayInfoManager.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0018\u0010\n\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/camera/camera2/impl/g0$a;", "", "<init>", "()V", "Landroid/util/Size;", "MAX_PREVIEW_SIZE", "Landroid/util/Size;", "ABNORMAL_DISPLAY_SIZE_THRESHOLD", "FALLBACK_DISPLAY_SIZE", "Landroidx/camera/camera2/impl/g0;", "instance", "Landroidx/camera/camera2/impl/g0;", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final C1315g0 a(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            C1315g0 c1315g0 = C1315g0.f12182k;
            if (c1315g0 == null) {
                synchronized (this) {
                    c1315g0 = C1315g0.f12182k;
                    if (c1315g0 == null) {
                        Context contextA = Q.e.a(context);
                        Intrinsics.checkNotNullExpressionValue(contextA, "getPersistentApplicationContext(...)");
                        c1315g0 = new C1315g0(contextA, null);
                        C1315g0.f12182k = c1315g0;
                    }
                }
            }
            return c1315g0;
        }
    }

    /* JADX INFO: renamed from: androidx.camera.camera2.impl.g0$b */
    /* JADX INFO: compiled from: DisplayInfoManager.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"androidx/camera/camera2/impl/g0$b", "Landroid/hardware/display/DisplayManager$DisplayListener;", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements DisplayManager.DisplayListener {
        public b() {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayAdded(int i10) {
            C1315g0 c1315g0 = C1315g0.this;
            synchronized (c1315g0.f12185c) {
                c1315g0.f12186d = null;
                c1315g0.f12188f = null;
                Unit unit = Unit.f31176a;
            }
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayChanged(int i10) {
            C1315g0 c1315g0 = C1315g0.this;
            synchronized (c1315g0.f12185c) {
                c1315g0.f12186d = null;
                c1315g0.f12188f = null;
                Unit unit = Unit.f31176a;
            }
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayRemoved(int i10) {
            C1315g0 c1315g0 = C1315g0.this;
            synchronized (c1315g0.f12185c) {
                c1315g0.f12186d = null;
                c1315g0.f12188f = null;
                Unit unit = Unit.f31176a;
            }
        }
    }

    private C1315g0(Context context) {
        this.f12183a = new C0532q(null, 1, null);
        this.f12184b = new C0526k();
        this.f12185c = new Object();
        b bVar = new b();
        Object systemService = context.getSystemService("display");
        Intrinsics.d(systemService, "null cannot be cast to non-null type android.hardware.display.DisplayManager");
        DisplayManager displayManager = (DisplayManager) systemService;
        displayManager.registerDisplayListener(bVar, new Handler(Looper.getMainLooper()));
        this.f12187e = displayManager;
    }

    public /* synthetic */ C1315g0(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [java.lang.Object, java.util.Map] */
    public final Size a() {
        Size sizeC;
        Size size;
        Point point = new Point();
        b(false).getRealSize(point);
        Size defaultMaxPreviewResolution = new Size(point.x, point.y);
        if (V.c.a(defaultMaxPreviewResolution) < V.c.a(f12180i)) {
            if (this.f12184b.f48a != null) {
                ?? r10 = SmallDisplaySizeQuirk.f11670c;
                String MODEL = Build.MODEL;
                Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
                String upperCase = MODEL.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                Object obj = r10.get(upperCase);
                Intrinsics.c(obj);
                size = (Size) obj;
            } else {
                size = null;
            }
            if (size == null) {
                size = f12181j;
            }
            defaultMaxPreviewResolution = size;
        }
        if (defaultMaxPreviewResolution.getHeight() > defaultMaxPreviewResolution.getWidth()) {
            defaultMaxPreviewResolution = new Size(defaultMaxPreviewResolution.getHeight(), defaultMaxPreviewResolution.getWidth());
        }
        Size size2 = f12179h;
        if (V.c.a(size2) < V.c.a(defaultMaxPreviewResolution)) {
            defaultMaxPreviewResolution = size2;
        }
        C0532q c0532q = this.f12183a;
        c0532q.getClass();
        Intrinsics.checkNotNullParameter(defaultMaxPreviewResolution, "defaultMaxPreviewResolution");
        if (c0532q.f57a == null || (sizeC = ExtraCroppingQuirk.c(SurfaceConfig.ConfigType.PRIV)) == null) {
            return defaultMaxPreviewResolution;
        }
        return sizeC.getHeight() * sizeC.getWidth() > defaultMaxPreviewResolution.getHeight() * defaultMaxPreviewResolution.getWidth() ? sizeC : defaultMaxPreviewResolution;
    }

    @NotNull
    public final Display b(boolean z10) {
        Display[] displays;
        synchronized (this.f12185c) {
            displays = this.f12186d;
            if (displays == null) {
                displays = this.f12187e.getDisplays();
                this.f12186d = displays;
                Intrinsics.c(displays);
            }
        }
        if (displays.length == 1) {
            return displays[0];
        }
        int i10 = -1;
        Display display = null;
        Display display2 = null;
        int i11 = -1;
        for (Display display3 : displays) {
            Point point = new Point();
            display3.getRealSize(point);
            int i12 = point.x;
            int i13 = point.y;
            if (i12 * i13 > i10) {
                display = display3;
                i10 = i12 * i13;
            }
            if (display3.getState() != 1) {
                int i14 = point.x;
                int i15 = point.y;
                if (i14 * i15 > i11) {
                    display2 = display3;
                    i11 = i14 * i15;
                }
            }
        }
        if (z10 && display2 != null) {
            display = display2;
        }
        if (display != null) {
            return display;
        }
        StringBuilder sb2 = new StringBuilder("No displays found from ");
        String string = Arrays.toString(displays);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        sb2.append(string);
        sb2.append('!');
        throw new IllegalStateException(sb2.toString().toString());
    }

    @NotNull
    public final Size c() {
        synchronized (this.f12185c) {
            if (this.f12188f != null) {
                Size size = this.f12188f;
                Intrinsics.d(size, "null cannot be cast to non-null type android.util.Size");
                return size;
            }
            this.f12188f = a();
            Size size2 = this.f12188f;
            Intrinsics.c(size2);
            return size2;
        }
    }
}
