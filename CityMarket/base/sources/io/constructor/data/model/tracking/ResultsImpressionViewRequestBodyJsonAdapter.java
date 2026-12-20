package io.constructor.data.model.tracking;

import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.JsonDataException;
import com.squareup.moshi.JsonReader;
import com.squareup.moshi.JsonWriter;
import com.squareup.moshi.Moshi;
import com.squareup.moshi.Types;
import com.squareup.moshi.internal.Util;
import io.constructor.data.model.common.ResultsImpressionItem;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.EmptySet;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.i;

/* JADX INFO: compiled from: ResultsImpressionViewRequestBodyJsonAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u001a\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010!\u001a\u00020\u000eH\u0016R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\r0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0013\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00140\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lio/constructor/data/model/tracking/ResultsImpressionViewRequestBodyJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lio/constructor/data/model/tracking/ResultsImpressionViewRequestBody;", "moshi", "Lcom/squareup/moshi/Moshi;", "(Lcom/squareup/moshi/Moshi;)V", "booleanAdapter", "", "constructorRef", "Ljava/lang/reflect/Constructor;", "intAdapter", "", "listOfNullableStringAdapter", "", "", "listOfResultsImpressionItemAdapter", "Lio/constructor/data/model/common/ResultsImpressionItem;", "nullableLongAdapter", "", "nullableMapOfStringStringAdapter", "", "nullableStringAdapter", "options", "Lcom/squareup/moshi/JsonReader$Options;", "stringAdapter", "fromJson", "reader", "Lcom/squareup/moshi/JsonReader;", "toJson", "", "writer", "Lcom/squareup/moshi/JsonWriter;", "value_", "toString", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ResultsImpressionViewRequestBodyJsonAdapter extends JsonAdapter<ResultsImpressionViewRequestBody> {

    @NotNull
    private final JsonAdapter<Boolean> booleanAdapter;

    @Nullable
    private volatile Constructor<ResultsImpressionViewRequestBody> constructorRef;

    @NotNull
    private final JsonAdapter<Integer> intAdapter;

    @NotNull
    private final JsonAdapter<List<String>> listOfNullableStringAdapter;

    @NotNull
    private final JsonAdapter<List<ResultsImpressionItem>> listOfResultsImpressionItemAdapter;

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

    public ResultsImpressionViewRequestBodyJsonAdapter(@NotNull Moshi moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        JsonReader.Options optionsOf = JsonReader.Options.of("items", "search_term", "filter_name", "filter_value", "analytics_tags", "beacon", "c", "i", "s", Constants.KEY, "ui", "us", "_dt");
        Intrinsics.checkNotNullExpressionValue(optionsOf, "of(\"items\", \"search_term… \"ui\", \"us\",\n      \"_dt\")");
        this.options = optionsOf;
        ParameterizedType parameterizedTypeNewParameterizedType = Types.newParameterizedType(List.class, ResultsImpressionItem.class);
        EmptySet emptySet = EmptySet.f31178a;
        JsonAdapter<List<ResultsImpressionItem>> jsonAdapterAdapter = moshi.adapter(parameterizedTypeNewParameterizedType, emptySet, "items");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "moshi.adapter(Types.newP…     emptySet(), \"items\")");
        this.listOfResultsImpressionItemAdapter = jsonAdapterAdapter;
        JsonAdapter<String> jsonAdapterAdapter2 = moshi.adapter(String.class, emptySet, "searchTerm");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter2, "moshi.adapter(String::cl…emptySet(), \"searchTerm\")");
        this.nullableStringAdapter = jsonAdapterAdapter2;
        JsonAdapter<Map<String, String>> jsonAdapterAdapter3 = moshi.adapter(Types.newParameterizedType(Map.class, String.class, String.class), emptySet, "analyticsTags");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter3, "moshi.adapter(Types.newP…tySet(), \"analyticsTags\")");
        this.nullableMapOfStringStringAdapter = jsonAdapterAdapter3;
        JsonAdapter<Boolean> jsonAdapterAdapter4 = moshi.adapter(Boolean.TYPE, emptySet, "beacon");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter4, "moshi.adapter(Boolean::c…ptySet(),\n      \"beacon\")");
        this.booleanAdapter = jsonAdapterAdapter4;
        JsonAdapter<String> jsonAdapterAdapter5 = moshi.adapter(String.class, emptySet, "c");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter5, "moshi.adapter(String::cl…a, emptySet(),\n      \"c\")");
        this.stringAdapter = jsonAdapterAdapter5;
        JsonAdapter<Integer> jsonAdapterAdapter6 = moshi.adapter(Integer.TYPE, emptySet, "s");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter6, "moshi.adapter(Int::class.java, emptySet(), \"s\")");
        this.intAdapter = jsonAdapterAdapter6;
        JsonAdapter<List<String>> jsonAdapterAdapter7 = moshi.adapter(Types.newParameterizedType(List.class, String.class), emptySet, "us");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter7, "moshi.adapter(Types.newP…, emptySet(),\n      \"us\")");
        this.listOfNullableStringAdapter = jsonAdapterAdapter7;
        JsonAdapter<Long> jsonAdapterAdapter8 = moshi.adapter(Long.class, emptySet, "_dt");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter8, "moshi.adapter(Long::clas…\n      emptySet(), \"_dt\")");
        this.nullableLongAdapter = jsonAdapterAdapter8;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.moshi.JsonAdapter
    @NotNull
    public ResultsImpressionViewRequestBody fromJson(@NotNull JsonReader reader) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Boolean bool = Boolean.FALSE;
        reader.beginObject();
        Integer numFromJson = null;
        int i10 = -1;
        Boolean boolFromJson = bool;
        List<ResultsImpressionItem> listFromJson = null;
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        Map<String, String> mapFromJson = null;
        String strFromJson4 = null;
        String strFromJson5 = null;
        String strFromJson6 = null;
        String strFromJson7 = null;
        List<String> listFromJson2 = null;
        Long lFromJson = null;
        while (reader.hasNext()) {
            switch (reader.selectName(this.options)) {
                case -1:
                    reader.skipName();
                    reader.skipValue();
                    break;
                case 0:
                    listFromJson = this.listOfResultsImpressionItemAdapter.fromJson(reader);
                    if (listFromJson == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull = Util.unexpectedNull("items", "items", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull, "unexpectedNull(\"items\", \"items\", reader)");
                        throw jsonDataExceptionUnexpectedNull;
                    }
                    break;
                    break;
                case 1:
                    strFromJson = this.nullableStringAdapter.fromJson(reader);
                    break;
                case 2:
                    strFromJson2 = this.nullableStringAdapter.fromJson(reader);
                    break;
                case 3:
                    strFromJson3 = this.nullableStringAdapter.fromJson(reader);
                    break;
                case 4:
                    mapFromJson = this.nullableMapOfStringStringAdapter.fromJson(reader);
                    break;
                case 5:
                    boolFromJson = this.booleanAdapter.fromJson(reader);
                    if (boolFromJson == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull2 = Util.unexpectedNull("beacon", "beacon", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull2, "unexpectedNull(\"beacon\",…n\",\n              reader)");
                        throw jsonDataExceptionUnexpectedNull2;
                    }
                    i10 = -33;
                    break;
                    break;
                case 6:
                    strFromJson4 = this.stringAdapter.fromJson(reader);
                    if (strFromJson4 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull3 = Util.unexpectedNull("c", "c", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull3, "unexpectedNull(\"c\", \"c\", reader)");
                        throw jsonDataExceptionUnexpectedNull3;
                    }
                    break;
                    break;
                case 7:
                    strFromJson5 = this.stringAdapter.fromJson(reader);
                    if (strFromJson5 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull4 = Util.unexpectedNull("i", "i", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull4, "unexpectedNull(\"i\", \"i\", reader)");
                        throw jsonDataExceptionUnexpectedNull4;
                    }
                    break;
                    break;
                case 8:
                    numFromJson = this.intAdapter.fromJson(reader);
                    if (numFromJson == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull5 = Util.unexpectedNull("s", "s", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull5, "unexpectedNull(\"s\", \"s\", reader)");
                        throw jsonDataExceptionUnexpectedNull5;
                    }
                    break;
                    break;
                case 9:
                    strFromJson6 = this.stringAdapter.fromJson(reader);
                    if (strFromJson6 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull6 = Util.unexpectedNull(Constants.KEY, Constants.KEY, reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull6, "unexpectedNull(\"key\", \"key\", reader)");
                        throw jsonDataExceptionUnexpectedNull6;
                    }
                    break;
                    break;
                case 10:
                    strFromJson7 = this.nullableStringAdapter.fromJson(reader);
                    break;
                case 11:
                    listFromJson2 = this.listOfNullableStringAdapter.fromJson(reader);
                    if (listFromJson2 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull7 = Util.unexpectedNull("us", "us", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull7, "unexpectedNull(\"us\",\n            \"us\", reader)");
                        throw jsonDataExceptionUnexpectedNull7;
                    }
                    break;
                    break;
                case 12:
                    lFromJson = this.nullableLongAdapter.fromJson(reader);
                    break;
            }
        }
        reader.endObject();
        if (i10 == -33) {
            if (listFromJson == null) {
                JsonDataException jsonDataExceptionMissingProperty = Util.missingProperty("items", "items", reader);
                Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty, "missingProperty(\"items\", \"items\", reader)");
                throw jsonDataExceptionMissingProperty;
            }
            boolean zBooleanValue = boolFromJson.booleanValue();
            if (strFromJson4 == null) {
                JsonDataException jsonDataExceptionMissingProperty2 = Util.missingProperty("c", "c", reader);
                Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty2, "missingProperty(\"c\", \"c\", reader)");
                throw jsonDataExceptionMissingProperty2;
            }
            if (strFromJson5 == null) {
                JsonDataException jsonDataExceptionMissingProperty3 = Util.missingProperty("i", "i", reader);
                Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty3, "missingProperty(\"i\", \"i\", reader)");
                throw jsonDataExceptionMissingProperty3;
            }
            if (numFromJson == null) {
                JsonDataException jsonDataExceptionMissingProperty4 = Util.missingProperty("s", "s", reader);
                Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty4, "missingProperty(\"s\", \"s\", reader)");
                throw jsonDataExceptionMissingProperty4;
            }
            int iIntValue = numFromJson.intValue();
            if (strFromJson6 == null) {
                JsonDataException jsonDataExceptionMissingProperty5 = Util.missingProperty(Constants.KEY, Constants.KEY, reader);
                Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty5, "missingProperty(\"key\", \"key\", reader)");
                throw jsonDataExceptionMissingProperty5;
            }
            if (listFromJson2 != null) {
                return new ResultsImpressionViewRequestBody(listFromJson, strFromJson, strFromJson2, strFromJson3, mapFromJson, zBooleanValue, strFromJson4, strFromJson5, iIntValue, strFromJson6, strFromJson7, listFromJson2, lFromJson);
            }
            JsonDataException jsonDataExceptionMissingProperty6 = Util.missingProperty("us", "us", reader);
            Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty6, "missingProperty(\"us\", \"us\", reader)");
            throw jsonDataExceptionMissingProperty6;
        }
        Constructor<ResultsImpressionViewRequestBody> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            Class cls = Boolean.TYPE;
            Class cls2 = Integer.TYPE;
            declaredConstructor = ResultsImpressionViewRequestBody.class.getDeclaredConstructor(List.class, String.class, String.class, String.class, Map.class, cls, String.class, String.class, cls2, String.class, String.class, List.class, Long.class, cls2, Util.DEFAULT_CONSTRUCTOR_MARKER);
            this.constructorRef = declaredConstructor;
            Intrinsics.checkNotNullExpressionValue(declaredConstructor, "ResultsImpressionViewReq…his.constructorRef = it }");
        }
        if (listFromJson == null) {
            JsonDataException jsonDataExceptionMissingProperty7 = Util.missingProperty("items", "items", reader);
            Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty7, "missingProperty(\"items\", \"items\", reader)");
            throw jsonDataExceptionMissingProperty7;
        }
        if (strFromJson4 == null) {
            JsonDataException jsonDataExceptionMissingProperty8 = Util.missingProperty("c", "c", reader);
            Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty8, "missingProperty(\"c\", \"c\", reader)");
            throw jsonDataExceptionMissingProperty8;
        }
        if (strFromJson5 == null) {
            JsonDataException jsonDataExceptionMissingProperty9 = Util.missingProperty("i", "i", reader);
            Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty9, "missingProperty(\"i\", \"i\", reader)");
            throw jsonDataExceptionMissingProperty9;
        }
        if (numFromJson == null) {
            JsonDataException jsonDataExceptionMissingProperty10 = Util.missingProperty("s", "s", reader);
            Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty10, "missingProperty(\"s\", \"s\", reader)");
            throw jsonDataExceptionMissingProperty10;
        }
        if (strFromJson6 == null) {
            JsonDataException jsonDataExceptionMissingProperty11 = Util.missingProperty(Constants.KEY, Constants.KEY, reader);
            Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty11, "missingProperty(\"key\", \"key\", reader)");
            throw jsonDataExceptionMissingProperty11;
        }
        if (listFromJson2 == null) {
            JsonDataException jsonDataExceptionMissingProperty12 = Util.missingProperty("us", "us", reader);
            Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty12, "missingProperty(\"us\", \"us\", reader)");
            throw jsonDataExceptionMissingProperty12;
        }
        ResultsImpressionViewRequestBody resultsImpressionViewRequestBodyNewInstance = declaredConstructor.newInstance(listFromJson, strFromJson, strFromJson2, strFromJson3, mapFromJson, boolFromJson, strFromJson4, strFromJson5, numFromJson, strFromJson6, strFromJson7, listFromJson2, lFromJson, Integer.valueOf(i10), null);
        Intrinsics.checkNotNullExpressionValue(resultsImpressionViewRequestBodyNewInstance, "localConstructor.newInst…torMarker */ null\n      )");
        return resultsImpressionViewRequestBodyNewInstance;
    }

    @Override // com.squareup.moshi.JsonAdapter
    public void toJson(@NotNull JsonWriter writer, @Nullable ResultsImpressionViewRequestBody value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.beginObject();
        writer.name("items");
        this.listOfResultsImpressionItemAdapter.toJson(writer, value_.getItems());
        writer.name("search_term");
        this.nullableStringAdapter.toJson(writer, value_.getSearchTerm());
        writer.name("filter_name");
        this.nullableStringAdapter.toJson(writer, value_.getFilterName());
        writer.name("filter_value");
        this.nullableStringAdapter.toJson(writer, value_.getFilterValue());
        writer.name("analytics_tags");
        this.nullableMapOfStringStringAdapter.toJson(writer, value_.getAnalyticsTags());
        writer.name("beacon");
        this.booleanAdapter.toJson(writer, Boolean.valueOf(value_.getBeacon()));
        writer.name("c");
        this.stringAdapter.toJson(writer, value_.getC());
        writer.name("i");
        this.stringAdapter.toJson(writer, value_.getI());
        writer.name("s");
        this.intAdapter.toJson(writer, Integer.valueOf(value_.getS()));
        writer.name(Constants.KEY);
        this.stringAdapter.toJson(writer, value_.getKey());
        writer.name("ui");
        this.nullableStringAdapter.toJson(writer, value_.getUi());
        writer.name("us");
        this.listOfNullableStringAdapter.toJson(writer, value_.getUs());
        writer.name("_dt");
        this.nullableLongAdapter.toJson(writer, value_.get_dt());
        writer.endObject();
    }

    @NotNull
    public String toString() {
        return i.g(54, "GeneratedJsonAdapter(ResultsImpressionViewRequestBody)", "StringBuilder(capacity).…builderAction).toString()");
    }
}
