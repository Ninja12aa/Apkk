package io.constructor.data.model.browse;

import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.JsonDataException;
import com.squareup.moshi.JsonReader;
import com.squareup.moshi.JsonWriter;
import com.squareup.moshi.Moshi;
import com.squareup.moshi.Types;
import com.squareup.moshi.internal.Util;
import io.constructor.data.model.common.FilterFacet;
import io.constructor.data.model.common.FilterGroup;
import io.constructor.data.model.common.FilterSortOption;
import io.constructor.data.model.common.RefinedContent;
import io.constructor.data.model.common.Result;
import io.constructor.data.model.common.ResultSources;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.EmptySet;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.i;

/* JADX INFO: compiled from: BrowseResponseInnerJsonAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u001a\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010#\u001a\u00020$H\u0016R\u0016\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\r0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0011\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\r0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0013\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\r0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0015\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\r0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lio/constructor/data/model/browse/BrowseResponseInnerJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lio/constructor/data/model/browse/BrowseResponseInner;", "moshi", "Lcom/squareup/moshi/Moshi;", "(Lcom/squareup/moshi/Moshi;)V", "constructorRef", "Ljava/lang/reflect/Constructor;", "intAdapter", "", "nullableCollectionAdapter", "Lio/constructor/data/model/browse/Collection;", "nullableListOfFilterFacetAdapter", "", "Lio/constructor/data/model/common/FilterFacet;", "nullableListOfFilterGroupAdapter", "Lio/constructor/data/model/common/FilterGroup;", "nullableListOfFilterSortOptionAdapter", "Lio/constructor/data/model/common/FilterSortOption;", "nullableListOfRefinedContentAdapter", "Lio/constructor/data/model/common/RefinedContent;", "nullableListOfResultAdapter", "Lio/constructor/data/model/common/Result;", "nullableResultSourcesAdapter", "Lio/constructor/data/model/common/ResultSources;", "options", "Lcom/squareup/moshi/JsonReader$Options;", "fromJson", "reader", "Lcom/squareup/moshi/JsonReader;", "toJson", "", "writer", "Lcom/squareup/moshi/JsonWriter;", "value_", "toString", "", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class BrowseResponseInnerJsonAdapter extends JsonAdapter<BrowseResponseInner> {

    @Nullable
    private volatile Constructor<BrowseResponseInner> constructorRef;

    @NotNull
    private final JsonAdapter<Integer> intAdapter;

    @NotNull
    private final JsonAdapter<Collection> nullableCollectionAdapter;

    @NotNull
    private final JsonAdapter<List<FilterFacet>> nullableListOfFilterFacetAdapter;

    @NotNull
    private final JsonAdapter<List<FilterGroup>> nullableListOfFilterGroupAdapter;

    @NotNull
    private final JsonAdapter<List<FilterSortOption>> nullableListOfFilterSortOptionAdapter;

    @NotNull
    private final JsonAdapter<List<RefinedContent>> nullableListOfRefinedContentAdapter;

    @NotNull
    private final JsonAdapter<List<Result>> nullableListOfResultAdapter;

    @NotNull
    private final JsonAdapter<ResultSources> nullableResultSourcesAdapter;

    @NotNull
    private final JsonReader.Options options;

    public BrowseResponseInnerJsonAdapter(@NotNull Moshi moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        JsonReader.Options optionsOf = JsonReader.Options.of("collection", "facets", "groups", "results", "sort_options", "total_num_results", "result_sources", "refined_content");
        Intrinsics.checkNotNullExpressionValue(optionsOf, "of(\"collection\", \"facets…rces\", \"refined_content\")");
        this.options = optionsOf;
        EmptySet emptySet = EmptySet.f31178a;
        JsonAdapter<Collection> jsonAdapterAdapter = moshi.adapter(Collection.class, emptySet, "collection");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "moshi.adapter(Collection…emptySet(), \"collection\")");
        this.nullableCollectionAdapter = jsonAdapterAdapter;
        JsonAdapter<List<FilterFacet>> jsonAdapterAdapter2 = moshi.adapter(Types.newParameterizedType(List.class, FilterFacet.class), emptySet, "facets");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter2, "moshi.adapter(Types.newP…    emptySet(), \"facets\")");
        this.nullableListOfFilterFacetAdapter = jsonAdapterAdapter2;
        JsonAdapter<List<FilterGroup>> jsonAdapterAdapter3 = moshi.adapter(Types.newParameterizedType(List.class, FilterGroup.class), emptySet, "groups");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter3, "moshi.adapter(Types.newP…    emptySet(), \"groups\")");
        this.nullableListOfFilterGroupAdapter = jsonAdapterAdapter3;
        JsonAdapter<List<Result>> jsonAdapterAdapter4 = moshi.adapter(Types.newParameterizedType(List.class, Result.class), emptySet, "results");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter4, "moshi.adapter(Types.newP…tySet(),\n      \"results\")");
        this.nullableListOfResultAdapter = jsonAdapterAdapter4;
        JsonAdapter<List<FilterSortOption>> jsonAdapterAdapter5 = moshi.adapter(Types.newParameterizedType(List.class, FilterSortOption.class), emptySet, "filterSortOptions");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter5, "moshi.adapter(Types.newP…t(), \"filterSortOptions\")");
        this.nullableListOfFilterSortOptionAdapter = jsonAdapterAdapter5;
        JsonAdapter<Integer> jsonAdapterAdapter6 = moshi.adapter(Integer.TYPE, emptySet, "resultCount");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter6, "moshi.adapter(Int::class…t(),\n      \"resultCount\")");
        this.intAdapter = jsonAdapterAdapter6;
        JsonAdapter<ResultSources> jsonAdapterAdapter7 = moshi.adapter(ResultSources.class, emptySet, "resultSources");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter7, "moshi.adapter(ResultSour…tySet(), \"resultSources\")");
        this.nullableResultSourcesAdapter = jsonAdapterAdapter7;
        JsonAdapter<List<RefinedContent>> jsonAdapterAdapter8 = moshi.adapter(Types.newParameterizedType(List.class, RefinedContent.class), emptySet, "refinedContent");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter8, "moshi.adapter(Types.newP…ySet(), \"refinedContent\")");
        this.nullableListOfRefinedContentAdapter = jsonAdapterAdapter8;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.moshi.JsonAdapter
    @NotNull
    public BrowseResponseInner fromJson(@NotNull JsonReader reader) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.beginObject();
        Collection collectionFromJson = null;
        int i10 = -1;
        List<FilterFacet> listFromJson = null;
        List<FilterGroup> listFromJson2 = null;
        List<Result> listFromJson3 = null;
        List<FilterSortOption> listFromJson4 = null;
        Integer numFromJson = null;
        ResultSources resultSourcesFromJson = null;
        List<RefinedContent> listFromJson5 = null;
        while (reader.hasNext()) {
            switch (reader.selectName(this.options)) {
                case -1:
                    reader.skipName();
                    reader.skipValue();
                    break;
                case 0:
                    collectionFromJson = this.nullableCollectionAdapter.fromJson(reader);
                    break;
                case 1:
                    listFromJson = this.nullableListOfFilterFacetAdapter.fromJson(reader);
                    break;
                case 2:
                    listFromJson2 = this.nullableListOfFilterGroupAdapter.fromJson(reader);
                    break;
                case 3:
                    listFromJson3 = this.nullableListOfResultAdapter.fromJson(reader);
                    break;
                case 4:
                    listFromJson4 = this.nullableListOfFilterSortOptionAdapter.fromJson(reader);
                    i10 = -17;
                    break;
                case 5:
                    numFromJson = this.intAdapter.fromJson(reader);
                    if (numFromJson == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull = Util.unexpectedNull("resultCount", "total_num_results", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull, "unexpectedNull(\"resultCo…tal_num_results\", reader)");
                        throw jsonDataExceptionUnexpectedNull;
                    }
                    break;
                    break;
                case 6:
                    resultSourcesFromJson = this.nullableResultSourcesAdapter.fromJson(reader);
                    break;
                case 7:
                    listFromJson5 = this.nullableListOfRefinedContentAdapter.fromJson(reader);
                    break;
            }
        }
        reader.endObject();
        if (i10 == -17) {
            if (numFromJson != null) {
                return new BrowseResponseInner(collectionFromJson, listFromJson, listFromJson2, listFromJson3, listFromJson4, numFromJson.intValue(), resultSourcesFromJson, listFromJson5);
            }
            JsonDataException jsonDataExceptionMissingProperty = Util.missingProperty("resultCount", "total_num_results", reader);
            Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty, "missingProperty(\"resultC…tal_num_results\", reader)");
            throw jsonDataExceptionMissingProperty;
        }
        Constructor<BrowseResponseInner> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            Class cls = Integer.TYPE;
            declaredConstructor = BrowseResponseInner.class.getDeclaredConstructor(Collection.class, List.class, List.class, List.class, List.class, cls, ResultSources.class, List.class, cls, Util.DEFAULT_CONSTRUCTOR_MARKER);
            this.constructorRef = declaredConstructor;
            Intrinsics.checkNotNullExpressionValue(declaredConstructor, "BrowseResponseInner::cla…his.constructorRef = it }");
        }
        Constructor<BrowseResponseInner> constructor = declaredConstructor;
        if (numFromJson == null) {
            JsonDataException jsonDataExceptionMissingProperty2 = Util.missingProperty("resultCount", "total_num_results", reader);
            Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty2, "missingProperty(\"resultC…tal_num_results\", reader)");
            throw jsonDataExceptionMissingProperty2;
        }
        BrowseResponseInner browseResponseInnerNewInstance = constructor.newInstance(collectionFromJson, listFromJson, listFromJson2, listFromJson3, listFromJson4, numFromJson, resultSourcesFromJson, listFromJson5, Integer.valueOf(i10), null);
        Intrinsics.checkNotNullExpressionValue(browseResponseInnerNewInstance, "localConstructor.newInst…torMarker */ null\n      )");
        return browseResponseInnerNewInstance;
    }

    @Override // com.squareup.moshi.JsonAdapter
    public void toJson(@NotNull JsonWriter writer, @Nullable BrowseResponseInner value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.beginObject();
        writer.name("collection");
        this.nullableCollectionAdapter.toJson(writer, value_.getCollection());
        writer.name("facets");
        this.nullableListOfFilterFacetAdapter.toJson(writer, value_.getFacets());
        writer.name("groups");
        this.nullableListOfFilterGroupAdapter.toJson(writer, value_.getGroups());
        writer.name("results");
        this.nullableListOfResultAdapter.toJson(writer, value_.getResults());
        writer.name("sort_options");
        this.nullableListOfFilterSortOptionAdapter.toJson(writer, value_.getFilterSortOptions());
        writer.name("total_num_results");
        this.intAdapter.toJson(writer, Integer.valueOf(value_.getResultCount()));
        writer.name("result_sources");
        this.nullableResultSourcesAdapter.toJson(writer, value_.getResultSources());
        writer.name("refined_content");
        this.nullableListOfRefinedContentAdapter.toJson(writer, value_.getRefinedContent());
        writer.endObject();
    }

    @NotNull
    public String toString() {
        return i.g(41, "GeneratedJsonAdapter(BrowseResponseInner)", "StringBuilder(capacity).…builderAction).toString()");
    }
}
