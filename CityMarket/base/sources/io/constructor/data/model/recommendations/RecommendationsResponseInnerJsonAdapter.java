package io.constructor.data.model.recommendations;

import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.JsonDataException;
import com.squareup.moshi.JsonReader;
import com.squareup.moshi.JsonWriter;
import com.squareup.moshi.Moshi;
import com.squareup.moshi.Types;
import com.squareup.moshi.internal.Util;
import io.constructor.data.model.common.Result;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.EmptySet;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.i;

/* JADX INFO: compiled from: RecommendationsResponseInnerJsonAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u001a\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lio/constructor/data/model/recommendations/RecommendationsResponseInnerJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lio/constructor/data/model/recommendations/RecommendationsResponseInner;", "moshi", "Lcom/squareup/moshi/Moshi;", "(Lcom/squareup/moshi/Moshi;)V", "intAdapter", "", "nullableListOfResultAdapter", "", "Lio/constructor/data/model/common/Result;", "nullablePodAdapter", "Lio/constructor/data/model/recommendations/Pod;", "options", "Lcom/squareup/moshi/JsonReader$Options;", "fromJson", "reader", "Lcom/squareup/moshi/JsonReader;", "toJson", "", "writer", "Lcom/squareup/moshi/JsonWriter;", "value_", "toString", "", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RecommendationsResponseInnerJsonAdapter extends JsonAdapter<RecommendationsResponseInner> {

    @NotNull
    private final JsonAdapter<Integer> intAdapter;

    @NotNull
    private final JsonAdapter<List<Result>> nullableListOfResultAdapter;

    @NotNull
    private final JsonAdapter<Pod> nullablePodAdapter;

    @NotNull
    private final JsonReader.Options options;

    public RecommendationsResponseInnerJsonAdapter(@NotNull Moshi moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        JsonReader.Options optionsOf = JsonReader.Options.of("pod", "results", "total_num_results");
        Intrinsics.checkNotNullExpressionValue(optionsOf, "of(\"pod\", \"results\",\n      \"total_num_results\")");
        this.options = optionsOf;
        EmptySet emptySet = EmptySet.f31178a;
        JsonAdapter<Pod> jsonAdapterAdapter = moshi.adapter(Pod.class, emptySet, "pod");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "moshi.adapter(Pod::class… emptySet(),\n      \"pod\")");
        this.nullablePodAdapter = jsonAdapterAdapter;
        JsonAdapter<List<Result>> jsonAdapterAdapter2 = moshi.adapter(Types.newParameterizedType(List.class, Result.class), emptySet, "results");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter2, "moshi.adapter(Types.newP…tySet(),\n      \"results\")");
        this.nullableListOfResultAdapter = jsonAdapterAdapter2;
        JsonAdapter<Integer> jsonAdapterAdapter3 = moshi.adapter(Integer.TYPE, emptySet, "resultCount");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter3, "moshi.adapter(Int::class…t(),\n      \"resultCount\")");
        this.intAdapter = jsonAdapterAdapter3;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.moshi.JsonAdapter
    @NotNull
    public RecommendationsResponseInner fromJson(@NotNull JsonReader reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.beginObject();
        Pod podFromJson = null;
        List<Result> listFromJson = null;
        Integer numFromJson = null;
        while (reader.hasNext()) {
            int iSelectName = reader.selectName(this.options);
            if (iSelectName == -1) {
                reader.skipName();
                reader.skipValue();
            } else if (iSelectName == 0) {
                podFromJson = this.nullablePodAdapter.fromJson(reader);
            } else if (iSelectName == 1) {
                listFromJson = this.nullableListOfResultAdapter.fromJson(reader);
            } else if (iSelectName == 2 && (numFromJson = this.intAdapter.fromJson(reader)) == null) {
                JsonDataException jsonDataExceptionUnexpectedNull = Util.unexpectedNull("resultCount", "total_num_results", reader);
                Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull, "unexpectedNull(\"resultCo…tal_num_results\", reader)");
                throw jsonDataExceptionUnexpectedNull;
            }
        }
        reader.endObject();
        if (numFromJson != null) {
            return new RecommendationsResponseInner(podFromJson, listFromJson, numFromJson.intValue());
        }
        JsonDataException jsonDataExceptionMissingProperty = Util.missingProperty("resultCount", "total_num_results", reader);
        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty, "missingProperty(\"resultC…lts\",\n            reader)");
        throw jsonDataExceptionMissingProperty;
    }

    @Override // com.squareup.moshi.JsonAdapter
    public void toJson(@NotNull JsonWriter writer, @Nullable RecommendationsResponseInner value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.beginObject();
        writer.name("pod");
        this.nullablePodAdapter.toJson(writer, value_.getPod());
        writer.name("results");
        this.nullableListOfResultAdapter.toJson(writer, value_.getResults());
        writer.name("total_num_results");
        this.intAdapter.toJson(writer, Integer.valueOf(value_.getResultCount()));
        writer.endObject();
    }

    @NotNull
    public String toString() {
        return i.g(50, "GeneratedJsonAdapter(RecommendationsResponseInner)", "StringBuilder(capacity).…builderAction).toString()");
    }
}
