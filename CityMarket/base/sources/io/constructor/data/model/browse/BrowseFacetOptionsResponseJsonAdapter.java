package io.constructor.data.model.browse;

import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.JsonReader;
import com.squareup.moshi.JsonWriter;
import com.squareup.moshi.Moshi;
import com.squareup.moshi.Types;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.EmptySet;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.i;

/* JADX INFO: compiled from: BrowseFacetOptionsResponseJsonAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u001a\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\u0017\u001a\u00020\nH\u0016R\u0016\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\b\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\t0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lio/constructor/data/model/browse/BrowseFacetOptionsResponseJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lio/constructor/data/model/browse/BrowseFacetOptionsResponse;", "moshi", "Lcom/squareup/moshi/Moshi;", "(Lcom/squareup/moshi/Moshi;)V", "nullableBrowseFacetOptionsResponseInnerAdapter", "Lio/constructor/data/model/browse/BrowseFacetOptionsResponseInner;", "nullableMapOfStringNullableAnyAdapter", "", "", "", "nullableStringAdapter", "options", "Lcom/squareup/moshi/JsonReader$Options;", "fromJson", "reader", "Lcom/squareup/moshi/JsonReader;", "toJson", "", "writer", "Lcom/squareup/moshi/JsonWriter;", "value_", "toString", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class BrowseFacetOptionsResponseJsonAdapter extends JsonAdapter<BrowseFacetOptionsResponse> {

    @NotNull
    private final JsonAdapter<BrowseFacetOptionsResponseInner> nullableBrowseFacetOptionsResponseInnerAdapter;

    @NotNull
    private final JsonAdapter<Map<String, Object>> nullableMapOfStringNullableAnyAdapter;

    @NotNull
    private final JsonAdapter<String> nullableStringAdapter;

    @NotNull
    private final JsonReader.Options options;

    public BrowseFacetOptionsResponseJsonAdapter(@NotNull Moshi moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        JsonReader.Options optionsOf = JsonReader.Options.of("response", "result_id", "request", "rawData");
        Intrinsics.checkNotNullExpressionValue(optionsOf, "of(\"response\", \"result_i…    \"request\", \"rawData\")");
        this.options = optionsOf;
        EmptySet emptySet = EmptySet.f31178a;
        JsonAdapter<BrowseFacetOptionsResponseInner> jsonAdapterAdapter = moshi.adapter(BrowseFacetOptionsResponseInner.class, emptySet, "response");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "moshi.adapter(BrowseFace…, emptySet(), \"response\")");
        this.nullableBrowseFacetOptionsResponseInnerAdapter = jsonAdapterAdapter;
        JsonAdapter<String> jsonAdapterAdapter2 = moshi.adapter(String.class, emptySet, "resultId");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter2, "moshi.adapter(String::cl…  emptySet(), \"resultId\")");
        this.nullableStringAdapter = jsonAdapterAdapter2;
        JsonAdapter<Map<String, Object>> jsonAdapterAdapter3 = moshi.adapter(Types.newParameterizedType(Map.class, String.class, Object.class), emptySet, "request");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter3, "moshi.adapter(Types.newP…), emptySet(), \"request\")");
        this.nullableMapOfStringNullableAnyAdapter = jsonAdapterAdapter3;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.moshi.JsonAdapter
    @NotNull
    public BrowseFacetOptionsResponse fromJson(@NotNull JsonReader reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.beginObject();
        BrowseFacetOptionsResponseInner browseFacetOptionsResponseInnerFromJson = null;
        String strFromJson = null;
        Map<String, Object> mapFromJson = null;
        String strFromJson2 = null;
        while (reader.hasNext()) {
            int iSelectName = reader.selectName(this.options);
            if (iSelectName == -1) {
                reader.skipName();
                reader.skipValue();
            } else if (iSelectName == 0) {
                browseFacetOptionsResponseInnerFromJson = this.nullableBrowseFacetOptionsResponseInnerAdapter.fromJson(reader);
            } else if (iSelectName == 1) {
                strFromJson = this.nullableStringAdapter.fromJson(reader);
            } else if (iSelectName == 2) {
                mapFromJson = this.nullableMapOfStringNullableAnyAdapter.fromJson(reader);
            } else if (iSelectName == 3) {
                strFromJson2 = this.nullableStringAdapter.fromJson(reader);
            }
        }
        reader.endObject();
        return new BrowseFacetOptionsResponse(browseFacetOptionsResponseInnerFromJson, strFromJson, mapFromJson, strFromJson2);
    }

    @Override // com.squareup.moshi.JsonAdapter
    public void toJson(@NotNull JsonWriter writer, @Nullable BrowseFacetOptionsResponse value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.beginObject();
        writer.name("response");
        this.nullableBrowseFacetOptionsResponseInnerAdapter.toJson(writer, value_.getResponse());
        writer.name("result_id");
        this.nullableStringAdapter.toJson(writer, value_.getResultId());
        writer.name("request");
        this.nullableMapOfStringNullableAnyAdapter.toJson(writer, value_.getRequest());
        writer.name("rawData");
        this.nullableStringAdapter.toJson(writer, value_.getRawData());
        writer.endObject();
    }

    @NotNull
    public String toString() {
        return i.g(48, "GeneratedJsonAdapter(BrowseFacetOptionsResponse)", "StringBuilder(capacity).…builderAction).toString()");
    }
}
