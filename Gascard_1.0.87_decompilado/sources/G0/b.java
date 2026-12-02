package G0;

import android.content.BroadcastReceiver;
import android.content.IntentFilter;
import com.google.android.libraries.barhopper.RecognitionOptions;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final IntentFilter f1035a;

    /* renamed from: b, reason: collision with root package name */
    public final BroadcastReceiver f1036b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f1037c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f1038d;

    public b(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        this.f1035a = intentFilter;
        this.f1036b = broadcastReceiver;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(RecognitionOptions.ITF);
        sb.append("Receiver{");
        sb.append(this.f1036b);
        sb.append(" filter=");
        sb.append(this.f1035a);
        if (this.f1038d) {
            sb.append(" DEAD");
        }
        sb.append("}");
        return sb.toString();
    }
}
