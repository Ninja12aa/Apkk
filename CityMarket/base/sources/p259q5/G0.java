package p259q5;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import p243p5.h;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class G0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Status f34934c = new Status(8, "The connection to Google Play services was lost");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f34935a = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F0 f34936b = new F0(this);

    public final void a() {
        boolean z10;
        Set set = this.f34935a;
        for (BasePendingResult basePendingResult : (BasePendingResult[]) set.toArray(new BasePendingResult[0])) {
            basePendingResult.f17131e.set(null);
            synchronized (basePendingResult.f17127a) {
                try {
                    if (((h) basePendingResult.f17128b.get()) == null || !basePendingResult.f17135i) {
                        basePendingResult.b();
                    }
                    synchronized (basePendingResult.f17127a) {
                        z10 = basePendingResult.f17133g;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z10) {
                set.remove(basePendingResult);
            }
        }
    }
}
