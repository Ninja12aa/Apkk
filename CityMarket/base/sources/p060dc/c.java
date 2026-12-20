package p060dc;

import Ie.V;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.view.Display;
import io.flutter.plugin.common.EventChannel;
import kotlin.SynchronizedLazyImpl;
import kotlin.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GyroscopeStreamHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0013\n\u0000\n\u0002\u0010\u0014\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0012\u0010\u0016\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\u0010\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\n\u001a\u0004\u0018\u00010\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/simform/flutter_credit_card/gyroscope/GyroscopeStreamHandler;", "Lio/flutter/plugin/common/EventChannel$StreamHandler;", "display", "Landroid/view/Display;", "sensorManager", "Landroid/hardware/SensorManager;", "<init>", "(Landroid/view/Display;Landroid/hardware/SensorManager;)V", "sensorEventListener", "Landroid/hardware/SensorEventListener;", "sensor", "Landroid/hardware/Sensor;", "getSensor", "()Landroid/hardware/Sensor;", "sensor$delegate", "Lkotlin/Lazy;", "onListen", "", "arguments", "", "events", "Lio/flutter/plugin/common/EventChannel$EventSink;", "onCancel", "createSensorEventListener", "processForOrientation", "", "values", "", "flutter_credit_card_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class c implements EventChannel.StreamHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final Display f26595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final SensorManager f26596b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public b f26597c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f26598d;

    public c(@Nullable Display display, @NotNull SensorManager sensorManager) {
        Intrinsics.checkNotNullParameter(sensorManager, "sensorManager");
        this.f26595a = display;
        this.f26596b = sensorManager;
        this.f26598d = m.b(new V(this, 9));
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public final void onCancel(@Nullable Object arguments) {
        b bVar = this.f26597c;
        if (bVar != null) {
            this.f26596b.unregisterListener(bVar);
            this.f26597c = null;
        }
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public final void onListen(@Nullable Object arguments, @NotNull EventChannel.EventSink events) {
        Intrinsics.checkNotNullParameter(events, "events");
        SynchronizedLazyImpl synchronizedLazyImpl = this.f26598d;
        if (((Sensor) synchronizedLazyImpl.getValue()) == null) {
            events.error("SENSOR_UNAVAILABLE", "Gyroscope sensor is not available on this device.", null);
            return;
        }
        b bVar = new b(events, this);
        this.f26597c = bVar;
        this.f26596b.registerListener(bVar, (Sensor) synchronizedLazyImpl.getValue(), 16666);
    }
}
