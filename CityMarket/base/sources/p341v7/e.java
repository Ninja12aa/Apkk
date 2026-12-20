package p341v7;

import android.os.Looper;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.C2986p;

/* JADX INFO: compiled from: CrashlyticsWorkers.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final /* synthetic */ class e extends C2986p implements Function0<Boolean> {
    public e(Object obj) {
        super(0, obj, f.a.class, "isNotMainThread", "isNotMainThread()Z", 0);
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        ((f.a) this.receiver).getClass();
        return Boolean.valueOf(!Looper.getMainLooper().isCurrentThread());
    }
}
