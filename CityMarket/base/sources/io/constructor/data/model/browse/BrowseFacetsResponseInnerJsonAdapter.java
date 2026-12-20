package io.constructor.data.model.browse;

import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.JsonDataException;
import com.squareup.moshi.JsonReader;
import com.squareup.moshi.JsonWriter;
import com.squareup.moshi.Moshi;
import com.squareup.moshi.Types;
import com.squareup.moshi.internal.Util;
import io.constructor.data.model.common.FilterFacet;
import java.lang.reflect.ParameterizedType;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.EmptySet;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.i;

/* JADX INFO: compiled from: BrowseFacetsResponseInnerJsonAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u001a\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lio/constructor/data/model/browse/BrowseFacetsResponseInnerJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lio/constructor/data/model/browse/BrowseFacetsResponseInner;", "moshi", "Lcom/squareup/moshi/Moshi;", "(Lcom/squareup/moshi/Moshi;)V", "intAdapter", "", "nullableListOfFilterFacetAdapter", "", "Lio/constructor/data/model/common/FilterFacet;", "options", "Lcom/squareup/moshi/JsonReader$Options;", "fromJson", "reader", "Lcom/squareup/moshi/JsonReader;", "toJson", "", "writer", "Lcom/squareup/moshi/JsonWriter;", "value_", "toString", "", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class BrowseFacetsResponseInnerJsonAdapter extends JsonAdapter<BrowseFacetsResponseInner> {

    @NotNull
    private final JsonAdapter<Integer> intAdapter;

    @NotNull
    private final JsonAdapter<List<FilterFacet>> nullableListOfFilterFacetAdapter;

    @NotNull
    private final JsonReader.Options options;

    public BrowseFacetsResponseInnerJsonAdapter(@NotNull Moshi moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        JsonReader.Options optionsOf = JsonReader.Options.of("facets", "total_num_results");
        Intrinsics.checkNotNullExpressionValue(optionsOf, "of(\"facets\", \"total_num_results\")");
        this.options = optionsOf;
        ParameterizedType parameterizedTypeNewParameterizedType = Types.newParameterizedType(List.class, FilterFacet.class);
        EmptySet emptySet = EmptySet.f31178a;
        JsonAdapter<List<FilterFacet>> jsonAdapterAdapter = moshi.adapter(parameterizedTypeNewParameterizedType, emptySet, "facets");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "moshi.adapter(Types.newP…    emptySet(), \"facets\")");
        this.nullableListOfFilterFacetAdapter = jsonAdapterAdapter;
        JsonAdapter<Integer> jsonAdapterAdapter2 = moshi.adapter(Integer.TYPE, emptySet, "resultCount");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter2, "moshi.adapter(Int::class…t(),\n      \"resultCount\")");
        this.intAdapter = jsonAdapterAdapter2;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.moshi.JsonAdapter
    @NotNull
    public BrowseFacetsResponseInner fromJson(@NotNull JsonReader reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.beginObject();
        List<FilterFacet> listFromJson = null;
        Integer numFromJson = null;
        while (reader.hasNext()) {
            int iSelectName = reader.selectName(this.options);
            if (iSelectName == -1) {
                reader.skipName();
                reader.skipValue();
            } else if (iSelectName == 0) {
                listFromJson = this.nullableListOfFilterFacetAdapter.fromJson(reader);
            } else if (iSelectName == 1 && (numFromJson = this.intAdapter.fromJson(reader)) == null) {
                JsonDataException jsonDataExceptionUnexpectedNull = Util.unexpectedNull("resultCount", "total_num_results", reader);
                Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull, "unexpectedNull(\"resultCo…tal_num_results\", reader)");
                throw jsonDataExceptionUnexpectedNull;
            }
        }
        reader.endObject();
        if (numFromJson != null) {
            return new BrowseFacetsResponseInner(listFromJson, numFromJson.intValue());
        }
        JsonDataException jsonDataExceptionMissingProperty = Util.missingProperty("resultCount", "total_num_results", reader);
        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty, "missingProperty(\"resultC…lts\",\n            reader)");
        throw jsonDataExceptionMissingProperty;
    }

    @Override // com.squareup.moshi.JsonAdapter
    public void toJson(@NotNull JsonWriter writer, @Nullable BrowseFacetsResponseInner value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.beginObject();
        writer.name("facets");
        this.nullableListOfFilterFacetAdapter.toJson(writer, value_.getFacets());
        writer.name("total_num_results");
        this.intAdapter.toJson(writer, Integer.valueOf(value_.getResultCount()));
        writer.endObject();
    }

    @NotNull
    public String toString() {
        return i.g(47, "GeneratedJsonAdapter(BrowseFacetsResponseInner)", "StringBuilder(capacity).…builderAction).toString()");
    }
}
