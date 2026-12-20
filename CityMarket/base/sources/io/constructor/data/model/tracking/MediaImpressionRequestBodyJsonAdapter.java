package io.constructor.data.model.tracking;

import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.JsonDataException;
import com.squareup.moshi.JsonReader;
import com.squareup.moshi.JsonWriter;
import com.squareup.moshi.Moshi;
import com.squareup.moshi.Types;
import com.squareup.moshi.internal.Util;
import io.flutter.plugins.firebase.crashlytics.Constants;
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

/* JADX INFO: compiled from: MediaImpressionRequestBodyJsonAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u001a\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\u001f\u001a\u00020\u000eH\u0016R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0011\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00120\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lio/constructor/data/model/tracking/MediaImpressionRequestBodyJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lio/constructor/data/model/tracking/MediaImpressionRequestBody;", "moshi", "Lcom/squareup/moshi/Moshi;", "(Lcom/squareup/moshi/Moshi;)V", "booleanAdapter", "", "constructorRef", "Ljava/lang/reflect/Constructor;", "intAdapter", "", "listOfNullableStringAdapter", "", "", "nullableLongAdapter", "", "nullableMapOfStringStringAdapter", "", "nullableStringAdapter", "options", "Lcom/squareup/moshi/JsonReader$Options;", "stringAdapter", "fromJson", "reader", "Lcom/squareup/moshi/JsonReader;", "toJson", "", "writer", "Lcom/squareup/moshi/JsonWriter;", "value_", "toString", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MediaImpressionRequestBodyJsonAdapter extends JsonAdapter<MediaImpressionRequestBody> {

    @NotNull
    private final JsonAdapter<Boolean> booleanAdapter;

    @Nullable
    private volatile Constructor<MediaImpressionRequestBody> constructorRef;

    @NotNull
    private final JsonAdapter<Integer> intAdapter;

    @NotNull
    private final JsonAdapter<List<String>> listOfNullableStringAdapter;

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

    public MediaImpressionRequestBodyJsonAdapter(@NotNull Moshi moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        JsonReader.Options optionsOf = JsonReader.Options.of("banner_ad_id", "placement_id", "analytics_tags", "beacon", "c", "i", "s", Constants.KEY, "ui", "us", "_dt");
        Intrinsics.checkNotNullExpressionValue(optionsOf, "of(\"banner_ad_id\", \"plac…\"key\", \"ui\", \"us\", \"_dt\")");
        this.options = optionsOf;
        EmptySet emptySet = EmptySet.f31178a;
        JsonAdapter<String> jsonAdapterAdapter = moshi.adapter(String.class, emptySet, "bannerAdId");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "moshi.adapter(String::cl…et(),\n      \"bannerAdId\")");
        this.stringAdapter = jsonAdapterAdapter;
        JsonAdapter<Map<String, String>> jsonAdapterAdapter2 = moshi.adapter(Types.newParameterizedType(Map.class, String.class, String.class), emptySet, "analyticsTags");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter2, "moshi.adapter(Types.newP…tySet(), \"analyticsTags\")");
        this.nullableMapOfStringStringAdapter = jsonAdapterAdapter2;
        JsonAdapter<Boolean> jsonAdapterAdapter3 = moshi.adapter(Boolean.TYPE, emptySet, "beacon");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter3, "moshi.adapter(Boolean::c…ptySet(),\n      \"beacon\")");
        this.booleanAdapter = jsonAdapterAdapter3;
        JsonAdapter<Integer> jsonAdapterAdapter4 = moshi.adapter(Integer.TYPE, emptySet, "s");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter4, "moshi.adapter(Int::class.java, emptySet(), \"s\")");
        this.intAdapter = jsonAdapterAdapter4;
        JsonAdapter<String> jsonAdapterAdapter5 = moshi.adapter(String.class, emptySet, "ui");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter5, "moshi.adapter(String::cl…,\n      emptySet(), \"ui\")");
        this.nullableStringAdapter = jsonAdapterAdapter5;
        JsonAdapter<List<String>> jsonAdapterAdapter6 = moshi.adapter(Types.newParameterizedType(List.class, String.class), emptySet, "us");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter6, "moshi.adapter(Types.newP…, emptySet(),\n      \"us\")");
        this.listOfNullableStringAdapter = jsonAdapterAdapter6;
        JsonAdapter<Long> jsonAdapterAdapter7 = moshi.adapter(Long.class, emptySet, "_dt");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter7, "moshi.adapter(Long::clas…\n      emptySet(), \"_dt\")");
        this.nullableLongAdapter = jsonAdapterAdapter7;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.moshi.JsonAdapter
    @NotNull
    public MediaImpressionRequestBody fromJson(@NotNull JsonReader reader) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Boolean bool = Boolean.FALSE;
        reader.beginObject();
        Integer num = null;
        int i10 = -1;
        Boolean boolFromJson = bool;
        String strFromJson = null;
        String strFromJson2 = null;
        Map<String, String> mapFromJson = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        String strFromJson5 = null;
        String strFromJson6 = null;
        List<String> listFromJson = null;
        Long lFromJson = null;
        while (true) {
            Map<String, String> map = mapFromJson;
            Integer num2 = num;
            String str = strFromJson4;
            String str2 = strFromJson3;
            if (!reader.hasNext()) {
                reader.endObject();
                if (i10 == -9) {
                    if (strFromJson == null) {
                        JsonDataException jsonDataExceptionMissingProperty = Util.missingProperty("bannerAdId", "banner_ad_id", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty, "missingProperty(\"bannerA…d\",\n              reader)");
                        throw jsonDataExceptionMissingProperty;
                    }
                    if (strFromJson2 == null) {
                        JsonDataException jsonDataExceptionMissingProperty2 = Util.missingProperty("placementId", "placement_id", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty2, "missingProperty(\"placeme…d\",\n              reader)");
                        throw jsonDataExceptionMissingProperty2;
                    }
                    boolean zBooleanValue = boolFromJson.booleanValue();
                    if (str2 == null) {
                        JsonDataException jsonDataExceptionMissingProperty3 = Util.missingProperty("c", "c", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty3, "missingProperty(\"c\", \"c\", reader)");
                        throw jsonDataExceptionMissingProperty3;
                    }
                    if (str == null) {
                        JsonDataException jsonDataExceptionMissingProperty4 = Util.missingProperty("i", "i", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty4, "missingProperty(\"i\", \"i\", reader)");
                        throw jsonDataExceptionMissingProperty4;
                    }
                    if (num2 == null) {
                        JsonDataException jsonDataExceptionMissingProperty5 = Util.missingProperty("s", "s", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty5, "missingProperty(\"s\", \"s\", reader)");
                        throw jsonDataExceptionMissingProperty5;
                    }
                    int iIntValue = num2.intValue();
                    if (strFromJson5 == null) {
                        JsonDataException jsonDataExceptionMissingProperty6 = Util.missingProperty(Constants.KEY, Constants.KEY, reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty6, "missingProperty(\"key\", \"key\", reader)");
                        throw jsonDataExceptionMissingProperty6;
                    }
                    if (listFromJson != null) {
                        return new MediaImpressionRequestBody(strFromJson, strFromJson2, map, zBooleanValue, str2, str, iIntValue, strFromJson5, strFromJson6, listFromJson, lFromJson);
                    }
                    JsonDataException jsonDataExceptionMissingProperty7 = Util.missingProperty("us", "us", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty7, "missingProperty(\"us\", \"us\", reader)");
                    throw jsonDataExceptionMissingProperty7;
                }
                Constructor<MediaImpressionRequestBody> declaredConstructor = this.constructorRef;
                if (declaredConstructor == null) {
                    Class cls = Boolean.TYPE;
                    Class cls2 = Integer.TYPE;
                    declaredConstructor = MediaImpressionRequestBody.class.getDeclaredConstructor(String.class, String.class, Map.class, cls, String.class, String.class, cls2, String.class, String.class, List.class, Long.class, cls2, Util.DEFAULT_CONSTRUCTOR_MARKER);
                    this.constructorRef = declaredConstructor;
                    Intrinsics.checkNotNullExpressionValue(declaredConstructor, "MediaImpressionRequestBo…his.constructorRef = it }");
                }
                if (strFromJson == null) {
                    JsonDataException jsonDataExceptionMissingProperty8 = Util.missingProperty("bannerAdId", "banner_ad_id", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty8, "missingProperty(\"bannerA…, \"banner_ad_id\", reader)");
                    throw jsonDataExceptionMissingProperty8;
                }
                if (strFromJson2 == null) {
                    JsonDataException jsonDataExceptionMissingProperty9 = Util.missingProperty("placementId", "placement_id", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty9, "missingProperty(\"placeme…, \"placement_id\", reader)");
                    throw jsonDataExceptionMissingProperty9;
                }
                if (str2 == null) {
                    JsonDataException jsonDataExceptionMissingProperty10 = Util.missingProperty("c", "c", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty10, "missingProperty(\"c\", \"c\", reader)");
                    throw jsonDataExceptionMissingProperty10;
                }
                if (str == null) {
                    JsonDataException jsonDataExceptionMissingProperty11 = Util.missingProperty("i", "i", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty11, "missingProperty(\"i\", \"i\", reader)");
                    throw jsonDataExceptionMissingProperty11;
                }
                if (num2 == null) {
                    JsonDataException jsonDataExceptionMissingProperty12 = Util.missingProperty("s", "s", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty12, "missingProperty(\"s\", \"s\", reader)");
                    throw jsonDataExceptionMissingProperty12;
                }
                if (strFromJson5 == null) {
                    JsonDataException jsonDataExceptionMissingProperty13 = Util.missingProperty(Constants.KEY, Constants.KEY, reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty13, "missingProperty(\"key\", \"key\", reader)");
                    throw jsonDataExceptionMissingProperty13;
                }
                if (listFromJson == null) {
                    JsonDataException jsonDataExceptionMissingProperty14 = Util.missingProperty("us", "us", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty14, "missingProperty(\"us\", \"us\", reader)");
                    throw jsonDataExceptionMissingProperty14;
                }
                MediaImpressionRequestBody mediaImpressionRequestBodyNewInstance = declaredConstructor.newInstance(strFromJson, strFromJson2, map, boolFromJson, str2, str, num2, strFromJson5, strFromJson6, listFromJson, lFromJson, Integer.valueOf(i10), null);
                Intrinsics.checkNotNullExpressionValue(mediaImpressionRequestBodyNewInstance, "localConstructor.newInst…torMarker */ null\n      )");
                return mediaImpressionRequestBodyNewInstance;
            }
            switch (reader.selectName(this.options)) {
                case -1:
                    reader.skipName();
                    reader.skipValue();
                    mapFromJson = map;
                    num = num2;
                    strFromJson4 = str;
                    strFromJson3 = str2;
                    break;
                case 0:
                    strFromJson = this.stringAdapter.fromJson(reader);
                    if (strFromJson == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull = Util.unexpectedNull("bannerAdId", "banner_ad_id", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull, "unexpectedNull(\"bannerAd…  \"banner_ad_id\", reader)");
                        throw jsonDataExceptionUnexpectedNull;
                    }
                    mapFromJson = map;
                    num = num2;
                    strFromJson4 = str;
                    strFromJson3 = str2;
                    break;
                case 1:
                    strFromJson2 = this.stringAdapter.fromJson(reader);
                    if (strFromJson2 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull2 = Util.unexpectedNull("placementId", "placement_id", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull2, "unexpectedNull(\"placemen…, \"placement_id\", reader)");
                        throw jsonDataExceptionUnexpectedNull2;
                    }
                    mapFromJson = map;
                    num = num2;
                    strFromJson4 = str;
                    strFromJson3 = str2;
                    break;
                case 2:
                    mapFromJson = this.nullableMapOfStringStringAdapter.fromJson(reader);
                    num = num2;
                    strFromJson4 = str;
                    strFromJson3 = str2;
                    break;
                case 3:
                    boolFromJson = this.booleanAdapter.fromJson(reader);
                    if (boolFromJson == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull3 = Util.unexpectedNull("beacon", "beacon", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull3, "unexpectedNull(\"beacon\",…n\",\n              reader)");
                        throw jsonDataExceptionUnexpectedNull3;
                    }
                    mapFromJson = map;
                    num = num2;
                    strFromJson4 = str;
                    strFromJson3 = str2;
                    i10 = -9;
                    break;
                    break;
                case 4:
                    strFromJson3 = this.stringAdapter.fromJson(reader);
                    if (strFromJson3 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull4 = Util.unexpectedNull("c", "c", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull4, "unexpectedNull(\"c\", \"c\", reader)");
                        throw jsonDataExceptionUnexpectedNull4;
                    }
                    mapFromJson = map;
                    num = num2;
                    strFromJson4 = str;
                    break;
                    break;
                case 5:
                    strFromJson4 = this.stringAdapter.fromJson(reader);
                    if (strFromJson4 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull5 = Util.unexpectedNull("i", "i", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull5, "unexpectedNull(\"i\", \"i\", reader)");
                        throw jsonDataExceptionUnexpectedNull5;
                    }
                    mapFromJson = map;
                    num = num2;
                    strFromJson3 = str2;
                    break;
                    break;
                case 6:
                    Integer numFromJson = this.intAdapter.fromJson(reader);
                    if (numFromJson == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull6 = Util.unexpectedNull("s", "s", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull6, "unexpectedNull(\"s\", \"s\", reader)");
                        throw jsonDataExceptionUnexpectedNull6;
                    }
                    num = numFromJson;
                    mapFromJson = map;
                    strFromJson4 = str;
                    strFromJson3 = str2;
                    break;
                    break;
                case 7:
                    strFromJson5 = this.stringAdapter.fromJson(reader);
                    if (strFromJson5 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull7 = Util.unexpectedNull(Constants.KEY, Constants.KEY, reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull7, "unexpectedNull(\"key\", \"key\", reader)");
                        throw jsonDataExceptionUnexpectedNull7;
                    }
                    mapFromJson = map;
                    num = num2;
                    strFromJson4 = str;
                    strFromJson3 = str2;
                    break;
                case 8:
                    strFromJson6 = this.nullableStringAdapter.fromJson(reader);
                    mapFromJson = map;
                    num = num2;
                    strFromJson4 = str;
                    strFromJson3 = str2;
                    break;
                case 9:
                    listFromJson = this.listOfNullableStringAdapter.fromJson(reader);
                    if (listFromJson == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull8 = Util.unexpectedNull("us", "us", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull8, "unexpectedNull(\"us\",\n            \"us\", reader)");
                        throw jsonDataExceptionUnexpectedNull8;
                    }
                    mapFromJson = map;
                    num = num2;
                    strFromJson4 = str;
                    strFromJson3 = str2;
                    break;
                case 10:
                    lFromJson = this.nullableLongAdapter.fromJson(reader);
                    mapFromJson = map;
                    num = num2;
                    strFromJson4 = str;
                    strFromJson3 = str2;
                    break;
                default:
                    mapFromJson = map;
                    num = num2;
                    strFromJson4 = str;
                    strFromJson3 = str2;
                    break;
            }
        }
    }

    @Override // com.squareup.moshi.JsonAdapter
    public void toJson(@NotNull JsonWriter writer, @Nullable MediaImpressionRequestBody value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.beginObject();
        writer.name("banner_ad_id");
        this.stringAdapter.toJson(writer, value_.getBannerAdId());
        writer.name("placement_id");
        this.stringAdapter.toJson(writer, value_.getPlacementId());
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
        return i.g(48, "GeneratedJsonAdapter(MediaImpressionRequestBody)", "StringBuilder(capacity).…builderAction).toString()");
    }
}
