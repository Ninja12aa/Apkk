package p234oc;

import A3.g;
import android.app.Activity;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Display;
import android.view.WindowManager;
import io.flutter.embedding.engine.systemchannels.PlatformChannel;
import io.flutter.plugin.common.EventChannel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p079f.l;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceOrientationListener.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0002\u0018\u001d\u0018\u0000 -2\u00020\u0001:\u0001-B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u001c\u001a\u00020\u001dH\u0002¢\u0006\u0002\u0010\u001eJ\u001c\u0010\u001f\u001a\u00020\r2\b\u0010 \u001a\u0004\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010#\u001a\u00020\r2\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\u0006\u0010$\u001a\u00020\rJ\u0006\u0010%\u001a\u00020\rJ\b\u0010&\u001a\u00020\rH\u0002J\b\u0010'\u001a\u00020\rH\u0002J\b\u0010(\u001a\u00020)H\u0002J\b\u0010*\u001a\u00020\tH\u0002J\b\u0010+\u001a\u00020\rH\u0002J\u0006\u0010,\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0019R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Ldev/steenbakker/mobile_scanner/DeviceOrientationListener;", "Lio/flutter/plugin/common/EventChannel$StreamHandler;", "activity", "Landroid/app/Activity;", "<init>", "(Landroid/app/Activity;)V", "deviceOrientationEventSink", "Lio/flutter/plugin/common/EventChannel$EventSink;", "lastOrientation", "Lio/flutter/embedding/engine/systemchannels/PlatformChannel$DeviceOrientation;", "onDisplayRotationChanged", "Lkotlin/Function1;", "", "", "getOnDisplayRotationChanged", "()Lkotlin/jvm/functions/Function1;", "setOnDisplayRotationChanged", "(Lkotlin/jvm/functions/Function1;)V", "handler", "Landroid/os/Handler;", "rotationCheck", "Ljava/lang/Runnable;", "lastSensorQuadrant", "displayListener", "dev/steenbakker/mobile_scanner/DeviceOrientationListener$displayListener$1", "Ldev/steenbakker/mobile_scanner/DeviceOrientationListener$displayListener$1;", "orientationEventListener", "Landroid/view/OrientationEventListener;", "createOrientationEventListener", "dev/steenbakker/mobile_scanner/DeviceOrientationListener$createOrientationEventListener$1", "()Ldev/steenbakker/mobile_scanner/DeviceOrientationListener$createOrientationEventListener$1;", "onListen", "event", "", "eventSink", "onCancel", "start", "stop", "scheduleDelayedRotationChecks", "checkRotation", "getDisplay", "Landroid/view/Display;", "getUIOrientation", "sendOrientationIfChanged", "getOrientation", "Companion", "mobile_scanner_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class h implements EventChannel.StreamHandler {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f34009j = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Activity f34010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public EventChannel.EventSink f34011b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public PlatformChannel.DeviceOrientation f34012c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public g f34013d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final Handler f34014e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final C6.h f34015f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f34016g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final b f34017h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public i f34018i;

    /* JADX INFO: compiled from: DeviceOrientationListener.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Ldev/steenbakker/mobile_scanner/DeviceOrientationListener$Companion;", "", "<init>", "()V", "ROTATION_RECHECK_DELAY_MS", "", "ROTATION_RECHECK_FALLBACK_DELAY_MS", "mobile_scanner_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: DeviceOrientationListener.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\b"}, d2 = {"dev/steenbakker/mobile_scanner/DeviceOrientationListener$displayListener$1", "Landroid/hardware/display/DisplayManager$DisplayListener;", "onDisplayAdded", "", "displayId", "", "onDisplayRemoved", "onDisplayChanged", "mobile_scanner_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class b implements DisplayManager.DisplayListener {
        public b() {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayAdded(int displayId) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayChanged(int displayId) {
            int i10 = h.f34009j;
            h hVar = h.this;
            hVar.a();
            Handler handler = hVar.f34014e;
            C6.h hVar2 = hVar.f34015f;
            handler.postDelayed(hVar2, 150L);
            handler.postDelayed(hVar2, 500L);
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayRemoved(int displayId) {
        }
    }

    static {
        new a(null);
    }

    public h(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f34010a = activity;
        this.f34014e = new Handler(Looper.getMainLooper());
        this.f34015f = new C6.h(this, 28);
        this.f34016g = -1;
        this.f34017h = new b();
    }

    public final void a() {
        g gVar = this.f34013d;
        if (gVar != null) {
            gVar.invoke(Integer.valueOf(b().getRotation()));
        }
        PlatformChannel.DeviceOrientation deviceOrientationC = c();
        if (deviceOrientationC != this.f34012c) {
            this.f34012c = deviceOrientationC;
            this.f34014e.post(new l(7, this, deviceOrientationC));
        }
    }

    public final Display b() {
        Display display;
        int i10 = Build.VERSION.SDK_INT;
        Activity activity = this.f34010a;
        if (i10 >= 30 && (display = activity.getDisplay()) != null) {
            return display;
        }
        Object systemService = activity.getSystemService("window");
        Intrinsics.d(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        Intrinsics.checkNotNullExpressionValue(defaultDisplay, "getDefaultDisplay(...)");
        return defaultDisplay;
    }

    public final PlatformChannel.DeviceOrientation c() {
        int rotation = b().getRotation();
        if (rotation == 0) {
            return PlatformChannel.DeviceOrientation.PORTRAIT_UP;
        }
        if (rotation == 1) {
            return PlatformChannel.DeviceOrientation.LANDSCAPE_LEFT;
        }
        if (rotation != 2) {
            return rotation != 3 ? PlatformChannel.DeviceOrientation.PORTRAIT_UP : PlatformChannel.DeviceOrientation.LANDSCAPE_RIGHT;
        }
        return PlatformChannel.DeviceOrientation.PORTRAIT_DOWN;
    }

    public final void d() {
        i iVar = this.f34018i;
        if (iVar != null) {
            iVar.disable();
        }
        Object systemService = this.f34010a.getSystemService("display");
        Intrinsics.d(systemService, "null cannot be cast to non-null type android.hardware.display.DisplayManager");
        ((DisplayManager) systemService).unregisterDisplayListener(this.f34017h);
        this.f34014e.removeCallbacks(this.f34015f);
        this.f34013d = null;
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public final void onCancel(@Nullable Object event) {
        this.f34011b = null;
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public final void onListen(@Nullable Object event, @Nullable EventChannel.EventSink eventSink) {
        this.f34011b = eventSink;
    }
}
