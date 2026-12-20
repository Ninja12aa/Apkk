package Sb;

import java.math.BigDecimal;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TrackPurchaseOperation.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B!\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0002\u0010\tR$\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00048F@BX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0006\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00048F@BX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR$\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00078F@BX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"LSb/h;", "Li9/g;", "<init>", "()V", "", "sku", "iso", "Ljava/math/BigDecimal;", "amount", "(Ljava/lang/String;Ljava/lang/String;Ljava/math/BigDecimal;)V", "value", "getSku", "()Ljava/lang/String;", "setSku", "(Ljava/lang/String;)V", "getIso", "setIso", "getAmount", "()Ljava/math/BigDecimal;", "setAmount", "(Ljava/math/BigDecimal;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class h extends p136i9.g {
    public h() {
        super(null, null, 3, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h(@NotNull String sku, @NotNull String iso, @NotNull BigDecimal amount) {
        this();
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(iso, "iso");
        Intrinsics.checkNotNullParameter(amount, "amount");
        p136i9.g.f0(this, "sku", sku, null, 12);
        p136i9.g.f0(this, "iso", iso, null, 12);
        p136i9.g.U(this, "amount", amount);
    }

    @NotNull
    public final BigDecimal getAmount() {
        return p136i9.g.v(this, "amount");
    }

    @NotNull
    public final String getIso() {
        return P("iso", null);
    }

    @NotNull
    public final String getSku() {
        return P("sku", null);
    }
}
