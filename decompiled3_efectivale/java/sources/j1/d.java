package j1;

import android.os.SystemClock;
import com.google.android.datatransport.runtime.time.Clock;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class d implements Clock {
    @Override // com.google.android.datatransport.runtime.time.Clock
    public long a() {
        return SystemClock.elapsedRealtime();
    }
}
