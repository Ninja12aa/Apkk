package io.constructor.data.model.common;

import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.JsonReader;
import com.squareup.moshi.JsonWriter;
import com.squareup.moshi.Moshi;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.EmptySet;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.i;

/* JADX INFO: compiled from: ResultSourcesJsonAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u001a\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016R\u0016\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lio/constructor/data/model/common/ResultSourcesJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lio/constructor/data/model/common/ResultSources;", "moshi", "Lcom/squareup/moshi/Moshi;", "(Lcom/squareup/moshi/Moshi;)V", "nullableResultSourcesDataAdapter", "Lio/constructor/data/model/common/ResultSourcesData;", "options", "Lcom/squareup/moshi/JsonReader$Options;", "fromJson", "reader", "Lcom/squareup/moshi/JsonReader;", "toJson", "", "writer", "Lcom/squareup/moshi/JsonWriter;", "value_", "toString", "", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ResultSourcesJsonAdapter extends JsonAdapter<ResultSources> {

    @NotNull
    private final JsonAdapter<ResultSourcesData> nullableResultSourcesDataAdapter;

    @NotNull
    private final JsonReader.Options options;

    public ResultSourcesJsonAdapter(@NotNull Moshi moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        JsonReader.Options optionsOf = JsonReader.Options.of("token_match", "embeddings_match");
        Intrinsics.checkNotNullExpressionValue(optionsOf, "of(\"token_match\", \"embeddings_match\")");
        this.options = optionsOf;
        JsonAdapter<ResultSourcesData> jsonAdapterAdapter = moshi.adapter(ResultSourcesData.class, EmptySet.f31178a, "tokenMatch");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "moshi.adapter(ResultSour…emptySet(), \"tokenMatch\")");
        this.nullableResultSourcesDataAdapter = jsonAdapterAdapter;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.moshi.JsonAdapter
    @NotNull
    public ResultSources fromJson(@NotNull JsonReader reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.beginObject();
        ResultSourcesData resultSourcesDataFromJson = null;
        ResultSourcesData resultSourcesDataFromJson2 = null;
        while (reader.hasNext()) {
            int iSelectName = reader.selectName(this.options);
            if (iSelectName == -1) {
                reader.skipName();
                reader.skipValue();
            } else if (iSelectName == 0) {
                resultSourcesDataFromJson = this.nullableResultSourcesDataAdapter.fromJson(reader);
            } else if (iSelectName == 1) {
                resultSourcesDataFromJson2 = this.nullableResultSourcesDataAdapter.fromJson(reader);
            }
        }
        reader.endObject();
        return new ResultSources(resultSourcesDataFromJson, resultSourcesDataFromJson2);
    }

    @Override // com.squareup.moshi.JsonAdapter
    public void toJson(@NotNull JsonWriter writer, @Nullable ResultSources value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.beginObject();
        writer.name("token_match");
        this.nullableResultSourcesDataAdapter.toJson(writer, value_.getTokenMatch());
        writer.name("embeddings_match");
        this.nullableResultSourcesDataAdapter.toJson(writer, value_.getEmbeddingsMatch());
        writer.endObject();
    }

    @NotNull
    public String toString() {
        return i.g(35, "GeneratedJsonAdapter(ResultSources)", "StringBuilder(capacity).…builderAction).toString()");
    }
}
