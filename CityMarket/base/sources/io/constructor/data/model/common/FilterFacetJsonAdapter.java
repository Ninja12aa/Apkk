package io.constructor.data.model.common;

import com.medallia.digital.mobilesdk.S0;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.JsonDataException;
import com.squareup.moshi.JsonReader;
import com.squareup.moshi.JsonWriter;
import com.squareup.moshi.Moshi;
import com.squareup.moshi.Types;
import com.squareup.moshi.internal.Util;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.EmptySet;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.i;

/* JADX INFO: compiled from: FilterFacetJsonAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u001a\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\u001e\u001a\u00020\u000fH\u0016R\u0016\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\r\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000e0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0011\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u000e0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lio/constructor/data/model/common/FilterFacetJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lio/constructor/data/model/common/FilterFacet;", "moshi", "Lcom/squareup/moshi/Moshi;", "(Lcom/squareup/moshi/Moshi;)V", "nullableBooleanAdapter", "", "nullableDoubleAdapter", "", "nullableListOfFilterFacetOptionAdapter", "", "Lio/constructor/data/model/common/FilterFacetOption;", "nullableMapOfStringAnyAdapter", "", "", "", "nullableMapOfStringNullableAnyAdapter", "nullableStringAdapter", "options", "Lcom/squareup/moshi/JsonReader$Options;", "stringAdapter", "fromJson", "reader", "Lcom/squareup/moshi/JsonReader;", "toJson", "", "writer", "Lcom/squareup/moshi/JsonWriter;", "value_", "toString", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class FilterFacetJsonAdapter extends JsonAdapter<FilterFacet> {

    @NotNull
    private final JsonAdapter<Boolean> nullableBooleanAdapter;

    @NotNull
    private final JsonAdapter<Double> nullableDoubleAdapter;

    @NotNull
    private final JsonAdapter<List<FilterFacetOption>> nullableListOfFilterFacetOptionAdapter;

    @NotNull
    private final JsonAdapter<Map<String, Object>> nullableMapOfStringAnyAdapter;

    @NotNull
    private final JsonAdapter<Map<String, Object>> nullableMapOfStringNullableAnyAdapter;

    @NotNull
    private final JsonAdapter<String> nullableStringAdapter;

    @NotNull
    private final JsonReader.Options options;

    @NotNull
    private final JsonAdapter<String> stringAdapter;

    public FilterFacetJsonAdapter(@NotNull Moshi moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        JsonReader.Options optionsOf = JsonReader.Options.of("display_name", Constants.NAME, "status", "min", "max", "options", S0.f24292a, "hidden", "data");
        Intrinsics.checkNotNullExpressionValue(optionsOf, "of(\"display_name\", \"name…\"type\", \"hidden\", \"data\")");
        this.options = optionsOf;
        EmptySet emptySet = EmptySet.f31178a;
        JsonAdapter<String> jsonAdapterAdapter = moshi.adapter(String.class, emptySet, "displayName");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "moshi.adapter(String::cl…mptySet(), \"displayName\")");
        this.nullableStringAdapter = jsonAdapterAdapter;
        JsonAdapter<String> jsonAdapterAdapter2 = moshi.adapter(String.class, emptySet, Constants.NAME);
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter2, "moshi.adapter(String::cl…emptySet(),\n      \"name\")");
        this.stringAdapter = jsonAdapterAdapter2;
        JsonAdapter<Map<String, Object>> jsonAdapterAdapter3 = moshi.adapter(Types.newParameterizedType(Map.class, String.class, Object.class), emptySet, "status");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter3, "moshi.adapter(Types.newP…a), emptySet(), \"status\")");
        this.nullableMapOfStringAnyAdapter = jsonAdapterAdapter3;
        JsonAdapter<Double> jsonAdapterAdapter4 = moshi.adapter(Double.class, emptySet, "min");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter4, "moshi.adapter(Double::cl…tType, emptySet(), \"min\")");
        this.nullableDoubleAdapter = jsonAdapterAdapter4;
        JsonAdapter<List<FilterFacetOption>> jsonAdapterAdapter5 = moshi.adapter(Types.newParameterizedType(List.class, FilterFacetOption.class), emptySet, "options");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter5, "moshi.adapter(Types.newP…   emptySet(), \"options\")");
        this.nullableListOfFilterFacetOptionAdapter = jsonAdapterAdapter5;
        JsonAdapter<Boolean> jsonAdapterAdapter6 = moshi.adapter(Boolean.class, emptySet, "hidden");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter6, "moshi.adapter(Boolean::c…pe, emptySet(), \"hidden\")");
        this.nullableBooleanAdapter = jsonAdapterAdapter6;
        JsonAdapter<Map<String, Object>> jsonAdapterAdapter7 = moshi.adapter(Types.newParameterizedType(Map.class, String.class, Object.class), emptySet, "data");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter7, "moshi.adapter(Types.newP…ava), emptySet(), \"data\")");
        this.nullableMapOfStringNullableAnyAdapter = jsonAdapterAdapter7;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.moshi.JsonAdapter
    @NotNull
    public FilterFacet fromJson(@NotNull JsonReader reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.beginObject();
        String strFromJson = null;
        String strFromJson2 = null;
        Map<String, Object> mapFromJson = null;
        Double dFromJson = null;
        Double dFromJson2 = null;
        List<FilterFacetOption> listFromJson = null;
        String strFromJson3 = null;
        Boolean boolFromJson = null;
        Map<String, Object> mapFromJson2 = null;
        while (reader.hasNext()) {
            switch (reader.selectName(this.options)) {
                case -1:
                    reader.skipName();
                    reader.skipValue();
                    break;
                case 0:
                    strFromJson = this.nullableStringAdapter.fromJson(reader);
                    break;
                case 1:
                    strFromJson2 = this.stringAdapter.fromJson(reader);
                    if (strFromJson2 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull = Util.unexpectedNull(Constants.NAME, Constants.NAME, reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull, "unexpectedNull(\"name\", \"name\",\n            reader)");
                        throw jsonDataExceptionUnexpectedNull;
                    }
                    break;
                    break;
                case 2:
                    mapFromJson = this.nullableMapOfStringAnyAdapter.fromJson(reader);
                    break;
                case 3:
                    dFromJson = this.nullableDoubleAdapter.fromJson(reader);
                    break;
                case 4:
                    dFromJson2 = this.nullableDoubleAdapter.fromJson(reader);
                    break;
                case 5:
                    listFromJson = this.nullableListOfFilterFacetOptionAdapter.fromJson(reader);
                    break;
                case 6:
                    strFromJson3 = this.nullableStringAdapter.fromJson(reader);
                    break;
                case 7:
                    boolFromJson = this.nullableBooleanAdapter.fromJson(reader);
                    break;
                case 8:
                    mapFromJson2 = this.nullableMapOfStringNullableAnyAdapter.fromJson(reader);
                    break;
            }
        }
        reader.endObject();
        if (strFromJson2 != null) {
            return new FilterFacet(strFromJson, strFromJson2, mapFromJson, dFromJson, dFromJson2, listFromJson, strFromJson3, boolFromJson, mapFromJson2);
        }
        JsonDataException jsonDataExceptionMissingProperty = Util.missingProperty(Constants.NAME, Constants.NAME, reader);
        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty, "missingProperty(\"name\", \"name\", reader)");
        throw jsonDataExceptionMissingProperty;
    }

    @Override // com.squareup.moshi.JsonAdapter
    public void toJson(@NotNull JsonWriter writer, @Nullable FilterFacet value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.beginObject();
        writer.name("display_name");
        this.nullableStringAdapter.toJson(writer, value_.getDisplayName());
        writer.name(Constants.NAME);
        this.stringAdapter.toJson(writer, value_.getName());
        writer.name("status");
        this.nullableMapOfStringAnyAdapter.toJson(writer, value_.getStatus());
        writer.name("min");
        this.nullableDoubleAdapter.toJson(writer, value_.getMin());
        writer.name("max");
        this.nullableDoubleAdapter.toJson(writer, value_.getMax());
        writer.name("options");
        this.nullableListOfFilterFacetOptionAdapter.toJson(writer, value_.getOptions());
        writer.name(S0.f24292a);
        this.nullableStringAdapter.toJson(writer, value_.getType());
        writer.name("hidden");
        this.nullableBooleanAdapter.toJson(writer, value_.getHidden());
        writer.name("data");
        this.nullableMapOfStringNullableAnyAdapter.toJson(writer, value_.getData());
        writer.endObject();
    }

    @NotNull
    public String toString() {
        return i.g(33, "GeneratedJsonAdapter(FilterFacet)", "StringBuilder(capacity).…builderAction).toString()");
    }
}
