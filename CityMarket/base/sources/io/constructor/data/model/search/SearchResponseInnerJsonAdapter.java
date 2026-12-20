package io.constructor.data.model.search;

import com.squareup.moshi.JsonAdapter;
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
import java.lang.reflect.ParameterizedType;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.EmptySet;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.i;

/* JADX INFO: compiled from: SearchResponseInnerJsonAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u001a\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010#\u001a\u00020$H\u0016R\u0016\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000b0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0011\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000b0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0013\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u000b0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lio/constructor/data/model/search/SearchResponseInnerJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lio/constructor/data/model/search/SearchResponseInner;", "moshi", "Lcom/squareup/moshi/Moshi;", "(Lcom/squareup/moshi/Moshi;)V", "constructorRef", "Ljava/lang/reflect/Constructor;", "nullableIntAdapter", "", "nullableListOfFilterFacetAdapter", "", "Lio/constructor/data/model/common/FilterFacet;", "nullableListOfFilterGroupAdapter", "Lio/constructor/data/model/common/FilterGroup;", "nullableListOfFilterSortOptionAdapter", "Lio/constructor/data/model/common/FilterSortOption;", "nullableListOfRefinedContentAdapter", "Lio/constructor/data/model/common/RefinedContent;", "nullableListOfResultAdapter", "Lio/constructor/data/model/common/Result;", "nullableRedirectAdapter", "Lio/constructor/data/model/search/Redirect;", "nullableResultSourcesAdapter", "Lio/constructor/data/model/common/ResultSources;", "options", "Lcom/squareup/moshi/JsonReader$Options;", "fromJson", "reader", "Lcom/squareup/moshi/JsonReader;", "toJson", "", "writer", "Lcom/squareup/moshi/JsonWriter;", "value_", "toString", "", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SearchResponseInnerJsonAdapter extends JsonAdapter<SearchResponseInner> {

    @Nullable
    private volatile Constructor<SearchResponseInner> constructorRef;

    @NotNull
    private final JsonAdapter<Integer> nullableIntAdapter;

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
    private final JsonAdapter<Redirect> nullableRedirectAdapter;

    @NotNull
    private final JsonAdapter<ResultSources> nullableResultSourcesAdapter;

    @NotNull
    private final JsonReader.Options options;

    public SearchResponseInnerJsonAdapter(@NotNull Moshi moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        JsonReader.Options optionsOf = JsonReader.Options.of("facets", "groups", "results", "sort_options", "total_num_results", "redirect", "result_sources", "refined_content");
        Intrinsics.checkNotNullExpressionValue(optionsOf, "of(\"facets\", \"groups\", \"…rces\", \"refined_content\")");
        this.options = optionsOf;
        ParameterizedType parameterizedTypeNewParameterizedType = Types.newParameterizedType(List.class, FilterFacet.class);
        EmptySet emptySet = EmptySet.f31178a;
        JsonAdapter<List<FilterFacet>> jsonAdapterAdapter = moshi.adapter(parameterizedTypeNewParameterizedType, emptySet, "facets");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "moshi.adapter(Types.newP…    emptySet(), \"facets\")");
        this.nullableListOfFilterFacetAdapter = jsonAdapterAdapter;
        JsonAdapter<List<FilterGroup>> jsonAdapterAdapter2 = moshi.adapter(Types.newParameterizedType(List.class, FilterGroup.class), emptySet, "groups");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter2, "moshi.adapter(Types.newP…    emptySet(), \"groups\")");
        this.nullableListOfFilterGroupAdapter = jsonAdapterAdapter2;
        JsonAdapter<List<Result>> jsonAdapterAdapter3 = moshi.adapter(Types.newParameterizedType(List.class, Result.class), emptySet, "results");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter3, "moshi.adapter(Types.newP…tySet(),\n      \"results\")");
        this.nullableListOfResultAdapter = jsonAdapterAdapter3;
        JsonAdapter<List<FilterSortOption>> jsonAdapterAdapter4 = moshi.adapter(Types.newParameterizedType(List.class, FilterSortOption.class), emptySet, "filterSortOptions");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter4, "moshi.adapter(Types.newP…t(), \"filterSortOptions\")");
        this.nullableListOfFilterSortOptionAdapter = jsonAdapterAdapter4;
        JsonAdapter<Integer> jsonAdapterAdapter5 = moshi.adapter(Integer.class, emptySet, "resultCount");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter5, "moshi.adapter(Int::class…mptySet(), \"resultCount\")");
        this.nullableIntAdapter = jsonAdapterAdapter5;
        JsonAdapter<Redirect> jsonAdapterAdapter6 = moshi.adapter(Redirect.class, emptySet, "redirect");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter6, "moshi.adapter(Redirect::…  emptySet(), \"redirect\")");
        this.nullableRedirectAdapter = jsonAdapterAdapter6;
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
    public SearchResponseInner fromJson(@NotNull JsonReader reader) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.beginObject();
        List<FilterFacet> listFromJson = null;
        int i10 = -1;
        List<FilterGroup> listFromJson2 = null;
        List<Result> listFromJson3 = null;
        List<FilterSortOption> listFromJson4 = null;
        Integer numFromJson = null;
        Redirect redirectFromJson = null;
        ResultSources resultSourcesFromJson = null;
        List<RefinedContent> listFromJson5 = null;
        while (reader.hasNext()) {
            switch (reader.selectName(this.options)) {
                case -1:
                    reader.skipName();
                    reader.skipValue();
                    break;
                case 0:
                    listFromJson = this.nullableListOfFilterFacetAdapter.fromJson(reader);
                    break;
                case 1:
                    listFromJson2 = this.nullableListOfFilterGroupAdapter.fromJson(reader);
                    break;
                case 2:
                    listFromJson3 = this.nullableListOfResultAdapter.fromJson(reader);
                    break;
                case 3:
                    listFromJson4 = this.nullableListOfFilterSortOptionAdapter.fromJson(reader);
                    i10 = -9;
                    break;
                case 4:
                    numFromJson = this.nullableIntAdapter.fromJson(reader);
                    break;
                case 5:
                    redirectFromJson = this.nullableRedirectAdapter.fromJson(reader);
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
        if (i10 == -9) {
            return new SearchResponseInner(listFromJson, listFromJson2, listFromJson3, listFromJson4, numFromJson, redirectFromJson, resultSourcesFromJson, listFromJson5);
        }
        Constructor<SearchResponseInner> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = SearchResponseInner.class.getDeclaredConstructor(List.class, List.class, List.class, List.class, Integer.class, Redirect.class, ResultSources.class, List.class, Integer.TYPE, Util.DEFAULT_CONSTRUCTOR_MARKER);
            this.constructorRef = declaredConstructor;
            Intrinsics.checkNotNullExpressionValue(declaredConstructor, "SearchResponseInner::cla…his.constructorRef = it }");
        }
        SearchResponseInner searchResponseInnerNewInstance = declaredConstructor.newInstance(listFromJson, listFromJson2, listFromJson3, listFromJson4, numFromJson, redirectFromJson, resultSourcesFromJson, listFromJson5, Integer.valueOf(i10), null);
        Intrinsics.checkNotNullExpressionValue(searchResponseInnerNewInstance, "localConstructor.newInst…torMarker */ null\n      )");
        return searchResponseInnerNewInstance;
    }

    @Override // com.squareup.moshi.JsonAdapter
    public void toJson(@NotNull JsonWriter writer, @Nullable SearchResponseInner value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.beginObject();
        writer.name("facets");
        this.nullableListOfFilterFacetAdapter.toJson(writer, value_.getFacets());
        writer.name("groups");
        this.nullableListOfFilterGroupAdapter.toJson(writer, value_.getGroups());
        writer.name("results");
        this.nullableListOfResultAdapter.toJson(writer, value_.getResults());
        writer.name("sort_options");
        this.nullableListOfFilterSortOptionAdapter.toJson(writer, value_.getFilterSortOptions());
        writer.name("total_num_results");
        this.nullableIntAdapter.toJson(writer, value_.getResultCount());
        writer.name("redirect");
        this.nullableRedirectAdapter.toJson(writer, value_.getRedirect());
        writer.name("result_sources");
        this.nullableResultSourcesAdapter.toJson(writer, value_.getResultSources());
        writer.name("refined_content");
        this.nullableListOfRefinedContentAdapter.toJson(writer, value_.getRefinedContent());
        writer.endObject();
    }

    @NotNull
    public String toString() {
        return i.g(41, "GeneratedJsonAdapter(SearchResponseInner)", "StringBuilder(capacity).…builderAction).toString()");
    }
}
