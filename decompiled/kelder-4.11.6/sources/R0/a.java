package R0;

import android.content.BroadcastReceiver;
import android.content.IntentFilter;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final IntentFilter f2975a;

    /* renamed from: b, reason: collision with root package name */
    public final BroadcastReceiver f2976b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f2977c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f2978d;

    public a(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        this.f2975a = intentFilter;
        this.f2976b = broadcastReceiver;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("Receiver{");
        sb.append(this.f2976b);
        sb.append(" filter=");
        sb.append(this.f2975a);
        if (this.f2978d) {
            sb.append(" DEAD");
        }
        sb.append("}");
        return sb.toString();
    }
}
