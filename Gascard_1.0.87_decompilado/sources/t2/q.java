package t2;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class q extends BasePendingResult {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f13036k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q(AbstractC1714j abstractC1714j, int i6) {
        super(abstractC1714j);
        this.f13036k = i6;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final InterfaceC1718n c(Status status) {
        switch (this.f13036k) {
            case 0:
                throw new UnsupportedOperationException("Creating failed results is not supported");
            default:
                return status;
        }
    }
}
