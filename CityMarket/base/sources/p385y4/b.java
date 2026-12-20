package p385y4;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PredictCartItem.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0006\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/emarsys/predict/api/model/PredictCartItem;", "Lcom/emarsys/predict/api/model/CartItem;", "itemId", "", "price", "", "quantity", "<init>", "(Ljava/lang/String;DD)V", "getItemId", "()Ljava/lang/String;", "getPrice", "()D", "getQuantity", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "predict-api_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f37803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f37804b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f37805c;

    public b(@NotNull String itemId, double d10, double d11) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        this.f37803a = itemId;
        this.f37804b = d10;
        this.f37805c = d11;
    }

    @Override // p385y4.a
    /* JADX INFO: renamed from: a, reason: from getter */
    public final double getF37804b() {
        return this.f37804b;
    }

    @Override // p385y4.a
    /* JADX INFO: renamed from: b, reason: from getter */
    public final double getF37805c() {
        return this.f37805c;
    }

    public final boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof b)) {
            return false;
        }
        b bVar = (b) other;
        return Intrinsics.a(this.f37803a, bVar.f37803a) && Double.compare(this.f37804b, bVar.f37804b) == 0 && Double.compare(this.f37805c, bVar.f37805c) == 0;
    }

    @Override // p385y4.a
    @NotNull
    /* JADX INFO: renamed from: getItemId, reason: from getter */
    public final String getF37803a() {
        return this.f37803a;
    }

    public final int hashCode() {
        return Double.hashCode(this.f37805c) + ((Double.hashCode(this.f37804b) + (this.f37803a.hashCode() * 31)) * 31);
    }

    @NotNull
    public final String toString() {
        return "PredictCartItem(itemId=" + this.f37803a + ", price=" + this.f37804b + ", quantity=" + this.f37805c + ")";
    }
}
