package io.constructor.data.model.common;

import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.JsonDataException;
import com.squareup.moshi.JsonReader;
import com.squareup.moshi.JsonWriter;
import com.squareup.moshi.Moshi;
import com.squareup.moshi.Types;
import com.squareup.moshi.internal.Util;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.EmptySet;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.i;

/* JADX INFO: compiled from: VariationsMapJsonAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u001a\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\u0019\u001a\u00020\nH\u0016R\u0016\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R,\u0010\b\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\n\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t0\t0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\u000b\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t\u0018\u00010\f0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lio/constructor/data/model/common/VariationsMapJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lio/constructor/data/model/common/VariationsMap;", "moshi", "Lcom/squareup/moshi/Moshi;", "(Lcom/squareup/moshi/Moshi;)V", "constructorRef", "Ljava/lang/reflect/Constructor;", "mapOfStringMapOfStringStringAdapter", "", "", "nullableListOfMapOfStringStringAdapter", "", "nullableStringAdapter", "options", "Lcom/squareup/moshi/JsonReader$Options;", "stringAdapter", "fromJson", "reader", "Lcom/squareup/moshi/JsonReader;", "toJson", "", "writer", "Lcom/squareup/moshi/JsonWriter;", "value_", "toString", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class VariationsMapJsonAdapter extends JsonAdapter<VariationsMap> {

    @Nullable
    private volatile Constructor<VariationsMap> constructorRef;

    @NotNull
    private final JsonAdapter<Map<String, Map<String, String>>> mapOfStringMapOfStringStringAdapter;

    @NotNull
    private final JsonAdapter<List<Map<String, String>>> nullableListOfMapOfStringStringAdapter;

    @NotNull
    private final JsonAdapter<String> nullableStringAdapter;

    @NotNull
    private final JsonReader.Options options;

    @NotNull
    private final JsonAdapter<String> stringAdapter;

    public VariationsMapJsonAdapter(@NotNull Moshi moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        JsonReader.Options optionsOf = JsonReader.Options.of("dtype", "values", "group_by", "filter_by");
        Intrinsics.checkNotNullExpressionValue(optionsOf, "of(\"dtype\", \"values\", \"g…p_by\",\n      \"filter_by\")");
        this.options = optionsOf;
        EmptySet emptySet = EmptySet.f31178a;
        JsonAdapter<String> jsonAdapterAdapter = moshi.adapter(String.class, emptySet, "dtype");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "moshi.adapter(String::cl…mptySet(),\n      \"dtype\")");
        this.stringAdapter = jsonAdapterAdapter;
        JsonAdapter<Map<String, Map<String, String>>> jsonAdapterAdapter2 = moshi.adapter(Types.newParameterizedType(Map.class, String.class, Types.newParameterizedType(Map.class, String.class, String.class)), emptySet, "values");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter2, "moshi.adapter(Types.newP…    emptySet(), \"values\")");
        this.mapOfStringMapOfStringStringAdapter = jsonAdapterAdapter2;
        JsonAdapter<List<Map<String, String>>> jsonAdapterAdapter3 = moshi.adapter(Types.newParameterizedType(List.class, Types.newParameterizedType(Map.class, String.class, String.class)), emptySet, "groupBy");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter3, "moshi.adapter(Types.newP…   emptySet(), \"groupBy\")");
        this.nullableListOfMapOfStringStringAdapter = jsonAdapterAdapter3;
        JsonAdapter<String> jsonAdapterAdapter4 = moshi.adapter(String.class, emptySet, "filterBy");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter4, "moshi.adapter(String::cl…  emptySet(), \"filterBy\")");
        this.nullableStringAdapter = jsonAdapterAdapter4;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.moshi.JsonAdapter
    @NotNull
    public VariationsMap fromJson(@NotNull JsonReader reader) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.beginObject();
        String strFromJson = null;
        Map<String, Map<String, String>> mapFromJson = null;
        List<Map<String, String>> listFromJson = null;
        String strFromJson2 = null;
        int i10 = -1;
        while (reader.hasNext()) {
            int iSelectName = reader.selectName(this.options);
            if (iSelectName == -1) {
                reader.skipName();
                reader.skipValue();
            } else if (iSelectName == 0) {
                strFromJson = this.stringAdapter.fromJson(reader);
                if (strFromJson == null) {
                    JsonDataException jsonDataExceptionUnexpectedNull = Util.unexpectedNull("dtype", "dtype", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull, "unexpectedNull(\"dtype\", …ype\",\n            reader)");
                    throw jsonDataExceptionUnexpectedNull;
                }
            } else if (iSelectName == 1) {
                mapFromJson = this.mapOfStringMapOfStringStringAdapter.fromJson(reader);
                if (mapFromJson == null) {
                    JsonDataException jsonDataExceptionUnexpectedNull2 = Util.unexpectedNull("values", "values", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull2, "unexpectedNull(\"values\", \"values\", reader)");
                    throw jsonDataExceptionUnexpectedNull2;
                }
            } else if (iSelectName == 2) {
                listFromJson = this.nullableListOfMapOfStringStringAdapter.fromJson(reader);
                i10 &= -5;
            } else if (iSelectName == 3) {
                strFromJson2 = this.nullableStringAdapter.fromJson(reader);
                i10 &= -9;
            }
        }
        reader.endObject();
        if (i10 == -13) {
            if (strFromJson == null) {
                JsonDataException jsonDataExceptionMissingProperty = Util.missingProperty("dtype", "dtype", reader);
                Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty, "missingProperty(\"dtype\", \"dtype\", reader)");
                throw jsonDataExceptionMissingProperty;
            }
            if (mapFromJson != null) {
                return new VariationsMap(strFromJson, mapFromJson, listFromJson, strFromJson2);
            }
            JsonDataException jsonDataExceptionMissingProperty2 = Util.missingProperty("values", "values", reader);
            Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty2, "missingProperty(\"values\", \"values\", reader)");
            throw jsonDataExceptionMissingProperty2;
        }
        Constructor<VariationsMap> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = VariationsMap.class.getDeclaredConstructor(String.class, Map.class, List.class, String.class, Integer.TYPE, Util.DEFAULT_CONSTRUCTOR_MARKER);
            this.constructorRef = declaredConstructor;
            Intrinsics.checkNotNullExpressionValue(declaredConstructor, "VariationsMap::class.jav…his.constructorRef = it }");
        }
        if (strFromJson == null) {
            JsonDataException jsonDataExceptionMissingProperty3 = Util.missingProperty("dtype", "dtype", reader);
            Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty3, "missingProperty(\"dtype\", \"dtype\", reader)");
            throw jsonDataExceptionMissingProperty3;
        }
        if (mapFromJson != null) {
            VariationsMap variationsMapNewInstance = declaredConstructor.newInstance(strFromJson, mapFromJson, listFromJson, strFromJson2, Integer.valueOf(i10), null);
            Intrinsics.checkNotNullExpressionValue(variationsMapNewInstance, "localConstructor.newInst…torMarker */ null\n      )");
            return variationsMapNewInstance;
        }
        JsonDataException jsonDataExceptionMissingProperty4 = Util.missingProperty("values", "values", reader);
        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty4, "missingProperty(\"values\", \"values\", reader)");
        throw jsonDataExceptionMissingProperty4;
    }

    @Override // com.squareup.moshi.JsonAdapter
    public void toJson(@NotNull JsonWriter writer, @Nullable VariationsMap value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.beginObject();
        writer.name("dtype");
        this.stringAdapter.toJson(writer, value_.getDtype());
        writer.name("values");
        this.mapOfStringMapOfStringStringAdapter.toJson(writer, value_.getValues());
        writer.name("group_by");
        this.nullableListOfMapOfStringStringAdapter.toJson(writer, value_.getGroupBy());
        writer.name("filter_by");
        this.nullableStringAdapter.toJson(writer, value_.getFilterBy());
        writer.endObject();
    }

    @NotNull
    public String toString() {
        return i.g(35, "GeneratedJsonAdapter(VariationsMap)", "StringBuilder(capacity).…builderAction).toString()");
    }
}
