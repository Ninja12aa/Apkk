package p369x4;

import C4.c;
import C4.d;
import U2.b;
import androidx.datastore.preferences.protobuf.C1443e;
import io.flutter.plugins.firebase.analytics.Constants;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p051d3.g;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.collections.I;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.Charsets;
import p385y4.e;

/* JADX INFO: compiled from: DefaultPredictInternal.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 >2\u00020\u0001:\u0001>BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J.\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\u0012\u0010\u001f\u001a\u00020\u00172\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\u0016\u0010 \u001a\u00020\u001b2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"H\u0016J\u001e\u0010$\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u001b2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"H\u0016J\u0010\u0010&\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020\u001bH\u0016J\u0010\u0010(\u001a\u00020\u001b2\u0006\u0010)\u001a\u00020\u001bH\u0016J\u0010\u0010*\u001a\u00020\u001b2\u0006\u0010+\u001a\u00020\u001bH\u0016J&\u0010,\u001a\u00020\u00172\u0006\u0010-\u001a\u00020\u001b2\u0014\u0010.\u001a\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001b\u0018\u00010/H\u0016JS\u00100\u001a\u00020\u00172\u0006\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u00010\u00192\u000e\u00104\u001a\n\u0012\u0004\u0012\u000205\u0018\u00010\"2\b\u00106\u001a\u0004\u0018\u00010\u001b2\u0018\u00107\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020:0\"0908H\u0016¢\u0006\u0002\u0010;J\u0010\u0010<\u001a\u00020\u001b2\u0006\u0010=\u001a\u00020:H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006?"}, d2 = {"Lcom/emarsys/predict/DefaultPredictInternal;", "Lcom/emarsys/predict/PredictInternal;", "requestContext", "Lcom/emarsys/predict/request/PredictRequestContext;", "requestManager", "Lcom/emarsys/core/request/RequestManager;", "predictMultiIdRequestModelFactory", "Lcom/emarsys/predict/request/PredictMultiIdRequestModelFactory;", "concurrentHandlerHolder", "Lcom/emarsys/core/handler/ConcurrentHandlerHolder;", "requestModelBuilderProvider", "Lcom/emarsys/predict/provider/PredictRequestModelBuilderProvider;", "responseMapper", "Lcom/emarsys/predict/PredictResponseMapper;", "lastTrackedContainer", "Lcom/emarsys/predict/model/LastTrackedItemContainer;", "<init>", "(Lcom/emarsys/predict/request/PredictRequestContext;Lcom/emarsys/core/request/RequestManager;Lcom/emarsys/predict/request/PredictMultiIdRequestModelFactory;Lcom/emarsys/core/handler/ConcurrentHandlerHolder;Lcom/emarsys/predict/provider/PredictRequestModelBuilderProvider;Lcom/emarsys/predict/PredictResponseMapper;Lcom/emarsys/predict/model/LastTrackedItemContainer;)V", "uuidProvider", "Lcom/emarsys/core/provider/uuid/UUIDProvider;", "timestampProvider", "Lcom/emarsys/core/provider/timestamp/TimestampProvider;", "setContact", "", "contactFieldId", "", "contactFieldValue", "", "openIdToken", "completionListener", "Lcom/emarsys/core/api/result/CompletionListener;", "clearPredictOnlyContact", "trackCart", "items", "", "Lcom/emarsys/predict/api/model/CartItem;", "trackPurchase", "orderId", "trackItemView", "itemId", "trackCategoryView", "categoryPath", "trackSearchTerm", "searchTerm", "trackTag", "tag", "attributes", "", "recommendProducts", "recommendationLogic", "Lcom/emarsys/predict/api/model/Logic;", "limit", "recommendationFilters", "Lcom/emarsys/predict/api/model/RecommendationFilter;", "availabilityZone", "resultListener", "Lcom/emarsys/core/api/result/ResultListener;", "Lcom/emarsys/core/api/result/Try;", "Lcom/emarsys/predict/api/model/Product;", "(Lcom/emarsys/predict/api/model/Logic;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Lcom/emarsys/core/api/result/ResultListener;)V", "trackRecommendationClick", "product", "Companion", "predict_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final b f37328a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final C4.b f37329b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final J2.a f37330c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final B4.a f37331d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final g f37332e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final A4.a f37333f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final R2.a f37334g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final Q2.a f37335h;

    /* JADX INFO: renamed from: x4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DefaultPredictInternal.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/emarsys/predict/DefaultPredictInternal$Companion;", "", "<init>", "()V", "VISITOR_ID_KEY", "", "XP_KEY", "TYPE_CART", "TYPE_PURCHASE", "TYPE_ITEM_VIEW", "TYPE_CATEGORY_VIEW", "TYPE_SEARCH_TERM", "TYPE_TAG", "predict_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class C0492a {
        private C0492a() {
        }

        public /* synthetic */ C0492a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new C0492a(null);
    }

    public a(@NotNull c requestContext, @NotNull b requestManager, @NotNull C4.b predictMultiIdRequestModelFactory, @NotNull J2.a concurrentHandlerHolder, @NotNull B4.a requestModelBuilderProvider, @NotNull g responseMapper, @NotNull A4.a lastTrackedContainer) {
        Intrinsics.checkNotNullParameter(requestContext, "requestContext");
        Intrinsics.checkNotNullParameter(requestManager, "requestManager");
        Intrinsics.checkNotNullParameter(predictMultiIdRequestModelFactory, "predictMultiIdRequestModelFactory");
        Intrinsics.checkNotNullParameter(concurrentHandlerHolder, "concurrentHandlerHolder");
        Intrinsics.checkNotNullParameter(requestModelBuilderProvider, "requestModelBuilderProvider");
        Intrinsics.checkNotNullParameter(responseMapper, "responseMapper");
        Intrinsics.checkNotNullParameter(lastTrackedContainer, "lastTrackedContainer");
        this.f37328a = requestManager;
        this.f37329b = predictMultiIdRequestModelFactory;
        this.f37330c = concurrentHandlerHolder;
        this.f37331d = requestModelBuilderProvider;
        this.f37332e = responseMapper;
        this.f37333f = lastTrackedContainer;
        this.f37334g = requestContext.f970d;
        this.f37335h = requestContext.f969c;
    }

    public /* synthetic */ a(c cVar, b bVar, C4.b bVar2, J2.a aVar, B4.a aVar2, g gVar, A4.a aVar3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(cVar, bVar, bVar2, aVar, aVar2, gVar, (i10 & 64) != 0 ? new A4.a() : aVar3);
    }

    @Override // p369x4.f
    @NotNull
    public final String a(@NotNull String itemId) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        p019b3.a.C0208a c0208a = new p019b3.a.C0208a(this.f37335h, this.f37334g);
        c0208a.f16225b = "predict_item_view";
        c0208a.b("i:" + URLEncoder.encode(itemId, Charsets.UTF_8), "v");
        p019b3.a aVarA = c0208a.a();
        this.f37328a.b(aVarA);
        this.f37333f.f120b = itemId;
        String str = aVarA.f16219a;
        Intrinsics.checkNotNullExpressionValue(str, "getId(...)");
        return str;
    }

    @Override // p369x4.f
    @NotNull
    public final String b(@NotNull p385y4.c product) {
        Intrinsics.checkNotNullParameter(product, "product");
        p019b3.a.C0208a c0208a = new p019b3.a.C0208a(this.f37335h, this.f37334g);
        c0208a.f16225b = "predict_item_view";
        Charset charset = Charsets.UTF_8;
        String str = product.f37806a;
        StringBuilder sbQ = C1443e.q("i:", URLEncoder.encode(str, charset), ",t:");
        sbQ.append(product.f37809d);
        sbQ.append(",c:");
        sbQ.append(product.f37810e);
        c0208a.b(sbQ.toString(), "v");
        p019b3.a aVarA = c0208a.a();
        this.f37328a.b(aVarA);
        this.f37333f.f120b = str;
        String str2 = aVarA.f16219a;
        Intrinsics.checkNotNullExpressionValue(str2, "getId(...)");
        return str2;
    }

    @Override // p369x4.f
    @NotNull
    public final String c(@NotNull String orderId, @NotNull ArrayList items) {
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(items, "items");
        p051d3.b.a("Items must not be empty!", items);
        p019b3.a.C0208a c0208a = new p019b3.a.C0208a(this.f37335h, this.f37334g);
        c0208a.f16225b = "predict_purchase";
        c0208a.b(orderId, "oi");
        F4.a.f1995a.getClass();
        c0208a.b(F4.a.a(items), "co");
        p019b3.a aVarA = c0208a.a();
        this.f37328a.b(aVarA);
        this.f37333f.f119a = items;
        String str = aVarA.f16219a;
        Intrinsics.checkNotNullExpressionValue(str, "getId(...)");
        return str;
    }

    @Override // p369x4.f
    public final void d(@NotNull String tag, @Nullable Map<String, String> map) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        p019b3.a.C0208a c0208a = new p019b3.a.C0208a(this.f37335h, this.f37334g);
        c0208a.f16225b = "predict_tag";
        if (map == null) {
            c0208a.b(tag, "t");
        } else {
            c0208a.b(g.b(I.h(new Pair(Constants.NAME, tag), new Pair("attributes", map))).toString(), "ta");
        }
        this.f37328a.b(c0208a.a());
    }

    @Override // p369x4.f
    @NotNull
    public final String e(@NotNull String categoryPath) {
        Intrinsics.checkNotNullParameter(categoryPath, "categoryPath");
        p019b3.a.C0208a c0208a = new p019b3.a.C0208a(this.f37335h, this.f37334g);
        c0208a.f16225b = "predict_category_view";
        c0208a.b(categoryPath, "vc");
        p019b3.a aVarA = c0208a.a();
        this.f37328a.b(aVarA);
        this.f37333f.f121c = categoryPath;
        String str = aVarA.f16219a;
        Intrinsics.checkNotNullExpressionValue(str, "getId(...)");
        return str;
    }

    @Override // p369x4.f
    public final void f(@Nullable p305t3.a aVar) {
        try {
            this.f37328a.a(this.f37329b.a(), aVar);
        } catch (Exception e10) {
            if (aVar != null) {
                aVar.a(e10);
            }
        }
    }

    @Override // p369x4.f
    @NotNull
    public final String g(@NotNull ArrayList items) {
        Intrinsics.checkNotNullParameter(items, "items");
        p019b3.a.C0208a c0208a = new p019b3.a.C0208a(this.f37335h, this.f37334g);
        c0208a.f16225b = "predict_cart";
        c0208a.b(1, "cv");
        F4.a.f1995a.getClass();
        c0208a.b(F4.a.a(items), "ca");
        p019b3.a aVarA = c0208a.a();
        this.f37328a.b(aVarA);
        this.f37333f.f119a = items;
        String str = aVarA.f16219a;
        Intrinsics.checkNotNullExpressionValue(str, "getId(...)");
        return str;
    }

    @Override // p369x4.f
    public final void h(int i10, @Nullable String str, @Nullable p321u3.b bVar) {
        try {
            this.f37328a.a(this.f37329b.b(i10, str), bVar);
        } catch (Exception e10) {
            bVar.a(e10);
        }
    }

    @Override // p369x4.f
    @NotNull
    public final String i(@NotNull String searchTerm) {
        Intrinsics.checkNotNullParameter(searchTerm, "searchTerm");
        p019b3.a.C0208a c0208a = new p019b3.a.C0208a(this.f37335h, this.f37334g);
        c0208a.f16225b = "predict_search_term";
        c0208a.b(searchTerm, "q");
        p019b3.a aVarA = c0208a.a();
        this.f37328a.b(aVarA);
        this.f37333f.f122d = searchTerm;
        String str = aVarA.f16219a;
        Intrinsics.checkNotNullExpressionValue(str, "getId(...)");
        return str;
    }

    @Override // p369x4.f
    public final void j(@NotNull e logic, @Nullable Integer num, @Nullable List list, @Nullable String str, @NotNull p368x3.a.C0491a resultListener) {
        Intrinsics.checkNotNullParameter(logic, "recommendationLogic");
        Intrinsics.checkNotNullParameter(resultListener, "resultListener");
        B4.a aVar = this.f37331d;
        aVar.getClass();
        d dVar = new d(aVar.f359a, aVar.f360b, aVar.f361c);
        Intrinsics.checkNotNullParameter(logic, "logic");
        A4.a lastTrackedItemContainer = this.f37333f;
        Intrinsics.checkNotNullParameter(lastTrackedItemContainer, "lastTrackedItemContainer");
        dVar.f976e = logic;
        dVar.f977f = lastTrackedItemContainer;
        if (!((num != null ? num.intValue() : 1) > 0)) {
            throw new IllegalArgumentException("Limit must be greater than zero, or can be Null!");
        }
        dVar.f978g = num;
        dVar.f979h = str;
        dVar.f980i = list;
        this.f37328a.c(dVar.a(), new b(this, resultListener));
    }
}
