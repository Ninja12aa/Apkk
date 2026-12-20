package io.constructor.data.model.browse;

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

/* JADX INFO: compiled from: BrowseResultClickRequestBodyJsonAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u001a\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\u001d\u001a\u00020\nH\u0016R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u000f\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00100\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lio/constructor/data/model/browse/BrowseResultClickRequestBodyJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lio/constructor/data/model/browse/BrowseResultClickRequestBody;", "moshi", "Lcom/squareup/moshi/Moshi;", "(Lcom/squareup/moshi/Moshi;)V", "intAdapter", "", "listOfNullableStringAdapter", "", "", "nullableBooleanAdapter", "", "nullableLongAdapter", "", "nullableMapOfStringStringAdapter", "", "nullableStringAdapter", "options", "Lcom/squareup/moshi/JsonReader$Options;", "stringAdapter", "fromJson", "reader", "Lcom/squareup/moshi/JsonReader;", "toJson", "", "writer", "Lcom/squareup/moshi/JsonWriter;", "value_", "toString", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class BrowseResultClickRequestBodyJsonAdapter extends JsonAdapter<BrowseResultClickRequestBody> {

    @NotNull
    private final JsonAdapter<Integer> intAdapter;

    @NotNull
    private final JsonAdapter<List<String>> listOfNullableStringAdapter;

    @NotNull
    private final JsonAdapter<Boolean> nullableBooleanAdapter;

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

    public BrowseResultClickRequestBodyJsonAdapter(@NotNull Moshi moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        JsonReader.Options optionsOf = JsonReader.Options.of("filter_name", "filter_value", "item_id", "variation_id", "result_position_on_page", "c", "i", "s", Constants.KEY, "ui", "us", "analytics_tags", "beacon", "section", "_dt", "result_id", "sl_campaign_id", "sl_campaign_owner");
        Intrinsics.checkNotNullExpressionValue(optionsOf, "of(\"filter_name\", \"filte…     \"sl_campaign_owner\")");
        this.options = optionsOf;
        EmptySet emptySet = EmptySet.f31178a;
        JsonAdapter<String> jsonAdapterAdapter = moshi.adapter(String.class, emptySet, "filterName");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "moshi.adapter(String::cl…et(),\n      \"filterName\")");
        this.stringAdapter = jsonAdapterAdapter;
        JsonAdapter<String> jsonAdapterAdapter2 = moshi.adapter(String.class, emptySet, "variation_id");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter2, "moshi.adapter(String::cl…ptySet(), \"variation_id\")");
        this.nullableStringAdapter = jsonAdapterAdapter2;
        JsonAdapter<Integer> jsonAdapterAdapter3 = moshi.adapter(Integer.TYPE, emptySet, "resultPositionOnPage");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter3, "moshi.adapter(Int::class…  \"resultPositionOnPage\")");
        this.intAdapter = jsonAdapterAdapter3;
        JsonAdapter<List<String>> jsonAdapterAdapter4 = moshi.adapter(Types.newParameterizedType(List.class, String.class), emptySet, "us");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter4, "moshi.adapter(Types.newP…, emptySet(),\n      \"us\")");
        this.listOfNullableStringAdapter = jsonAdapterAdapter4;
        JsonAdapter<Map<String, String>> jsonAdapterAdapter5 = moshi.adapter(Types.newParameterizedType(Map.class, String.class, String.class), emptySet, "analyticsTags");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter5, "moshi.adapter(Types.newP…tySet(), \"analyticsTags\")");
        this.nullableMapOfStringStringAdapter = jsonAdapterAdapter5;
        JsonAdapter<Boolean> jsonAdapterAdapter6 = moshi.adapter(Boolean.class, emptySet, "beacon");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter6, "moshi.adapter(Boolean::c…pe, emptySet(), \"beacon\")");
        this.nullableBooleanAdapter = jsonAdapterAdapter6;
        JsonAdapter<Long> jsonAdapterAdapter7 = moshi.adapter(Long.class, emptySet, "_dt");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter7, "moshi.adapter(Long::clas…\n      emptySet(), \"_dt\")");
        this.nullableLongAdapter = jsonAdapterAdapter7;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.moshi.JsonAdapter
    @NotNull
    public BrowseResultClickRequestBody fromJson(@NotNull JsonReader reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.beginObject();
        Integer numFromJson = null;
        Integer numFromJson2 = null;
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        String strFromJson5 = null;
        String strFromJson6 = null;
        String strFromJson7 = null;
        String strFromJson8 = null;
        List<String> listFromJson = null;
        Map<String, String> mapFromJson = null;
        Boolean boolFromJson = null;
        String strFromJson9 = null;
        Long lFromJson = null;
        String strFromJson10 = null;
        String strFromJson11 = null;
        String strFromJson12 = null;
        while (true) {
            Map<String, String> map = mapFromJson;
            String str = strFromJson8;
            String str2 = strFromJson4;
            List<String> list = listFromJson;
            String str3 = strFromJson7;
            Integer num = numFromJson2;
            String str4 = strFromJson6;
            String str5 = strFromJson5;
            Integer num2 = numFromJson;
            String str6 = strFromJson3;
            String str7 = strFromJson2;
            if (!reader.hasNext()) {
                reader.endObject();
                if (strFromJson == null) {
                    JsonDataException jsonDataExceptionMissingProperty = Util.missingProperty("filterName", "filter_name", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty, "missingProperty(\"filterN…\", \"filter_name\", reader)");
                    throw jsonDataExceptionMissingProperty;
                }
                if (str7 == null) {
                    JsonDataException jsonDataExceptionMissingProperty2 = Util.missingProperty("filterValue", "filter_value", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty2, "missingProperty(\"filterV…lue\",\n            reader)");
                    throw jsonDataExceptionMissingProperty2;
                }
                if (str6 == null) {
                    JsonDataException jsonDataExceptionMissingProperty3 = Util.missingProperty("item_id", "item_id", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty3, "missingProperty(\"item_id\", \"item_id\", reader)");
                    throw jsonDataExceptionMissingProperty3;
                }
                if (num2 == null) {
                    JsonDataException jsonDataExceptionMissingProperty4 = Util.missingProperty("resultPositionOnPage", "result_position_on_page", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty4, "missingProperty(\"resultP…osition_on_page\", reader)");
                    throw jsonDataExceptionMissingProperty4;
                }
                int iIntValue = num2.intValue();
                if (str5 == null) {
                    JsonDataException jsonDataExceptionMissingProperty5 = Util.missingProperty("c", "c", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty5, "missingProperty(\"c\", \"c\", reader)");
                    throw jsonDataExceptionMissingProperty5;
                }
                if (str4 == null) {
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
                if (str3 == null) {
                    JsonDataException jsonDataExceptionMissingProperty8 = Util.missingProperty(Constants.KEY, Constants.KEY, reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty8, "missingProperty(\"key\", \"key\", reader)");
                    throw jsonDataExceptionMissingProperty8;
                }
                if (list != null) {
                    return new BrowseResultClickRequestBody(strFromJson, str7, str6, str2, iIntValue, str5, str4, iIntValue2, str3, str, list, map, boolFromJson, strFromJson9, lFromJson, strFromJson10, strFromJson11, strFromJson12);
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
                    strFromJson8 = str;
                    strFromJson4 = str2;
                    listFromJson = list;
                    strFromJson7 = str3;
                    numFromJson2 = num;
                    strFromJson6 = str4;
                    strFromJson5 = str5;
                    numFromJson = num2;
                    strFromJson3 = str6;
                    strFromJson2 = str7;
                    break;
                case 0:
                    strFromJson = this.stringAdapter.fromJson(reader);
                    if (strFromJson == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull = Util.unexpectedNull("filterName", "filter_name", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull, "unexpectedNull(\"filterNa…   \"filter_name\", reader)");
                        throw jsonDataExceptionUnexpectedNull;
                    }
                    mapFromJson = map;
                    strFromJson8 = str;
                    strFromJson4 = str2;
                    listFromJson = list;
                    strFromJson7 = str3;
                    numFromJson2 = num;
                    strFromJson6 = str4;
                    strFromJson5 = str5;
                    numFromJson = num2;
                    strFromJson3 = str6;
                    strFromJson2 = str7;
                    break;
                case 1:
                    strFromJson2 = this.stringAdapter.fromJson(reader);
                    if (strFromJson2 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull2 = Util.unexpectedNull("filterValue", "filter_value", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull2, "unexpectedNull(\"filterVa…, \"filter_value\", reader)");
                        throw jsonDataExceptionUnexpectedNull2;
                    }
                    mapFromJson = map;
                    strFromJson8 = str;
                    strFromJson4 = str2;
                    listFromJson = list;
                    strFromJson7 = str3;
                    numFromJson2 = num;
                    strFromJson6 = str4;
                    strFromJson5 = str5;
                    numFromJson = num2;
                    strFromJson3 = str6;
                    break;
                    break;
                case 2:
                    strFromJson3 = this.stringAdapter.fromJson(reader);
                    if (strFromJson3 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull3 = Util.unexpectedNull("item_id", "item_id", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull3, "unexpectedNull(\"item_id\"…       \"item_id\", reader)");
                        throw jsonDataExceptionUnexpectedNull3;
                    }
                    mapFromJson = map;
                    strFromJson8 = str;
                    strFromJson4 = str2;
                    listFromJson = list;
                    strFromJson7 = str3;
                    numFromJson2 = num;
                    strFromJson6 = str4;
                    strFromJson5 = str5;
                    numFromJson = num2;
                    strFromJson2 = str7;
                    break;
                    break;
                case 3:
                    strFromJson4 = this.nullableStringAdapter.fromJson(reader);
                    mapFromJson = map;
                    strFromJson8 = str;
                    listFromJson = list;
                    strFromJson7 = str3;
                    numFromJson2 = num;
                    strFromJson6 = str4;
                    strFromJson5 = str5;
                    numFromJson = num2;
                    strFromJson3 = str6;
                    strFromJson2 = str7;
                    break;
                case 4:
                    numFromJson = this.intAdapter.fromJson(reader);
                    if (numFromJson == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull4 = Util.unexpectedNull("resultPositionOnPage", "result_position_on_page", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull4, "unexpectedNull(\"resultPo…osition_on_page\", reader)");
                        throw jsonDataExceptionUnexpectedNull4;
                    }
                    mapFromJson = map;
                    strFromJson8 = str;
                    strFromJson4 = str2;
                    listFromJson = list;
                    strFromJson7 = str3;
                    numFromJson2 = num;
                    strFromJson6 = str4;
                    strFromJson5 = str5;
                    strFromJson3 = str6;
                    strFromJson2 = str7;
                    break;
                    break;
                case 5:
                    strFromJson5 = this.stringAdapter.fromJson(reader);
                    if (strFromJson5 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull5 = Util.unexpectedNull("c", "c", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull5, "unexpectedNull(\"c\", \"c\", reader)");
                        throw jsonDataExceptionUnexpectedNull5;
                    }
                    mapFromJson = map;
                    strFromJson8 = str;
                    strFromJson4 = str2;
                    listFromJson = list;
                    strFromJson7 = str3;
                    numFromJson2 = num;
                    strFromJson6 = str4;
                    numFromJson = num2;
                    strFromJson3 = str6;
                    strFromJson2 = str7;
                    break;
                    break;
                case 6:
                    strFromJson6 = this.stringAdapter.fromJson(reader);
                    if (strFromJson6 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull6 = Util.unexpectedNull("i", "i", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull6, "unexpectedNull(\"i\", \"i\", reader)");
                        throw jsonDataExceptionUnexpectedNull6;
                    }
                    mapFromJson = map;
                    strFromJson8 = str;
                    strFromJson4 = str2;
                    listFromJson = list;
                    strFromJson7 = str3;
                    numFromJson2 = num;
                    strFromJson5 = str5;
                    numFromJson = num2;
                    strFromJson3 = str6;
                    strFromJson2 = str7;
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
                    strFromJson8 = str;
                    strFromJson4 = str2;
                    listFromJson = list;
                    strFromJson7 = str3;
                    strFromJson6 = str4;
                    strFromJson5 = str5;
                    numFromJson = num2;
                    strFromJson3 = str6;
                    strFromJson2 = str7;
                    break;
                    break;
                case 8:
                    strFromJson7 = this.stringAdapter.fromJson(reader);
                    if (strFromJson7 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull8 = Util.unexpectedNull(Constants.KEY, Constants.KEY, reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull8, "unexpectedNull(\"key\", \"key\", reader)");
                        throw jsonDataExceptionUnexpectedNull8;
                    }
                    mapFromJson = map;
                    strFromJson8 = str;
                    strFromJson4 = str2;
                    listFromJson = list;
                    numFromJson2 = num;
                    strFromJson6 = str4;
                    strFromJson5 = str5;
                    numFromJson = num2;
                    strFromJson3 = str6;
                    strFromJson2 = str7;
                    break;
                    break;
                case 9:
                    strFromJson8 = this.nullableStringAdapter.fromJson(reader);
                    mapFromJson = map;
                    strFromJson4 = str2;
                    listFromJson = list;
                    strFromJson7 = str3;
                    numFromJson2 = num;
                    strFromJson6 = str4;
                    strFromJson5 = str5;
                    numFromJson = num2;
                    strFromJson3 = str6;
                    strFromJson2 = str7;
                    break;
                case 10:
                    listFromJson = this.listOfNullableStringAdapter.fromJson(reader);
                    if (listFromJson == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull9 = Util.unexpectedNull("us", "us", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull9, "unexpectedNull(\"us\",\n            \"us\", reader)");
                        throw jsonDataExceptionUnexpectedNull9;
                    }
                    mapFromJson = map;
                    strFromJson8 = str;
                    strFromJson4 = str2;
                    strFromJson7 = str3;
                    numFromJson2 = num;
                    strFromJson6 = str4;
                    strFromJson5 = str5;
                    numFromJson = num2;
                    strFromJson3 = str6;
                    strFromJson2 = str7;
                    break;
                    break;
                case 11:
                    mapFromJson = this.nullableMapOfStringStringAdapter.fromJson(reader);
                    strFromJson8 = str;
                    strFromJson4 = str2;
                    listFromJson = list;
                    strFromJson7 = str3;
                    numFromJson2 = num;
                    strFromJson6 = str4;
                    strFromJson5 = str5;
                    numFromJson = num2;
                    strFromJson3 = str6;
                    strFromJson2 = str7;
                    break;
                case 12:
                    boolFromJson = this.nullableBooleanAdapter.fromJson(reader);
                    mapFromJson = map;
                    strFromJson8 = str;
                    strFromJson4 = str2;
                    listFromJson = list;
                    strFromJson7 = str3;
                    numFromJson2 = num;
                    strFromJson6 = str4;
                    strFromJson5 = str5;
                    numFromJson = num2;
                    strFromJson3 = str6;
                    strFromJson2 = str7;
                    break;
                case 13:
                    strFromJson9 = this.nullableStringAdapter.fromJson(reader);
                    mapFromJson = map;
                    strFromJson8 = str;
                    strFromJson4 = str2;
                    listFromJson = list;
                    strFromJson7 = str3;
                    numFromJson2 = num;
                    strFromJson6 = str4;
                    strFromJson5 = str5;
                    numFromJson = num2;
                    strFromJson3 = str6;
                    strFromJson2 = str7;
                    break;
                case 14:
                    lFromJson = this.nullableLongAdapter.fromJson(reader);
                    mapFromJson = map;
                    strFromJson8 = str;
                    strFromJson4 = str2;
                    listFromJson = list;
                    strFromJson7 = str3;
                    numFromJson2 = num;
                    strFromJson6 = str4;
                    strFromJson5 = str5;
                    numFromJson = num2;
                    strFromJson3 = str6;
                    strFromJson2 = str7;
                    break;
                case 15:
                    strFromJson10 = this.nullableStringAdapter.fromJson(reader);
                    mapFromJson = map;
                    strFromJson8 = str;
                    strFromJson4 = str2;
                    listFromJson = list;
                    strFromJson7 = str3;
                    numFromJson2 = num;
                    strFromJson6 = str4;
                    strFromJson5 = str5;
                    numFromJson = num2;
                    strFromJson3 = str6;
                    strFromJson2 = str7;
                    break;
                case 16:
                    strFromJson11 = this.nullableStringAdapter.fromJson(reader);
                    mapFromJson = map;
                    strFromJson8 = str;
                    strFromJson4 = str2;
                    listFromJson = list;
                    strFromJson7 = str3;
                    numFromJson2 = num;
                    strFromJson6 = str4;
                    strFromJson5 = str5;
                    numFromJson = num2;
                    strFromJson3 = str6;
                    strFromJson2 = str7;
                    break;
                case 17:
                    strFromJson12 = this.nullableStringAdapter.fromJson(reader);
                    mapFromJson = map;
                    strFromJson8 = str;
                    strFromJson4 = str2;
                    listFromJson = list;
                    strFromJson7 = str3;
                    numFromJson2 = num;
                    strFromJson6 = str4;
                    strFromJson5 = str5;
                    numFromJson = num2;
                    strFromJson3 = str6;
                    strFromJson2 = str7;
                    break;
                default:
                    mapFromJson = map;
                    strFromJson8 = str;
                    strFromJson4 = str2;
                    listFromJson = list;
                    strFromJson7 = str3;
                    numFromJson2 = num;
                    strFromJson6 = str4;
                    strFromJson5 = str5;
                    numFromJson = num2;
                    strFromJson3 = str6;
                    strFromJson2 = str7;
                    break;
            }
        }
    }

    @Override // com.squareup.moshi.JsonAdapter
    public void toJson(@NotNull JsonWriter writer, @Nullable BrowseResultClickRequestBody value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.beginObject();
        writer.name("filter_name");
        this.stringAdapter.toJson(writer, value_.getFilterName());
        writer.name("filter_value");
        this.stringAdapter.toJson(writer, value_.getFilterValue());
        writer.name("item_id");
        this.stringAdapter.toJson(writer, value_.getItem_id());
        writer.name("variation_id");
        this.nullableStringAdapter.toJson(writer, value_.getVariation_id());
        writer.name("result_position_on_page");
        this.intAdapter.toJson(writer, Integer.valueOf(value_.getResultPositionOnPage()));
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
        writer.name("result_id");
        this.nullableStringAdapter.toJson(writer, value_.getResultId());
        writer.name("sl_campaign_id");
        this.nullableStringAdapter.toJson(writer, value_.getSlCampaignId());
        writer.name("sl_campaign_owner");
        this.nullableStringAdapter.toJson(writer, value_.getSlCampaignOwner());
        writer.endObject();
    }

    @NotNull
    public String toString() {
        return i.g(50, "GeneratedJsonAdapter(BrowseResultClickRequestBody)", "StringBuilder(capacity).…builderAction).toString()");
    }
}
