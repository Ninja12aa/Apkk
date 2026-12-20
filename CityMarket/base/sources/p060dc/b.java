package p060dc;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.view.Display;
import io.flutter.plugin.common.EventChannel;
import java.util.ArrayList;
import java.util.Iterator;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GyroscopeStreamHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"com/simform/flutter_credit_card/gyroscope/GyroscopeStreamHandler$createSensorEventListener$1", "Landroid/hardware/SensorEventListener;", "onAccuracyChanged", "", "sensor", "Landroid/hardware/Sensor;", "accuracy", "", "onSensorChanged", "event", "Landroid/hardware/SensorEvent;", "flutter_credit_card_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class b implements SensorEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EventChannel.EventSink f26593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f26594b;

    public b(EventChannel.EventSink eventSink, c cVar) {
        this.f26593a = eventSink;
        this.f26594b = cVar;
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int accuracy) {
        Intrinsics.checkNotNullParameter(sensor, "sensor");
    }

    /* JADX WARN: Code duplicated, block: B:19:0x007a  */
    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent event) {
        double[] dArr;
        Intrinsics.checkNotNullParameter(event, "event");
        float[] values = event.values;
        Intrinsics.checkNotNullExpressionValue(values, "values");
        Display display = this.f26594b.f26595a;
        int i10 = 0;
        if (display == null) {
            ArrayList arrayList = new ArrayList(values.length);
            for (float f10 : values) {
                arrayList.add(Double.valueOf(f10));
            }
            Intrinsics.checkNotNullParameter(arrayList, "<this>");
            dArr = new double[arrayList.size()];
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                dArr[i10] = ((Number) it.next()).doubleValue();
                i10++;
            }
        } else {
            double[] dArr2 = new double[3];
            double d10 = values[0];
            double d11 = values[1];
            double d12 = values[2];
            int rotation = display.getRotation();
            if (rotation == 0) {
                dArr2[0] = d10;
                dArr2[1] = d11;
                dArr2[2] = d12;
            } else if (rotation == 1) {
                dArr2[0] = -d11;
                dArr2[1] = d10;
                dArr2[2] = d12;
            } else if (rotation == 2) {
                dArr2[0] = d10;
                dArr2[1] = d11;
                dArr2[2] = d12;
            } else if (rotation == 3) {
                dArr2[0] = d11;
                dArr2[1] = -d10;
                dArr2[2] = d12;
            }
            dArr = dArr2;
        }
        this.f26593a.success(dArr);
    }
}
