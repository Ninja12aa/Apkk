package io.constructor.data.model.autocomplete;

import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.JsonReader;
import com.squareup.moshi.JsonWriter;
import com.squareup.moshi.Moshi;
import com.squareup.moshi.Types;
import io.constructor.data.model.common.Result;
import java.lang.reflect.ParameterizedType;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.EmptySet;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.i;

/* JADX INFO: compiled from: AutocompleteResponseJsonAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u001a\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\u001a\u001a\u00020\bH\u0016R\"\u0010\u0006\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00070\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\n\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0018\u00010\u00070\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\r\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\u00070\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lio/constructor/data/model/autocomplete/AutocompleteResponseJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lio/constructor/data/model/autocomplete/AutocompleteResponse;", "moshi", "Lcom/squareup/moshi/Moshi;", "(Lcom/squareup/moshi/Moshi;)V", "nullableMapOfStringIntAdapter", "", "", "", "nullableMapOfStringListOfResultAdapter", "", "Lio/constructor/data/model/common/Result;", "nullableMapOfStringNullableAnyAdapter", "", "nullableStringAdapter", "options", "Lcom/squareup/moshi/JsonReader$Options;", "fromJson", "reader", "Lcom/squareup/moshi/JsonReader;", "toJson", "", "writer", "Lcom/squareup/moshi/JsonWriter;", "value_", "toString", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AutocompleteResponseJsonAdapter extends JsonAdapter<AutocompleteResponse> {

    @NotNull
    private final JsonAdapter<Map<String, Integer>> nullableMapOfStringIntAdapter;

    @NotNull
    private final JsonAdapter<Map<String, List<Result>>> nullableMapOfStringListOfResultAdapter;

    @NotNull
    private final JsonAdapter<Map<String, Object>> nullableMapOfStringNullableAnyAdapter;

    @NotNull
    private final JsonAdapter<String> nullableStringAdapter;

    @NotNull
    private final JsonReader.Options options;

    public AutocompleteResponseJsonAdapter(@NotNull Moshi moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        JsonReader.Options optionsOf = JsonReader.Options.of("sections", "result_id", "request", "total_num_results_per_section", "rawData");
        Intrinsics.checkNotNullExpressionValue(optionsOf, "of(\"sections\", \"result_i…_per_section\", \"rawData\")");
        this.options = optionsOf;
        ParameterizedType parameterizedTypeNewParameterizedType = Types.newParameterizedType(Map.class, String.class, Types.newParameterizedType(List.class, Result.class));
        EmptySet emptySet = EmptySet.f31178a;
        JsonAdapter<Map<String, List<Result>>> jsonAdapterAdapter = moshi.adapter(parameterizedTypeNewParameterizedType, emptySet, "sections");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "moshi.adapter(Types.newP…, emptySet(), \"sections\")");
        this.nullableMapOfStringListOfResultAdapter = jsonAdapterAdapter;
        JsonAdapter<String> jsonAdapterAdapter2 = moshi.adapter(String.class, emptySet, "resultId");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter2, "moshi.adapter(String::cl…  emptySet(), \"resultId\")");
        this.nullableStringAdapter = jsonAdapterAdapter2;
        JsonAdapter<Map<String, Object>> jsonAdapterAdapter3 = moshi.adapter(Types.newParameterizedType(Map.class, String.class, Object.class), emptySet, "request");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter3, "moshi.adapter(Types.newP…), emptySet(), \"request\")");
        this.nullableMapOfStringNullableAnyAdapter = jsonAdapterAdapter3;
        JsonAdapter<Map<String, Integer>> jsonAdapterAdapter4 = moshi.adapter(Types.newParameterizedType(Map.class, String.class, Integer.class), emptySet, "totalNumResultsPerSection");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter4, "moshi.adapter(Types.newP…talNumResultsPerSection\")");
        this.nullableMapOfStringIntAdapter = jsonAdapterAdapter4;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.moshi.JsonAdapter
    @NotNull
    public AutocompleteResponse fromJson(@NotNull JsonReader reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.beginObject();
        Map<String, List<Result>> mapFromJson = null;
        String strFromJson = null;
        Map<String, Object> mapFromJson2 = null;
        Map<String, Integer> mapFromJson3 = null;
        String strFromJson2 = null;
        while (reader.hasNext()) {
            int iSelectName = reader.selectName(this.options);
            if (iSelectName == -1) {
                reader.skipName();
                reader.skipValue();
            } else if (iSelectName == 0) {
                mapFromJson = this.nullableMapOfStringListOfResultAdapter.fromJson(reader);
            } else if (iSelectName == 1) {
                strFromJson = this.nullableStringAdapter.fromJson(reader);
            } else if (iSelectName == 2) {
                mapFromJson2 = this.nullableMapOfStringNullableAnyAdapter.fromJson(reader);
            } else if (iSelectName == 3) {
                mapFromJson3 = this.nullableMapOfStringIntAdapter.fromJson(reader);
            } else if (iSelectName == 4) {
                strFromJson2 = this.nullableStringAdapter.fromJson(reader);
            }
        }
        reader.endObject();
        return new AutocompleteResponse(mapFromJson, strFromJson, mapFromJson2, mapFromJson3, strFromJson2);
    }

    @Override // com.squareup.moshi.JsonAdapter
    public void toJson(@NotNull JsonWriter writer, @Nullable AutocompleteResponse value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.beginObject();
        writer.name("sections");
        this.nullableMapOfStringListOfResultAdapter.toJson(writer, value_.getSections());
        writer.name("result_id");
        this.nullableStringAdapter.toJson(writer, value_.getResultId());
        writer.name("request");
        this.nullableMapOfStringNullableAnyAdapter.toJson(writer, value_.getRequest());
        writer.name("total_num_results_per_section");
        this.nullableMapOfStringIntAdapter.toJson(writer, value_.getTotalNumResultsPerSection());
        writer.name("rawData");
        this.nullableStringAdapter.toJson(writer, value_.getRawData());
        writer.endObject();
    }

    @NotNull
    public String toString() {
        return i.g(42, "GeneratedJsonAdapter(AutocompleteResponse)", "StringBuilder(capacity).…builderAction).toString()");
    }
}
