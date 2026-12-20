package io.constructor.data.model.purchase;

import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.JsonDataException;
import com.squareup.moshi.JsonReader;
import com.squareup.moshi.JsonWriter;
import com.squareup.moshi.Moshi;
import com.squareup.moshi.Types;
import com.squareup.moshi.internal.Util;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.lang.reflect.ParameterizedType;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.EmptySet;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.i;

/* JADX INFO: compiled from: PurchaseRequestBodyJsonAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u001a\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010!\u001a\u00020\bH\u0016R\u001c\u0010\u0006\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00070\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00070\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0013\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u00140\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lio/constructor/data/model/purchase/PurchaseRequestBodyJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lio/constructor/data/model/purchase/PurchaseRequestBody;", "moshi", "Lcom/squareup/moshi/Moshi;", "(Lcom/squareup/moshi/Moshi;)V", "listOfNullableStringAdapter", "", "", "nullableBooleanAdapter", "", "nullableDoubleAdapter", "", "nullableIntAdapter", "", "nullableListOfPurchaseItemAdapter", "Lio/constructor/data/model/purchase/PurchaseItem;", "nullableLongAdapter", "", "nullableMapOfStringStringAdapter", "", "nullableStringAdapter", "options", "Lcom/squareup/moshi/JsonReader$Options;", "stringAdapter", "fromJson", "reader", "Lcom/squareup/moshi/JsonReader;", "toJson", "", "writer", "Lcom/squareup/moshi/JsonWriter;", "value_", "toString", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class PurchaseRequestBodyJsonAdapter extends JsonAdapter<PurchaseRequestBody> {

    @NotNull
    private final JsonAdapter<List<String>> listOfNullableStringAdapter;

    @NotNull
    private final JsonAdapter<Boolean> nullableBooleanAdapter;

    @NotNull
    private final JsonAdapter<Double> nullableDoubleAdapter;

    @NotNull
    private final JsonAdapter<Integer> nullableIntAdapter;

    @NotNull
    private final JsonAdapter<List<PurchaseItem>> nullableListOfPurchaseItemAdapter;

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

    public PurchaseRequestBodyJsonAdapter(@NotNull Moshi moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        JsonReader.Options optionsOf = JsonReader.Options.of("items", "order_id", "revenue", "c", "i", "s", "ui", "us", "analytics_tags", Constants.KEY, "beacon", "_dt");
        Intrinsics.checkNotNullExpressionValue(optionsOf, "of(\"items\", \"order_id\", …, \"key\", \"beacon\", \"_dt\")");
        this.options = optionsOf;
        ParameterizedType parameterizedTypeNewParameterizedType = Types.newParameterizedType(List.class, PurchaseItem.class);
        EmptySet emptySet = EmptySet.f31178a;
        JsonAdapter<List<PurchaseItem>> jsonAdapterAdapter = moshi.adapter(parameterizedTypeNewParameterizedType, emptySet, "items");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "moshi.adapter(Types.newP…     emptySet(), \"items\")");
        this.nullableListOfPurchaseItemAdapter = jsonAdapterAdapter;
        JsonAdapter<String> jsonAdapterAdapter2 = moshi.adapter(String.class, emptySet, "orderId");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter2, "moshi.adapter(String::cl…tySet(),\n      \"orderId\")");
        this.stringAdapter = jsonAdapterAdapter2;
        JsonAdapter<Double> jsonAdapterAdapter3 = moshi.adapter(Double.class, emptySet, "revenue");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter3, "moshi.adapter(Double::cl…e, emptySet(), \"revenue\")");
        this.nullableDoubleAdapter = jsonAdapterAdapter3;
        JsonAdapter<String> jsonAdapterAdapter4 = moshi.adapter(String.class, emptySet, "c");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter4, "moshi.adapter(String::cl…a,\n      emptySet(), \"c\")");
        this.nullableStringAdapter = jsonAdapterAdapter4;
        JsonAdapter<Integer> jsonAdapterAdapter5 = moshi.adapter(Integer.class, emptySet, "s");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter5, "moshi.adapter(Int::class…e,\n      emptySet(), \"s\")");
        this.nullableIntAdapter = jsonAdapterAdapter5;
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
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.moshi.JsonAdapter
    @NotNull
    public PurchaseRequestBody fromJson(@NotNull JsonReader reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.beginObject();
        List<PurchaseItem> listFromJson = null;
        String strFromJson = null;
        Double dFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        Integer numFromJson = null;
        String strFromJson4 = null;
        List<String> listFromJson2 = null;
        Map<String, String> mapFromJson = null;
        String strFromJson5 = null;
        Boolean boolFromJson = null;
        Long lFromJson = null;
        while (true) {
            Long l9 = lFromJson;
            Boolean bool = boolFromJson;
            if (!reader.hasNext()) {
                reader.endObject();
                if (strFromJson == null) {
                    JsonDataException jsonDataExceptionMissingProperty = Util.missingProperty("orderId", "order_id", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty, "missingProperty(\"orderId\", \"order_id\", reader)");
                    throw jsonDataExceptionMissingProperty;
                }
                if (listFromJson2 != null) {
                    return new PurchaseRequestBody(listFromJson, strFromJson, dFromJson, strFromJson2, strFromJson3, numFromJson, strFromJson4, listFromJson2, mapFromJson, strFromJson5, bool, l9);
                }
                JsonDataException jsonDataExceptionMissingProperty2 = Util.missingProperty("us", "us", reader);
                Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty2, "missingProperty(\"us\", \"us\", reader)");
                throw jsonDataExceptionMissingProperty2;
            }
            switch (reader.selectName(this.options)) {
                case -1:
                    reader.skipName();
                    reader.skipValue();
                    lFromJson = l9;
                    boolFromJson = bool;
                    break;
                case 0:
                    listFromJson = this.nullableListOfPurchaseItemAdapter.fromJson(reader);
                    lFromJson = l9;
                    boolFromJson = bool;
                    break;
                case 1:
                    strFromJson = this.stringAdapter.fromJson(reader);
                    if (strFromJson == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull = Util.unexpectedNull("orderId", "order_id", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull, "unexpectedNull(\"orderId\"…      \"order_id\", reader)");
                        throw jsonDataExceptionUnexpectedNull;
                    }
                    lFromJson = l9;
                    boolFromJson = bool;
                    break;
                case 2:
                    dFromJson = this.nullableDoubleAdapter.fromJson(reader);
                    lFromJson = l9;
                    boolFromJson = bool;
                    break;
                case 3:
                    strFromJson2 = this.nullableStringAdapter.fromJson(reader);
                    lFromJson = l9;
                    boolFromJson = bool;
                    break;
                case 4:
                    strFromJson3 = this.nullableStringAdapter.fromJson(reader);
                    lFromJson = l9;
                    boolFromJson = bool;
                    break;
                case 5:
                    numFromJson = this.nullableIntAdapter.fromJson(reader);
                    lFromJson = l9;
                    boolFromJson = bool;
                    break;
                case 6:
                    strFromJson4 = this.nullableStringAdapter.fromJson(reader);
                    lFromJson = l9;
                    boolFromJson = bool;
                    break;
                case 7:
                    listFromJson2 = this.listOfNullableStringAdapter.fromJson(reader);
                    if (listFromJson2 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull2 = Util.unexpectedNull("us", "us", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull2, "unexpectedNull(\"us\",\n            \"us\", reader)");
                        throw jsonDataExceptionUnexpectedNull2;
                    }
                    lFromJson = l9;
                    boolFromJson = bool;
                    break;
                case 8:
                    mapFromJson = this.nullableMapOfStringStringAdapter.fromJson(reader);
                    lFromJson = l9;
                    boolFromJson = bool;
                    break;
                case 9:
                    strFromJson5 = this.nullableStringAdapter.fromJson(reader);
                    lFromJson = l9;
                    boolFromJson = bool;
                    break;
                case 10:
                    boolFromJson = this.nullableBooleanAdapter.fromJson(reader);
                    lFromJson = l9;
                    break;
                case 11:
                    lFromJson = this.nullableLongAdapter.fromJson(reader);
                    boolFromJson = bool;
                    break;
                default:
                    lFromJson = l9;
                    boolFromJson = bool;
                    break;
            }
        }
    }

    @Override // com.squareup.moshi.JsonAdapter
    public void toJson(@NotNull JsonWriter writer, @Nullable PurchaseRequestBody value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.beginObject();
        writer.name("items");
        this.nullableListOfPurchaseItemAdapter.toJson(writer, value_.getItems());
        writer.name("order_id");
        this.stringAdapter.toJson(writer, value_.getOrderId());
        writer.name("revenue");
        this.nullableDoubleAdapter.toJson(writer, value_.getRevenue());
        writer.name("c");
        this.nullableStringAdapter.toJson(writer, value_.getC());
        writer.name("i");
        this.nullableStringAdapter.toJson(writer, value_.getI());
        writer.name("s");
        this.nullableIntAdapter.toJson(writer, value_.getS());
        writer.name("ui");
        this.nullableStringAdapter.toJson(writer, value_.getUi());
        writer.name("us");
        this.listOfNullableStringAdapter.toJson(writer, value_.getUs());
        writer.name("analytics_tags");
        this.nullableMapOfStringStringAdapter.toJson(writer, value_.getAnalyticsTags());
        writer.name(Constants.KEY);
        this.nullableStringAdapter.toJson(writer, value_.getKey());
        writer.name("beacon");
        this.nullableBooleanAdapter.toJson(writer, value_.getBeacon());
        writer.name("_dt");
        this.nullableLongAdapter.toJson(writer, value_.get_dt());
        writer.endObject();
    }

    @NotNull
    public String toString() {
        return i.g(41, "GeneratedJsonAdapter(PurchaseRequestBody)", "StringBuilder(capacity).…builderAction).toString()");
    }
}
