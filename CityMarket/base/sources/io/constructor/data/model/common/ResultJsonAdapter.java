package io.constructor.data.model.common;

import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.JsonDataException;
import com.squareup.moshi.JsonReader;
import com.squareup.moshi.JsonWriter;
import com.squareup.moshi.Moshi;
import com.squareup.moshi.Types;
import com.squareup.moshi.internal.Util;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.EmptySet;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.i;

/* JADX INFO: compiled from: ResultJsonAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u001a\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\u001f\u001a\u00020\rH\u0016R\u0016\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000b0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u000e\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000f0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lio/constructor/data/model/common/ResultJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lio/constructor/data/model/common/Result;", "moshi", "Lcom/squareup/moshi/Moshi;", "(Lcom/squareup/moshi/Moshi;)V", "nullableAnyAdapter", "", "nullableBooleanAdapter", "", "nullableListOfResultAdapter", "", "nullableListOfStringAdapter", "", "nullableMapOfStringAnyAdapter", "", "nullableRecommendationStrategyAdapter", "Lio/constructor/data/model/common/RecommendationStrategy;", "options", "Lcom/squareup/moshi/JsonReader$Options;", "resultDataAdapter", "Lio/constructor/data/model/common/ResultData;", "stringAdapter", "fromJson", "reader", "Lcom/squareup/moshi/JsonReader;", "toJson", "", "writer", "Lcom/squareup/moshi/JsonWriter;", "value_", "toString", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ResultJsonAdapter extends JsonAdapter<Result> {

    @NotNull
    private final JsonAdapter<Object> nullableAnyAdapter;

    @NotNull
    private final JsonAdapter<Boolean> nullableBooleanAdapter;

    @NotNull
    private final JsonAdapter<List<Result>> nullableListOfResultAdapter;

    @NotNull
    private final JsonAdapter<List<String>> nullableListOfStringAdapter;

    @NotNull
    private final JsonAdapter<Map<String, Object>> nullableMapOfStringAnyAdapter;

    @NotNull
    private final JsonAdapter<RecommendationStrategy> nullableRecommendationStrategyAdapter;

    @NotNull
    private final JsonReader.Options options;

    @NotNull
    private final JsonAdapter<ResultData> resultDataAdapter;

    @NotNull
    private final JsonAdapter<String> stringAdapter;

    public ResultJsonAdapter(@NotNull Moshi moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        JsonReader.Options optionsOf = JsonReader.Options.of("data", "matched_terms", "variations", "variations_map", "strategy", "value", "is_slotted", "labels");
        Intrinsics.checkNotNullExpressionValue(optionsOf, "of(\"data\", \"matched_term…, \"is_slotted\", \"labels\")");
        this.options = optionsOf;
        EmptySet emptySet = EmptySet.f31178a;
        JsonAdapter<ResultData> jsonAdapterAdapter = moshi.adapter(ResultData.class, emptySet, "data");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "moshi.adapter(ResultData…      emptySet(), \"data\")");
        this.resultDataAdapter = jsonAdapterAdapter;
        JsonAdapter<List<String>> jsonAdapterAdapter2 = moshi.adapter(Types.newParameterizedType(List.class, String.class), emptySet, "matchedTerms");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter2, "moshi.adapter(Types.newP…(),\n      \"matchedTerms\")");
        this.nullableListOfStringAdapter = jsonAdapterAdapter2;
        JsonAdapter<List<Result>> jsonAdapterAdapter3 = moshi.adapter(Types.newParameterizedType(List.class, Result.class), emptySet, "variations");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter3, "moshi.adapter(Types.newP…et(),\n      \"variations\")");
        this.nullableListOfResultAdapter = jsonAdapterAdapter3;
        JsonAdapter<Object> jsonAdapterAdapter4 = moshi.adapter(Object.class, emptySet, "variationsMap");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter4, "moshi.adapter(Any::class…),\n      \"variationsMap\")");
        this.nullableAnyAdapter = jsonAdapterAdapter4;
        JsonAdapter<RecommendationStrategy> jsonAdapterAdapter5 = moshi.adapter(RecommendationStrategy.class, emptySet, "strategy");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter5, "moshi.adapter(Recommenda…, emptySet(), \"strategy\")");
        this.nullableRecommendationStrategyAdapter = jsonAdapterAdapter5;
        JsonAdapter<String> jsonAdapterAdapter6 = moshi.adapter(String.class, emptySet, "value");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter6, "moshi.adapter(String::cl…mptySet(),\n      \"value\")");
        this.stringAdapter = jsonAdapterAdapter6;
        JsonAdapter<Boolean> jsonAdapterAdapter7 = moshi.adapter(Boolean.class, emptySet, "isSlotted");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter7, "moshi.adapter(Boolean::c… emptySet(), \"isSlotted\")");
        this.nullableBooleanAdapter = jsonAdapterAdapter7;
        JsonAdapter<Map<String, Object>> jsonAdapterAdapter8 = moshi.adapter(Types.newParameterizedType(Map.class, String.class, Object.class), emptySet, "labels");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter8, "moshi.adapter(Types.newP…a), emptySet(), \"labels\")");
        this.nullableMapOfStringAnyAdapter = jsonAdapterAdapter8;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.moshi.JsonAdapter
    @NotNull
    public Result fromJson(@NotNull JsonReader reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.beginObject();
        ResultData resultDataFromJson = null;
        List<String> listFromJson = null;
        List<Result> listFromJson2 = null;
        Object objFromJson = null;
        RecommendationStrategy recommendationStrategyFromJson = null;
        String strFromJson = null;
        Boolean boolFromJson = null;
        Map<String, Object> mapFromJson = null;
        while (reader.hasNext()) {
            switch (reader.selectName(this.options)) {
                case -1:
                    reader.skipName();
                    reader.skipValue();
                    break;
                case 0:
                    resultDataFromJson = this.resultDataAdapter.fromJson(reader);
                    if (resultDataFromJson == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull = Util.unexpectedNull("data_", "data", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull, "unexpectedNull(\"data_\",\n…          \"data\", reader)");
                        throw jsonDataExceptionUnexpectedNull;
                    }
                    break;
                    break;
                case 1:
                    listFromJson = this.nullableListOfStringAdapter.fromJson(reader);
                    break;
                case 2:
                    listFromJson2 = this.nullableListOfResultAdapter.fromJson(reader);
                    break;
                case 3:
                    objFromJson = this.nullableAnyAdapter.fromJson(reader);
                    break;
                case 4:
                    recommendationStrategyFromJson = this.nullableRecommendationStrategyAdapter.fromJson(reader);
                    break;
                case 5:
                    strFromJson = this.stringAdapter.fromJson(reader);
                    if (strFromJson == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull2 = Util.unexpectedNull("value__", "value", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull2, "unexpectedNull(\"value__\"…         \"value\", reader)");
                        throw jsonDataExceptionUnexpectedNull2;
                    }
                    break;
                    break;
                case 6:
                    boolFromJson = this.nullableBooleanAdapter.fromJson(reader);
                    break;
                case 7:
                    mapFromJson = this.nullableMapOfStringAnyAdapter.fromJson(reader);
                    break;
            }
        }
        reader.endObject();
        if (resultDataFromJson == null) {
            JsonDataException jsonDataExceptionMissingProperty = Util.missingProperty("data_", "data", reader);
            Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty, "missingProperty(\"data_\", \"data\", reader)");
            throw jsonDataExceptionMissingProperty;
        }
        if (strFromJson != null) {
            return new Result(resultDataFromJson, listFromJson, listFromJson2, objFromJson, recommendationStrategyFromJson, strFromJson, boolFromJson, mapFromJson);
        }
        JsonDataException jsonDataExceptionMissingProperty2 = Util.missingProperty("value__", "value", reader);
        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty2, "missingProperty(\"value__\", \"value\", reader)");
        throw jsonDataExceptionMissingProperty2;
    }

    @Override // com.squareup.moshi.JsonAdapter
    public void toJson(@NotNull JsonWriter writer, @Nullable Result value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.beginObject();
        writer.name("data");
        this.resultDataAdapter.toJson(writer, value_.getData());
        writer.name("matched_terms");
        this.nullableListOfStringAdapter.toJson(writer, value_.getMatchedTerms());
        writer.name("variations");
        this.nullableListOfResultAdapter.toJson(writer, value_.getVariations());
        writer.name("variations_map");
        this.nullableAnyAdapter.toJson(writer, value_.getVariationsMap());
        writer.name("strategy");
        this.nullableRecommendationStrategyAdapter.toJson(writer, value_.getStrategy());
        writer.name("value");
        this.stringAdapter.toJson(writer, value_.getValue());
        writer.name("is_slotted");
        this.nullableBooleanAdapter.toJson(writer, value_.isSlotted());
        writer.name("labels");
        this.nullableMapOfStringAnyAdapter.toJson(writer, value_.getLabels());
        writer.endObject();
    }

    @NotNull
    public String toString() {
        return i.g(28, "GeneratedJsonAdapter(Result)", "StringBuilder(capacity).…builderAction).toString()");
    }
}
