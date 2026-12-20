package p369x4;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p193m3.j;
import p368x3.a;
import p385y4.c;
import p385y4.e;
import p401z4.b;

/* JADX INFO: compiled from: Predict.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016J\u001e\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016J\u0010\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\rH\u0016J\u0010\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\rH\u0016J\u0010\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\rH\u0016J&\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\r2\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u0017H\u0016J*\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u001a2\u0018\u0010\u001b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\t0\u001d0\u001cH\u0016J2\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020 2\u0018\u0010\u001b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\t0\u001d0\u001cH\u0016JH\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u001a2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\t2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010#\u001a\u00020\r2\u0018\u0010\u001b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\t0\u001d0\u001cH\u0016J2\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\r2\u0018\u0010\u001b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\t0\u001d0\u001cH\u0016J:\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010#\u001a\u00020\r2\u0018\u0010\u001b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\t0\u001d0\u001cH\u0016J8\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u001a2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\t2\u0018\u0010\u001b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\t0\u001d0\u001cH\u0016J@\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u001a2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\t2\u0006\u0010#\u001a\u00020\r2\u0018\u0010\u001b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\t0\u001d0\u001cH\u0016J@\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u001a2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\t2\u0006\u0010\u001f\u001a\u00020 2\u0018\u0010\u001b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\t0\u001d0\u001cH\u0016J\u0010\u0010$\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u001eH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/emarsys/predict/Predict;", "Lcom/emarsys/predict/PredictApi;", "loggingInstance", "", "<init>", "(Z)V", "trackCart", "", "items", "", "Lcom/emarsys/predict/api/model/CartItem;", "trackPurchase", "orderId", "", "trackItemView", "itemId", "trackCategoryView", "categoryPath", "trackSearchTerm", "searchTerm", "trackTag", "tag", "attributes", "", "recommendProducts", "logic", "Lcom/emarsys/predict/api/model/Logic;", "resultListener", "Lcom/emarsys/core/api/result/ResultListener;", "Lcom/emarsys/core/api/result/Try;", "Lcom/emarsys/predict/api/model/Product;", "limit", "", "filters", "Lcom/emarsys/predict/api/model/RecommendationFilter;", "availabilityZone", "trackRecommendationClick", "product", "emarsys-sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class d implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f37339a;

    public d() {
        this(false, 1, null);
    }

    public d(boolean z10) {
        this.f37339a = z10;
    }

    public /* synthetic */ d(boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10);
    }

    @Override // p369x4.e
    public final void a(@NotNull String itemId) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        (this.f37339a ? ((j) b.a()).v() : ((j) b.a()).C()).a(itemId);
    }

    @Override // p369x4.e
    public final void b(@NotNull c product) {
        Intrinsics.checkNotNullParameter(product, "product");
        (this.f37339a ? ((j) b.a()).v() : ((j) b.a()).C()).b(product);
    }

    @Override // p369x4.e
    public final void c(@NotNull String orderId, @NotNull ArrayList items) {
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(items, "items");
        (this.f37339a ? ((j) b.a()).v() : ((j) b.a()).C()).c(orderId, items);
    }

    @Override // p369x4.e
    public final void d(@NotNull String tag, @Nullable Map<String, String> map) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        (this.f37339a ? ((j) b.a()).v() : ((j) b.a()).C()).d(tag, map);
    }

    @Override // p369x4.e
    public final void e(@NotNull String categoryPath) {
        Intrinsics.checkNotNullParameter(categoryPath, "categoryPath");
        (this.f37339a ? ((j) b.a()).v() : ((j) b.a()).C()).e(categoryPath);
    }

    @Override // p369x4.e
    public final void g(@NotNull ArrayList items) {
        Intrinsics.checkNotNullParameter(items, "items");
        (this.f37339a ? ((j) b.a()).v() : ((j) b.a()).C()).g(items);
    }

    @Override // p369x4.e
    public final void i(@NotNull String searchTerm) {
        Intrinsics.checkNotNullParameter(searchTerm, "searchTerm");
        (this.f37339a ? ((j) b.a()).v() : ((j) b.a()).C()).i(searchTerm);
    }

    @Override // p369x4.e
    public final void j(@NotNull e logic, @NotNull List filters, @NotNull a.C0491a resultListener) {
        Intrinsics.checkNotNullParameter(logic, "logic");
        Intrinsics.checkNotNullParameter(filters, "filters");
        Intrinsics.checkNotNullParameter(resultListener, "resultListener");
        (this.f37339a ? ((j) b.a()).v() : ((j) b.a()).C()).j(logic, null, filters, null, resultListener);
    }

    @Override // p369x4.e
    public final void k(@NotNull e logic, @NotNull List filters, int i10, @NotNull a.C0491a resultListener) {
        Intrinsics.checkNotNullParameter(logic, "logic");
        Intrinsics.checkNotNullParameter(filters, "filters");
        Intrinsics.checkNotNullParameter(resultListener, "resultListener");
        if (i10 < 1) {
            throw new IllegalArgumentException("Limit must be greater than zero!");
        }
        (this.f37339a ? ((j) b.a()).v() : ((j) b.a()).C()).j(logic, Integer.valueOf(i10), filters, null, resultListener);
    }

    @Override // p369x4.e
    public final void l(@NotNull e logic, @NotNull List filters, @NotNull String availabilityZone, @NotNull a.C0491a resultListener) {
        Intrinsics.checkNotNullParameter(logic, "logic");
        Intrinsics.checkNotNullParameter(filters, "filters");
        Intrinsics.checkNotNullParameter(availabilityZone, "availabilityZone");
        Intrinsics.checkNotNullParameter(resultListener, "resultListener");
        (this.f37339a ? ((j) b.a()).v() : ((j) b.a()).C()).j(logic, null, filters, availabilityZone, resultListener);
    }

    @Override // p369x4.e
    public final void m(@NotNull e logic, @NotNull a.C0491a resultListener) {
        Intrinsics.checkNotNullParameter(logic, "logic");
        Intrinsics.checkNotNullParameter(resultListener, "resultListener");
        (this.f37339a ? ((j) b.a()).v() : ((j) b.a()).C()).j(logic, null, null, null, resultListener);
    }

    @Override // p369x4.e
    public final void n(@NotNull e logic, @NotNull String availabilityZone, @NotNull a.C0491a resultListener) {
        Intrinsics.checkNotNullParameter(logic, "logic");
        Intrinsics.checkNotNullParameter(availabilityZone, "availabilityZone");
        Intrinsics.checkNotNullParameter(resultListener, "resultListener");
        (this.f37339a ? ((j) b.a()).v() : ((j) b.a()).C()).j(logic, null, null, availabilityZone, resultListener);
    }

    @Override // p369x4.e
    public final void o(@NotNull e logic, @NotNull List filters, int i10, @NotNull String availabilityZone, @NotNull a.C0491a resultListener) {
        Intrinsics.checkNotNullParameter(logic, "logic");
        Intrinsics.checkNotNullParameter(filters, "filters");
        Intrinsics.checkNotNullParameter(availabilityZone, "availabilityZone");
        Intrinsics.checkNotNullParameter(resultListener, "resultListener");
        if (i10 < 1) {
            throw new IllegalArgumentException("Limit must be greater than zero!");
        }
        (this.f37339a ? ((j) b.a()).v() : ((j) b.a()).C()).j(logic, Integer.valueOf(i10), filters, availabilityZone, resultListener);
    }

    @Override // p369x4.e
    public final void p(@NotNull e logic, int i10, @NotNull String availabilityZone, @NotNull a.C0491a resultListener) {
        Intrinsics.checkNotNullParameter(logic, "logic");
        Intrinsics.checkNotNullParameter(availabilityZone, "availabilityZone");
        Intrinsics.checkNotNullParameter(resultListener, "resultListener");
        if (i10 < 1) {
            throw new IllegalArgumentException("Limit must be greater than zero!");
        }
        (this.f37339a ? ((j) b.a()).v() : ((j) b.a()).C()).j(logic, Integer.valueOf(i10), null, availabilityZone, resultListener);
    }

    @Override // p369x4.e
    public final void q(@NotNull e logic, int i10, @NotNull a.C0491a resultListener) {
        Intrinsics.checkNotNullParameter(logic, "logic");
        Intrinsics.checkNotNullParameter(resultListener, "resultListener");
        if (i10 < 1) {
            throw new IllegalArgumentException("Limit must be greater than zero!");
        }
        (this.f37339a ? ((j) b.a()).v() : ((j) b.a()).C()).j(logic, Integer.valueOf(i10), null, null, resultListener);
    }
}
