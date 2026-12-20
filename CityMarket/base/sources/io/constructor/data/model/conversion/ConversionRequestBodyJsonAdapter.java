package io.constructor.data.model.conversion;

import com.medallia.digital.mobilesdk.S0;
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

/* JADX INFO: compiled from: ConversionRequestBodyJsonAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u001a\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\u001d\u001a\u00020\nH\u0016R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u000f\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00100\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lio/constructor/data/model/conversion/ConversionRequestBodyJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lio/constructor/data/model/conversion/ConversionRequestBody;", "moshi", "Lcom/squareup/moshi/Moshi;", "(Lcom/squareup/moshi/Moshi;)V", "intAdapter", "", "listOfNullableStringAdapter", "", "", "nullableBooleanAdapter", "", "nullableLongAdapter", "", "nullableMapOfStringStringAdapter", "", "nullableStringAdapter", "options", "Lcom/squareup/moshi/JsonReader$Options;", "stringAdapter", "fromJson", "reader", "Lcom/squareup/moshi/JsonReader;", "toJson", "", "writer", "Lcom/squareup/moshi/JsonWriter;", "value_", "toString", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ConversionRequestBodyJsonAdapter extends JsonAdapter<ConversionRequestBody> {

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

    public ConversionRequestBodyJsonAdapter(@NotNull Moshi moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        JsonReader.Options optionsOf = JsonReader.Options.of("search_term", "item_id", "variation_id", "item_name", "revenue", S0.f24292a, "is_custom_type", "display_name", "c", "i", "s", Constants.KEY, "ui", "us", "analytics_tags", "beacon", "section", "_dt");
        Intrinsics.checkNotNullExpressionValue(optionsOf, "of(\"search_term\", \"item_…eacon\", \"section\", \"_dt\")");
        this.options = optionsOf;
        EmptySet emptySet = EmptySet.f31178a;
        JsonAdapter<String> jsonAdapterAdapter = moshi.adapter(String.class, emptySet, "searchTerm");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "moshi.adapter(String::cl…et(),\n      \"searchTerm\")");
        this.stringAdapter = jsonAdapterAdapter;
        JsonAdapter<String> jsonAdapterAdapter2 = moshi.adapter(String.class, emptySet, "variationId");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter2, "moshi.adapter(String::cl…mptySet(), \"variationId\")");
        this.nullableStringAdapter = jsonAdapterAdapter2;
        JsonAdapter<Boolean> jsonAdapterAdapter3 = moshi.adapter(Boolean.class, emptySet, "isCustomType");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter3, "moshi.adapter(Boolean::c…ptySet(), \"isCustomType\")");
        this.nullableBooleanAdapter = jsonAdapterAdapter3;
        JsonAdapter<Integer> jsonAdapterAdapter4 = moshi.adapter(Integer.TYPE, emptySet, "s");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter4, "moshi.adapter(Int::class.java, emptySet(), \"s\")");
        this.intAdapter = jsonAdapterAdapter4;
        JsonAdapter<List<String>> jsonAdapterAdapter5 = moshi.adapter(Types.newParameterizedType(List.class, String.class), emptySet, "us");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter5, "moshi.adapter(Types.newP…, emptySet(),\n      \"us\")");
        this.listOfNullableStringAdapter = jsonAdapterAdapter5;
        JsonAdapter<Map<String, String>> jsonAdapterAdapter6 = moshi.adapter(Types.newParameterizedType(Map.class, String.class, String.class), emptySet, "analyticsTags");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter6, "moshi.adapter(Types.newP…tySet(), \"analyticsTags\")");
        this.nullableMapOfStringStringAdapter = jsonAdapterAdapter6;
        JsonAdapter<Long> jsonAdapterAdapter7 = moshi.adapter(Long.class, emptySet, "_dt");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter7, "moshi.adapter(Long::clas…\n      emptySet(), \"_dt\")");
        this.nullableLongAdapter = jsonAdapterAdapter7;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.moshi.JsonAdapter
    @NotNull
    public ConversionRequestBody fromJson(@NotNull JsonReader reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.beginObject();
        Integer numFromJson = null;
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        String strFromJson5 = null;
        String strFromJson6 = null;
        Boolean boolFromJson = null;
        String strFromJson7 = null;
        String strFromJson8 = null;
        String strFromJson9 = null;
        String strFromJson10 = null;
        String strFromJson11 = null;
        List<String> listFromJson = null;
        Map<String, String> mapFromJson = null;
        Boolean boolFromJson2 = null;
        String strFromJson12 = null;
        Long lFromJson = null;
        while (true) {
            String str = strFromJson7;
            Boolean bool = boolFromJson;
            String str2 = strFromJson6;
            String str3 = strFromJson3;
            String str4 = strFromJson10;
            Integer num = numFromJson;
            String str5 = strFromJson9;
            String str6 = strFromJson8;
            String str7 = strFromJson5;
            String str8 = strFromJson4;
            String str9 = strFromJson2;
            if (!reader.hasNext()) {
                reader.endObject();
                if (strFromJson == null) {
                    JsonDataException jsonDataExceptionMissingProperty = Util.missingProperty("searchTerm", "search_term", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty, "missingProperty(\"searchT…\", \"search_term\", reader)");
                    throw jsonDataExceptionMissingProperty;
                }
                if (str9 == null) {
                    JsonDataException jsonDataExceptionMissingProperty2 = Util.missingProperty("itemID", "item_id", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty2, "missingProperty(\"itemID\", \"item_id\", reader)");
                    throw jsonDataExceptionMissingProperty2;
                }
                if (str8 == null) {
                    JsonDataException jsonDataExceptionMissingProperty3 = Util.missingProperty("itemName", "item_name", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty3, "missingProperty(\"itemName\", \"item_name\", reader)");
                    throw jsonDataExceptionMissingProperty3;
                }
                if (str7 == null) {
                    JsonDataException jsonDataExceptionMissingProperty4 = Util.missingProperty("revenue", "revenue", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty4, "missingProperty(\"revenue\", \"revenue\", reader)");
                    throw jsonDataExceptionMissingProperty4;
                }
                if (str6 == null) {
                    JsonDataException jsonDataExceptionMissingProperty5 = Util.missingProperty("c", "c", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty5, "missingProperty(\"c\", \"c\", reader)");
                    throw jsonDataExceptionMissingProperty5;
                }
                if (str5 == null) {
                    JsonDataException jsonDataExceptionMissingProperty6 = Util.missingProperty("i", "i", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty6, "missingProperty(\"i\", \"i\", reader)");
                    throw jsonDataExceptionMissingProperty6;
                }
                if (num == null) {
                    JsonDataException jsonDataExceptionMissingProperty7 = Util.missingProperty("s", "s", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty7, "missingProperty(\"s\", \"s\", reader)");
                    throw jsonDataExceptionMissingProperty7;
                }
                int iIntValue = num.intValue();
                if (str4 == null) {
                    JsonDataException jsonDataExceptionMissingProperty8 = Util.missingProperty(Constants.KEY, Constants.KEY, reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty8, "missingProperty(\"key\", \"key\", reader)");
                    throw jsonDataExceptionMissingProperty8;
                }
                if (listFromJson != null) {
                    return new ConversionRequestBody(strFromJson, str9, str3, str8, str7, str2, bool, str, str6, str5, iIntValue, str4, strFromJson11, listFromJson, mapFromJson, boolFromJson2, strFromJson12, lFromJson);
                }
                JsonDataException jsonDataExceptionMissingProperty9 = Util.missingProperty("us", "us", reader);
                Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty9, "missingProperty(\"us\", \"us\", reader)");
                throw jsonDataExceptionMissingProperty9;
            }
            switch (reader.selectName(this.options)) {
                case -1:
                    reader.skipName();
                    reader.skipValue();
                    strFromJson7 = str;
                    boolFromJson = bool;
                    strFromJson6 = str2;
                    strFromJson3 = str3;
                    strFromJson10 = str4;
                    numFromJson = num;
                    strFromJson9 = str5;
                    strFromJson8 = str6;
                    strFromJson5 = str7;
                    strFromJson4 = str8;
                    strFromJson2 = str9;
                    break;
                case 0:
                    strFromJson = this.stringAdapter.fromJson(reader);
                    if (strFromJson == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull = Util.unexpectedNull("searchTerm", "search_term", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull, "unexpectedNull(\"searchTe…   \"search_term\", reader)");
                        throw jsonDataExceptionUnexpectedNull;
                    }
                    strFromJson7 = str;
                    boolFromJson = bool;
                    strFromJson6 = str2;
                    strFromJson3 = str3;
                    strFromJson10 = str4;
                    numFromJson = num;
                    strFromJson9 = str5;
                    strFromJson8 = str6;
                    strFromJson5 = str7;
                    strFromJson4 = str8;
                    strFromJson2 = str9;
                    break;
                case 1:
                    strFromJson2 = this.stringAdapter.fromJson(reader);
                    if (strFromJson2 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull2 = Util.unexpectedNull("itemID", "item_id", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull2, "unexpectedNull(\"itemID\",…       \"item_id\", reader)");
                        throw jsonDataExceptionUnexpectedNull2;
                    }
                    strFromJson7 = str;
                    boolFromJson = bool;
                    strFromJson6 = str2;
                    strFromJson3 = str3;
                    strFromJson10 = str4;
                    numFromJson = num;
                    strFromJson9 = str5;
                    strFromJson8 = str6;
                    strFromJson5 = str7;
                    strFromJson4 = str8;
                    break;
                    break;
                case 2:
                    strFromJson3 = this.nullableStringAdapter.fromJson(reader);
                    strFromJson7 = str;
                    boolFromJson = bool;
                    strFromJson6 = str2;
                    strFromJson10 = str4;
                    numFromJson = num;
                    strFromJson9 = str5;
                    strFromJson8 = str6;
                    strFromJson5 = str7;
                    strFromJson4 = str8;
                    strFromJson2 = str9;
                    break;
                case 3:
                    strFromJson4 = this.stringAdapter.fromJson(reader);
                    if (strFromJson4 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull3 = Util.unexpectedNull("itemName", "item_name", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull3, "unexpectedNull(\"itemName…     \"item_name\", reader)");
                        throw jsonDataExceptionUnexpectedNull3;
                    }
                    strFromJson7 = str;
                    boolFromJson = bool;
                    strFromJson6 = str2;
                    strFromJson3 = str3;
                    strFromJson10 = str4;
                    numFromJson = num;
                    strFromJson9 = str5;
                    strFromJson8 = str6;
                    strFromJson5 = str7;
                    strFromJson2 = str9;
                    break;
                    break;
                case 4:
                    strFromJson5 = this.stringAdapter.fromJson(reader);
                    if (strFromJson5 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull4 = Util.unexpectedNull("revenue", "revenue", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull4, "unexpectedNull(\"revenue\"…       \"revenue\", reader)");
                        throw jsonDataExceptionUnexpectedNull4;
                    }
                    strFromJson7 = str;
                    boolFromJson = bool;
                    strFromJson6 = str2;
                    strFromJson3 = str3;
                    strFromJson10 = str4;
                    numFromJson = num;
                    strFromJson9 = str5;
                    strFromJson8 = str6;
                    strFromJson4 = str8;
                    strFromJson2 = str9;
                    break;
                    break;
                case 5:
                    strFromJson6 = this.nullableStringAdapter.fromJson(reader);
                    strFromJson7 = str;
                    boolFromJson = bool;
                    strFromJson3 = str3;
                    strFromJson10 = str4;
                    numFromJson = num;
                    strFromJson9 = str5;
                    strFromJson8 = str6;
                    strFromJson5 = str7;
                    strFromJson4 = str8;
                    strFromJson2 = str9;
                    break;
                case 6:
                    boolFromJson = this.nullableBooleanAdapter.fromJson(reader);
                    strFromJson7 = str;
                    strFromJson6 = str2;
                    strFromJson3 = str3;
                    strFromJson10 = str4;
                    numFromJson = num;
                    strFromJson9 = str5;
                    strFromJson8 = str6;
                    strFromJson5 = str7;
                    strFromJson4 = str8;
                    strFromJson2 = str9;
                    break;
                case 7:
                    strFromJson7 = this.nullableStringAdapter.fromJson(reader);
                    boolFromJson = bool;
                    strFromJson6 = str2;
                    strFromJson3 = str3;
                    strFromJson10 = str4;
                    numFromJson = num;
                    strFromJson9 = str5;
                    strFromJson8 = str6;
                    strFromJson5 = str7;
                    strFromJson4 = str8;
                    strFromJson2 = str9;
                    break;
                case 8:
                    strFromJson8 = this.stringAdapter.fromJson(reader);
                    if (strFromJson8 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull5 = Util.unexpectedNull("c", "c", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull5, "unexpectedNull(\"c\", \"c\", reader)");
                        throw jsonDataExceptionUnexpectedNull5;
                    }
                    strFromJson7 = str;
                    boolFromJson = bool;
                    strFromJson6 = str2;
                    strFromJson3 = str3;
                    strFromJson10 = str4;
                    numFromJson = num;
                    strFromJson9 = str5;
                    strFromJson5 = str7;
                    strFromJson4 = str8;
                    strFromJson2 = str9;
                    break;
                    break;
                case 9:
                    strFromJson9 = this.stringAdapter.fromJson(reader);
                    if (strFromJson9 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull6 = Util.unexpectedNull("i", "i", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull6, "unexpectedNull(\"i\", \"i\", reader)");
                        throw jsonDataExceptionUnexpectedNull6;
                    }
                    strFromJson7 = str;
                    boolFromJson = bool;
                    strFromJson6 = str2;
                    strFromJson3 = str3;
                    strFromJson10 = str4;
                    numFromJson = num;
                    strFromJson8 = str6;
                    strFromJson5 = str7;
                    strFromJson4 = str8;
                    strFromJson2 = str9;
                    break;
                    break;
                case 10:
                    numFromJson = this.intAdapter.fromJson(reader);
                    if (numFromJson == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull7 = Util.unexpectedNull("s", "s", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull7, "unexpectedNull(\"s\", \"s\", reader)");
                        throw jsonDataExceptionUnexpectedNull7;
                    }
                    strFromJson7 = str;
                    boolFromJson = bool;
                    strFromJson6 = str2;
                    strFromJson3 = str3;
                    strFromJson10 = str4;
                    strFromJson9 = str5;
                    strFromJson8 = str6;
                    strFromJson5 = str7;
                    strFromJson4 = str8;
                    strFromJson2 = str9;
                    break;
                    break;
                case 11:
                    strFromJson10 = this.stringAdapter.fromJson(reader);
                    if (strFromJson10 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull8 = Util.unexpectedNull(Constants.KEY, Constants.KEY, reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull8, "unexpectedNull(\"key\", \"key\",\n            reader)");
                        throw jsonDataExceptionUnexpectedNull8;
                    }
                    strFromJson7 = str;
                    boolFromJson = bool;
                    strFromJson6 = str2;
                    strFromJson3 = str3;
                    numFromJson = num;
                    strFromJson9 = str5;
                    strFromJson8 = str6;
                    strFromJson5 = str7;
                    strFromJson4 = str8;
                    strFromJson2 = str9;
                    break;
                    break;
                case 12:
                    strFromJson11 = this.nullableStringAdapter.fromJson(reader);
                    strFromJson7 = str;
                    boolFromJson = bool;
                    strFromJson6 = str2;
                    strFromJson3 = str3;
                    strFromJson10 = str4;
                    numFromJson = num;
                    strFromJson9 = str5;
                    strFromJson8 = str6;
                    strFromJson5 = str7;
                    strFromJson4 = str8;
                    strFromJson2 = str9;
                    break;
                case 13:
                    listFromJson = this.listOfNullableStringAdapter.fromJson(reader);
                    if (listFromJson == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull9 = Util.unexpectedNull("us", "us", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull9, "unexpectedNull(\"us\",\n            \"us\", reader)");
                        throw jsonDataExceptionUnexpectedNull9;
                    }
                    strFromJson7 = str;
                    boolFromJson = bool;
                    strFromJson6 = str2;
                    strFromJson3 = str3;
                    strFromJson10 = str4;
                    numFromJson = num;
                    strFromJson9 = str5;
                    strFromJson8 = str6;
                    strFromJson5 = str7;
                    strFromJson4 = str8;
                    strFromJson2 = str9;
                    break;
                case 14:
                    mapFromJson = this.nullableMapOfStringStringAdapter.fromJson(reader);
                    strFromJson7 = str;
                    boolFromJson = bool;
                    strFromJson6 = str2;
                    strFromJson3 = str3;
                    strFromJson10 = str4;
                    numFromJson = num;
                    strFromJson9 = str5;
                    strFromJson8 = str6;
                    strFromJson5 = str7;
                    strFromJson4 = str8;
                    strFromJson2 = str9;
                    break;
                case 15:
                    boolFromJson2 = this.nullableBooleanAdapter.fromJson(reader);
                    strFromJson7 = str;
                    boolFromJson = bool;
                    strFromJson6 = str2;
                    strFromJson3 = str3;
                    strFromJson10 = str4;
                    numFromJson = num;
                    strFromJson9 = str5;
                    strFromJson8 = str6;
                    strFromJson5 = str7;
                    strFromJson4 = str8;
                    strFromJson2 = str9;
                    break;
                case 16:
                    strFromJson12 = this.nullableStringAdapter.fromJson(reader);
                    strFromJson7 = str;
                    boolFromJson = bool;
                    strFromJson6 = str2;
                    strFromJson3 = str3;
                    strFromJson10 = str4;
                    numFromJson = num;
                    strFromJson9 = str5;
                    strFromJson8 = str6;
                    strFromJson5 = str7;
                    strFromJson4 = str8;
                    strFromJson2 = str9;
                    break;
                case 17:
                    lFromJson = this.nullableLongAdapter.fromJson(reader);
                    strFromJson7 = str;
                    boolFromJson = bool;
                    strFromJson6 = str2;
                    strFromJson3 = str3;
                    strFromJson10 = str4;
                    numFromJson = num;
                    strFromJson9 = str5;
                    strFromJson8 = str6;
                    strFromJson5 = str7;
                    strFromJson4 = str8;
                    strFromJson2 = str9;
                    break;
                default:
                    strFromJson7 = str;
                    boolFromJson = bool;
                    strFromJson6 = str2;
                    strFromJson3 = str3;
                    strFromJson10 = str4;
                    numFromJson = num;
                    strFromJson9 = str5;
                    strFromJson8 = str6;
                    strFromJson5 = str7;
                    strFromJson4 = str8;
                    strFromJson2 = str9;
                    break;
            }
        }
    }

    @Override // com.squareup.moshi.JsonAdapter
    public void toJson(@NotNull JsonWriter writer, @Nullable ConversionRequestBody value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.beginObject();
        writer.name("search_term");
        this.stringAdapter.toJson(writer, value_.getSearchTerm());
        writer.name("item_id");
        this.stringAdapter.toJson(writer, value_.getItemID());
        writer.name("variation_id");
        this.nullableStringAdapter.toJson(writer, value_.getVariationId());
        writer.name("item_name");
        this.stringAdapter.toJson(writer, value_.getItemName());
        writer.name("revenue");
        this.stringAdapter.toJson(writer, value_.getRevenue());
        writer.name(S0.f24292a);
        this.nullableStringAdapter.toJson(writer, value_.getConversionType());
        writer.name("is_custom_type");
        this.nullableBooleanAdapter.toJson(writer, value_.isCustomType());
        writer.name("display_name");
        this.nullableStringAdapter.toJson(writer, value_.getDisplayName());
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
        return i.g(43, "GeneratedJsonAdapter(ConversionRequestBody)", "StringBuilder(capacity).…builderAction).toString()");
    }
}
