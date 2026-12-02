package j1;

import android.os.SystemClock;
import com.google.android.datatransport.runtime.time.Clock;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class d implements Clock {
    @Override // com.google.android.datatransport.runtime.time.Clock
    public long a() {
        return SystemClock.elapsedRealtime();
    }
}
