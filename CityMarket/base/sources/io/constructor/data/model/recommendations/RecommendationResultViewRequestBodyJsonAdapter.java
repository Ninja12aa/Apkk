package io.constructor.data.model.recommendations;

import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.JsonDataException;
import com.squareup.moshi.JsonReader;
import com.squareup.moshi.JsonWriter;
import com.squareup.moshi.Moshi;
import com.squareup.moshi.Types;
import com.squareup.moshi.internal.Util;
import io.constructor.data.model.common.TrackingItem;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.EmptySet;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.i;

/* JADX INFO: compiled from: RecommendationResultViewRequestBodyJsonAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u001a\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010!\u001a\u00020\nH\u0016R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\t0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0013\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00140\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lio/constructor/data/model/recommendations/RecommendationResultViewRequestBodyJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lio/constructor/data/model/recommendations/RecommendationResultViewRequestBody;", "moshi", "Lcom/squareup/moshi/Moshi;", "(Lcom/squareup/moshi/Moshi;)V", "intAdapter", "", "listOfNullableStringAdapter", "", "", "nullableBooleanAdapter", "", "nullableIntAdapter", "nullableListOfStringAdapter", "nullableListOfTrackingItemAdapter", "Lio/constructor/data/model/common/TrackingItem;", "nullableLongAdapter", "", "nullableMapOfStringStringAdapter", "", "nullableStringAdapter", "options", "Lcom/squareup/moshi/JsonReader$Options;", "stringAdapter", "fromJson", "reader", "Lcom/squareup/moshi/JsonReader;", "toJson", "", "writer", "Lcom/squareup/moshi/JsonWriter;", "value_", "toString", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RecommendationResultViewRequestBodyJsonAdapter extends JsonAdapter<RecommendationResultViewRequestBody> {

    @NotNull
    private final JsonAdapter<Integer> intAdapter;

    @NotNull
    private final JsonAdapter<List<String>> listOfNullableStringAdapter;

    @NotNull
    private final JsonAdapter<Boolean> nullableBooleanAdapter;

    @NotNull
    private final JsonAdapter<Integer> nullableIntAdapter;

    @NotNull
    private final JsonAdapter<List<String>> nullableListOfStringAdapter;

    @NotNull
    private final JsonAdapter<List<TrackingItem>> nullableListOfTrackingItemAdapter;

    @NotNull
    private final JsonAdapter<Long> nullableLongAdapter;

    @NotNull
    private final JsonAdapter<Map<String, String>> nullableMapOfStringStringAdapter;

    @NotNull
    private final JsonAdapter<String> nullableStringAdapter;

    @NotNull
    private final JsonReader.Options options;

    @NotNull
    private final JsonAdapter<String> stringAdapter;

    public RecommendationResultViewRequestBodyJsonAdapter(@NotNull Moshi moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        JsonReader.Options optionsOf = JsonReader.Options.of("pod_id", "items", "num_results_viewed", "result_page", "result_count", "result_id", "url", "c", "i", "s", Constants.KEY, "ui", "us", "analytics_tags", "beacon", "section", "_dt", "seed_item_ids");
        Intrinsics.checkNotNullExpressionValue(optionsOf, "of(\"pod_id\", \"items\",\n  …, \"_dt\", \"seed_item_ids\")");
        this.options = optionsOf;
        EmptySet emptySet = EmptySet.f31178a;
        JsonAdapter<String> jsonAdapterAdapter = moshi.adapter(String.class, emptySet, "podId");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "moshi.adapter(String::cl…mptySet(),\n      \"podId\")");
        this.stringAdapter = jsonAdapterAdapter;
        JsonAdapter<List<TrackingItem>> jsonAdapterAdapter2 = moshi.adapter(Types.newParameterizedType(List.class, TrackingItem.class), emptySet, "items");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter2, "moshi.adapter(Types.newP…     emptySet(), \"items\")");
        this.nullableListOfTrackingItemAdapter = jsonAdapterAdapter2;
        JsonAdapter<Integer> jsonAdapterAdapter3 = moshi.adapter(Integer.TYPE, emptySet, "numResultsViewed");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter3, "moshi.adapter(Int::class…      \"numResultsViewed\")");
        this.intAdapter = jsonAdapterAdapter3;
        JsonAdapter<Integer> jsonAdapterAdapter4 = moshi.adapter(Integer.class, emptySet, "resultPage");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter4, "moshi.adapter(Int::class…emptySet(), \"resultPage\")");
        this.nullableIntAdapter = jsonAdapterAdapter4;
        JsonAdapter<String> jsonAdapterAdapter5 = moshi.adapter(String.class, emptySet, "resultId");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter5, "moshi.adapter(String::cl…  emptySet(), \"resultId\")");
        this.nullableStringAdapter = jsonAdapterAdapter5;
        JsonAdapter<List<String>> jsonAdapterAdapter6 = moshi.adapter(Types.newParameterizedType(List.class, String.class), emptySet, "us");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter6, "moshi.adapter(Types.newP…, emptySet(),\n      \"us\")");
        this.listOfNullableStringAdapter = jsonAdapterAdapter6;
        JsonAdapter<Map<String, String>> jsonAdapterAdapter7 = moshi.adapter(Types.newParameterizedType(Map.class, String.class, String.class), emptySet, "analyticsTags");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter7, "moshi.adapter(Types.newP…tySet(), \"analyticsTags\")");
        this.nullableMapOfStringStringAdapter = jsonAdapterAdapter7;
        JsonAdapter<Boolean> jsonAdapterAdapter8 = moshi.adapter(Boolean.class, emptySet, "beacon");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter8, "moshi.adapter(Boolean::c…pe, emptySet(), \"beacon\")");
        this.nullableBooleanAdapter = jsonAdapterAdapter8;
        JsonAdapter<Long> jsonAdapterAdapter9 = moshi.adapter(Long.class, emptySet, "_dt");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter9, "moshi.adapter(Long::clas…\n      emptySet(), \"_dt\")");
        this.nullableLongAdapter = jsonAdapterAdapter9;
        JsonAdapter<List<String>> jsonAdapterAdapter10 = moshi.adapter(Types.newParameterizedType(List.class, String.class), emptySet, "seedItemIds");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter10, "moshi.adapter(Types.newP…t(),\n      \"seedItemIds\")");
        this.nullableListOfStringAdapter = jsonAdapterAdapter10;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.moshi.JsonAdapter
    @NotNull
    public RecommendationResultViewRequestBody fromJson(@NotNull JsonReader reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.beginObject();
        Integer numFromJson = null;
        Integer num = null;
        String strFromJson = null;
        List<TrackingItem> listFromJson = null;
        Integer numFromJson2 = null;
        Integer numFromJson3 = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        String strFromJson5 = null;
        String strFromJson6 = null;
        String strFromJson7 = null;
        List<String> listFromJson2 = null;
        Map<String, String> mapFromJson = null;
        Boolean boolFromJson = null;
        String strFromJson8 = null;
        Long lFromJson = null;
        List<String> listFromJson3 = null;
        while (true) {
            String str = strFromJson7;
            String str2 = strFromJson2;
            Integer num2 = numFromJson3;
            Integer num3 = numFromJson2;
            List<TrackingItem> list = listFromJson;
            String str3 = strFromJson6;
            Integer num4 = num;
            String str4 = strFromJson5;
            String str5 = strFromJson4;
            if (!reader.hasNext()) {
                reader.endObject();
                if (strFromJson == null) {
                    JsonDataException jsonDataExceptionMissingProperty = Util.missingProperty("podId", "pod_id", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty, "missingProperty(\"podId\", \"pod_id\", reader)");
                    throw jsonDataExceptionMissingProperty;
                }
                if (numFromJson == null) {
                    JsonDataException jsonDataExceptionMissingProperty2 = Util.missingProperty("numResultsViewed", "num_results_viewed", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty2, "missingProperty(\"numResu…_results_viewed\", reader)");
                    throw jsonDataExceptionMissingProperty2;
                }
                int iIntValue = numFromJson.intValue();
                if (strFromJson3 == null) {
                    JsonDataException jsonDataExceptionMissingProperty3 = Util.missingProperty("url", "url", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty3, "missingProperty(\"url\", \"url\", reader)");
                    throw jsonDataExceptionMissingProperty3;
                }
                if (str5 == null) {
                    JsonDataException jsonDataExceptionMissingProperty4 = Util.missingProperty("c", "c", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty4, "missingProperty(\"c\", \"c\", reader)");
                    throw jsonDataExceptionMissingProperty4;
                }
                if (str4 == null) {
                    JsonDataException jsonDataExceptionMissingProperty5 = Util.missingProperty("i", "i", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty5, "missingProperty(\"i\", \"i\", reader)");
                    throw jsonDataExceptionMissingProperty5;
                }
                if (num4 == null) {
                    JsonDataException jsonDataExceptionMissingProperty6 = Util.missingProperty("s", "s", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty6, "missingProperty(\"s\", \"s\", reader)");
                    throw jsonDataExceptionMissingProperty6;
                }
                int iIntValue2 = num4.intValue();
                if (str3 == null) {
                    JsonDataException jsonDataExceptionMissingProperty7 = Util.missingProperty(Constants.KEY, Constants.KEY, reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty7, "missingProperty(\"key\", \"key\", reader)");
                    throw jsonDataExceptionMissingProperty7;
                }
                if (listFromJson2 != null) {
                    return new RecommendationResultViewRequestBody(strFromJson, list, iIntValue, num3, num2, str2, strFromJson3, str5, str4, iIntValue2, str3, str, listFromJson2, mapFromJson, boolFromJson, strFromJson8, lFromJson, listFromJson3);
                }
                JsonDataException jsonDataExceptionMissingProperty8 = Util.missingProperty("us", "us", reader);
                Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty8, "missingProperty(\"us\", \"us\", reader)");
                throw jsonDataExceptionMissingProperty8;
            }
            switch (reader.selectName(this.options)) {
                case -1:
                    reader.skipName();
                    reader.skipValue();
                    strFromJson7 = str;
                    strFromJson2 = str2;
                    numFromJson3 = num2;
                    numFromJson2 = num3;
                    listFromJson = list;
                    strFromJson6 = str3;
                    num = num4;
                    strFromJson5 = str4;
                    strFromJson4 = str5;
                    break;
                case 0:
                    strFromJson = this.stringAdapter.fromJson(reader);
                    if (strFromJson == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull = Util.unexpectedNull("podId", "pod_id", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull, "unexpectedNull(\"podId\", …_id\",\n            reader)");
                        throw jsonDataExceptionUnexpectedNull;
                    }
                    strFromJson7 = str;
                    strFromJson2 = str2;
                    numFromJson3 = num2;
                    numFromJson2 = num3;
                    listFromJson = list;
                    strFromJson6 = str3;
                    num = num4;
                    strFromJson5 = str4;
                    strFromJson4 = str5;
                    break;
                case 1:
                    listFromJson = this.nullableListOfTrackingItemAdapter.fromJson(reader);
                    strFromJson7 = str;
                    strFromJson2 = str2;
                    numFromJson3 = num2;
                    numFromJson2 = num3;
                    strFromJson6 = str3;
                    num = num4;
                    strFromJson5 = str4;
                    strFromJson4 = str5;
                    break;
                case 2:
                    numFromJson = this.intAdapter.fromJson(reader);
                    if (numFromJson == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull2 = Util.unexpectedNull("numResultsViewed", "num_results_viewed", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull2, "unexpectedNull(\"numResul…_results_viewed\", reader)");
                        throw jsonDataExceptionUnexpectedNull2;
                    }
                    strFromJson7 = str;
                    strFromJson2 = str2;
                    numFromJson3 = num2;
                    numFromJson2 = num3;
                    listFromJson = list;
                    strFromJson6 = str3;
                    num = num4;
                    strFromJson5 = str4;
                    strFromJson4 = str5;
                    break;
                case 3:
                    numFromJson2 = this.nullableIntAdapter.fromJson(reader);
                    strFromJson7 = str;
                    strFromJson2 = str2;
                    numFromJson3 = num2;
                    listFromJson = list;
                    strFromJson6 = str3;
                    num = num4;
                    strFromJson5 = str4;
                    strFromJson4 = str5;
                    break;
                case 4:
                    numFromJson3 = this.nullableIntAdapter.fromJson(reader);
                    strFromJson7 = str;
                    strFromJson2 = str2;
                    numFromJson2 = num3;
                    listFromJson = list;
                    strFromJson6 = str3;
                    num = num4;
                    strFromJson5 = str4;
                    strFromJson4 = str5;
                    break;
                case 5:
                    strFromJson2 = this.nullableStringAdapter.fromJson(reader);
                    strFromJson7 = str;
                    numFromJson3 = num2;
                    numFromJson2 = num3;
                    listFromJson = list;
                    strFromJson6 = str3;
                    num = num4;
                    strFromJson5 = str4;
                    strFromJson4 = str5;
                    break;
                case 6:
                    strFromJson3 = this.stringAdapter.fromJson(reader);
                    if (strFromJson3 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull3 = Util.unexpectedNull("url", "url", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull3, "unexpectedNull(\"url\", \"url\", reader)");
                        throw jsonDataExceptionUnexpectedNull3;
                    }
                    strFromJson7 = str;
                    strFromJson2 = str2;
                    numFromJson3 = num2;
                    numFromJson2 = num3;
                    listFromJson = list;
                    strFromJson6 = str3;
                    num = num4;
                    strFromJson5 = str4;
                    strFromJson4 = str5;
                    break;
                case 7:
                    strFromJson4 = this.stringAdapter.fromJson(reader);
                    if (strFromJson4 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull4 = Util.unexpectedNull("c", "c", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull4, "unexpectedNull(\"c\", \"c\", reader)");
                        throw jsonDataExceptionUnexpectedNull4;
                    }
                    strFromJson7 = str;
                    strFromJson2 = str2;
                    numFromJson3 = num2;
                    numFromJson2 = num3;
                    listFromJson = list;
                    strFromJson6 = str3;
                    num = num4;
                    strFromJson5 = str4;
                    break;
                    break;
                case 8:
                    strFromJson5 = this.stringAdapter.fromJson(reader);
                    if (strFromJson5 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull5 = Util.unexpectedNull("i", "i", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull5, "unexpectedNull(\"i\", \"i\", reader)");
                        throw jsonDataExceptionUnexpectedNull5;
                    }
                    strFromJson7 = str;
                    strFromJson2 = str2;
                    numFromJson3 = num2;
                    numFromJson2 = num3;
                    listFromJson = list;
                    strFromJson6 = str3;
                    num = num4;
                    strFromJson4 = str5;
                    break;
                    break;
                case 9:
                    Integer numFromJson4 = this.intAdapter.fromJson(reader);
                    if (numFromJson4 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull6 = Util.unexpectedNull("s", "s", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull6, "unexpectedNull(\"s\", \"s\", reader)");
                        throw jsonDataExceptionUnexpectedNull6;
                    }
                    num = numFromJson4;
                    strFromJson7 = str;
                    strFromJson2 = str2;
                    numFromJson3 = num2;
                    numFromJson2 = num3;
                    listFromJson = list;
                    strFromJson6 = str3;
                    strFromJson5 = str4;
                    strFromJson4 = str5;
                    break;
                    break;
                case 10:
                    strFromJson6 = this.stringAdapter.fromJson(reader);
                    if (strFromJson6 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull7 = Util.unexpectedNull(Constants.KEY, Constants.KEY, reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull7, "unexpectedNull(\"key\", \"key\",\n            reader)");
                        throw jsonDataExceptionUnexpectedNull7;
                    }
                    strFromJson7 = str;
                    strFromJson2 = str2;
                    numFromJson3 = num2;
                    numFromJson2 = num3;
                    listFromJson = list;
                    num = num4;
                    strFromJson5 = str4;
                    strFromJson4 = str5;
                    break;
                    break;
                case 11:
                    strFromJson7 = this.nullableStringAdapter.fromJson(reader);
                    strFromJson2 = str2;
                    numFromJson3 = num2;
                    numFromJson2 = num3;
                    listFromJson = list;
                    strFromJson6 = str3;
                    num = num4;
                    strFromJson5 = str4;
                    strFromJson4 = str5;
                    break;
                case 12:
                    listFromJson2 = this.listOfNullableStringAdapter.fromJson(reader);
                    if (listFromJson2 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull8 = Util.unexpectedNull("us", "us", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull8, "unexpectedNull(\"us\",\n            \"us\", reader)");
                        throw jsonDataExceptionUnexpectedNull8;
                    }
                    strFromJson7 = str;
                    strFromJson2 = str2;
                    numFromJson3 = num2;
                    numFromJson2 = num3;
                    listFromJson = list;
                    strFromJson6 = str3;
                    num = num4;
                    strFromJson5 = str4;
                    strFromJson4 = str5;
                    break;
                case 13:
                    mapFromJson = this.nullableMapOfStringStringAdapter.fromJson(reader);
                    strFromJson7 = str;
                    strFromJson2 = str2;
                    numFromJson3 = num2;
                    numFromJson2 = num3;
                    listFromJson = list;
                    strFromJson6 = str3;
                    num = num4;
                    strFromJson5 = str4;
                    strFromJson4 = str5;
                    break;
                case 14:
                    boolFromJson = this.nullableBooleanAdapter.fromJson(reader);
                    strFromJson7 = str;
                    strFromJson2 = str2;
                    numFromJson3 = num2;
                    numFromJson2 = num3;
                    listFromJson = list;
                    strFromJson6 = str3;
                    num = num4;
                    strFromJson5 = str4;
                    strFromJson4 = str5;
                    break;
                case 15:
                    strFromJson8 = this.nullableStringAdapter.fromJson(reader);
                    strFromJson7 = str;
                    strFromJson2 = str2;
                    numFromJson3 = num2;
                    numFromJson2 = num3;
                    listFromJson = list;
                    strFromJson6 = str3;
                    num = num4;
                    strFromJson5 = str4;
                    strFromJson4 = str5;
                    break;
                case 16:
                    lFromJson = this.nullableLongAdapter.fromJson(reader);
                    strFromJson7 = str;
                    strFromJson2 = str2;
                    numFromJson3 = num2;
                    numFromJson2 = num3;
                    listFromJson = list;
                    strFromJson6 = str3;
                    num = num4;
                    strFromJson5 = str4;
                    strFromJson4 = str5;
                    break;
                case 17:
                    listFromJson3 = this.nullableListOfStringAdapter.fromJson(reader);
                    strFromJson7 = str;
                    strFromJson2 = str2;
                    numFromJson3 = num2;
                    numFromJson2 = num3;
                    listFromJson = list;
                    strFromJson6 = str3;
                    num = num4;
                    strFromJson5 = str4;
                    strFromJson4 = str5;
                    break;
                default:
                    strFromJson7 = str;
                    strFromJson2 = str2;
                    numFromJson3 = num2;
                    numFromJson2 = num3;
                    listFromJson = list;
                    strFromJson6 = str3;
                    num = num4;
                    strFromJson5 = str4;
                    strFromJson4 = str5;
                    break;
            }
        }
    }

    @Override // com.squareup.moshi.JsonAdapter
    public void toJson(@NotNull JsonWriter writer, @Nullable RecommendationResultViewRequestBody value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.beginObject();
        writer.name("pod_id");
        this.stringAdapter.toJson(writer, value_.getPodId());
        writer.name("items");
        this.nullableListOfTrackingItemAdapter.toJson(writer, value_.getItems());
        writer.name("num_results_viewed");
        this.intAdapter.toJson(writer, Integer.valueOf(value_.getNumResultsViewed()));
        writer.name("result_page");
        this.nullableIntAdapter.toJson(writer, value_.getResultPage());
        writer.name("result_count");
        this.nullableIntAdapter.toJson(writer, value_.getResultCount());
        writer.name("result_id");
        this.nullableStringAdapter.toJson(writer, value_.getResultId());
        writer.name("url");
        this.stringAdapter.toJson(writer, value_.getUrl());
        writer.name("c");
        this.stringAdapter.toJson(writer, value_.getC());
        writer.name("i");
        this.stringAdapter.toJson(writer, value_.getI());
        writer.name("s");
        this.intAdapter.toJson(writer, Integer.valueOf(value_.getS()));
        writer.name(Constants.KEY);
        this.stringAdapter.toJson(writer, value_.getKey());
        writer.name("ui");
        this.nullableStringAdapter.toJson(writer, value_.getUi());
        writer.name("us");
        this.listOfNullableStringAdapter.toJson(writer, value_.getUs());
        writer.name("analytics_tags");
        this.nullableMapOfStringStringAdapter.toJson(writer, value_.getAnalyticsTags());
        writer.name("beacon");
        this.nullableBooleanAdapter.toJson(writer, value_.getBeacon());
        writer.name("section");
        this.nullableStringAdapter.toJson(writer, value_.getSection());
        writer.name("_dt");
        this.nullableLongAdapter.toJson(writer, value_.get_dt());
        writer.name("seed_item_ids");
        this.nullableListOfStringAdapter.toJson(writer, value_.getSeedItemIds());
        writer.endObject();
    }

    @NotNull
    public String toString() {
        return i.g(57, "GeneratedJsonAdapter(RecommendationResultViewRequestBody)", "StringBuilder(capacity).…builderAction).toString()");
    }
}
