package io.constructor.data.model.common;

import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.JsonReader;
import com.squareup.moshi.JsonWriter;
import com.squareup.moshi.Moshi;
import com.squareup.moshi.Types;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.EmptySet;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.i;

/* JADX INFO: compiled from: ResultDataJsonAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u001a\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\u001a\u001a\u00020\rH\u0016R\u001c\u0010\u0006\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00070\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00070\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u000b\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\f0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lio/constructor/data/model/common/ResultDataJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lio/constructor/data/model/common/ResultData;", "moshi", "Lcom/squareup/moshi/Moshi;", "(Lcom/squareup/moshi/Moshi;)V", "nullableListOfResultFacetAdapter", "", "Lio/constructor/data/model/common/ResultFacet;", "nullableListOfResultGroupAdapter", "Lio/constructor/data/model/common/ResultGroup;", "nullableMapOfStringNullableAnyAdapter", "", "", "", "nullableStringAdapter", "options", "Lcom/squareup/moshi/JsonReader$Options;", "fromJson", "reader", "Lcom/squareup/moshi/JsonReader;", "toJson", "", "writer", "Lcom/squareup/moshi/JsonWriter;", "value_", "toString", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ResultDataJsonAdapter extends JsonAdapter<ResultData> {

    @NotNull
    private final JsonAdapter<List<ResultFacet>> nullableListOfResultFacetAdapter;

    @NotNull
    private final JsonAdapter<List<ResultGroup>> nullableListOfResultGroupAdapter;

    @NotNull
    private final JsonAdapter<Map<String, Object>> nullableMapOfStringNullableAnyAdapter;

    @NotNull
    private final JsonAdapter<String> nullableStringAdapter;

    @NotNull
    private final JsonReader.Options options;

    public ResultDataJsonAdapter(@NotNull Moshi moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        JsonReader.Options optionsOf = JsonReader.Options.of("description", "id", "url", "image_url", "groups", "facets", "metadata");
        Intrinsics.checkNotNullExpressionValue(optionsOf, "of(\"description\", \"id\", …s\", \"facets\", \"metadata\")");
        this.options = optionsOf;
        EmptySet emptySet = EmptySet.f31178a;
        JsonAdapter<String> jsonAdapterAdapter = moshi.adapter(String.class, emptySet, "description");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "moshi.adapter(String::cl…mptySet(), \"description\")");
        this.nullableStringAdapter = jsonAdapterAdapter;
        JsonAdapter<List<ResultGroup>> jsonAdapterAdapter2 = moshi.adapter(Types.newParameterizedType(List.class, ResultGroup.class), emptySet, "groups");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter2, "moshi.adapter(Types.newP…    emptySet(), \"groups\")");
        this.nullableListOfResultGroupAdapter = jsonAdapterAdapter2;
        JsonAdapter<List<ResultFacet>> jsonAdapterAdapter3 = moshi.adapter(Types.newParameterizedType(List.class, ResultFacet.class), emptySet, "facets");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter3, "moshi.adapter(Types.newP…    emptySet(), \"facets\")");
        this.nullableListOfResultFacetAdapter = jsonAdapterAdapter3;
        JsonAdapter<Map<String, Object>> jsonAdapterAdapter4 = moshi.adapter(Types.newParameterizedType(Map.class, String.class, Object.class), emptySet, "metadata");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter4, "moshi.adapter(Types.newP…, emptySet(), \"metadata\")");
        this.nullableMapOfStringNullableAnyAdapter = jsonAdapterAdapter4;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.moshi.JsonAdapter
    @NotNull
    public ResultData fromJson(@NotNull JsonReader reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.beginObject();
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        List<ResultGroup> listFromJson = null;
        List<ResultFacet> listFromJson2 = null;
        Map<String, Object> mapFromJson = null;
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
                    strFromJson2 = this.nullableStringAdapter.fromJson(reader);
                    break;
                case 2:
                    strFromJson3 = this.nullableStringAdapter.fromJson(reader);
                    break;
                case 3:
                    strFromJson4 = this.nullableStringAdapter.fromJson(reader);
                    break;
                case 4:
                    listFromJson = this.nullableListOfResultGroupAdapter.fromJson(reader);
                    break;
                case 5:
                    listFromJson2 = this.nullableListOfResultFacetAdapter.fromJson(reader);
                    break;
                case 6:
                    mapFromJson = this.nullableMapOfStringNullableAnyAdapter.fromJson(reader);
                    break;
            }
        }
        reader.endObject();
        return new ResultData(strFromJson, strFromJson2, strFromJson3, strFromJson4, listFromJson, listFromJson2, mapFromJson);
    }

    @Override // com.squareup.moshi.JsonAdapter
    public void toJson(@NotNull JsonWriter writer, @Nullable ResultData value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.beginObject();
        writer.name("description");
        this.nullableStringAdapter.toJson(writer, value_.getDescription());
        writer.name("id");
        this.nullableStringAdapter.toJson(writer, value_.getId());
        writer.name("url");
        this.nullableStringAdapter.toJson(writer, value_.getUrl());
        writer.name("image_url");
        this.nullableStringAdapter.toJson(writer, value_.getImageUrl());
        writer.name("groups");
        this.nullableListOfResultGroupAdapter.toJson(writer, value_.getGroups());
        writer.name("facets");
        this.nullableListOfResultFacetAdapter.toJson(writer, value_.getFacets());
        writer.name("metadata");
        this.nullableMapOfStringNullableAnyAdapter.toJson(writer, value_.getMetadata());
        writer.endObject();
    }

    @NotNull
    public String toString() {
        return i.g(32, "GeneratedJsonAdapter(ResultData)", "StringBuilder(capacity).…builderAction).toString()");
    }
}
