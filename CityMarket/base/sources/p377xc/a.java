package p377xc;

import io.constructor.data.model.autocomplete.AutocompleteResponse;
import io.constructor.data.model.browse.BrowseResponse;
import io.constructor.data.model.browse.BrowseResultClickRequestBody;
import io.constructor.data.model.browse.BrowseResultLoadRequestBody;
import io.constructor.data.model.conversion.ConversionRequestBody;
import io.constructor.data.model.purchase.PurchaseRequestBody;
import io.constructor.data.model.recommendations.RecommendationResultClickRequestBody;
import io.constructor.data.model.recommendations.RecommendationResultViewRequestBody;
import io.constructor.data.model.recommendations.RecommendationsResponse;
import io.constructor.data.model.search.SearchResponse;
import io.constructor.data.model.search.SearchResultLoadRequestBody;
import io.constructor.data.model.tracking.ItemDetailLoadRequestBody;
import io.flutter.BuildConfig;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p174kotlin.Metadata;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;
import retrofit2.http.QueryMap;
import retrofit2.http.Url;

/* JADX INFO: compiled from: ConstructorApi.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006JE\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010\u0007\u001a\u00020\u00022\u0014\b\u0001\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\b2\u0014\b\u0001\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\bH'¢\u0006\u0004\b\f\u0010\rJE\u0010\u000e\u001a\u00020\u000b2\b\b\u0001\u0010\u0007\u001a\u00020\u00022\u0014\b\u0001\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\b2\u0014\b\u0001\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\bH'¢\u0006\u0004\b\u000e\u0010\rJ%\u0010\u0010\u001a\u00020\u000b2\u0014\b\u0001\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\bH'¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0014\u001a\u00020\u000b2\b\b\u0001\u0010\u0013\u001a\u00020\u00122\u0014\b\u0001\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\bH'¢\u0006\u0004\b\u0014\u0010\u0015Je\u0010\u0019\u001a\u00020\u000b2\b\b\u0001\u0010\u0007\u001a\u00020\u00022\b\b\u0001\u0010\u0016\u001a\u00020\u00022\b\b\u0001\u0010\u0017\u001a\u00020\u00022\n\b\u0001\u0010\u0018\u001a\u0004\u0018\u00010\u00022\u0014\b\u0001\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\b2\u0014\b\u0001\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\bH'¢\u0006\u0004\b\u0019\u0010\u001aJ/\u0010\u001d\u001a\u00020\u000b2\b\b\u0001\u0010\u001c\u001a\u00020\u001b2\u0014\b\u0001\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\bH'¢\u0006\u0004\b\u001d\u0010\u001eJ1\u0010\u001f\u001a\u00020\u000b2\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0014\b\u0001\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\bH'¢\u0006\u0004\b\u001f\u0010 J/\u0010#\u001a\u00020\u000b2\b\b\u0001\u0010\"\u001a\u00020!2\u0014\b\u0001\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\bH'¢\u0006\u0004\b#\u0010$J\u001d\u0010&\u001a\u00020%2\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0004\b&\u0010\u0006J\u001d\u0010)\u001a\u00020(2\b\b\u0001\u0010'\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0004\b)\u0010\u0006JG\u0010,\u001a\u00020\u000b2\b\b\u0001\u0010+\u001a\u00020*2\u0016\b\u0001\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0014\b\u0001\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\bH'¢\u0006\u0004\b,\u0010-J/\u00100\u001a\u00020\u000b2\b\b\u0001\u0010/\u001a\u00020.2\u0014\b\u0001\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\bH'¢\u0006\u0004\b0\u00101J/\u00104\u001a\u00020\u000b2\b\b\u0001\u00103\u001a\u0002022\u0014\b\u0001\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\bH'¢\u0006\u0004\b4\u00105J\u001d\u00108\u001a\u0002072\b\b\u0001\u00106\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0004\b8\u0010\u0006J1\u0010;\u001a\u00020\u000b2\b\b\u0001\u0010:\u001a\u0002092\u0016\b\u0001\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\bH'¢\u0006\u0004\b;\u0010<J/\u0010?\u001a\u00020\u000b2\b\b\u0001\u0010>\u001a\u00020=2\u0014\b\u0001\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\bH'¢\u0006\u0004\b?\u0010@\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006A"}, d2 = {"Lxc/a;", "", "", "autocompleteUrl", "Lio/constructor/data/model/autocomplete/AutocompleteResponse;", "i", "(Ljava/lang/String;Lcd/b;)Ljava/lang/Object;", "term", "", "data", "encodedData", "LFc/a;", "e", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;)LFc/a;", "a", "params", "c", "(Ljava/util/Map;)LFc/a;", "Lio/constructor/data/model/conversion/ConversionRequestBody;", "conversionRequestBody", "j", "(Lio/constructor/data/model/conversion/ConversionRequestBody;Ljava/util/Map;)LFc/a;", "itemName", "customerId", "variationId", "k", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;)LFc/a;", "Lio/constructor/data/model/search/SearchResultLoadRequestBody;", "searchRequestBody", "d", "(Lio/constructor/data/model/search/SearchResultLoadRequestBody;Ljava/util/Map;)LFc/a;", "m", "(Ljava/lang/String;Ljava/util/Map;)LFc/a;", "Lio/constructor/data/model/purchase/PurchaseRequestBody;", "purchaseRequestBody", "n", "(Lio/constructor/data/model/purchase/PurchaseRequestBody;Ljava/util/Map;)LFc/a;", "Lio/constructor/data/model/search/SearchResponse;", "g", "browseUrl", "Lio/constructor/data/model/browse/BrowseResponse;", "l", "Lio/constructor/data/model/browse/BrowseResultClickRequestBody;", "browseResultClickRequestBody", "o", "(Lio/constructor/data/model/browse/BrowseResultClickRequestBody;Ljava/util/Map;Ljava/util/Map;)LFc/a;", "Lio/constructor/data/model/browse/BrowseResultLoadRequestBody;", "browseRequestBody", "f", "(Lio/constructor/data/model/browse/BrowseResultLoadRequestBody;Ljava/util/Map;)LFc/a;", "Lio/constructor/data/model/tracking/ItemDetailLoadRequestBody;", "itemDetailLoadRequestBody", "h", "(Lio/constructor/data/model/tracking/ItemDetailLoadRequestBody;Ljava/util/Map;)LFc/a;", "recommendationUrl", "Lio/constructor/data/model/recommendations/RecommendationsResponse;", "p", "Lio/constructor/data/model/recommendations/RecommendationResultClickRequestBody;", "recommendationResultClickRequestBody", "b", "(Lio/constructor/data/model/recommendations/RecommendationResultClickRequestBody;Ljava/util/Map;)LFc/a;", "Lio/constructor/data/model/recommendations/RecommendationResultViewRequestBody;", "recommendationResultViewRequestBody", "q", "(Lio/constructor/data/model/recommendations/RecommendationResultViewRequestBody;Ljava/util/Map;)LFc/a;", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface a {
    @GET("autocomplete/{term}/search")
    @NotNull
    Fc.a a(@Path("term") @NotNull String term, @QueryMap @NotNull Map<String, String> data, @QueryMap(encoded = BuildConfig.RELEASE) @NotNull Map<String, String> encodedData);

    @POST("v2/behavioral_action/recommendation_result_click")
    @NotNull
    Fc.a b(@Body @NotNull RecommendationResultClickRequestBody recommendationResultClickRequestBody, @QueryMap @NotNull Map<String, String> params);

    @GET("behavior")
    @NotNull
    Fc.a c(@QueryMap @NotNull Map<String, String> params);

    @POST("v2/behavioral_action/search_result_load")
    @NotNull
    Fc.a d(@Body @NotNull SearchResultLoadRequestBody searchRequestBody, @QueryMap @NotNull Map<String, String> params);

    @GET("autocomplete/{term}/select")
    @NotNull
    Fc.a e(@Path("term") @NotNull String term, @QueryMap @NotNull Map<String, String> data, @QueryMap(encoded = BuildConfig.RELEASE) @NotNull Map<String, String> encodedData);

    @POST("v2/behavioral_action/browse_result_load")
    @NotNull
    Fc.a f(@Body @NotNull BrowseResultLoadRequestBody browseRequestBody, @QueryMap @NotNull Map<String, String> params);

    @GET
    @Nullable
    Object g(@Url @NotNull String str, @NotNull b<? super SearchResponse> bVar);

    @POST("v2/behavioral_action/item_detail_load")
    @NotNull
    Fc.a h(@Body @NotNull ItemDetailLoadRequestBody itemDetailLoadRequestBody, @QueryMap @NotNull Map<String, String> params);

    @GET
    @Nullable
    Object i(@Url @NotNull String str, @NotNull b<? super AutocompleteResponse> bVar);

    @POST("v2/behavioral_action/conversion")
    @NotNull
    Fc.a j(@Body @NotNull ConversionRequestBody conversionRequestBody, @QueryMap @NotNull Map<String, String> params);

    @GET("autocomplete/{term}/click_through")
    @NotNull
    Fc.a k(@Path("term") @NotNull String term, @NotNull @Query(Constants.NAME) String itemName, @NotNull @Query("customer_id") String customerId, @Nullable @Query("variation_id") String variationId, @QueryMap @NotNull Map<String, String> params, @QueryMap(encoded = BuildConfig.RELEASE) @NotNull Map<String, String> encodedData);

    @GET
    @Nullable
    Object l(@Url @NotNull String str, @NotNull b<? super BrowseResponse> bVar);

    @GET("behavior")
    @NotNull
    Fc.a m(@Nullable @Query("term") String term, @QueryMap @NotNull Map<String, String> params);

    @POST("v2/behavioral_action/purchase")
    @NotNull
    Fc.a n(@Body @NotNull PurchaseRequestBody purchaseRequestBody, @QueryMap @NotNull Map<String, String> params);

    @POST("v2/behavioral_action/browse_result_click")
    @NotNull
    Fc.a o(@Body @NotNull BrowseResultClickRequestBody browseResultClickRequestBody, @QueryMap @NotNull Map<String, String> params, @QueryMap(encoded = BuildConfig.RELEASE) @NotNull Map<String, String> encodedData);

    @GET
    @Nullable
    Object p(@Url @NotNull String str, @NotNull b<? super RecommendationsResponse> bVar);

    @POST("v2/behavioral_action/recommendation_result_view")
    @NotNull
    Fc.a q(@Body @NotNull RecommendationResultViewRequestBody recommendationResultViewRequestBody, @QueryMap @NotNull Map<String, String> params);
}
