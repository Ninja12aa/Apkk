package io.constructor.data.model.tracking;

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

/* JADX INFO: compiled from: GenericResultClickRequestBodyJsonAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u001a\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\u001d\u001a\u00020\nH\u0016R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u000f\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00100\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lio/constructor/data/model/tracking/GenericResultClickRequestBodyJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lio/constructor/data/model/tracking/GenericResultClickRequestBody;", "moshi", "Lcom/squareup/moshi/Moshi;", "(Lcom/squareup/moshi/Moshi;)V", "intAdapter", "", "listOfNullableStringAdapter", "", "", "nullableBooleanAdapter", "", "nullableLongAdapter", "", "nullableMapOfStringStringAdapter", "", "nullableStringAdapter", "options", "Lcom/squareup/moshi/JsonReader$Options;", "stringAdapter", "fromJson", "reader", "Lcom/squareup/moshi/JsonReader;", "toJson", "", "writer", "Lcom/squareup/moshi/JsonWriter;", "value_", "toString", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class GenericResultClickRequestBodyJsonAdapter extends JsonAdapter<GenericResultClickRequestBody> {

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

    public GenericResultClickRequestBodyJsonAdapter(@NotNull Moshi moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        JsonReader.Options optionsOf = JsonReader.Options.of("item_name", "item_id", "variation_id", "c", "i", "s", Constants.KEY, "ui", "us", "analytics_tags", "beacon", "section", "_dt");
        Intrinsics.checkNotNullExpressionValue(optionsOf, "of(\"item_name\", \"item_id…, \"section\",\n      \"_dt\")");
        this.options = optionsOf;
        EmptySet emptySet = EmptySet.f31178a;
        JsonAdapter<String> jsonAdapterAdapter = moshi.adapter(String.class, emptySet, "itemName");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "moshi.adapter(String::cl…ySet(),\n      \"itemName\")");
        this.stringAdapter = jsonAdapterAdapter;
        JsonAdapter<String> jsonAdapterAdapter2 = moshi.adapter(String.class, emptySet, "variationId");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter2, "moshi.adapter(String::cl…mptySet(), \"variationId\")");
        this.nullableStringAdapter = jsonAdapterAdapter2;
        JsonAdapter<Integer> jsonAdapterAdapter3 = moshi.adapter(Integer.TYPE, emptySet, "s");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter3, "moshi.adapter(Int::class.java, emptySet(), \"s\")");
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
    public GenericResultClickRequestBody fromJson(@NotNull JsonReader reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.beginObject();
        Integer numFromJson = null;
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        String strFromJson5 = null;
        String str = null;
        String strFromJson6 = null;
        List<String> listFromJson = null;
        Map<String, String> mapFromJson = null;
        Boolean boolFromJson = null;
        String strFromJson7 = null;
        Long lFromJson = null;
        while (true) {
            String str2 = strFromJson7;
            Boolean bool = boolFromJson;
            Map<String, String> map = mapFromJson;
            String str3 = strFromJson6;
            String str4 = strFromJson3;
            List<String> list = listFromJson;
            String str5 = str;
            Integer num = numFromJson;
            if (!reader.hasNext()) {
                reader.endObject();
                if (strFromJson == null) {
                    JsonDataException jsonDataExceptionMissingProperty = Util.missingProperty("itemName", "item_name", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty, "missingProperty(\"itemName\", \"item_name\", reader)");
                    throw jsonDataExceptionMissingProperty;
                }
                if (strFromJson2 == null) {
                    JsonDataException jsonDataExceptionMissingProperty2 = Util.missingProperty("itemId", "item_id", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty2, "missingProperty(\"itemId\", \"item_id\", reader)");
                    throw jsonDataExceptionMissingProperty2;
                }
                if (strFromJson4 == null) {
                    JsonDataException jsonDataExceptionMissingProperty3 = Util.missingProperty("c", "c", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty3, "missingProperty(\"c\", \"c\", reader)");
                    throw jsonDataExceptionMissingProperty3;
                }
                if (strFromJson5 == null) {
                    JsonDataException jsonDataExceptionMissingProperty4 = Util.missingProperty("i", "i", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty4, "missingProperty(\"i\", \"i\", reader)");
                    throw jsonDataExceptionMissingProperty4;
                }
                if (num == null) {
                    JsonDataException jsonDataExceptionMissingProperty5 = Util.missingProperty("s", "s", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty5, "missingProperty(\"s\", \"s\", reader)");
                    throw jsonDataExceptionMissingProperty5;
                }
                int iIntValue = num.intValue();
                if (str5 == null) {
                    JsonDataException jsonDataExceptionMissingProperty6 = Util.missingProperty(Constants.KEY, Constants.KEY, reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty6, "missingProperty(\"key\", \"key\", reader)");
                    throw jsonDataExceptionMissingProperty6;
                }
                if (list != null) {
                    return new GenericResultClickRequestBody(strFromJson, strFromJson2, str4, strFromJson4, strFromJson5, iIntValue, str5, str3, list, map, bool, str2, lFromJson);
                }
                JsonDataException jsonDataExceptionMissingProperty7 = Util.missingProperty("us", "us", reader);
                Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty7, "missingProperty(\"us\", \"us\", reader)");
                throw jsonDataExceptionMissingProperty7;
            }
            switch (reader.selectName(this.options)) {
                case -1:
                    reader.skipName();
                    reader.skipValue();
                    strFromJson7 = str2;
                    boolFromJson = bool;
                    mapFromJson = map;
                    strFromJson6 = str3;
                    strFromJson3 = str4;
                    listFromJson = list;
                    str = str5;
                    numFromJson = num;
                    break;
                case 0:
                    strFromJson = this.stringAdapter.fromJson(reader);
                    if (strFromJson == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull = Util.unexpectedNull("itemName", "item_name", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull, "unexpectedNull(\"itemName…     \"item_name\", reader)");
                        throw jsonDataExceptionUnexpectedNull;
                    }
                    strFromJson7 = str2;
                    boolFromJson = bool;
                    mapFromJson = map;
                    strFromJson6 = str3;
                    strFromJson3 = str4;
                    listFromJson = list;
                    str = str5;
                    numFromJson = num;
                    break;
                case 1:
                    strFromJson2 = this.stringAdapter.fromJson(reader);
                    if (strFromJson2 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull2 = Util.unexpectedNull("itemId", "item_id", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull2, "unexpectedNull(\"itemId\",…       \"item_id\", reader)");
                        throw jsonDataExceptionUnexpectedNull2;
                    }
                    strFromJson7 = str2;
                    boolFromJson = bool;
                    mapFromJson = map;
                    strFromJson6 = str3;
                    strFromJson3 = str4;
                    listFromJson = list;
                    str = str5;
                    numFromJson = num;
                    break;
                case 2:
                    strFromJson3 = this.nullableStringAdapter.fromJson(reader);
                    strFromJson7 = str2;
                    boolFromJson = bool;
                    mapFromJson = map;
                    strFromJson6 = str3;
                    listFromJson = list;
                    str = str5;
                    numFromJson = num;
                    break;
                case 3:
                    strFromJson4 = this.stringAdapter.fromJson(reader);
                    if (strFromJson4 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull3 = Util.unexpectedNull("c", "c", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull3, "unexpectedNull(\"c\", \"c\", reader)");
                        throw jsonDataExceptionUnexpectedNull3;
                    }
                    strFromJson7 = str2;
                    boolFromJson = bool;
                    mapFromJson = map;
                    strFromJson6 = str3;
                    strFromJson3 = str4;
                    listFromJson = list;
                    str = str5;
                    numFromJson = num;
                    break;
                case 4:
                    strFromJson5 = this.stringAdapter.fromJson(reader);
                    if (strFromJson5 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull4 = Util.unexpectedNull("i", "i", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull4, "unexpectedNull(\"i\", \"i\", reader)");
                        throw jsonDataExceptionUnexpectedNull4;
                    }
                    strFromJson7 = str2;
                    boolFromJson = bool;
                    mapFromJson = map;
                    strFromJson6 = str3;
                    strFromJson3 = str4;
                    listFromJson = list;
                    str = str5;
                    numFromJson = num;
                    break;
                case 5:
                    numFromJson = this.intAdapter.fromJson(reader);
                    if (numFromJson == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull5 = Util.unexpectedNull("s", "s", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull5, "unexpectedNull(\"s\", \"s\", reader)");
                        throw jsonDataExceptionUnexpectedNull5;
                    }
                    strFromJson7 = str2;
                    boolFromJson = bool;
                    mapFromJson = map;
                    strFromJson6 = str3;
                    strFromJson3 = str4;
                    listFromJson = list;
                    str = str5;
                    break;
                    break;
                case 6:
                    String strFromJson8 = this.stringAdapter.fromJson(reader);
                    if (strFromJson8 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull6 = Util.unexpectedNull(Constants.KEY, Constants.KEY, reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull6, "unexpectedNull(\"key\", \"key\", reader)");
                        throw jsonDataExceptionUnexpectedNull6;
                    }
                    str = strFromJson8;
                    strFromJson7 = str2;
                    boolFromJson = bool;
                    mapFromJson = map;
                    strFromJson6 = str3;
                    strFromJson3 = str4;
                    listFromJson = list;
                    numFromJson = num;
                    break;
                    break;
                case 7:
                    strFromJson6 = this.nullableStringAdapter.fromJson(reader);
                    strFromJson7 = str2;
                    boolFromJson = bool;
                    mapFromJson = map;
                    strFromJson3 = str4;
                    listFromJson = list;
                    str = str5;
                    numFromJson = num;
                    break;
                case 8:
                    listFromJson = this.listOfNullableStringAdapter.fromJson(reader);
                    if (listFromJson == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull7 = Util.unexpectedNull("us", "us", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull7, "unexpectedNull(\"us\",\n            \"us\", reader)");
                        throw jsonDataExceptionUnexpectedNull7;
                    }
                    strFromJson7 = str2;
                    boolFromJson = bool;
                    mapFromJson = map;
                    strFromJson6 = str3;
                    strFromJson3 = str4;
                    str = str5;
                    numFromJson = num;
                    break;
                    break;
                case 9:
                    mapFromJson = this.nullableMapOfStringStringAdapter.fromJson(reader);
                    strFromJson7 = str2;
                    boolFromJson = bool;
                    strFromJson6 = str3;
                    strFromJson3 = str4;
                    listFromJson = list;
                    str = str5;
                    numFromJson = num;
                    break;
                case 10:
                    boolFromJson = this.nullableBooleanAdapter.fromJson(reader);
                    strFromJson7 = str2;
                    mapFromJson = map;
                    strFromJson6 = str3;
                    strFromJson3 = str4;
                    listFromJson = list;
                    str = str5;
                    numFromJson = num;
                    break;
                case 11:
                    strFromJson7 = this.nullableStringAdapter.fromJson(reader);
                    boolFromJson = bool;
                    mapFromJson = map;
                    strFromJson6 = str3;
                    strFromJson3 = str4;
                    listFromJson = list;
                    str = str5;
                    numFromJson = num;
                    break;
                case 12:
                    lFromJson = this.nullableLongAdapter.fromJson(reader);
                    strFromJson7 = str2;
                    boolFromJson = bool;
                    mapFromJson = map;
                    strFromJson6 = str3;
                    strFromJson3 = str4;
                    listFromJson = list;
                    str = str5;
                    numFromJson = num;
                    break;
                default:
                    strFromJson7 = str2;
                    boolFromJson = bool;
                    mapFromJson = map;
                    strFromJson6 = str3;
                    strFromJson3 = str4;
                    listFromJson = list;
                    str = str5;
                    numFromJson = num;
                    break;
            }
        }
    }

    @Override // com.squareup.moshi.JsonAdapter
    public void toJson(@NotNull JsonWriter writer, @Nullable GenericResultClickRequestBody value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.beginObject();
        writer.name("item_name");
        this.stringAdapter.toJson(writer, value_.getItemName());
        writer.name("item_id");
        this.stringAdapter.toJson(writer, value_.getItemId());
        writer.name("variation_id");
        this.nullableStringAdapter.toJson(writer, value_.getVariationId());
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
        return i.g(51, "GeneratedJsonAdapter(GenericResultClickRequestBody)", "StringBuilder(capacity).…builderAction).toString()");
    }
}
