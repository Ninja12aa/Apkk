package G;

import android.os.SystemClock;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: Timestamps.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LG/w;", "LG/z;", "<init>", "()V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class w implements z {
    @Override // G.z
    public final long a() {
        return SystemClock.elapsedRealtimeNanos();
    }
}
