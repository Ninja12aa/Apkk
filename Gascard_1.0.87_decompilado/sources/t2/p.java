package t2;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class p extends BasePendingResult {

    /* renamed from: k, reason: collision with root package name */
    public final Status f13035k;

    public p(Status status) {
        super(null);
        this.f13035k = status;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final InterfaceC1718n c(Status status) {
        return this.f13035k;
    }
}
