package p259q5;

import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Objects;
import p243p5.k;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Y0 implements k.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BasePendingResult f35054a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3224w f35055b;

    public Y0(C3224w c3224w, BasePendingResult basePendingResult) {
        this.f35054a = basePendingResult;
        Objects.requireNonNull(c3224w);
        this.f35055b = c3224w;
    }

    @Override // p5.k.a
    public final void onComplete() {
        this.f35055b.f35188a.remove(this.f35054a);
    }
}
