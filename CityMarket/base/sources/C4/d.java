package C4;

import B.l;
import android.net.Uri;
import android.text.TextUtils;
import androidx.datastore.preferences.protobuf.C1443e;
import com.emarsys.core.request.model.RequestMethod;
import com.emarsys.core.storage.f;
import com.huawei.hms.framework.common.BundleUtil;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.medallia.digital.mobilesdk.S0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p051d3.g;
import p174kotlin.Metadata;
import p174kotlin.collections.EmptyList;
import p174kotlin.collections.I;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p385y4.e;

/* JADX INFO: compiled from: PredictRequestModelBuilder.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u0000 (2\u00020\u0001:\u0001(B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\u001a\u001a\u00020\u00002\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u000bH\u0016J\u0018\u0010\u001b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0017\u0010\u001c\u001a\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0002\u0010\u001dJ\u0012\u0010\u001e\u001a\u00020\u00002\b\u0010\u0014\u001a\u0004\u0018\u00010\fH\u0016J\u0018\u0010\u001f\u001a\u00020\u00002\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016H\u0016J\b\u0010!\u001a\u00020\"H\u0016J\u0010\u0010#\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0012J\u0010\u0010$\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0012J\u0010\u0010%\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0012J\u001c\u0010&\u001a\u00020\f2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u000bH\u0012J\b\u0010'\u001a\u00020\fH\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0092\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000bX\u0092\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0092\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0092\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0092\u000e¢\u0006\u0004\n\u0002\u0010\u0013R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\fX\u0092\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016X\u0092\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0092\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/emarsys/predict/request/PredictRequestModelBuilder;", "", "requestContext", "Lcom/emarsys/predict/request/PredictRequestContext;", "headerFactory", "Lcom/emarsys/predict/request/PredictHeaderFactory;", "predictServiceEndpointProvider", "Lcom/emarsys/core/endpoint/ServiceEndpointProvider;", "<init>", "(Lcom/emarsys/predict/request/PredictRequestContext;Lcom/emarsys/predict/request/PredictHeaderFactory;Lcom/emarsys/core/endpoint/ServiceEndpointProvider;)V", "shardData", "", "", "logic", "Lcom/emarsys/predict/api/model/Logic;", "lastTrackedItemContainer", "Lcom/emarsys/predict/model/LastTrackedItemContainer;", "limit", "", "Ljava/lang/Integer;", "availabilityZone", "filters", "", "Lcom/emarsys/predict/api/model/RecommendationFilter;", "uriBuilder", "Landroid/net/Uri$Builder;", "withShardData", "withLogic", "withLimit", "(Ljava/lang/Integer;)Lcom/emarsys/predict/request/PredictRequestModelBuilder;", "withAvailabilityZone", "withFilters", "recommendationFilters", "build", "Lcom/emarsys/core/request/model/RequestModel;", "createRecommendationUrl", "createUrlWithData", "createUrlWithVariants", "createUrl", "createRecommendationFilterQueryValues", "Companion", "predict_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final c f972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final C4.a f973b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final H2.b f974c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public LinkedHashMap f975d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public e f976e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public A4.a f977f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public Integer f978g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public String f979h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public Object f980i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final Uri.Builder f981j;

    /* JADX INFO: compiled from: PredictRequestModelBuilder.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/emarsys/predict/request/PredictRequestModelBuilder$Companion;", "", "<init>", "()V", "DEFAULT_LIMIT", "", "predict_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
    }

    public d(@NotNull c requestContext, @NotNull C4.a headerFactory, @NotNull H2.b predictServiceEndpointProvider) {
        Intrinsics.checkNotNullParameter(requestContext, "requestContext");
        Intrinsics.checkNotNullParameter(headerFactory, "headerFactory");
        Intrinsics.checkNotNullParameter(predictServiceEndpointProvider, "predictServiceEndpointProvider");
        this.f972a = requestContext;
        this.f973b = headerFactory;
        this.f974c = predictServiceEndpointProvider;
        Uri.Builder builderAppendPath = Uri.parse(predictServiceEndpointProvider.a()).buildUpon().appendPath(requestContext.f967a);
        Intrinsics.checkNotNullExpressionValue(builderAppendPath, "appendPath(...)");
        this.f981j = builderAppendPath;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @NotNull
    public final W2.b a() {
        String string;
        c cVar = this.f972a;
        W2.b.a aVar = new W2.b.a(cVar.f969c, cVar.f970d);
        aVar.c(RequestMethod.GET);
        C4.a aVar2 = this.f973b;
        aVar2.getClass();
        HashMap headers = new HashMap();
        StringBuilder sb2 = new StringBuilder("EmarsysSDK|osversion:");
        c cVar2 = aVar2.f964a;
        sb2.append(cVar2.f968b.f1983m);
        sb2.append("|platform:");
        sb2.append(cVar2.f968b.f1977g ? "android" : "android-huawei");
        headers.put("User-Agent", sb2.toString());
        f fVar = cVar2.f971e;
        String strA = fVar.a("xp");
        String strA2 = fVar.a("predict_visitor_id");
        StringBuilder sb3 = new StringBuilder();
        if (strA != null) {
            sb3.append("xp=");
            sb3.append(strA);
            sb3.append(";");
        }
        if (strA2 != null) {
            sb3.append("cdv=");
            sb3.append(strA2);
        }
        if (strA != null || strA2 != null) {
            headers.put("Cookie", sb3.toString());
        }
        Intrinsics.checkNotNullExpressionValue(headers, "createBaseHeader(...)");
        Intrinsics.checkNotNullParameter(headers, "headers");
        aVar.f8822d = headers;
        e eVar = this.f976e;
        if (eVar != null) {
            if (this.f978g == null) {
                this.f978g = 5;
            }
            String strA3 = cVar.f971e.a("predict_visitor_id");
            Uri.Builder builder = this.f981j;
            if (strA3 != null) {
                builder.appendQueryParameter("vi", strA3);
            }
            String str = this.f979h;
            if (str != null) {
                builder.appendQueryParameter("az", str);
            }
            if (this.f980i != null) {
                ArrayList arrayList = new ArrayList();
                Object obj = this.f980i;
                if (obj != null) {
                    for (p385y4.d dVar : (Iterable) obj) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        String str2 = dVar.f37829b;
                        if (str2 == null) {
                            Intrinsics.l("field");
                            throw null;
                        }
                        linkedHashMap.put("f", str2);
                        String str3 = dVar.f37830c;
                        if (str3 == null) {
                            Intrinsics.l("comparison");
                            throw null;
                        }
                        linkedHashMap.put("r", str3);
                        List<String> list = dVar.f37831d;
                        if (list == null) {
                            Intrinsics.l("expectations");
                            throw null;
                        }
                        linkedHashMap.put("v", TextUtils.join(HiAnalyticsConstant.REPORT_VAL_SEPARATOR, list));
                        String str4 = dVar.f37828a;
                        if (str4 == null) {
                            Intrinsics.l(S0.f24292a);
                            throw null;
                        }
                        linkedHashMap.put("n", Boolean.valueOf(!str4.equals("EXCLUDE")));
                        arrayList.add(linkedHashMap);
                    }
                }
                String string2 = g.a(arrayList).toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                builder.appendQueryParameter("ex", string2);
            }
            String str5 = eVar.f37837a;
            if ("PERSONAL".equals(str5) || "HOME".equals(str5)) {
                List<String> list2 = eVar.f37839c;
                if (list2.isEmpty()) {
                    builder.appendQueryParameter("f", "f:" + str5 + ",l:" + this.f978g + ",o:0");
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    for (String str6 : list2) {
                        Integer num = this.f978g;
                        StringBuilder sbM = l.m("f:", str5, BundleUtil.UNDERLINE_TAG, str6, ",l:");
                        sbM.append(num);
                        sbM.append(",o:0");
                        arrayList2.add(sbM.toString());
                    }
                    builder.appendQueryParameter("f", TextUtils.join(HiAnalyticsConstant.REPORT_VAL_SEPARATOR, arrayList2));
                }
                string = builder.build().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            } else {
                builder.appendQueryParameter("f", "f:" + str5 + ",l:" + this.f978g + ",o:0");
                LinkedHashMap linkedHashMapQ = I.q(eVar.f37838b);
                if (linkedHashMapQ.isEmpty()) {
                    switch (str5.hashCode()) {
                        case -1961059229:
                            if (str5.equals("ALSO_BOUGHT")) {
                                A4.a aVar3 = this.f977f;
                                Intrinsics.c(aVar3);
                                if (aVar3.f120b != null) {
                                    e.a aVar4 = e.f37836d;
                                    A4.a aVar5 = this.f977f;
                                    Intrinsics.c(aVar5);
                                    String str7 = aVar5.f120b;
                                    Intrinsics.checkNotNullExpressionValue(str7, "getLastItemView(...)");
                                    aVar4.getClass();
                                    linkedHashMapQ.putAll(e.a.a(str7).f37838b);
                                }
                            }
                            break;
                        case -1853007448:
                            if (str5.equals("SEARCH")) {
                                A4.a aVar6 = this.f977f;
                                Intrinsics.c(aVar6);
                                if (aVar6.f122d != null) {
                                    e.a aVar7 = e.f37836d;
                                    A4.a aVar8 = this.f977f;
                                    Intrinsics.c(aVar8);
                                    String searchTerm = aVar8.f122d;
                                    Intrinsics.checkNotNullExpressionValue(searchTerm, "getLastSearchTerm(...)");
                                    aVar7.getClass();
                                    Intrinsics.checkNotNullParameter(searchTerm, "searchTerm");
                                    linkedHashMapQ.putAll(new e("SEARCH", C1443e.r("q", searchTerm), EmptyList.f31207a).f37838b);
                                }
                            }
                            break;
                        case 2061088:
                            if (str5.equals("CART")) {
                                A4.a aVar9 = this.f977f;
                                Intrinsics.c(aVar9);
                                if (aVar9.f119a != null) {
                                    e.a aVar10 = e.f37836d;
                                    A4.a aVar11 = this.f977f;
                                    Intrinsics.c(aVar11);
                                    ArrayList arrayList3 = aVar11.f119a;
                                    Intrinsics.checkNotNullExpressionValue(arrayList3, "getLastCartItems(...)");
                                    aVar10.getClass();
                                    linkedHashMapQ.putAll(e.a.b(arrayList3).f37838b);
                                }
                            }
                            break;
                        case 324042425:
                            if (str5.equals("POPULAR")) {
                                A4.a aVar12 = this.f977f;
                                Intrinsics.c(aVar12);
                                if (aVar12.f121c != null) {
                                    e.a aVar13 = e.f37836d;
                                    A4.a aVar14 = this.f977f;
                                    Intrinsics.c(aVar14);
                                    String categoryPath = aVar14.f121c;
                                    Intrinsics.checkNotNullExpressionValue(categoryPath, "getLastCategoryPath(...)");
                                    aVar13.getClass();
                                    Intrinsics.checkNotNullParameter(categoryPath, "categoryPath");
                                    linkedHashMapQ.putAll(new e("POPULAR", C1443e.r("vc", categoryPath), EmptyList.f31207a).f37838b);
                                }
                            }
                            break;
                        case 833137918:
                            if (str5.equals("CATEGORY")) {
                                A4.a aVar15 = this.f977f;
                                Intrinsics.c(aVar15);
                                if (aVar15.f121c != null) {
                                    e.a aVar16 = e.f37836d;
                                    A4.a aVar17 = this.f977f;
                                    Intrinsics.c(aVar17);
                                    String categoryPath2 = aVar17.f121c;
                                    Intrinsics.checkNotNullExpressionValue(categoryPath2, "getLastCategoryPath(...)");
                                    aVar16.getClass();
                                    Intrinsics.checkNotNullParameter(categoryPath2, "categoryPath");
                                    linkedHashMapQ.putAll(new e("CATEGORY", C1443e.r("vc", categoryPath2), EmptyList.f31207a).f37838b);
                                }
                            }
                            break;
                        case 1808476171:
                            if (str5.equals("RELATED")) {
                                A4.a aVar18 = this.f977f;
                                Intrinsics.c(aVar18);
                                if (aVar18.f120b != null) {
                                    e.a aVar19 = e.f37836d;
                                    A4.a aVar20 = this.f977f;
                                    Intrinsics.c(aVar20);
                                    String str8 = aVar20.f120b;
                                    Intrinsics.checkNotNullExpressionValue(str8, "getLastItemView(...)");
                                    aVar19.getClass();
                                    linkedHashMapQ.putAll(e.a.c(str8).f37838b);
                                }
                            }
                            break;
                    }
                }
                for (String str9 : linkedHashMapQ.keySet()) {
                    builder.appendQueryParameter(str9, (String) linkedHashMapQ.get(str9));
                }
                string = builder.build().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            }
            builder.clearQuery();
            aVar.e(string);
        } else {
            LinkedHashMap linkedHashMap2 = this.f975d;
            Intrinsics.c(linkedHashMap2);
            Uri.Builder builderAppendPath = Uri.parse(this.f974c.a()).buildUpon().appendPath(cVar.f967a);
            for (String str10 : linkedHashMap2.keySet()) {
                builderAppendPath.appendQueryParameter(str10, String.valueOf(linkedHashMap2.get(str10)));
            }
            String string3 = builderAppendPath.build().toString();
            Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
            aVar.e(string3);
        }
        return aVar.a();
    }
}
