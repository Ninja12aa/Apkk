package p259q5;

import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class T0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BasePendingResult f35017a;

    public /* synthetic */ T0(BasePendingResult basePendingResult, byte[] bArr) {
        Objects.requireNonNull(basePendingResult);
        this.f35017a = basePendingResult;
    }

    public final void finalize() throws Throwable {
        BasePendingResult.i(this.f35017a.f17132f);
        super.finalize();
    }
}
