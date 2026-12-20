package io.constructor.data.model.search;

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

/* JADX INFO: compiled from: SearchResultLoadRequestBodyJsonAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u001a\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\u001f\u001a\u00020\nH\u0016R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0011\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00120\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\n0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lio/constructor/data/model/search/SearchResultLoadRequestBodyJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lio/constructor/data/model/search/SearchResultLoadRequestBody;", "moshi", "Lcom/squareup/moshi/Moshi;", "(Lcom/squareup/moshi/Moshi;)V", "intAdapter", "", "listOfNullableStringAdapter", "", "", "nullableBooleanAdapter", "", "nullableListOfTrackingItemAdapter", "Lio/constructor/data/model/common/TrackingItem;", "nullableLongAdapter", "", "nullableMapOfStringStringAdapter", "", "nullableStringAdapter", "options", "Lcom/squareup/moshi/JsonReader$Options;", "stringAdapter", "fromJson", "reader", "Lcom/squareup/moshi/JsonReader;", "toJson", "", "writer", "Lcom/squareup/moshi/JsonWriter;", "value_", "toString", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SearchResultLoadRequestBodyJsonAdapter extends JsonAdapter<SearchResultLoadRequestBody> {

    @NotNull
    private final JsonAdapter<Integer> intAdapter;

    @NotNull
    private final JsonAdapter<List<String>> listOfNullableStringAdapter;

    @NotNull
    private final JsonAdapter<Boolean> nullableBooleanAdapter;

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

    public SearchResultLoadRequestBodyJsonAdapter(@NotNull Moshi moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        JsonReader.Options optionsOf = JsonReader.Options.of("search_term", "items", "result_count", "url", "c", "i", "s", Constants.KEY, "ui", "us", "analytics_tags", "beacon", "section", "_dt");
        Intrinsics.checkNotNullExpressionValue(optionsOf, "of(\"search_term\", \"items…,\n      \"section\", \"_dt\")");
        this.options = optionsOf;
        EmptySet emptySet = EmptySet.f31178a;
        JsonAdapter<String> jsonAdapterAdapter = moshi.adapter(String.class, emptySet, "searchTerm");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "moshi.adapter(String::cl…et(),\n      \"searchTerm\")");
        this.stringAdapter = jsonAdapterAdapter;
        JsonAdapter<List<TrackingItem>> jsonAdapterAdapter2 = moshi.adapter(Types.newParameterizedType(List.class, TrackingItem.class), emptySet, "items");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter2, "moshi.adapter(Types.newP…     emptySet(), \"items\")");
        this.nullableListOfTrackingItemAdapter = jsonAdapterAdapter2;
        JsonAdapter<Integer> jsonAdapterAdapter3 = moshi.adapter(Integer.TYPE, emptySet, "resultCount");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter3, "moshi.adapter(Int::class…t(),\n      \"resultCount\")");
        this.intAdapter = jsonAdapterAdapter3;
        JsonAdapter<String> jsonAdapterAdapter4 = moshi.adapter(String.class, emptySet, "ui");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter4, "moshi.adapter(String::cl…,\n      emptySet(), \"ui\")");
        this.nullableStringAdapter = jsonAdapterAdapter4;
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
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.moshi.JsonAdapter
    @NotNull
    public SearchResultLoadRequestBody fromJson(@NotNull JsonReader reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.beginObject();
        Integer numFromJson = null;
        Integer num = null;
        String strFromJson = null;
        List<TrackingItem> listFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        String strFromJson5 = null;
        String strFromJson6 = null;
        List<String> listFromJson2 = null;
        Map<String, String> mapFromJson = null;
        Boolean boolFromJson = null;
        String strFromJson7 = null;
        Long lFromJson = null;
        while (true) {
            Boolean bool = boolFromJson;
            Map<String, String> map = mapFromJson;
            String str = strFromJson6;
            List<TrackingItem> list = listFromJson;
            List<String> list2 = listFromJson2;
            String str2 = strFromJson5;
            Integer num2 = num;
            String str3 = strFromJson4;
            String str4 = strFromJson3;
            if (!reader.hasNext()) {
                reader.endObject();
                if (strFromJson == null) {
                    JsonDataException jsonDataExceptionMissingProperty = Util.missingProperty("searchTerm", "search_term", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty, "missingProperty(\"searchT…\", \"search_term\", reader)");
                    throw jsonDataExceptionMissingProperty;
                }
                if (numFromJson == null) {
                    JsonDataException jsonDataExceptionMissingProperty2 = Util.missingProperty("resultCount", "result_count", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty2, "missingProperty(\"resultC…unt\",\n            reader)");
                    throw jsonDataExceptionMissingProperty2;
                }
                int iIntValue = numFromJson.intValue();
                if (strFromJson2 == null) {
                    JsonDataException jsonDataExceptionMissingProperty3 = Util.missingProperty("url", "url", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty3, "missingProperty(\"url\", \"url\", reader)");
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
                if (num2 == null) {
                    JsonDataException jsonDataExceptionMissingProperty6 = Util.missingProperty("s", "s", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty6, "missingProperty(\"s\", \"s\", reader)");
                    throw jsonDataExceptionMissingProperty6;
                }
                int iIntValue2 = num2.intValue();
                if (str2 == null) {
                    JsonDataException jsonDataExceptionMissingProperty7 = Util.missingProperty(Constants.KEY, Constants.KEY, reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty7, "missingProperty(\"key\", \"key\", reader)");
                    throw jsonDataExceptionMissingProperty7;
                }
                if (list2 != null) {
                    return new SearchResultLoadRequestBody(strFromJson, list, iIntValue, strFromJson2, str4, str3, iIntValue2, str2, str, list2, map, bool, strFromJson7, lFromJson);
                }
                JsonDataException jsonDataExceptionMissingProperty8 = Util.missingProperty("us", "us", reader);
                Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty8, "missingProperty(\"us\", \"us\", reader)");
                throw jsonDataExceptionMissingProperty8;
            }
            switch (reader.selectName(this.options)) {
                case -1:
                    reader.skipName();
                    reader.skipValue();
                    boolFromJson = bool;
                    mapFromJson = map;
                    strFromJson6 = str;
                    listFromJson = list;
                    listFromJson2 = list2;
                    strFromJson5 = str2;
                    num = num2;
                    strFromJson4 = str3;
                    strFromJson3 = str4;
                    break;
                case 0:
                    strFromJson = this.stringAdapter.fromJson(reader);
                    if (strFromJson == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull = Util.unexpectedNull("searchTerm", "search_term", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull, "unexpectedNull(\"searchTe…   \"search_term\", reader)");
                        throw jsonDataExceptionUnexpectedNull;
                    }
                    boolFromJson = bool;
                    mapFromJson = map;
                    strFromJson6 = str;
                    listFromJson = list;
                    listFromJson2 = list2;
                    strFromJson5 = str2;
                    num = num2;
                    strFromJson4 = str3;
                    strFromJson3 = str4;
                    break;
                case 1:
                    listFromJson = this.nullableListOfTrackingItemAdapter.fromJson(reader);
                    boolFromJson = bool;
                    mapFromJson = map;
                    strFromJson6 = str;
                    listFromJson2 = list2;
                    strFromJson5 = str2;
                    num = num2;
                    strFromJson4 = str3;
                    strFromJson3 = str4;
                    break;
                case 2:
                    numFromJson = this.intAdapter.fromJson(reader);
                    if (numFromJson == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull2 = Util.unexpectedNull("resultCount", "result_count", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull2, "unexpectedNull(\"resultCo…  \"result_count\", reader)");
                        throw jsonDataExceptionUnexpectedNull2;
                    }
                    boolFromJson = bool;
                    mapFromJson = map;
                    strFromJson6 = str;
                    listFromJson = list;
                    listFromJson2 = list2;
                    strFromJson5 = str2;
                    num = num2;
                    strFromJson4 = str3;
                    strFromJson3 = str4;
                    break;
                case 3:
                    strFromJson2 = this.stringAdapter.fromJson(reader);
                    if (strFromJson2 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull3 = Util.unexpectedNull("url", "url", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull3, "unexpectedNull(\"url\", \"url\", reader)");
                        throw jsonDataExceptionUnexpectedNull3;
                    }
                    boolFromJson = bool;
                    mapFromJson = map;
                    strFromJson6 = str;
                    listFromJson = list;
                    listFromJson2 = list2;
                    strFromJson5 = str2;
                    num = num2;
                    strFromJson4 = str3;
                    strFromJson3 = str4;
                    break;
                case 4:
                    strFromJson3 = this.stringAdapter.fromJson(reader);
                    if (strFromJson3 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull4 = Util.unexpectedNull("c", "c", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull4, "unexpectedNull(\"c\", \"c\", reader)");
                        throw jsonDataExceptionUnexpectedNull4;
                    }
                    boolFromJson = bool;
                    mapFromJson = map;
                    strFromJson6 = str;
                    listFromJson = list;
                    listFromJson2 = list2;
                    strFromJson5 = str2;
                    num = num2;
                    strFromJson4 = str3;
                    break;
                    break;
                case 5:
                    strFromJson4 = this.stringAdapter.fromJson(reader);
                    if (strFromJson4 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull5 = Util.unexpectedNull("i", "i", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull5, "unexpectedNull(\"i\", \"i\", reader)");
                        throw jsonDataExceptionUnexpectedNull5;
                    }
                    boolFromJson = bool;
                    mapFromJson = map;
                    strFromJson6 = str;
                    listFromJson = list;
                    listFromJson2 = list2;
                    strFromJson5 = str2;
                    num = num2;
                    strFromJson3 = str4;
                    break;
                    break;
                case 6:
                    Integer numFromJson2 = this.intAdapter.fromJson(reader);
                    if (numFromJson2 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull6 = Util.unexpectedNull("s", "s", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull6, "unexpectedNull(\"s\", \"s\", reader)");
                        throw jsonDataExceptionUnexpectedNull6;
                    }
                    num = numFromJson2;
                    boolFromJson = bool;
                    mapFromJson = map;
                    strFromJson6 = str;
                    listFromJson = list;
                    listFromJson2 = list2;
                    strFromJson5 = str2;
                    strFromJson4 = str3;
                    strFromJson3 = str4;
                    break;
                    break;
                case 7:
                    strFromJson5 = this.stringAdapter.fromJson(reader);
                    if (strFromJson5 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull7 = Util.unexpectedNull(Constants.KEY, Constants.KEY, reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull7, "unexpectedNull(\"key\", \"key\", reader)");
                        throw jsonDataExceptionUnexpectedNull7;
                    }
                    boolFromJson = bool;
                    mapFromJson = map;
                    strFromJson6 = str;
                    listFromJson = list;
                    listFromJson2 = list2;
                    num = num2;
                    strFromJson4 = str3;
                    strFromJson3 = str4;
                    break;
                    break;
                case 8:
                    strFromJson6 = this.nullableStringAdapter.fromJson(reader);
                    boolFromJson = bool;
                    mapFromJson = map;
                    listFromJson = list;
                    listFromJson2 = list2;
                    strFromJson5 = str2;
                    num = num2;
                    strFromJson4 = str3;
                    strFromJson3 = str4;
                    break;
                case 9:
                    listFromJson2 = this.listOfNullableStringAdapter.fromJson(reader);
                    if (listFromJson2 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull8 = Util.unexpectedNull("us", "us", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull8, "unexpectedNull(\"us\",\n            \"us\", reader)");
                        throw jsonDataExceptionUnexpectedNull8;
                    }
                    boolFromJson = bool;
                    mapFromJson = map;
                    strFromJson6 = str;
                    listFromJson = list;
                    strFromJson5 = str2;
                    num = num2;
                    strFromJson4 = str3;
                    strFromJson3 = str4;
                    break;
                    break;
                case 10:
                    mapFromJson = this.nullableMapOfStringStringAdapter.fromJson(reader);
                    boolFromJson = bool;
                    strFromJson6 = str;
                    listFromJson = list;
                    listFromJson2 = list2;
                    strFromJson5 = str2;
                    num = num2;
                    strFromJson4 = str3;
                    strFromJson3 = str4;
                    break;
                case 11:
                    boolFromJson = this.nullableBooleanAdapter.fromJson(reader);
                    mapFromJson = map;
                    strFromJson6 = str;
                    listFromJson = list;
                    listFromJson2 = list2;
                    strFromJson5 = str2;
                    num = num2;
                    strFromJson4 = str3;
                    strFromJson3 = str4;
                    break;
                case 12:
                    strFromJson7 = this.nullableStringAdapter.fromJson(reader);
                    boolFromJson = bool;
                    mapFromJson = map;
                    strFromJson6 = str;
                    listFromJson = list;
                    listFromJson2 = list2;
                    strFromJson5 = str2;
                    num = num2;
                    strFromJson4 = str3;
                    strFromJson3 = str4;
                    break;
                case 13:
                    lFromJson = this.nullableLongAdapter.fromJson(reader);
                    boolFromJson = bool;
                    mapFromJson = map;
                    strFromJson6 = str;
                    listFromJson = list;
                    listFromJson2 = list2;
                    strFromJson5 = str2;
                    num = num2;
                    strFromJson4 = str3;
                    strFromJson3 = str4;
                    break;
                default:
                    boolFromJson = bool;
                    mapFromJson = map;
                    strFromJson6 = str;
                    listFromJson = list;
                    listFromJson2 = list2;
                    strFromJson5 = str2;
                    num = num2;
                    strFromJson4 = str3;
                    strFromJson3 = str4;
                    break;
            }
        }
    }

    @Override // com.squareup.moshi.JsonAdapter
    public void toJson(@NotNull JsonWriter writer, @Nullable SearchResultLoadRequestBody value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.beginObject();
        writer.name("search_term");
        this.stringAdapter.toJson(writer, value_.getSearchTerm());
        writer.name("items");
        this.nullableListOfTrackingItemAdapter.toJson(writer, value_.getItems());
        writer.name("result_count");
        this.intAdapter.toJson(writer, Integer.valueOf(value_.getResultCount()));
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
        writer.endObject();
    }

    @NotNull
    public String toString() {
        return i.g(49, "GeneratedJsonAdapter(SearchResultLoadRequestBody)", "StringBuilder(capacity).…builderAction).toString()");
    }
}
