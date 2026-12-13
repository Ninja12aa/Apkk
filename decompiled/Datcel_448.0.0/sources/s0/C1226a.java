package s0;

import android.content.BroadcastReceiver;
import android.content.IntentFilter;

/* renamed from: s0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1226a {

    /* renamed from: a, reason: collision with root package name */
    public final IntentFilter f15843a;

    /* renamed from: b, reason: collision with root package name */
    public final BroadcastReceiver f15844b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f15845c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f15846d;

    public C1226a(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        this.f15843a = intentFilter;
        this.f15844b = broadcastReceiver;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("Receiver{");
        sb.append(this.f15844b);
        sb.append(" filter=");
        sb.append(this.f15843a);
        if (this.f15846d) {
            sb.append(" DEAD");
        }
        sb.append("}");
        return sb.toString();
    }
}
