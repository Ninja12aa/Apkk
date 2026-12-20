package O9;

import android.os.SystemClock;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: Time.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LO9/a;", "LN9/a;", "<init>", "()V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class a implements N9.a {
    @Override // N9.a
    public final long a() {
        return SystemClock.elapsedRealtime();
    }

    @Override // N9.a
    public final long b() {
        return System.currentTimeMillis();
    }
}
