package p060dc;

import android.content.Context;
import android.hardware.SensorManager;
import android.view.Display;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GyroscopeChannelImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0006\u0010\u0017\u001a\u00020\u0012J\b\u0010\u0018\u001a\u00020\u0012H\u0002J\b\u0010\u0019\u001a\u00020\u0012H\u0002J\b\u0010\u001a\u001a\u00020\u001bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/simform/flutter_credit_card/gyroscope/GyroscopeChannelImpl;", "Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;", "context", "Landroid/content/Context;", "messenger", "Lio/flutter/plugin/common/BinaryMessenger;", "getDisplay", "Lkotlin/Function0;", "Landroid/view/Display;", "<init>", "(Landroid/content/Context;Lio/flutter/plugin/common/BinaryMessenger;Lkotlin/jvm/functions/Function0;)V", "methodChannel", "Lio/flutter/plugin/common/MethodChannel;", "eventChannel", "Lio/flutter/plugin/common/EventChannel;", "streamHandler", "Lcom/simform/flutter_credit_card/gyroscope/GyroscopeStreamHandler;", "onMethodCall", "", "call", "Lio/flutter/plugin/common/MethodCall;", "result", "Lio/flutter/plugin/common/MethodChannel$Result;", "dispose", "eventStreamSetup", "eventStreamDisposal", "hasGyroAvailability", "", "flutter_credit_card_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class a implements MethodChannel.MethodCallHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Context f26587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final BinaryMessenger f26588b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Function0<Display> f26589c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final MethodChannel f26590d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public EventChannel f26591e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public c f26592f;

    public a(@NotNull Context context, @NotNull BinaryMessenger messenger, @NotNull Function0<Display> getDisplay) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(messenger, "messenger");
        Intrinsics.checkNotNullParameter(getDisplay, "getDisplay");
        this.f26587a = context;
        this.f26588b = messenger;
        this.f26589c = getDisplay;
        a();
        MethodChannel methodChannel = new MethodChannel(messenger, "com.simform.flutter_credit_card");
        this.f26590d = methodChannel;
        methodChannel.setMethodCallHandler(this);
    }

    public final void a() {
        Context context = this.f26587a;
        if (context.getPackageManager().hasSystemFeature("android.hardware.sensor.gyroscope")) {
            Object systemService = context.getSystemService("sensor");
            Intrinsics.d(systemService, "null cannot be cast to non-null type android.hardware.SensorManager");
            SensorManager sensorManager = (SensorManager) systemService;
            EventChannel eventChannel = this.f26591e;
            if (eventChannel == null) {
                eventChannel = new EventChannel(this.f26588b, "com.simform.flutter_credit_card/gyroscope");
            }
            this.f26591e = eventChannel;
            this.f26592f = new c(this.f26589c.invoke(), sensorManager);
            EventChannel eventChannel2 = this.f26591e;
            Intrinsics.c(eventChannel2);
            eventChannel2.setStreamHandler(this.f26592f);
        }
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public final void onMethodCall(@NotNull MethodCall call, @NotNull MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        String str = call.method;
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1927657198) {
                if (iHashCode != 1288807950) {
                    if (iHashCode == 2076489779 && str.equals("cancelEvents")) {
                        c cVar = this.f26592f;
                        if (cVar != null) {
                            cVar.onCancel(null);
                        }
                        EventChannel eventChannel = this.f26591e;
                        if (eventChannel != null) {
                            eventChannel.setStreamHandler(null);
                        }
                        this.f26591e = null;
                        result.success(null);
                        return;
                    }
                } else if (str.equals("isGyroscopeAvailable")) {
                    result.success(Boolean.valueOf(this.f26587a.getPackageManager().hasSystemFeature("android.hardware.sensor.gyroscope")));
                    return;
                }
            } else if (str.equals("initiateEvents")) {
                a();
                result.success(null);
                return;
            }
        }
        result.notImplemented();
    }
}
