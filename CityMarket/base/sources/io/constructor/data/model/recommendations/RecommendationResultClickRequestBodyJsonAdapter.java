package io.constructor.data.model.recommendations;

import com.huawei.hms.api.ConnectionResult;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.JsonDataException;
import com.squareup.moshi.JsonReader;
import com.squareup.moshi.JsonWriter;
import com.squareup.moshi.Moshi;
import com.squareup.moshi.Types;
import com.squareup.moshi.internal.Util;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.EmptySet;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.i;

/* JADX INFO: compiled from: RecommendationResultClickRequestBodyJsonAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u001a\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\u001f\u001a\u00020\nH\u0016R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0011\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00120\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\n0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lio/constructor/data/model/recommendations/RecommendationResultClickRequestBodyJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lio/constructor/data/model/recommendations/RecommendationResultClickRequestBody;", "moshi", "Lcom/squareup/moshi/Moshi;", "(Lcom/squareup/moshi/Moshi;)V", "intAdapter", "", "listOfNullableStringAdapter", "", "", "nullableBooleanAdapter", "", "nullableIntAdapter", "nullableListOfStringAdapter", "nullableLongAdapter", "", "nullableMapOfStringStringAdapter", "", "nullableStringAdapter", "options", "Lcom/squareup/moshi/JsonReader$Options;", "stringAdapter", "fromJson", "reader", "Lcom/squareup/moshi/JsonReader;", "toJson", "", "writer", "Lcom/squareup/moshi/JsonWriter;", "value_", "toString", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RecommendationResultClickRequestBodyJsonAdapter extends JsonAdapter<RecommendationResultClickRequestBody> {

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
    private final JsonAdapter<Long> nullableLongAdapter;

    @NotNull
    private final JsonAdapter<Map<String, String>> nullableMapOfStringStringAdapter;

    @NotNull
    private final JsonAdapter<String> nullableStringAdapter;

    @NotNull
    private final JsonReader.Options options;

    @NotNull
    private final JsonAdapter<String> stringAdapter;

    public RecommendationResultClickRequestBodyJsonAdapter(@NotNull Moshi moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        JsonReader.Options optionsOf = JsonReader.Options.of("pod_id", "strategy_id", "item_id", "variation_id", "result_id", "num_results_per_page", "result_page", "result_count", "result_position_on_page", "c", "i", "s", Constants.KEY, "ui", "us", "analytics_tags", "beacon", "section", "_dt", "seed_item_ids");
        Intrinsics.checkNotNullExpressionValue(optionsOf, "of(\"pod_id\", \"strategy_i…, \"_dt\", \"seed_item_ids\")");
        this.options = optionsOf;
        EmptySet emptySet = EmptySet.f31178a;
        JsonAdapter<String> jsonAdapterAdapter = moshi.adapter(String.class, emptySet, "podId");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "moshi.adapter(String::cl…mptySet(),\n      \"podId\")");
        this.stringAdapter = jsonAdapterAdapter;
        JsonAdapter<String> jsonAdapterAdapter2 = moshi.adapter(String.class, emptySet, "variationId");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter2, "moshi.adapter(String::cl…mptySet(), \"variationId\")");
        this.nullableStringAdapter = jsonAdapterAdapter2;
        JsonAdapter<Integer> jsonAdapterAdapter3 = moshi.adapter(Integer.class, emptySet, "numResultsPerPage");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter3, "moshi.adapter(Int::class…t(), \"numResultsPerPage\")");
        this.nullableIntAdapter = jsonAdapterAdapter3;
        JsonAdapter<Integer> jsonAdapterAdapter4 = moshi.adapter(Integer.TYPE, emptySet, "s");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter4, "moshi.adapter(Int::class.java, emptySet(), \"s\")");
        this.intAdapter = jsonAdapterAdapter4;
        JsonAdapter<List<String>> jsonAdapterAdapter5 = moshi.adapter(Types.newParameterizedType(List.class, String.class), emptySet, "us");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter5, "moshi.adapter(Types.newP…, emptySet(),\n      \"us\")");
        this.listOfNullableStringAdapter = jsonAdapterAdapter5;
        JsonAdapter<Map<String, String>> jsonAdapterAdapter6 = moshi.adapter(Types.newParameterizedType(Map.class, String.class, String.class), emptySet, "analyticsTags");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter6, "moshi.adapter(Types.newP…tySet(), \"analyticsTags\")");
        this.nullableMapOfStringStringAdapter = jsonAdapterAdapter6;
        JsonAdapter<Boolean> jsonAdapterAdapter7 = moshi.adapter(Boolean.class, emptySet, "beacon");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter7, "moshi.adapter(Boolean::c…pe, emptySet(), \"beacon\")");
        this.nullableBooleanAdapter = jsonAdapterAdapter7;
        JsonAdapter<Long> jsonAdapterAdapter8 = moshi.adapter(Long.class, emptySet, "_dt");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter8, "moshi.adapter(Long::clas…\n      emptySet(), \"_dt\")");
        this.nullableLongAdapter = jsonAdapterAdapter8;
        JsonAdapter<List<String>> jsonAdapterAdapter9 = moshi.adapter(Types.newParameterizedType(List.class, String.class), emptySet, "seedItemIds");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter9, "moshi.adapter(Types.newP…t(),\n      \"seedItemIds\")");
        this.nullableListOfStringAdapter = jsonAdapterAdapter9;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.moshi.JsonAdapter
    @NotNull
    public RecommendationResultClickRequestBody fromJson(@NotNull JsonReader reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.beginObject();
        Integer numFromJson = null;
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        String strFromJson5 = null;
        Integer numFromJson2 = null;
        Integer numFromJson3 = null;
        Integer numFromJson4 = null;
        Integer numFromJson5 = null;
        String strFromJson6 = null;
        String strFromJson7 = null;
        String strFromJson8 = null;
        String strFromJson9 = null;
        List<String> listFromJson = null;
        Map<String, String> mapFromJson = null;
        Boolean boolFromJson = null;
        String strFromJson10 = null;
        Long lFromJson = null;
        List<String> listFromJson2 = null;
        while (true) {
            Integer num = numFromJson5;
            Integer num2 = numFromJson4;
            Integer num3 = numFromJson3;
            Integer num4 = numFromJson2;
            String str = strFromJson5;
            String str2 = strFromJson4;
            Integer num5 = numFromJson;
            String str3 = strFromJson7;
            String str4 = strFromJson6;
            String str5 = strFromJson3;
            if (!reader.hasNext()) {
                reader.endObject();
                if (strFromJson == null) {
                    JsonDataException jsonDataExceptionMissingProperty = Util.missingProperty("podId", "pod_id", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty, "missingProperty(\"podId\", \"pod_id\", reader)");
                    throw jsonDataExceptionMissingProperty;
                }
                if (strFromJson2 == null) {
                    JsonDataException jsonDataExceptionMissingProperty2 = Util.missingProperty("strategyId", "strategy_id", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty2, "missingProperty(\"strateg…\", \"strategy_id\", reader)");
                    throw jsonDataExceptionMissingProperty2;
                }
                if (str5 == null) {
                    JsonDataException jsonDataExceptionMissingProperty3 = Util.missingProperty("itemId", "item_id", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty3, "missingProperty(\"itemId\", \"item_id\", reader)");
                    throw jsonDataExceptionMissingProperty3;
                }
                if (str4 == null) {
                    JsonDataException jsonDataExceptionMissingProperty4 = Util.missingProperty("c", "c", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty4, "missingProperty(\"c\", \"c\", reader)");
                    throw jsonDataExceptionMissingProperty4;
                }
                if (str3 == null) {
                    JsonDataException jsonDataExceptionMissingProperty5 = Util.missingProperty("i", "i", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty5, "missingProperty(\"i\", \"i\", reader)");
                    throw jsonDataExceptionMissingProperty5;
                }
                if (num5 == null) {
                    JsonDataException jsonDataExceptionMissingProperty6 = Util.missingProperty("s", "s", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty6, "missingProperty(\"s\", \"s\", reader)");
                    throw jsonDataExceptionMissingProperty6;
                }
                int iIntValue = num5.intValue();
                if (strFromJson8 == null) {
                    JsonDataException jsonDataExceptionMissingProperty7 = Util.missingProperty(Constants.KEY, Constants.KEY, reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty7, "missingProperty(\"key\", \"key\", reader)");
                    throw jsonDataExceptionMissingProperty7;
                }
                if (listFromJson != null) {
                    return new RecommendationResultClickRequestBody(strFromJson, strFromJson2, str5, str2, str, num4, num3, num2, num, str4, str3, iIntValue, strFromJson8, strFromJson9, listFromJson, mapFromJson, boolFromJson, strFromJson10, lFromJson, listFromJson2);
                }
                JsonDataException jsonDataExceptionMissingProperty8 = Util.missingProperty("us", "us", reader);
                Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty8, "missingProperty(\"us\", \"us\", reader)");
                throw jsonDataExceptionMissingProperty8;
            }
            switch (reader.selectName(this.options)) {
                case -1:
                    reader.skipName();
                    reader.skipValue();
                    numFromJson5 = num;
                    numFromJson4 = num2;
                    numFromJson3 = num3;
                    numFromJson2 = num4;
                    strFromJson5 = str;
                    strFromJson4 = str2;
                    numFromJson = num5;
                    strFromJson7 = str3;
                    strFromJson6 = str4;
                    strFromJson3 = str5;
                    break;
                case 0:
                    strFromJson = this.stringAdapter.fromJson(reader);
                    if (strFromJson == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull = Util.unexpectedNull("podId", "pod_id", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull, "unexpectedNull(\"podId\", …_id\",\n            reader)");
                        throw jsonDataExceptionUnexpectedNull;
                    }
                    numFromJson5 = num;
                    numFromJson4 = num2;
                    numFromJson3 = num3;
                    numFromJson2 = num4;
                    strFromJson5 = str;
                    strFromJson4 = str2;
                    numFromJson = num5;
                    strFromJson7 = str3;
                    strFromJson6 = str4;
                    strFromJson3 = str5;
                    break;
                case 1:
                    strFromJson2 = this.stringAdapter.fromJson(reader);
                    if (strFromJson2 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull2 = Util.unexpectedNull("strategyId", "strategy_id", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull2, "unexpectedNull(\"strategy…   \"strategy_id\", reader)");
                        throw jsonDataExceptionUnexpectedNull2;
                    }
                    numFromJson5 = num;
                    numFromJson4 = num2;
                    numFromJson3 = num3;
                    numFromJson2 = num4;
                    strFromJson5 = str;
                    strFromJson4 = str2;
                    numFromJson = num5;
                    strFromJson7 = str3;
                    strFromJson6 = str4;
                    strFromJson3 = str5;
                    break;
                case 2:
                    strFromJson3 = this.stringAdapter.fromJson(reader);
                    if (strFromJson3 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull3 = Util.unexpectedNull("itemId", "item_id", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull3, "unexpectedNull(\"itemId\",…       \"item_id\", reader)");
                        throw jsonDataExceptionUnexpectedNull3;
                    }
                    numFromJson5 = num;
                    numFromJson4 = num2;
                    numFromJson3 = num3;
                    numFromJson2 = num4;
                    strFromJson5 = str;
                    strFromJson4 = str2;
                    numFromJson = num5;
                    strFromJson7 = str3;
                    strFromJson6 = str4;
                    break;
                    break;
                case 3:
                    strFromJson4 = this.nullableStringAdapter.fromJson(reader);
                    numFromJson5 = num;
                    numFromJson4 = num2;
                    numFromJson3 = num3;
                    numFromJson2 = num4;
                    strFromJson5 = str;
                    numFromJson = num5;
                    strFromJson7 = str3;
                    strFromJson6 = str4;
                    strFromJson3 = str5;
                    break;
                case 4:
                    strFromJson5 = this.nullableStringAdapter.fromJson(reader);
                    numFromJson5 = num;
                    numFromJson4 = num2;
                    numFromJson3 = num3;
                    numFromJson2 = num4;
                    strFromJson4 = str2;
                    numFromJson = num5;
                    strFromJson7 = str3;
                    strFromJson6 = str4;
                    strFromJson3 = str5;
                    break;
                case 5:
                    numFromJson2 = this.nullableIntAdapter.fromJson(reader);
                    numFromJson5 = num;
                    numFromJson4 = num2;
                    numFromJson3 = num3;
                    strFromJson5 = str;
                    strFromJson4 = str2;
                    numFromJson = num5;
                    strFromJson7 = str3;
                    strFromJson6 = str4;
                    strFromJson3 = str5;
                    break;
                case 6:
                    numFromJson3 = this.nullableIntAdapter.fromJson(reader);
                    numFromJson5 = num;
                    numFromJson4 = num2;
                    numFromJson2 = num4;
                    strFromJson5 = str;
                    strFromJson4 = str2;
                    numFromJson = num5;
                    strFromJson7 = str3;
                    strFromJson6 = str4;
                    strFromJson3 = str5;
                    break;
                case 7:
                    numFromJson4 = this.nullableIntAdapter.fromJson(reader);
                    numFromJson5 = num;
                    numFromJson3 = num3;
                    numFromJson2 = num4;
                    strFromJson5 = str;
                    strFromJson4 = str2;
                    numFromJson = num5;
                    strFromJson7 = str3;
                    strFromJson6 = str4;
                    strFromJson3 = str5;
                    break;
                case 8:
                    numFromJson5 = this.nullableIntAdapter.fromJson(reader);
                    numFromJson4 = num2;
                    numFromJson3 = num3;
                    numFromJson2 = num4;
                    strFromJson5 = str;
                    strFromJson4 = str2;
                    numFromJson = num5;
                    strFromJson7 = str3;
                    strFromJson6 = str4;
                    strFromJson3 = str5;
                    break;
                case 9:
                    strFromJson6 = this.stringAdapter.fromJson(reader);
                    if (strFromJson6 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull4 = Util.unexpectedNull("c", "c", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull4, "unexpectedNull(\"c\", \"c\", reader)");
                        throw jsonDataExceptionUnexpectedNull4;
                    }
                    numFromJson5 = num;
                    numFromJson4 = num2;
                    numFromJson3 = num3;
                    numFromJson2 = num4;
                    strFromJson5 = str;
                    strFromJson4 = str2;
                    numFromJson = num5;
                    strFromJson7 = str3;
                    strFromJson3 = str5;
                    break;
                    break;
                case 10:
                    strFromJson7 = this.stringAdapter.fromJson(reader);
                    if (strFromJson7 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull5 = Util.unexpectedNull("i", "i", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull5, "unexpectedNull(\"i\", \"i\", reader)");
                        throw jsonDataExceptionUnexpectedNull5;
                    }
                    numFromJson5 = num;
                    numFromJson4 = num2;
                    numFromJson3 = num3;
                    numFromJson2 = num4;
                    strFromJson5 = str;
                    strFromJson4 = str2;
                    numFromJson = num5;
                    strFromJson6 = str4;
                    strFromJson3 = str5;
                    break;
                    break;
                case 11:
                    numFromJson = this.intAdapter.fromJson(reader);
                    if (numFromJson == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull6 = Util.unexpectedNull("s", "s", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull6, "unexpectedNull(\"s\", \"s\", reader)");
                        throw jsonDataExceptionUnexpectedNull6;
                    }
                    numFromJson5 = num;
                    numFromJson4 = num2;
                    numFromJson3 = num3;
                    numFromJson2 = num4;
                    strFromJson5 = str;
                    strFromJson4 = str2;
                    strFromJson7 = str3;
                    strFromJson6 = str4;
                    strFromJson3 = str5;
                    break;
                    break;
                case 12:
                    strFromJson8 = this.stringAdapter.fromJson(reader);
                    if (strFromJson8 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull7 = Util.unexpectedNull(Constants.KEY, Constants.KEY, reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull7, "unexpectedNull(\"key\", \"key\",\n            reader)");
                        throw jsonDataExceptionUnexpectedNull7;
                    }
                    numFromJson5 = num;
                    numFromJson4 = num2;
                    numFromJson3 = num3;
                    numFromJson2 = num4;
                    strFromJson5 = str;
                    strFromJson4 = str2;
                    numFromJson = num5;
                    strFromJson7 = str3;
                    strFromJson6 = str4;
                    strFromJson3 = str5;
                    break;
                case 13:
                    strFromJson9 = this.nullableStringAdapter.fromJson(reader);
                    numFromJson5 = num;
                    numFromJson4 = num2;
                    numFromJson3 = num3;
                    numFromJson2 = num4;
                    strFromJson5 = str;
                    strFromJson4 = str2;
                    numFromJson = num5;
                    strFromJson7 = str3;
                    strFromJson6 = str4;
                    strFromJson3 = str5;
                    break;
                case 14:
                    listFromJson = this.listOfNullableStringAdapter.fromJson(reader);
                    if (listFromJson == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull8 = Util.unexpectedNull("us", "us", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull8, "unexpectedNull(\"us\",\n            \"us\", reader)");
                        throw jsonDataExceptionUnexpectedNull8;
                    }
                    numFromJson5 = num;
                    numFromJson4 = num2;
                    numFromJson3 = num3;
                    numFromJson2 = num4;
                    strFromJson5 = str;
                    strFromJson4 = str2;
                    numFromJson = num5;
                    strFromJson7 = str3;
                    strFromJson6 = str4;
                    strFromJson3 = str5;
                    break;
                case 15:
                    mapFromJson = this.nullableMapOfStringStringAdapter.fromJson(reader);
                    numFromJson5 = num;
                    numFromJson4 = num2;
                    numFromJson3 = num3;
                    numFromJson2 = num4;
                    strFromJson5 = str;
                    strFromJson4 = str2;
                    numFromJson = num5;
                    strFromJson7 = str3;
                    strFromJson6 = str4;
                    strFromJson3 = str5;
                    break;
                case 16:
                    boolFromJson = this.nullableBooleanAdapter.fromJson(reader);
                    numFromJson5 = num;
                    numFromJson4 = num2;
                    numFromJson3 = num3;
                    numFromJson2 = num4;
                    strFromJson5 = str;
                    strFromJson4 = str2;
                    numFromJson = num5;
                    strFromJson7 = str3;
                    strFromJson6 = str4;
                    strFromJson3 = str5;
                    break;
                case 17:
                    strFromJson10 = this.nullableStringAdapter.fromJson(reader);
                    numFromJson5 = num;
                    numFromJson4 = num2;
                    numFromJson3 = num3;
                    numFromJson2 = num4;
                    strFromJson5 = str;
                    strFromJson4 = str2;
                    numFromJson = num5;
                    strFromJson7 = str3;
                    strFromJson6 = str4;
                    strFromJson3 = str5;
                    break;
                case 18:
                    lFromJson = this.nullableLongAdapter.fromJson(reader);
                    numFromJson5 = num;
                    numFromJson4 = num2;
                    numFromJson3 = num3;
                    numFromJson2 = num4;
                    strFromJson5 = str;
                    strFromJson4 = str2;
                    numFromJson = num5;
                    strFromJson7 = str3;
                    strFromJson6 = str4;
                    strFromJson3 = str5;
                    break;
                case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                    listFromJson2 = this.nullableListOfStringAdapter.fromJson(reader);
                    numFromJson5 = num;
                    numFromJson4 = num2;
                    numFromJson3 = num3;
                    numFromJson2 = num4;
                    strFromJson5 = str;
                    strFromJson4 = str2;
                    numFromJson = num5;
                    strFromJson7 = str3;
                    strFromJson6 = str4;
                    strFromJson3 = str5;
                    break;
                default:
                    numFromJson5 = num;
                    numFromJson4 = num2;
                    numFromJson3 = num3;
                    numFromJson2 = num4;
                    strFromJson5 = str;
                    strFromJson4 = str2;
                    numFromJson = num5;
                    strFromJson7 = str3;
                    strFromJson6 = str4;
                    strFromJson3 = str5;
                    break;
            }
        }
    }

    @Override // com.squareup.moshi.JsonAdapter
    public void toJson(@NotNull JsonWriter writer, @Nullable RecommendationResultClickRequestBody value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.beginObject();
        writer.name("pod_id");
        this.stringAdapter.toJson(writer, value_.getPodId());
        writer.name("strategy_id");
        this.stringAdapter.toJson(writer, value_.getStrategyId());
        writer.name("item_id");
        this.stringAdapter.toJson(writer, value_.getItemId());
        writer.name("variation_id");
        this.nullableStringAdapter.toJson(writer, value_.getVariationId());
        writer.name("result_id");
        this.nullableStringAdapter.toJson(writer, value_.getResultId());
        writer.name("num_results_per_page");
        this.nullableIntAdapter.toJson(writer, value_.getNumResultsPerPage());
        writer.name("result_page");
        this.nullableIntAdapter.toJson(writer, value_.getResultPage());
        writer.name("result_count");
        this.nullableIntAdapter.toJson(writer, value_.getResultCount());
        writer.name("result_position_on_page");
        this.nullableIntAdapter.toJson(writer, value_.getResultPositionOnPage());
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
        return i.g(58, "GeneratedJsonAdapter(RecommendationResultClickRequestBody)", "StringBuilder(capacity).…builderAction).toString()");
    }
}
