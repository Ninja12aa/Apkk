package p369x4;

import androidx.datastore.preferences.protobuf.C1443e;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p051d3.l;
import p083f3.d;
import p098g3.g;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.collections.H;
import p174kotlin.collections.I;
import p174kotlin.jvm.internal.Intrinsics;
import p305t3.a;
import p321u3.b;
import p385y4.e;

/* JADX INFO: compiled from: LoggingPredictInternal.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\u0004\u0010\u0005J.\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\u0012\u0010\u000f\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\u0016\u0010\u0010\u001a\u00020\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0016J\u001e\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0016J\u0010\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u000bH\u0016J\u0010\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000bH\u0016J\u0010\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u000bH\u0016J&\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u000b2\u0014\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u001fH\u0016JS\u0010 \u001a\u00020\u00072\u0006\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\t2\u000e\u0010$\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010\u00122\b\u0010&\u001a\u0004\u0018\u00010\u000b2\u0018\u0010'\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0\u00120)0(H\u0016¢\u0006\u0002\u0010+J\u0010\u0010,\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020*H\u0016R\u0012\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/emarsys/predict/LoggingPredictInternal;", "Lcom/emarsys/predict/PredictInternal;", "klass", "Ljava/lang/Class;", "<init>", "(Ljava/lang/Class;)V", "setContact", "", "contactFieldId", "", "contactFieldValue", "", "openIdToken", "completionListener", "Lcom/emarsys/core/api/result/CompletionListener;", "clearPredictOnlyContact", "trackCart", "items", "", "Lcom/emarsys/predict/api/model/CartItem;", "trackPurchase", "orderId", "trackItemView", "itemId", "trackCategoryView", "categoryPath", "trackSearchTerm", "searchTerm", "trackTag", "tag", "attributes", "", "recommendProducts", "recommendationLogic", "Lcom/emarsys/predict/api/model/Logic;", "limit", "recommendationFilters", "Lcom/emarsys/predict/api/model/RecommendationFilter;", "availabilityZone", "resultListener", "Lcom/emarsys/core/api/result/ResultListener;", "Lcom/emarsys/core/api/result/Try;", "Lcom/emarsys/predict/api/model/Product;", "(Lcom/emarsys/predict/api/model/Logic;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Lcom/emarsys/core/api/result/ResultListener;)V", "trackRecommendationClick", "product", "predict_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class c implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Class<?> f37338a;

    public c(@NotNull Class<?> klass) {
        Intrinsics.checkNotNullParameter(klass, "klass");
        this.f37338a = klass;
    }

    @Override // p369x4.f
    @NotNull
    public final String a(@NotNull String itemId) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Map mapD = H.d(new Pair("item_id", itemId));
        String strA = l.a();
        d.a aVar = d.f27256h;
        Intrinsics.c(strA);
        g gVar = new g(this.f37338a, strA, mapD);
        aVar.getClass();
        d.a.a(gVar, false);
        return "";
    }

    @Override // p369x4.f
    @NotNull
    public final String b(@NotNull p385y4.c product) {
        Intrinsics.checkNotNullParameter(product, "product");
        Map mapR = C1443e.r("product", product.toString());
        String strA = l.a();
        d.a aVar = d.f27256h;
        Intrinsics.c(strA);
        g gVar = new g(this.f37338a, strA, mapR);
        aVar.getClass();
        d.a.a(gVar, false);
        return "";
    }

    @Override // p369x4.f
    @NotNull
    public final String c(@NotNull String orderId, @NotNull ArrayList items) {
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(items, "items");
        Map mapH = I.h(new Pair("order_id", orderId), new Pair("items", items.toString()));
        String strA = l.a();
        d.a aVar = d.f27256h;
        Intrinsics.c(strA);
        g gVar = new g(this.f37338a, strA, mapH);
        aVar.getClass();
        d.a.a(gVar, false);
        return "";
    }

    @Override // p369x4.f
    public final void d(@NotNull String tag, @Nullable Map<String, String> map) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Map mapH = I.h(new Pair("tag", tag), new Pair("attributes", String.valueOf(map)));
        String strA = l.a();
        d.a aVar = d.f27256h;
        Intrinsics.c(strA);
        g gVar = new g(this.f37338a, strA, mapH);
        aVar.getClass();
        d.a.a(gVar, false);
    }

    @Override // p369x4.f
    @NotNull
    public final String e(@NotNull String categoryPath) {
        Intrinsics.checkNotNullParameter(categoryPath, "categoryPath");
        Map mapD = H.d(new Pair("category_path", categoryPath));
        String strA = l.a();
        d.a aVar = d.f27256h;
        Intrinsics.c(strA);
        g gVar = new g(this.f37338a, strA, mapD);
        aVar.getClass();
        d.a.a(gVar, false);
        return "";
    }

    @Override // p369x4.f
    public final void f(@Nullable a aVar) {
        Map mapD = H.d(new Pair("completion_listener", Boolean.valueOf(aVar != null)));
        String strA = l.a();
        d.a aVar2 = d.f27256h;
        Intrinsics.c(strA);
        g gVar = new g(this.f37338a, strA, mapD);
        aVar2.getClass();
        d.a.a(gVar, false);
    }

    @Override // p369x4.f
    @NotNull
    public final String g(@NotNull ArrayList items) {
        Intrinsics.checkNotNullParameter(items, "items");
        Map mapR = C1443e.r("items", items.toString());
        String strA = l.a();
        d.a aVar = d.f27256h;
        Intrinsics.c(strA);
        g gVar = new g(this.f37338a, strA, mapR);
        aVar.getClass();
        d.a.a(gVar, false);
        return "";
    }

    @Override // p369x4.f
    public final void h(int i10, @Nullable String str, @Nullable b bVar) {
        Map mapH = I.h(new Pair("contact_field_value", str), new Pair("contact_field_id", Integer.valueOf(i10)), new Pair("open_id_token", null), new Pair("completion_listener", true));
        String strA = l.a();
        d.a aVar = d.f27256h;
        Intrinsics.c(strA);
        g gVar = new g(this.f37338a, strA, mapH);
        aVar.getClass();
        d.a.a(gVar, false);
    }

    @Override // p369x4.f
    @NotNull
    public final String i(@NotNull String searchTerm) {
        Intrinsics.checkNotNullParameter(searchTerm, "searchTerm");
        Map mapD = H.d(new Pair("search_term", searchTerm));
        String strA = l.a();
        d.a aVar = d.f27256h;
        Intrinsics.c(strA);
        g gVar = new g(this.f37338a, strA, mapD);
        aVar.getClass();
        d.a.a(gVar, false);
        return "";
    }

    @Override // p369x4.f
    public final void j(@NotNull e recommendationLogic, @Nullable Integer num, @Nullable List list, @Nullable String str, @NotNull p368x3.a.C0491a resultListener) {
        String string;
        p385y4.d[] dVarArr;
        Intrinsics.checkNotNullParameter(recommendationLogic, "recommendationLogic");
        Intrinsics.checkNotNullParameter(resultListener, "resultListener");
        Pair pair = new Pair("recommendation_logic", recommendationLogic.toString());
        Pair pair2 = new Pair("result_listener", Boolean.TRUE);
        Pair pair3 = new Pair("limit", num);
        if (list == null || (dVarArr = (p385y4.d[]) list.toArray(new p385y4.d[0])) == null) {
            string = null;
        } else {
            string = Arrays.toString(dVarArr);
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        }
        Map mapH = I.h(pair, pair2, pair3, new Pair("recommendation_filter", string), new Pair("availabilityZone", str));
        String strA = l.a();
        d.a aVar = d.f27256h;
        Intrinsics.c(strA);
        g gVar = new g(this.f37338a, strA, mapH);
        aVar.getClass();
        d.a.a(gVar, false);
    }
}
