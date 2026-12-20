package p155jc;

import android.content.Context;
import android.util.Log;
import androidx.datastore.preferences.protobuf.C1443e;
import com.medallia.digital.mobilesdk.S0;
import io.constructor.data.model.browse.BrowseResponse;
import io.constructor.data.model.browse.BrowseResponseInner;
import io.constructor.data.model.common.FilterFacet;
import io.constructor.data.model.common.FilterFacetOption;
import io.constructor.data.model.common.FilterGroup;
import io.constructor.data.model.common.FilterSortOption;
import io.constructor.data.model.common.RecommendationStrategy;
import io.constructor.data.model.common.Result;
import io.constructor.data.model.common.ResultData;
import io.constructor.data.model.common.ResultFacet;
import io.constructor.data.model.common.ResultGroup;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugins.firebase.analytics.Constants;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import p077ed.c;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.EmptyList;
import p174kotlin.collections.H;
import p174kotlin.collections.I;
import p174kotlin.collections.p;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.MatcherMatchResult;
import p174kotlin.text.Regex;
import p174kotlin.text.StringsKt;
import p282rc.b;
import p316te.C3279g;
import p316te.P;
import p316te.X;

/* JADX INFO: compiled from: ConstructorChannelHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 N2\u00020\u0001:\u0001NB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0018\u0010\r\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0018\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0018\u0010\u000f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0018\u0010\u0010\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0018\u0010\u0011\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0018\u0010\u0012\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0018\u0010\u0013\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0018\u0010\u0014\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0018\u0010\u0015\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0018\u0010\u0016\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0018\u0010\u0017\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0018\u0010\u0018\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0018\u0010\u0019\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0018\u0010\u001a\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0018\u0010\u001b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J \u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u001f\u0018\u00010\u001d2\u0006\u0010 \u001a\u00020!H\u0002J\u0018\u0010\"\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010#\u001a\u00020$2\u0006\u0010 \u001a\u00020!H\u0002J:\u0010%\u001a\u0002H&\"\u0004\b\u0000\u0010&2\u0006\u0010'\u001a\u00020\u001e2\u001c\u0010(\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H&0*\u0012\u0006\u0012\u0004\u0018\u00010\u001f0)H\u0082@¢\u0006\u0002\u0010+J&\u0010,\u001a\u0004\u0018\u00010\u001e2\u001a\u0010-\u001a\u0016\u0012\u0004\u0012\u00020\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0.\u0018\u00010\u001dH\u0002J\u0018\u0010/\u001a\b\u0012\u0004\u0012\u00020\u001e0.2\b\u00100\u001a\u0004\u0018\u00010\u001eH\u0002J\u001a\u00101\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010.2\b\u00100\u001a\u0004\u0018\u00010\u001eH\u0002J\u0018\u00102\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0018\u00103\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u001e\u00104\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u001d2\u0006\u00105\u001a\u000206H\u0002J\u001e\u00107\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u001d2\u0006\u00108\u001a\u000209H\u0002J\u001e\u0010:\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u001d2\u0006\u0010;\u001a\u00020<H\u0002J\u001e\u0010=\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u001d2\u0006\u0010;\u001a\u00020>H\u0002J\u001e\u0010?\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u001d2\u0006\u0010;\u001a\u00020@H\u0002Jo\u0010A\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u001d2\b\u0010B\u001a\u0004\u0018\u00010\u001e2\b\u0010C\u001a\u0004\u0018\u00010D2\u000e\u0010E\u001a\n\u0012\u0004\u0012\u000206\u0018\u00010.2\u000e\u0010F\u001a\n\u0012\u0004\u0012\u00020G\u0018\u00010.2\u000e\u0010H\u001a\n\u0012\u0004\u0012\u000209\u0018\u00010.2\u000e\u0010I\u001a\n\u0012\u0004\u0012\u00020J\u0018\u00010.H\u0002¢\u0006\u0002\u0010KJ\u001e\u0010L\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u001d2\u0006\u0010;\u001a\u00020MH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006O"}, d2 = {"Lcom/vinneren/lacomer/ConstructorChannelHandler;", "Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;", "appContext", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "onMethodCall", "", "call", "Lio/flutter/plugin/common/MethodCall;", "result", "Lio/flutter/plugin/common/MethodChannel$Result;", "setUserId", "initialize", "trackInputFocus", "trackSearchSubmit", "trackSearchResultsLoaded", "trackSearchResultClick", "trackItemDetailLoad", "trackConversion", "trackPurchase", "trackAutocompleteSelect", "trackBrowseResultsLoaded", "trackBrowseResultClick", "trackRecommendationResultsView", "trackRecommendationResultClick", "search", "browse", "httpErrorDetails", "", "", "", "e", "", "lookupByIds", "isTransientTimeout", "", "withTimeoutRetry", "T", "operation", "block", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "extractSucursalId", "filters", "", "buildCatalogHiddenFields", "sucursalId", "buildCatalogHiddenFacets", "autocomplete", "getRecommendations", "resultToMap", "item", "Lio/constructor/data/model/common/Result;", "filterGroupToMap", "group", "Lio/constructor/data/model/common/FilterGroup;", "browseResponseToMap", "response", "Lio/constructor/data/model/browse/BrowseResponse;", "searchResponseToMap", "Lio/constructor/data/model/search/SearchResponse;", "recommendationsResponseToMap", "Lio/constructor/data/model/recommendations/RecommendationsResponse;", "catalogResponseToMap", "resultId", "resultCount", "", "results", "facets", "Lio/constructor/data/model/common/FilterFacet;", "groups", "sortOptions", "Lio/constructor/data/model/common/FilterSortOption;", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Ljava/util/Map;", "autocompleteResponseToMap", "Lio/constructor/data/model/autocomplete/AutocompleteResponse;", "Companion", "app_cityRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class a implements MethodChannel.MethodCallHandler {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final Regex f30653b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final Map<String, Object> f30654c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Context f30655a;

    /* JADX INFO: renamed from: jc.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ConstructorChannelHandler.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/vinneren/lacomer/ConstructorChannelHandler$Companion;", "", "<init>", "()V", "TAG", "", "GROUPS_MAX_DEPTH", "", "TIMEOUT_RETRY_DELAY_MS", "", "ACTIVE_SUCURSAL_KEY_REGEX", "Lkotlin/text/Regex;", "CATALOG_FMT_OPTIONS", "", "app_cityRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class C0376a {
        private C0376a() {
        }

        public /* synthetic */ C0376a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new C0376a(null);
        f30653b = new Regex("^s_(\\d+)\\.activo$");
        f30654c = H.d(new Pair("groups_max_depth", 2));
    }

    public a(@NotNull Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.f30655a = appContext;
    }

    public static final Map a(a aVar, BrowseResponse browseResponse) {
        aVar.getClass();
        BrowseResponseInner response = browseResponse.getResponse();
        return e(browseResponse.getResultId(), response != null ? Integer.valueOf(response.getResultCount()) : null, response != null ? response.getResults() : null, response != null ? response.getFacets() : null, response != null ? response.getGroups() : null, response != null ? response.getFilterSortOptions() : null);
    }

    public static final List b(a aVar, String str) {
        aVar.getClass();
        if (str == null) {
            return null;
        }
        return C2979o.c("s_" + str + ".precio_venta");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object c(a aVar, String str, Function1 function1, c cVar) {
        g gVar;
        Function1 function2;
        String lowerCase;
        aVar.getClass();
        if (cVar instanceof g) {
            gVar = (g) cVar;
            int i10 = gVar.f30772e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f30772e = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(aVar, cVar);
            }
        } else {
            gVar = new g(aVar, cVar);
        }
        Object objInvoke = gVar.f30770c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = gVar.f30772e;
        try {
            if (i11 != 0) {
                if (i11 == 1) {
                    function1 = gVar.f30769b;
                    str = gVar.f30768a;
                    q.b(objInvoke);
                } else if (i11 == 2) {
                    function2 = gVar.f30769b;
                    q.b(objInvoke);
                    gVar.f30768a = null;
                    gVar.f30769b = null;
                    gVar.f30772e = 3;
                    objInvoke = function2.invoke(gVar);
                    if (objInvoke == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i11 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    q.b(objInvoke);
                }
                return objInvoke;
            }
            q.b(objInvoke);
            gVar.f30768a = str;
            gVar.f30769b = function1;
            gVar.f30772e = 1;
            objInvoke = function1.invoke(gVar);
            if (objInvoke == coroutineSingletons) {
                return coroutineSingletons;
            }
        } catch (Exception e10) {
            if (!(e10 instanceof CancellationException)) {
                Throwable cause = e10;
                while (true) {
                    if (cause != null) {
                        if ((cause instanceof SocketTimeoutException) || (cause instanceof InterruptedIOException)) {
                            break;
                        }
                        String message = cause.getMessage();
                        if (message != null) {
                            lowerCase = message.toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        } else {
                            lowerCase = null;
                        }
                        if (lowerCase == null) {
                            lowerCase = "";
                        }
                        if (StringsKt.B(lowerCase, "timeout", false) || StringsKt.B(lowerCase, "timed out", false)) {
                            break;
                        }
                        cause = cause.getCause();
                    }
                }
                Log.w("ConstructorIO", str + " timeout transitorio, reintentando una vez: " + e10.getMessage());
                gVar.f30768a = null;
                gVar.f30769b = function1;
                gVar.f30772e = 2;
                if (P.a(300L, gVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                function2 = function1;
            }
            throw e10;
        }
        return objInvoke;
    }

    public static List d(String str) {
        return str != null ? C2979o.c("sucursales_data.s_".concat(str)) : C2979o.c("sucursales_data");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.collections.z] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v18, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2, types: [kotlin.collections.z] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r3v1, types: [kotlin.collections.z] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v13, types: [kotlin.collections.z] */
    /* JADX WARN: Type inference failed for: r7v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v15, types: [java.util.ArrayList] */
    public static Map e(String str, Integer num, List list, List list2, List list3, List list4) {
        ?? arrayList;
        ?? r17;
        String str2;
        EmptyList emptyList;
        Object obj;
        ?? arrayList2;
        ?? arrayList3;
        String str3;
        ArrayList arrayList4;
        Pair pair;
        ?? arrayList5;
        if (list != null) {
            List list5 = list;
            arrayList = new ArrayList(p174kotlin.collections.q.m(list5, 10));
            Iterator it = list5.iterator();
            while (it.hasNext()) {
                arrayList.add(h((Result) it.next()));
            }
        } else {
            arrayList = EmptyList.f31207a;
        }
        String str4 = "display_name";
        if (list2 != null) {
            List list6 = list2;
            ArrayList arrayList6 = new ArrayList(p174kotlin.collections.q.m(list6, 10));
            Iterator it2 = list6.iterator();
            ?? r10 = arrayList;
            ArrayList arrayList7 = arrayList6;
            while (it2.hasNext()) {
                FilterFacet filterFacet = (FilterFacet) it2.next();
                Pair pair2 = new Pair(Constants.NAME, filterFacet.getName());
                Pair pair3 = new Pair(str4, filterFacet.getDisplayName());
                Pair pair4 = new Pair(S0.f24292a, filterFacet.getType());
                Pair pair5 = new Pair("min", filterFacet.getMin());
                Pair pair6 = new Pair("max", filterFacet.getMax());
                Pair pair7 = new Pair("hidden", filterFacet.getHidden());
                Pair pair8 = new Pair("status", filterFacet.getStatus());
                Pair pair9 = new Pair("data", filterFacet.getData());
                List<FilterFacetOption> options = filterFacet.getOptions();
                if (options != null) {
                    List<FilterFacetOption> list7 = options;
                    arrayList5 = new ArrayList(p174kotlin.collections.q.m(list7, 10));
                    Iterator it3 = list7.iterator();
                    ArrayList arrayList8 = arrayList7;
                    while (it3.hasNext()) {
                        FilterFacetOption filterFacetOption = (FilterFacetOption) it3.next();
                        arrayList5.add(I.h(new Pair("value", filterFacetOption.getValue()), new Pair(str4, filterFacetOption.getDisplayName()), new Pair("count", Integer.valueOf(filterFacetOption.getCount())), new Pair("status", filterFacetOption.getStatus()), new Pair("data", filterFacetOption.getData())));
                        it3 = it3;
                        pair9 = pair9;
                        arrayList8 = arrayList8;
                        str4 = str4;
                    }
                    str3 = str4;
                    arrayList4 = arrayList8;
                    pair = pair9;
                } else {
                    str3 = str4;
                    arrayList4 = arrayList7;
                    pair = pair9;
                    arrayList5 = EmptyList.f31207a;
                }
                ArrayList arrayList9 = arrayList4;
                arrayList9.add(I.h(pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair, new Pair("options", arrayList5)));
                it2 = it2;
                arrayList7 = arrayList9;
                r10 = r10;
                str4 = str3;
            }
            r17 = r10;
            str2 = str4;
            obj = arrayList7;
        } else {
            r17 = arrayList;
            str2 = "display_name";
            emptyList = EmptyList.f31207a;
        }
        if (list3 != null) {
            obj = emptyList;
            List list8 = list3;
            arrayList2 = new ArrayList(p174kotlin.collections.q.m(list8, 10));
            Iterator it4 = list8.iterator();
            while (it4.hasNext()) {
                arrayList2.add(g((FilterGroup) it4.next()));
            }
        } else {
            obj = emptyList;
            arrayList2 = EmptyList.f31207a;
        }
        if (list4 != null) {
            List<FilterSortOption> list9 = list4;
            arrayList3 = new ArrayList(p174kotlin.collections.q.m(list9, 10));
            for (FilterSortOption filterSortOption : list9) {
                String str5 = str2;
                arrayList3.add(I.h(new Pair("sort_by", filterSortOption.getSortBy()), new Pair("sort_order", filterSortOption.getSortOrder()), new Pair(str5, filterSortOption.getDisplayName()), new Pair("status", filterSortOption.getStatus())));
                str2 = str5;
            }
        } else {
            arrayList3 = EmptyList.f31207a;
        }
        return I.h(new Pair("result_id", str), new Pair("total_num_results", Integer.valueOf(num != null ? num.intValue() : 0)), new Pair("results", r17), new Pair("facets", obj), new Pair("groups", arrayList2), new Pair("sort_options", arrayList3));
    }

    public static String f(Map map) {
        String strL;
        String str;
        String string;
        if (map == null) {
            return null;
        }
        List list = (List) map.get("sucursales");
        if (list == null || (str = (String) CollectionsKt.firstOrNull(list)) == null || (string = StringsKt.X(str).toString()) == null || (strL = StringsKt.L(string, "s_")) == null || strL.length() <= 0) {
            strL = null;
        }
        if (strL != null) {
            return strL;
        }
        Iterator it = map.keySet().iterator();
        while (it.hasNext()) {
            MatcherMatchResult matcherMatchResultB = f30653b.b(StringsKt.X((String) it.next()).toString());
            String str2 = matcherMatchResultB != null ? (String) CollectionsKt.K(1, matcherMatchResultB.a()) : null;
            if (str2 != null) {
                return str2;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [kotlin.collections.z] */
    /* JADX WARN: Type inference failed for: r10v2, types: [kotlin.collections.z] */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.util.ArrayList] */
    public static Map g(FilterGroup filterGroup) {
        Object arrayList;
        Object arrayList2;
        Pair pair = new Pair("group_id", filterGroup.getGroupId());
        Pair pair2 = new Pair("display_name", filterGroup.getDisplayName());
        Integer count = filterGroup.getCount();
        Pair pair3 = new Pair("count", Integer.valueOf(count != null ? count.intValue() : 0));
        Pair pair4 = new Pair("data", filterGroup.getData());
        List<FilterGroup> children = filterGroup.getChildren();
        if (children != null) {
            List<FilterGroup> list = children;
            arrayList = new ArrayList(p174kotlin.collections.q.m(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(g((FilterGroup) it.next()));
            }
        } else {
            arrayList = EmptyList.f31207a;
        }
        Pair pair5 = new Pair("children", arrayList);
        List<FilterGroup> parents = filterGroup.getParents();
        if (parents != null) {
            List<FilterGroup> list2 = parents;
            arrayList2 = new ArrayList(p174kotlin.collections.q.m(list2, 10));
            for (FilterGroup filterGroup2 : list2) {
                Pair pair6 = new Pair("group_id", filterGroup2.getGroupId());
                Pair pair7 = new Pair("display_name", filterGroup2.getDisplayName());
                Integer count2 = filterGroup2.getCount();
                arrayList2.add(I.h(pair6, pair7, new Pair("count", Integer.valueOf(count2 != null ? count2.intValue() : 0))));
            }
        } else {
            arrayList2 = EmptyList.f31207a;
        }
        return I.h(pair, pair2, pair3, pair4, pair5, new Pair("parents", arrayList2));
    }

    public static Map h(Result result) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ResultData data = result.getData();
        if (data != null) {
            linkedHashMap.put("id", data.getId());
            linkedHashMap.put("image_url", data.getImageUrl());
            linkedHashMap.put("url", data.getUrl());
            linkedHashMap.put("description", data.getDescription());
            Map<String, Object> metadata = data.getMetadata();
            if (metadata != null) {
                linkedHashMap.putAll(metadata);
            }
            List<ResultGroup> groups = data.getGroups();
            if (groups != null) {
                List<ResultGroup> list = groups;
                ArrayList arrayList = new ArrayList(p174kotlin.collections.q.m(list, 10));
                for (ResultGroup resultGroup : list) {
                    arrayList.add(I.h(new Pair("group_id", resultGroup.getGroupId()), new Pair("display_name", resultGroup.getDisplayName()), new Pair("path", resultGroup.getPath())));
                }
                linkedHashMap.put("groups", arrayList);
            }
            List<ResultFacet> facets = data.getFacets();
            if (facets != null) {
                List<ResultFacet> list2 = facets;
                ArrayList arrayList2 = new ArrayList(p174kotlin.collections.q.m(list2, 10));
                for (ResultFacet resultFacet : list2) {
                    arrayList2.add(I.h(new Pair(Constants.NAME, resultFacet.getName()), new Pair("values", resultFacet.getValues())));
                }
                linkedHashMap.put("facets", arrayList2);
            }
        }
        RecommendationStrategy strategy = result.getStrategy();
        String id2 = strategy != null ? strategy.getId() : null;
        return I.h(new Pair("value", result.getValue()), new Pair("is_slotted", result.isSlotted()), new Pair("matched_terms", result.getMatchedTerms()), new Pair("strategy_id", id2), new Pair("strategy", id2 != null ? C1443e.r("id", id2) : null), new Pair("data", linkedHashMap));
    }

    public static void i(MethodCall methodCall, MethodChannel.Result result) {
        String str = (String) methodCall.argument("podId");
        String str2 = (String) methodCall.argument("strategyId");
        if (str2 == null) {
            str2 = "";
        }
        String str3 = str2;
        String str4 = (String) methodCall.argument("customerId");
        if (str4 == null) {
            str4 = (String) methodCall.argument("customerID");
        }
        String str5 = str4;
        String str6 = (String) methodCall.argument("variationId");
        String str7 = (String) methodCall.argument("sectionName");
        if (str7 == null) {
            str7 = "Products";
        }
        String str8 = str7;
        String str9 = (String) methodCall.argument("resultId");
        Integer num = (Integer) methodCall.argument("numResultsPerPage");
        Integer num2 = (Integer) methodCall.argument("resultPage");
        int iIntValue = num2 != null ? num2.intValue() : 1;
        Integer num3 = (Integer) methodCall.argument("resultCount");
        Integer num4 = (Integer) methodCall.argument("resultPositionOnPage");
        List list = (List) methodCall.argument("seedItemIds");
        Map map = (Map) methodCall.argument("analyticsTags");
        if (str == null || StringsKt.G(str) || str5 == null || StringsKt.G(str5)) {
            result.error("INVALID_ARGUMENTS", "podId y customerId son requeridos.", null);
            return;
        }
        try {
            b bVar = b.f35679a;
            Integer numValueOf = Integer.valueOf(iIntValue);
            bVar.getClass();
            b.n(str, str3, str5, str6, str8, str9, num, numValueOf, num3, num4, map, list);
            Log.d("ConstructorIO", "trackRecommendationResultClick OK");
            result.success(null);
        } catch (Exception e10) {
            Log.e("ConstructorIO", "Error en trackRecommendationResultClick: " + e10.getMessage());
            result.error("TRACK_ERROR", e10.getLocalizedMessage(), null);
        }
    }

    public static void j(MethodCall methodCall, MethodChannel.Result result) {
        String[] strArr;
        String str = (String) methodCall.argument("podId");
        Integer num = (Integer) methodCall.argument("numResultsViewed");
        int iIntValue = num != null ? num.intValue() : 0;
        List list = (List) methodCall.argument("itemIds");
        List list2 = (List) methodCall.argument("seedItemIds");
        Integer num2 = (Integer) methodCall.argument("resultPage");
        int iIntValue2 = num2 != null ? num2.intValue() : 1;
        Integer num3 = (Integer) methodCall.argument("resultCount");
        String str2 = (String) methodCall.argument("resultId");
        String str3 = (String) methodCall.argument("sectionName");
        if (str3 == null) {
            str3 = "Products";
        }
        String str4 = (String) methodCall.argument("url");
        if (str4 == null) {
            str4 = "Not Available";
        }
        Map map = (Map) methodCall.argument("analyticsTags");
        if (str == null || StringsKt.G(str)) {
            result.error("INVALID_ARGUMENTS", "podId es requerido.", null);
            return;
        }
        if (list != null) {
            try {
                strArr = (String[]) list.toArray(new String[0]);
                if (strArr == null) {
                    strArr = new String[0];
                }
            } catch (Exception e10) {
                Log.e("ConstructorIO", "Error en trackRecommendationResultsView: " + e10.getMessage());
                result.error("TRACK_ERROR", e10.getLocalizedMessage(), null);
                return;
            }
        } else {
            strArr = new String[0];
        }
        String[] strArr2 = strArr;
        b bVar = b.f35679a;
        Integer numValueOf = Integer.valueOf(iIntValue2);
        Integer numValueOf2 = Integer.valueOf(num3 != null ? num3.intValue() : strArr2.length);
        bVar.getClass();
        b.o(str, strArr2, iIntValue, numValueOf, numValueOf2, str2, str3, str4, map, list2);
        Log.d("ConstructorIO", "trackRecommendationResultsView OK");
        result.success(null);
    }

    public static void k(MethodCall methodCall, MethodChannel.Result result) {
        String str = (String) methodCall.argument("searchTerm");
        Integer num = (Integer) methodCall.argument("resultCount");
        int iIntValue = num != null ? num.intValue() : 0;
        List list = (List) methodCall.argument("customerIds");
        Map map = (Map) methodCall.argument("analyticsTags");
        if (str == null || StringsKt.G(str)) {
            result.error("INVALID_ARGUMENTS", "searchTerm es obligatorio.", null);
            return;
        }
        try {
            b bVar = b.f35679a;
            String[] strArr = list != null ? (String[]) list.toArray(new String[0]) : null;
            bVar.getClass();
            b.q(str, iIntValue, strArr, map);
            Log.d("ConstructorIO", "trackSearchResultsLoaded OK");
            result.success(null);
        } catch (Exception e10) {
            Log.e("ConstructorIO", "Error en trackSearchResultsLoaded: " + e10.getMessage());
            result.error("TRACK_ERROR", e10.getLocalizedMessage(), null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:135:0x0338  */
    /* JADX WARN: Code duplicated, block: B:147:0x036b  */
    /* JADX WARN: Code duplicated, block: B:220:0x04fe A[Catch: Exception -> 0x04f3, TryCatch #9 {Exception -> 0x04f3, blocks: (B:211:0x04ec, B:220:0x04fe, B:226:0x050c, B:228:0x0511, B:217:0x04f7), top: B:601:0x04ec }] */
    /* JADX WARN: Code duplicated, block: B:222:0x0502  */
    /* JADX WARN: Code duplicated, block: B:224:0x0506  */
    /* JADX WARN: Code duplicated, block: B:225:0x050a  */
    /* JADX WARN: Code duplicated, block: B:370:0x0836  */
    /* JADX WARN: Code duplicated, block: B:382:0x0869  */
    /* JADX WARN: Code duplicated, block: B:466:0x0a46  */
    /* JADX WARN: Code duplicated, block: B:46:0x0113  */
    /* JADX WARN: Code duplicated, block: B:478:0x0a79  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public final void onMethodCall(@NotNull MethodCall call, @NotNull MethodChannel.Result result) {
        String[] strArr;
        int iIntValue;
        String strY;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        String string;
        String string2;
        ArrayList arrayList4;
        ArrayList arrayList5;
        ArrayList arrayList6;
        ArrayList arrayList7;
        ResultGroup resultGroup;
        ResultGroup resultGroup2;
        String str;
        ArrayList arrayList8;
        ArrayList arrayList9;
        ArrayList arrayList10;
        ArrayList arrayList11;
        String str2;
        ArrayList arrayList12;
        String string3;
        String string4;
        String string5;
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        String str3 = call.method;
        if (str3 != null) {
            switch (str3.hashCode()) {
                case -2046998648:
                    if (str3.equals("trackSearchResultsLoaded")) {
                        k(call, result);
                        return;
                    }
                    break;
                case -1788474649:
                    if (str3.equals("trackRecommendationResultClick")) {
                        i(call, result);
                        return;
                    }
                    break;
                case -1744800969:
                    if (str3.equals("trackRecommendationResultsView")) {
                        j(call, result);
                        return;
                    }
                    break;
                case -1571420698:
                    if (str3.equals("trackBrowseResultsLoaded")) {
                        String str4 = (String) call.argument("filterName");
                        String str5 = (String) call.argument("filterValue");
                        Integer num = (Integer) call.argument("resultCount");
                        int iIntValue2 = num != null ? num.intValue() : 0;
                        List list = (List) call.argument("customerIds");
                        if (list == null) {
                            list = (List) call.argument("itemIds");
                        }
                        String str6 = (String) call.argument("sectionName");
                        String str7 = str6 == null ? "Products" : str6;
                        String str8 = (String) call.argument("url");
                        String str9 = str8 == null ? "Not Available" : str8;
                        Map map = (Map) call.argument("analyticsTags");
                        if (str4 == null || StringsKt.G(str4) || str5 == null || StringsKt.G(str5)) {
                            result.error("INVALID_ARGUMENTS", "filterName y filterValue son requeridos.", null);
                            return;
                        }
                        try {
                            b bVar = b.f35679a;
                            if (list == null || (strArr = (String[]) list.toArray(new String[0])) == null) {
                                strArr = new String[0];
                            }
                            String[] strArr2 = strArr;
                            bVar.getClass();
                            b.i(str4, str5, strArr2, iIntValue2, str7, str9, map);
                            Log.d("ConstructorIO", "trackBrowseResultsLoaded OK");
                            result.success(null);
                            return;
                        } catch (Exception e10) {
                            Log.e("ConstructorIO", "Error en trackBrowseResultsLoaded: " + e10.getMessage());
                            result.error("TRACK_ERROR", e10.getLocalizedMessage(), null);
                            return;
                        }
                    }
                    break;
                case -1456126247:
                    if (str3.equals("trackInputFocus")) {
                        try {
                            String str10 = (String) call.argument("searchTerm");
                            String str11 = str10 == null ? "" : str10;
                            b.f35679a.getClass();
                            b.k(str11);
                            Log.d("ConstructorIO", "trackInputFocus OK");
                            result.success(null);
                            return;
                        } catch (Exception e11) {
                            Log.e("ConstructorIO", "Error en trackInputFocus: " + e11.getMessage());
                            result.error("TRACKING_ERROR", e11.getMessage(), null);
                            return;
                        }
                    }
                    break;
                case -1448366986:
                    if (str3.equals("trackBrowseResultClick")) {
                        String str12 = (String) call.argument("filterName");
                        String str13 = (String) call.argument("filterValue");
                        String str14 = (String) call.argument("customerId");
                        if (str14 == null) {
                            str14 = (String) call.argument("customerID");
                        }
                        String str15 = str14;
                        String str16 = (String) call.argument("variationId");
                        Integer num2 = (Integer) call.argument("resultPositionOnPage");
                        int iIntValue3 = num2 != null ? num2.intValue() : 1;
                        String str17 = (String) call.argument("sectionName");
                        if (str17 == null) {
                            str17 = "Products";
                        }
                        String str18 = (String) call.argument("resultId");
                        if (str12 == null || StringsKt.G(str12) || str13 == null || StringsKt.G(str13) || str15 == null || StringsKt.G(str15)) {
                            result.error("INVALID_ARGUMENTS", "filterName, filterValue y customerId son requeridos.", null);
                            return;
                        }
                        if (str16 != null) {
                            try {
                                if (StringsKt.G(str16)) {
                                    b.f(b.f35679a, str12, str13, str15, iIntValue3, str17, str18);
                                } else {
                                    b.g(b.f35679a, str12, str13, str15, str16, iIntValue3, str17, str18);
                                }
                            } catch (Exception e12) {
                                Log.e("ConstructorIO", "Error en trackBrowseResultClick: " + e12.getMessage());
                                result.error("TRACK_ERROR", e12.getLocalizedMessage(), null);
                                return;
                            }
                        } else {
                            b.f(b.f35679a, str12, str13, str15, iIntValue3, str17, str18);
                        }
                        Log.d("ConstructorIO", "trackBrowseResultClick OK");
                        result.success(null);
                        return;
                    }
                    break;
                case -1380604278:
                    if (str3.equals("browse")) {
                        String str19 = (String) call.argument("filterName");
                        String strY2 = (str19 == null || (string2 = StringsKt.X(str19).toString()) == null) ? null : StringsKt.Y(string2, '/');
                        if (strY2 == null || StringsKt.G(strY2)) {
                            strY2 = "group_id";
                        }
                        String str20 = strY2;
                        String str21 = (String) call.argument("filterValue");
                        if (str21 == null || (string = StringsKt.X(str21).toString()) == null) {
                            iIntValue = 1;
                            strY = null;
                        } else {
                            iIntValue = 1;
                            strY = StringsKt.Y(string, '/');
                        }
                        if (strY == null || StringsKt.G(strY)) {
                            result.error("INVALID_ARGUMENTS", "filterValue no provisto o vacío.", null);
                            return;
                        }
                        Integer num3 = (Integer) call.argument("page");
                        if (num3 != null) {
                            iIntValue = num3.intValue();
                        }
                        Integer num4 = (Integer) call.argument("numResultsPerPage");
                        int iIntValue4 = (num4 == null && (num4 = (Integer) call.argument("perPage")) == null) ? 30 : num4.intValue();
                        String str22 = (String) call.argument("sortBy");
                        String str23 = (String) call.argument("sortOrder");
                        Map map2 = (Map) call.argument("filters");
                        if (map2 != null) {
                            ArrayList arrayList13 = new ArrayList(map2.size());
                            for (Map.Entry entry : map2.entrySet()) {
                                arrayList13.add(new Pair((String) entry.getKey(), (List) entry.getValue()));
                            }
                            arrayList = arrayList13;
                        } else {
                            arrayList = null;
                        }
                        List list2 = (List) call.argument("hiddenFacets");
                        if (list2 != null) {
                            arrayList2 = new ArrayList();
                            for (Object obj : list2) {
                                if (!StringsKt.G((String) obj)) {
                                    arrayList2.add(obj);
                                }
                            }
                            if (arrayList2.isEmpty()) {
                                arrayList2 = null;
                            }
                        } else {
                            arrayList2 = null;
                        }
                        List list3 = (List) call.argument("hiddenFields");
                        if (list3 != null) {
                            ArrayList arrayList14 = new ArrayList();
                            for (Object obj2 : list3) {
                                if (!StringsKt.G((String) obj2)) {
                                    arrayList14.add(obj2);
                                }
                            }
                            if (arrayList14.isEmpty()) {
                                arrayList3 = null;
                            } else {
                                arrayList3 = arrayList14;
                            }
                        } else {
                            arrayList3 = null;
                        }
                        String strF = f(map2);
                        Ae.b bVar2 = X.f36277a;
                        C3279g.e(p316te.H.a(Ae.a.f186c), null, null, new c(this, strY, arrayList2, strF, arrayList3, str20, arrayList, iIntValue, iIntValue4, str22, str23, result, null), 3);
                        return;
                    }
                    break;
                case -941170836:
                    if (str3.equals("trackPurchase")) {
                        List list4 = (List) call.argument("customerIDs");
                        if (list4 == null) {
                            list4 = (List) call.argument("customerIds");
                        }
                        String str24 = (String) call.argument("orderID");
                        if (str24 == null) {
                            str24 = (String) call.argument("orderId");
                        }
                        Double d10 = (Double) call.argument("revenue");
                        String str25 = (String) call.argument("sectionName");
                        String str26 = str25 == null ? "Products" : str25;
                        List list5 = list4;
                        if (list5 == null || list5.isEmpty() || str24 == null || StringsKt.G(str24)) {
                            result.error("INVALID_ARGUMENTS", "customerIDs y orderID son requeridos.", null);
                            return;
                        }
                        try {
                            b.m(b.f35679a, (String[]) list4.toArray(new String[0]), d10, str24, str26);
                            Log.d("ConstructorIO", "trackPurchase OK");
                            result.success(null);
                            return;
                        } catch (Exception e13) {
                            Log.e("ConstructorIO", "Error en trackPurchase: " + e13.getMessage());
                            result.error("TRACK_ERROR", e13.getLocalizedMessage(), null);
                            return;
                        }
                    }
                    break;
                case -906336856:
                    if (str3.equals("search")) {
                        String str27 = (String) call.argument("query");
                        if (str27 == null || StringsKt.G(str27)) {
                            result.error("INVALID_ARGUMENTS", "query no provisto o vacío.", null);
                            return;
                        }
                        Integer num5 = (Integer) call.argument("page");
                        int iIntValue5 = num5 != null ? num5.intValue() : 1;
                        Integer num6 = (Integer) call.argument("numResultsPerPage");
                        int iIntValue6 = (num6 == null && (num6 = (Integer) call.argument("perPage")) == null) ? 30 : num6.intValue();
                        String str28 = (String) call.argument("sortBy");
                        String str29 = (String) call.argument("sortOrder");
                        Map map3 = (Map) call.argument("filters");
                        if (map3 != null) {
                            ArrayList arrayList15 = new ArrayList(map3.size());
                            for (Map.Entry entry2 : map3.entrySet()) {
                                arrayList15.add(new Pair((String) entry2.getKey(), (List) entry2.getValue()));
                            }
                            arrayList4 = arrayList15;
                        } else {
                            arrayList4 = null;
                        }
                        List list6 = (List) call.argument("hiddenFacets");
                        if (list6 != null) {
                            arrayList5 = new ArrayList();
                            for (Object obj3 : list6) {
                                if (!StringsKt.G((String) obj3)) {
                                    arrayList5.add(obj3);
                                }
                            }
                            if (arrayList5.isEmpty()) {
                                arrayList5 = null;
                            }
                        } else {
                            arrayList5 = null;
                        }
                        List list7 = (List) call.argument("hiddenFields");
                        if (list7 != null) {
                            ArrayList arrayList16 = new ArrayList();
                            for (Object obj4 : list7) {
                                if (!StringsKt.G((String) obj4)) {
                                    arrayList16.add(obj4);
                                }
                            }
                            if (arrayList16.isEmpty()) {
                                arrayList6 = null;
                            } else {
                                arrayList6 = arrayList16;
                            }
                        } else {
                            arrayList6 = null;
                        }
                        String strF2 = f(map3);
                        Ae.b bVar3 = X.f36277a;
                        C3279g.e(p316te.H.a(Ae.a.f186c), null, null, new f(this, str27, arrayList5, strF2, arrayList6, arrayList4, iIntValue5, iIntValue6, str28, str29, result, null), 3);
                        return;
                    }
                    break;
                case -837947416:
                    if (str3.equals("autocomplete")) {
                        String str30 = (String) call.argument("query");
                        if (str30 == null) {
                            str30 = "";
                        }
                        Map map4 = (Map) call.argument("filters");
                        if (map4 != null) {
                            arrayList7 = new ArrayList(map4.size());
                            for (Map.Entry entry3 : map4.entrySet()) {
                                arrayList7.add(new Pair((String) entry3.getKey(), (List) entry3.getValue()));
                            }
                        } else {
                            arrayList7 = null;
                        }
                        Ae.b bVar4 = X.f36277a;
                        C3279g.e(p316te.H.a(Ae.a.f186c), null, null, new b(str30, arrayList7, result, this, null), 3);
                        return;
                    }
                    break;
                case -776326975:
                    if (str3.equals("trackConversion")) {
                        String str31 = (String) call.argument("itemName");
                        String str32 = (String) call.argument("customerID");
                        if (str32 == null) {
                            str32 = (String) call.argument("customerId");
                        }
                        String str33 = str32;
                        String str34 = (String) call.argument("variationId");
                        Double d11 = (Double) call.argument("revenue");
                        String str35 = (String) call.argument("searchTerm");
                        String str36 = str35 == null ? "TERM_UNKNOWN" : str35;
                        String str37 = (String) call.argument("conversionType");
                        if (str37 == null) {
                            str37 = "add_to_cart";
                        }
                        String str38 = str37;
                        String str39 = (String) call.argument("sectionName");
                        String str40 = str39 == null ? "Products" : str39;
                        if (str31 == null || StringsKt.G(str31) || str33 == null || StringsKt.G(str33)) {
                            result.error("INVALID_ARGUMENTS", "itemName y customerID son requeridos.", null);
                            return;
                        }
                        try {
                            b.j(b.f35679a, str31, str33, str34, d11, str36, str40, str38);
                            Log.d("ConstructorIO", "trackConversion OK");
                            result.success(null);
                            return;
                        } catch (Exception e14) {
                            Log.e("ConstructorIO", "Error en trackConversion: " + e14.getMessage());
                            result.error("TRACK_ERROR", e14.getLocalizedMessage(), null);
                            return;
                        }
                    }
                    break;
                case 154440623:
                    if (str3.equals("trackAutocompleteSelect")) {
                        String str41 = (String) call.argument("searchTerm");
                        String str42 = (String) call.argument("originalQuery");
                        if (str42 == null) {
                            str42 = str41 == null ? "" : str41;
                        }
                        String str43 = (String) call.argument("sectionName");
                        if (str43 == null) {
                            str43 = "Search Suggestions";
                        }
                        String str44 = (String) call.argument("groupName");
                        String str45 = (String) call.argument("groupId");
                        if ((str45 == null || StringsKt.G(str45)) && (str44 == null || StringsKt.G(str44))) {
                            resultGroup = null;
                        } else {
                            if (str44 == null) {
                                str44 = "";
                            }
                            if (str45 == null) {
                                str45 = "";
                            }
                            resultGroup = new ResultGroup(str44, str45, "");
                        }
                        if (str41 == null || StringsKt.G(str41)) {
                            result.error("INVALID_ARGUMENTS", "searchTerm es requerido.", null);
                            return;
                        }
                        try {
                            b.e(b.f35679a, str41, str42, str43, resultGroup);
                            Log.d("ConstructorIO", "trackAutocompleteSelect OK");
                            result.success(null);
                            return;
                        } catch (Exception e15) {
                            Log.e("ConstructorIO", "Error en trackAutocompleteSelect: " + e15.getMessage());
                            result.error("TRACK_ERROR", e15.getLocalizedMessage(), null);
                            return;
                        }
                    }
                    break;
                case 645367112:
                    if (str3.equals("setUserId")) {
                        try {
                            String str46 = (String) call.argument(Constants.USER_ID);
                            b bVar5 = b.f35679a;
                            if (str46 == null || StringsKt.G(str46)) {
                                str46 = null;
                            }
                            bVar5.getClass();
                            p346vc.a aVar = b.f35682d;
                            if (aVar == null) {
                                Intrinsics.l("configMemoryHolder");
                                throw null;
                            }
                            aVar.f36703d = str46;
                            Log.d("ConstructorIO", "setUserId OK");
                            result.success(null);
                            return;
                        } catch (Exception e16) {
                            Log.e("ConstructorIO", "Error en setUserId: " + e16.getMessage());
                            String localizedMessage = e16.getLocalizedMessage();
                            if (localizedMessage == null) {
                                localizedMessage = e16.getMessage();
                            }
                            result.error("SET_USER_ID_ERROR", localizedMessage, null);
                            return;
                        }
                    }
                    break;
                case 647454923:
                    if (str3.equals("trackSearchSubmit")) {
                        String str47 = (String) call.argument("searchTerm");
                        String str48 = (String) call.argument("originalQuery");
                        if (str48 == null) {
                            str48 = str47 == null ? "" : str47;
                        }
                        String str49 = (String) call.argument("groupName");
                        String str50 = (String) call.argument("groupId");
                        if (str47 == null || StringsKt.G(str47)) {
                            result.error("INVALID_ARGUMENTS", "searchTerm es obligatorio.", null);
                            return;
                        }
                        if (str50 != null) {
                            try {
                                if (!StringsKt.G(str50)) {
                                    if (str49 == null) {
                                        str49 = "";
                                    }
                                    if (str50 == null) {
                                        str50 = "";
                                        str = str50;
                                    } else {
                                        str = "";
                                    }
                                    resultGroup2 = new ResultGroup(str49, str50, str);
                                } else if (str49 != null || StringsKt.G(str49)) {
                                    resultGroup2 = null;
                                } else {
                                    if (str49 == null) {
                                        str49 = "";
                                    }
                                    if (str50 == null) {
                                        str50 = "";
                                        str = str50;
                                    } else {
                                        str = "";
                                    }
                                    resultGroup2 = new ResultGroup(str49, str50, str);
                                }
                            } catch (Exception e17) {
                                Log.e("ConstructorIO", "Error en trackSearchSubmit: " + e17.getMessage());
                                result.error("TRACK_ERROR", e17.getLocalizedMessage(), null);
                                return;
                            }
                        } else {
                            if (str49 != null) {
                            }
                            resultGroup2 = null;
                        }
                        b.f35679a.r(str47, str48, resultGroup2);
                        Log.d("ConstructorIO", "trackSearchSubmit OK");
                        result.success(null);
                        return;
                    }
                    break;
                case 871091088:
                    if (str3.equals("initialize")) {
                        String str51 = (String) call.argument("apiKey");
                        if (str51 == null || StringsKt.G(str51)) {
                            Log.e("ConstructorIO", "initialize abortado: apiKey no provista o vacía (INVALID_ARGUMENTS).");
                            result.error("INVALID_ARGUMENTS", "apiKey no provista o vacía", null);
                            return;
                        }
                        try {
                            try {
                                b.f35679a.c(this.f30655a, new p282rc.c(str51, null, null, null, null, null, null, 0, null, null, null, 2046, null));
                                Log.d("ConstructorIO", "initialize OK");
                                result.success(null);
                                return;
                            } catch (Exception e18) {
                                e = e18;
                                Log.e("ConstructorIO", "INIT_ERROR al inicializar Constructor.io: " + e.getMessage());
                                result.error("INIT_ERROR", e.getMessage(), null);
                                return;
                            }
                        } catch (Exception e19) {
                            e = e19;
                        }
                    }
                    break;
                case 935574133:
                    if (str3.equals("trackItemDetailLoad")) {
                        String str52 = (String) call.argument("customerID");
                        if (str52 == null) {
                            str52 = (String) call.argument("customerId");
                        }
                        String str53 = str52;
                        String str54 = (String) call.argument("itemName");
                        String str55 = (String) call.argument("variationId");
                        String str56 = (String) call.argument("sectionName");
                        String str57 = str56 == null ? "Products" : str56;
                        String str58 = (String) call.argument("url");
                        String str59 = str58 == null ? "Not Available" : str58;
                        if (str53 == null || StringsKt.G(str53) || str54 == null || StringsKt.G(str54)) {
                            result.error("INVALID_ARGUMENTS", "customerID e itemName son requeridos.", null);
                            return;
                        }
                        try {
                            b.l(b.f35679a, str54, str53, str55, str57, str59);
                            Log.d("ConstructorIO", "trackItemDetailLoad OK");
                            result.success(null);
                            return;
                        } catch (Exception e20) {
                            Log.e("ConstructorIO", "Error en trackItemDetailLoad: " + e20.getMessage());
                            result.error("TRACK_ERROR", e20.getLocalizedMessage(), null);
                            return;
                        }
                    }
                    break;
                case 1632592263:
                    if (str3.equals("lookupByIds")) {
                        List list8 = (List) call.argument("ids");
                        if (list8 != null) {
                            List list9 = list8;
                            ArrayList arrayList17 = new ArrayList(p174kotlin.collections.q.m(list9, 10));
                            Iterator it = list9.iterator();
                            while (it.hasNext()) {
                                arrayList17.add(StringsKt.X((String) it.next()).toString());
                            }
                            ArrayList arrayList18 = new ArrayList();
                            for (Object obj5 : arrayList17) {
                                if (((String) obj5).length() > 0) {
                                    arrayList18.add(obj5);
                                }
                            }
                            arrayList8 = arrayList18;
                        } else {
                            arrayList8 = null;
                        }
                        if (arrayList8 == null || arrayList8.isEmpty()) {
                            result.error("INVALID_ARGUMENTS", "ids no provisto o vacío.", null);
                            return;
                        }
                        Map map5 = (Map) call.argument("filters");
                        if (map5 != null) {
                            ArrayList arrayList19 = new ArrayList(map5.size());
                            for (Map.Entry entry4 : map5.entrySet()) {
                                arrayList19.add(new Pair((String) entry4.getKey(), (List) entry4.getValue()));
                            }
                            arrayList9 = arrayList19;
                        } else {
                            arrayList9 = null;
                        }
                        List list10 = (List) call.argument("hiddenFacets");
                        if (list10 != null) {
                            arrayList10 = new ArrayList();
                            for (Object obj6 : list10) {
                                if (!StringsKt.G((String) obj6)) {
                                    arrayList10.add(obj6);
                                }
                            }
                            if (arrayList10.isEmpty()) {
                                arrayList10 = null;
                            }
                        } else {
                            arrayList10 = null;
                        }
                        List list11 = (List) call.argument("hiddenFields");
                        if (list11 != null) {
                            ArrayList arrayList20 = new ArrayList();
                            for (Object obj7 : list11) {
                                if (!StringsKt.G((String) obj7)) {
                                    arrayList20.add(obj7);
                                }
                            }
                            if (arrayList20.isEmpty()) {
                                arrayList11 = null;
                            } else {
                                arrayList11 = arrayList20;
                            }
                        } else {
                            arrayList11 = null;
                        }
                        String strF3 = f(map5);
                        Ae.b bVar6 = X.f36277a;
                        C3279g.e(p316te.H.a(Ae.a.f186c), null, null, new e(this, arrayList8, arrayList10, strF3, arrayList11, arrayList9, result, null), 3);
                        return;
                    }
                    break;
                case 1813704344:
                    if (str3.equals("trackSearchResultClick")) {
                        String str60 = (String) call.argument("itemName");
                        String str61 = (String) call.argument("customerId");
                        if (str61 == null) {
                            str61 = (String) call.argument("customerID");
                        }
                        String str62 = str61;
                        String str63 = (String) call.argument("searchTerm");
                        String str64 = str63 == null ? "TERM_UNKNOWN" : str63;
                        String str65 = (String) call.argument("variationId");
                        String str66 = (String) call.argument("sectionName");
                        String str67 = str66 == null ? "Products" : str66;
                        String str68 = (String) call.argument("resultId");
                        if (str60 == null || StringsKt.G(str60) || str62 == null || StringsKt.G(str62)) {
                            result.error("INVALID_ARGUMENTS", "itemName y customerId son requeridos.", null);
                            return;
                        }
                        try {
                            b.p(b.f35679a, str60, str62, str65, str64, str67, str68);
                            Log.d("ConstructorIO", "trackSearchResultClick OK");
                            result.success(null);
                            return;
                        } catch (Exception e21) {
                            Log.e("ConstructorIO", "Error en trackSearchResultClick: " + e21.getMessage());
                            result.error("TRACK_ERROR", e21.getLocalizedMessage(), null);
                            return;
                        }
                    }
                    break;
                case 2008648100:
                    if (str3.equals("getRecommendations")) {
                        String str69 = (String) call.argument("podId");
                        String string6 = str69 != null ? StringsKt.X(str69).toString() : null;
                        if (string6 == null || StringsKt.G(string6)) {
                            result.error("INVALID_ARGUMENTS", "podId no provisto o vacío.", null);
                            return;
                        }
                        List list12 = (List) call.argument("itemIds");
                        String str70 = (String) call.argument("itemId");
                        String str71 = str70 == null ? list12 != null ? (String) CollectionsKt.firstOrNull(list12) : null : str70;
                        String str72 = (str71 == null || (string5 = StringsKt.X(str71).toString()) == null || string5.length() <= 0) ? null : string5;
                        Integer num7 = (Integer) call.argument("numResults");
                        int iIntValue7 = num7 != null ? num7.intValue() : 10;
                        String str73 = (String) call.argument("section");
                        if (str73 == null || (string4 = StringsKt.X(str73).toString()) == null) {
                            str2 = "Products";
                        } else {
                            if (string4.length() <= 0) {
                                string4 = null;
                            }
                            if (string4 == null) {
                                str2 = "Products";
                            } else {
                                str2 = string4;
                            }
                        }
                        String str74 = (String) call.argument("term");
                        String str75 = (str74 == null || (string3 = StringsKt.X(str74).toString()) == null || string3.length() <= 0) ? null : string3;
                        Map map6 = (Map) call.argument("filters");
                        if (map6 != null) {
                            arrayList12 = new ArrayList(map6.size());
                            for (Map.Entry entry5 : map6.entrySet()) {
                                arrayList12.add(new Pair((String) entry5.getKey(), (List) entry5.getValue()));
                            }
                        } else {
                            arrayList12 = null;
                        }
                        String strF4 = f(map6);
                        List listV = (List) call.argument("hiddenFields");
                        if (listV == null) {
                            listV = CollectionsKt.V(p.g("precio_venta2", "precio_venta", "precio", "sucursales"), d(strF4));
                        }
                        List list13 = listV;
                        Ae.b bVar7 = X.f36277a;
                        C3279g.e(p316te.H.a(Ae.a.f186c), null, null, new d(this, string6, arrayList12, iIntValue7, str2, str72, str75, list13, result, null), 3);
                        return;
                    }
                    break;
            }
        }
        result.notImplemented();
    }
}
