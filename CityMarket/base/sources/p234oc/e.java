package p234oc;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import io.flutter.plugins.firebase.analytics.Constants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AutoTorch.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0000\u0018\u0000 %2\u00020\u0001:\u0001%BO\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012<\u0010\u0004\u001a8\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u000b0\u0005¢\u0006\u0004\b\r\u0010\u000eJ\u0006\u0010\u0015\u001a\u00020\u0006J\u0006\u0010\u0016\u001a\u00020\u000bJ\u0006\u0010\u0017\u001a\u00020\u000bJ\u0010\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u001a\u0010\u001b\u001a\u00020\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\u0015\u0010 \u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\"H\u0001¢\u0006\u0002\b#J\b\u0010$\u001a\u00020\u000bH\u0002R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000RD\u0010\u0004\u001a8\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u000b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0013R\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0013¨\u0006&"}, d2 = {"Ldev/steenbakker/mobile_scanner/AutoTorch;", "Landroid/hardware/SensorEventListener;", "sensorManager", "Landroid/hardware/SensorManager;", "setTorch", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", Constants.NAME, "enabled", "Lkotlin/Function0;", "", "onFailure", "<init>", "(Landroid/hardware/SensorManager;Lkotlin/jvm/functions/Function2;)V", "value", "isListening", "()Z", "wanted", "Ljava/lang/Boolean;", "applied", "start", "stop", "resume", "onSensorChanged", "event", "Landroid/hardware/SensorEvent;", "onAccuracyChanged", "sensor", "Landroid/hardware/Sensor;", "accuracy", "", "onLightChanged", "lux", "", "onLightChanged$mobile_scanner_release", "sendTorch", "Companion", "mobile_scanner_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class e implements SensorEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final SensorManager f34002a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Function2<Boolean, Function0<Unit>, Unit> f34003b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f34004c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public Boolean f34005d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public Boolean f34006e;

    /* JADX INFO: compiled from: AutoTorch.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Ldev/steenbakker/mobile_scanner/AutoTorch$Companion;", "", "<init>", "()V", "TORCH_STATE_AUTO", "", "TOO_DARK_LUX", "", "BRIGHT_ENOUGH_LUX", "mobile_scanner_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public e(@Nullable SensorManager sensorManager, @NotNull Function2<? super Boolean, ? super Function0<Unit>, Unit> setTorch) {
        Intrinsics.checkNotNullParameter(setTorch, "setTorch");
        this.f34002a = sensorManager;
        this.f34003b = setTorch;
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(@Nullable Sensor sensor, int accuracy) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(@NotNull SensorEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        boolean z10 = false;
        float f10 = event.values[0];
        if (f10 <= 45.0f) {
            z10 = true;
        } else if (f10 < 450.0f) {
            return;
        }
        Boolean boolValueOf = Boolean.valueOf(z10);
        this.f34005d = boolValueOf;
        boolean zBooleanValue = boolValueOf.booleanValue();
        if (boolValueOf.equals(this.f34006e)) {
            return;
        }
        this.f34006e = boolValueOf;
        this.f34003b.invoke(boolValueOf, new d(this, zBooleanValue));
    }
}
