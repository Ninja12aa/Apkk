package p385y4;

import B.l;
import androidx.datastore.preferences.protobuf.C1443e;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.net.URLEncoder;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.collections.EmptyList;
import p174kotlin.collections.I;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.Charsets;

/* JADX INFO: compiled from: RecommendationLogic.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010 \n\u0002\b\n\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B7\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR \u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/emarsys/predict/api/model/RecommendationLogic;", "Lcom/emarsys/predict/api/model/Logic;", "logicName", "", "data", "", "variants", "", "<init>", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/List;)V", "getLogicName", "()Ljava/lang/String;", "getData", "()Ljava/util/Map;", "getVariants", "()Ljava/util/List;", "Companion", "predict-api_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final a f37836d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f37837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Map<String, String> f37838b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final List<String> f37839c;

    /* JADX INFO: compiled from: RecommendationLogic.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\r\u001a\u00020\u000eH\u0007J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0005H\u0007J\b\u0010\u0010\u001a\u00020\u000eH\u0007J\u0016\u0010\u0010\u001a\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0007J\b\u0010\u0014\u001a\u00020\u000eH\u0007J\u0010\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0005H\u0007J\b\u0010\u0016\u001a\u00020\u000eH\u0007J\u0010\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0005H\u0007J\b\u0010\u0018\u001a\u00020\u000eH\u0007J\u0010\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0005H\u0007J\b\u0010\u0019\u001a\u00020\u000eH\u0007J\u0010\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0005H\u0007J\u001a\u0010\u001a\u001a\u00020\u000e2\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0012H\u0007J\u001a\u0010\u001c\u001a\u00020\u000e2\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0012H\u0007J\u0016\u0010\u001d\u001a\u00020\u00052\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002J\u0012\u0010\u001f\u001a\u00020\u00052\b\u0010 \u001a\u0004\u0018\u00010\u0013H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/emarsys/predict/api/model/RecommendationLogic$Companion;", "", "<init>", "()V", "SEARCH", "", "CART", "RELATED", "CATEGORY", "ALSO_BOUGHT", "POPULAR", "PERSONAL", "HOME", "search", "Lcom/emarsys/predict/api/model/Logic;", "searchTerm", "cart", "cartItems", "", "Lcom/emarsys/predict/api/model/CartItem;", "related", "itemId", "category", "categoryPath", "alsoBought", "popular", "personal", "variants", "home", "cartItemsToQueryParam", "items", "cartItemToQueryParam", "cartItem", "predict-api_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public static e a(@NotNull String itemId) {
            Intrinsics.checkNotNullParameter(itemId, "itemId");
            return new e("ALSO_BOUGHT", C1443e.r("v", l.k("i:", URLEncoder.encode(itemId, Charsets.UTF_8))), EmptyList.f31207a);
        }

        @NotNull
        public static e b(@NotNull List cartItems) {
            Intrinsics.checkNotNullParameter(cartItems, "cartItems");
            Pair pair = new Pair("cv", "1");
            StringBuilder sb2 = new StringBuilder();
            int size = cartItems.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (i10 != 0) {
                    sb2.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
                }
                p385y4.a aVar = (p385y4.a) cartItems.get(i10);
                Intrinsics.c(aVar);
                sb2.append("i:" + URLEncoder.encode(aVar.getF37803a(), Charsets.UTF_8) + ",p:" + aVar.getF37804b() + ",q:" + aVar.getF37805c());
            }
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return new e("CART", I.h(pair, new Pair("ca", string)), EmptyList.f31207a);
        }

        @NotNull
        public static e c(@NotNull String itemId) {
            Intrinsics.checkNotNullParameter(itemId, "itemId");
            return new e("RELATED", C1443e.r("v", l.k("i:", URLEncoder.encode(itemId, Charsets.UTF_8))), EmptyList.f31207a);
        }
    }

    public e(@NotNull String logicName, @NotNull Map<String, String> data, @NotNull List<String> variants) {
        Intrinsics.checkNotNullParameter(logicName, "logicName");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(variants, "variants");
        this.f37837a = logicName;
        this.f37838b = data;
        this.f37839c = variants;
    }

    public e(String str, Map map, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? I.f() : map, (i10 & 4) != 0 ? EmptyList.f31207a : list);
    }
}
