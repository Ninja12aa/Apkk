package io.constructor.data.model.browse;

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

/* JADX INFO: compiled from: BrowseResultLoadRequestBodyJsonAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u001a\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\u001f\u001a\u00020\nH\u0016R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0011\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00120\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\n0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lio/constructor/data/model/browse/BrowseResultLoadRequestBodyJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lio/constructor/data/model/browse/BrowseResultLoadRequestBody;", "moshi", "Lcom/squareup/moshi/Moshi;", "(Lcom/squareup/moshi/Moshi;)V", "intAdapter", "", "listOfNullableStringAdapter", "", "", "nullableBooleanAdapter", "", "nullableListOfTrackingItemAdapter", "Lio/constructor/data/model/common/TrackingItem;", "nullableLongAdapter", "", "nullableMapOfStringStringAdapter", "", "nullableStringAdapter", "options", "Lcom/squareup/moshi/JsonReader$Options;", "stringAdapter", "fromJson", "reader", "Lcom/squareup/moshi/JsonReader;", "toJson", "", "writer", "Lcom/squareup/moshi/JsonWriter;", "value_", "toString", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class BrowseResultLoadRequestBodyJsonAdapter extends JsonAdapter<BrowseResultLoadRequestBody> {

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

    public BrowseResultLoadRequestBodyJsonAdapter(@NotNull Moshi moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        JsonReader.Options optionsOf = JsonReader.Options.of("filter_name", "filter_value", "items", "result_count", "url", "c", "i", "s", Constants.KEY, "ui", "us", "analytics_tags", "beacon", "section", "_dt");
        Intrinsics.checkNotNullExpressionValue(optionsOf, "of(\"filter_name\", \"filte…,\n      \"section\", \"_dt\")");
        this.options = optionsOf;
        EmptySet emptySet = EmptySet.f31178a;
        JsonAdapter<String> jsonAdapterAdapter = moshi.adapter(String.class, emptySet, "filterName");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "moshi.adapter(String::cl…et(),\n      \"filterName\")");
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
    public BrowseResultLoadRequestBody fromJson(@NotNull JsonReader reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.beginObject();
        Integer numFromJson = null;
        Integer numFromJson2 = null;
        String strFromJson = null;
        String strFromJson2 = null;
        List<TrackingItem> listFromJson = null;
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
        while (true) {
            Map<String, String> map = mapFromJson;
            String str = strFromJson7;
            List<TrackingItem> list = listFromJson;
            List<String> list2 = listFromJson2;
            String str2 = strFromJson6;
            Integer num = numFromJson2;
            String str3 = strFromJson5;
            String str4 = strFromJson4;
            String str5 = strFromJson3;
            Integer num2 = numFromJson;
            String str6 = strFromJson2;
            if (!reader.hasNext()) {
                reader.endObject();
                if (strFromJson == null) {
                    JsonDataException jsonDataExceptionMissingProperty = Util.missingProperty("filterName", "filter_name", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty, "missingProperty(\"filterN…\", \"filter_name\", reader)");
                    throw jsonDataExceptionMissingProperty;
                }
                if (str6 == null) {
                    JsonDataException jsonDataExceptionMissingProperty2 = Util.missingProperty("filterValue", "filter_value", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty2, "missingProperty(\"filterV…lue\",\n            reader)");
                    throw jsonDataExceptionMissingProperty2;
                }
                if (num2 == null) {
                    JsonDataException jsonDataExceptionMissingProperty3 = Util.missingProperty("resultCount", "result_count", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty3, "missingProperty(\"resultC…unt\",\n            reader)");
                    throw jsonDataExceptionMissingProperty3;
                }
                int iIntValue = num2.intValue();
                if (str5 == null) {
                    JsonDataException jsonDataExceptionMissingProperty4 = Util.missingProperty("url", "url", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty4, "missingProperty(\"url\", \"url\", reader)");
                    throw jsonDataExceptionMissingProperty4;
                }
                if (str4 == null) {
                    JsonDataException jsonDataExceptionMissingProperty5 = Util.missingProperty("c", "c", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty5, "missingProperty(\"c\", \"c\", reader)");
                    throw jsonDataExceptionMissingProperty5;
                }
                if (str3 == null) {
                    JsonDataException jsonDataExceptionMissingProperty6 = Util.missingProperty("i", "i", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty6, "missingProperty(\"i\", \"i\", reader)");
                    throw jsonDataExceptionMissingProperty6;
                }
                if (num == null) {
                    JsonDataException jsonDataExceptionMissingProperty7 = Util.missingProperty("s", "s", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty7, "missingProperty(\"s\", \"s\", reader)");
                    throw jsonDataExceptionMissingProperty7;
                }
                int iIntValue2 = num.intValue();
                if (str2 == null) {
                    JsonDataException jsonDataExceptionMissingProperty8 = Util.missingProperty(Constants.KEY, Constants.KEY, reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty8, "missingProperty(\"key\", \"key\", reader)");
                    throw jsonDataExceptionMissingProperty8;
                }
                if (list2 != null) {
                    return new BrowseResultLoadRequestBody(strFromJson, str6, list, iIntValue, str5, str4, str3, iIntValue2, str2, str, list2, map, boolFromJson, strFromJson8, lFromJson);
                }
                JsonDataException jsonDataExceptionMissingProperty9 = Util.missingProperty("us", "us", reader);
                Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty9, "missingProperty(\"us\", \"us\", reader)");
                throw jsonDataExceptionMissingProperty9;
            }
            switch (reader.selectName(this.options)) {
                case -1:
                    reader.skipName();
                    reader.skipValue();
                    mapFromJson = map;
                    strFromJson7 = str;
                    listFromJson = list;
                    listFromJson2 = list2;
                    strFromJson6 = str2;
                    numFromJson2 = num;
                    strFromJson5 = str3;
                    strFromJson4 = str4;
                    strFromJson3 = str5;
                    numFromJson = num2;
                    strFromJson2 = str6;
                    break;
                case 0:
                    strFromJson = this.stringAdapter.fromJson(reader);
                    if (strFromJson == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull = Util.unexpectedNull("filterName", "filter_name", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull, "unexpectedNull(\"filterNa…   \"filter_name\", reader)");
                        throw jsonDataExceptionUnexpectedNull;
                    }
                    mapFromJson = map;
                    strFromJson7 = str;
                    listFromJson = list;
                    listFromJson2 = list2;
                    strFromJson6 = str2;
                    numFromJson2 = num;
                    strFromJson5 = str3;
                    strFromJson4 = str4;
                    strFromJson3 = str5;
                    numFromJson = num2;
                    strFromJson2 = str6;
                    break;
                case 1:
                    strFromJson2 = this.stringAdapter.fromJson(reader);
                    if (strFromJson2 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull2 = Util.unexpectedNull("filterValue", "filter_value", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull2, "unexpectedNull(\"filterVa…, \"filter_value\", reader)");
                        throw jsonDataExceptionUnexpectedNull2;
                    }
                    mapFromJson = map;
                    strFromJson7 = str;
                    listFromJson = list;
                    listFromJson2 = list2;
                    strFromJson6 = str2;
                    numFromJson2 = num;
                    strFromJson5 = str3;
                    strFromJson4 = str4;
                    strFromJson3 = str5;
                    numFromJson = num2;
                    break;
                    break;
                case 2:
                    listFromJson = this.nullableListOfTrackingItemAdapter.fromJson(reader);
                    mapFromJson = map;
                    strFromJson7 = str;
                    listFromJson2 = list2;
                    strFromJson6 = str2;
                    numFromJson2 = num;
                    strFromJson5 = str3;
                    strFromJson4 = str4;
                    strFromJson3 = str5;
                    numFromJson = num2;
                    strFromJson2 = str6;
                    break;
                case 3:
                    numFromJson = this.intAdapter.fromJson(reader);
                    if (numFromJson == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull3 = Util.unexpectedNull("resultCount", "result_count", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull3, "unexpectedNull(\"resultCo…  \"result_count\", reader)");
                        throw jsonDataExceptionUnexpectedNull3;
                    }
                    mapFromJson = map;
                    strFromJson7 = str;
                    listFromJson = list;
                    listFromJson2 = list2;
                    strFromJson6 = str2;
                    numFromJson2 = num;
                    strFromJson5 = str3;
                    strFromJson4 = str4;
                    strFromJson3 = str5;
                    strFromJson2 = str6;
                    break;
                    break;
                case 4:
                    strFromJson3 = this.stringAdapter.fromJson(reader);
                    if (strFromJson3 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull4 = Util.unexpectedNull("url", "url", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull4, "unexpectedNull(\"url\", \"url\", reader)");
                        throw jsonDataExceptionUnexpectedNull4;
                    }
                    mapFromJson = map;
                    strFromJson7 = str;
                    listFromJson = list;
                    listFromJson2 = list2;
                    strFromJson6 = str2;
                    numFromJson2 = num;
                    strFromJson5 = str3;
                    strFromJson4 = str4;
                    numFromJson = num2;
                    strFromJson2 = str6;
                    break;
                    break;
                case 5:
                    strFromJson4 = this.stringAdapter.fromJson(reader);
                    if (strFromJson4 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull5 = Util.unexpectedNull("c", "c", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull5, "unexpectedNull(\"c\", \"c\", reader)");
                        throw jsonDataExceptionUnexpectedNull5;
                    }
                    mapFromJson = map;
                    strFromJson7 = str;
                    listFromJson = list;
                    listFromJson2 = list2;
                    strFromJson6 = str2;
                    numFromJson2 = num;
                    strFromJson5 = str3;
                    strFromJson3 = str5;
                    numFromJson = num2;
                    strFromJson2 = str6;
                    break;
                    break;
                case 6:
                    strFromJson5 = this.stringAdapter.fromJson(reader);
                    if (strFromJson5 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull6 = Util.unexpectedNull("i", "i", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull6, "unexpectedNull(\"i\", \"i\", reader)");
                        throw jsonDataExceptionUnexpectedNull6;
                    }
                    mapFromJson = map;
                    strFromJson7 = str;
                    listFromJson = list;
                    listFromJson2 = list2;
                    strFromJson6 = str2;
                    numFromJson2 = num;
                    strFromJson4 = str4;
                    strFromJson3 = str5;
                    numFromJson = num2;
                    strFromJson2 = str6;
                    break;
                    break;
                case 7:
                    numFromJson2 = this.intAdapter.fromJson(reader);
                    if (numFromJson2 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull7 = Util.unexpectedNull("s", "s", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull7, "unexpectedNull(\"s\", \"s\", reader)");
                        throw jsonDataExceptionUnexpectedNull7;
                    }
                    mapFromJson = map;
                    strFromJson7 = str;
                    listFromJson = list;
                    listFromJson2 = list2;
                    strFromJson6 = str2;
                    strFromJson5 = str3;
                    strFromJson4 = str4;
                    strFromJson3 = str5;
                    numFromJson = num2;
                    strFromJson2 = str6;
                    break;
                    break;
                case 8:
                    strFromJson6 = this.stringAdapter.fromJson(reader);
                    if (strFromJson6 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull8 = Util.unexpectedNull(Constants.KEY, Constants.KEY, reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull8, "unexpectedNull(\"key\", \"key\", reader)");
                        throw jsonDataExceptionUnexpectedNull8;
                    }
                    mapFromJson = map;
                    strFromJson7 = str;
                    listFromJson = list;
                    listFromJson2 = list2;
                    numFromJson2 = num;
                    strFromJson5 = str3;
                    strFromJson4 = str4;
                    strFromJson3 = str5;
                    numFromJson = num2;
                    strFromJson2 = str6;
                    break;
                    break;
                case 9:
                    strFromJson7 = this.nullableStringAdapter.fromJson(reader);
                    mapFromJson = map;
                    listFromJson = list;
                    listFromJson2 = list2;
                    strFromJson6 = str2;
                    numFromJson2 = num;
                    strFromJson5 = str3;
                    strFromJson4 = str4;
                    strFromJson3 = str5;
                    numFromJson = num2;
                    strFromJson2 = str6;
                    break;
                case 10:
                    listFromJson2 = this.listOfNullableStringAdapter.fromJson(reader);
                    if (listFromJson2 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull9 = Util.unexpectedNull("us", "us", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull9, "unexpectedNull(\"us\",\n            \"us\", reader)");
                        throw jsonDataExceptionUnexpectedNull9;
                    }
                    mapFromJson = map;
                    strFromJson7 = str;
                    listFromJson = list;
                    strFromJson6 = str2;
                    numFromJson2 = num;
                    strFromJson5 = str3;
                    strFromJson4 = str4;
                    strFromJson3 = str5;
                    numFromJson = num2;
                    strFromJson2 = str6;
                    break;
                    break;
                case 11:
                    mapFromJson = this.nullableMapOfStringStringAdapter.fromJson(reader);
                    strFromJson7 = str;
                    listFromJson = list;
                    listFromJson2 = list2;
                    strFromJson6 = str2;
                    numFromJson2 = num;
                    strFromJson5 = str3;
                    strFromJson4 = str4;
                    strFromJson3 = str5;
                    numFromJson = num2;
                    strFromJson2 = str6;
                    break;
                case 12:
                    boolFromJson = this.nullableBooleanAdapter.fromJson(reader);
                    mapFromJson = map;
                    strFromJson7 = str;
                    listFromJson = list;
                    listFromJson2 = list2;
                    strFromJson6 = str2;
                    numFromJson2 = num;
                    strFromJson5 = str3;
                    strFromJson4 = str4;
                    strFromJson3 = str5;
                    numFromJson = num2;
                    strFromJson2 = str6;
                    break;
                case 13:
                    strFromJson8 = this.nullableStringAdapter.fromJson(reader);
                    mapFromJson = map;
                    strFromJson7 = str;
                    listFromJson = list;
                    listFromJson2 = list2;
                    strFromJson6 = str2;
                    numFromJson2 = num;
                    strFromJson5 = str3;
                    strFromJson4 = str4;
                    strFromJson3 = str5;
                    numFromJson = num2;
                    strFromJson2 = str6;
                    break;
                case 14:
                    lFromJson = this.nullableLongAdapter.fromJson(reader);
                    mapFromJson = map;
                    strFromJson7 = str;
                    listFromJson = list;
                    listFromJson2 = list2;
                    strFromJson6 = str2;
                    numFromJson2 = num;
                    strFromJson5 = str3;
                    strFromJson4 = str4;
                    strFromJson3 = str5;
                    numFromJson = num2;
                    strFromJson2 = str6;
                    break;
                default:
                    mapFromJson = map;
                    strFromJson7 = str;
                    listFromJson = list;
                    listFromJson2 = list2;
                    strFromJson6 = str2;
                    numFromJson2 = num;
                    strFromJson5 = str3;
                    strFromJson4 = str4;
                    strFromJson3 = str5;
                    numFromJson = num2;
                    strFromJson2 = str6;
                    break;
            }
        }
    }

    @Override // com.squareup.moshi.JsonAdapter
    public void toJson(@NotNull JsonWriter writer, @Nullable BrowseResultLoadRequestBody value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.beginObject();
        writer.name("filter_name");
        this.stringAdapter.toJson(writer, value_.getFilterName());
        writer.name("filter_value");
        this.stringAdapter.toJson(writer, value_.getFilterValue());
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
        return i.g(49, "GeneratedJsonAdapter(BrowseResultLoadRequestBody)", "StringBuilder(capacity).…builderAction).toString()");
    }
}
