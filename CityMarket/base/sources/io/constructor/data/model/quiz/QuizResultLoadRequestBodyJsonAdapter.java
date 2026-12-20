package io.constructor.data.model.quiz;

import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.JsonDataException;
import com.squareup.moshi.JsonReader;
import com.squareup.moshi.JsonWriter;
import com.squareup.moshi.Moshi;
import com.squareup.moshi.Types;
import com.squareup.moshi.internal.Util;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.EmptySet;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.i;

/* JADX INFO: compiled from: QuizResultLoadRequestBodyJsonAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u001a\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\u001e\u001a\u00020\nH\u0016R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0010\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00110\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lio/constructor/data/model/quiz/QuizResultLoadRequestBodyJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lio/constructor/data/model/quiz/QuizResultLoadRequestBody;", "moshi", "Lcom/squareup/moshi/Moshi;", "(Lcom/squareup/moshi/Moshi;)V", "intAdapter", "", "listOfNullableStringAdapter", "", "", "nullableBooleanAdapter", "", "nullableIntAdapter", "nullableLongAdapter", "", "nullableMapOfStringStringAdapter", "", "nullableStringAdapter", "options", "Lcom/squareup/moshi/JsonReader$Options;", "stringAdapter", "fromJson", "reader", "Lcom/squareup/moshi/JsonReader;", "toJson", "", "writer", "Lcom/squareup/moshi/JsonWriter;", "value_", "toString", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class QuizResultLoadRequestBodyJsonAdapter extends JsonAdapter<QuizResultLoadRequestBody> {

    @NotNull
    private final JsonAdapter<Integer> intAdapter;

    @NotNull
    private final JsonAdapter<List<String>> listOfNullableStringAdapter;

    @NotNull
    private final JsonAdapter<Boolean> nullableBooleanAdapter;

    @NotNull
    private final JsonAdapter<Integer> nullableIntAdapter;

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

    public QuizResultLoadRequestBodyJsonAdapter(@NotNull Moshi moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        JsonReader.Options optionsOf = JsonReader.Options.of("quiz_id", "quiz_version_id", "quiz_session_id", "url", "result_page", "result_count", "result_id", "c", "i", "s", Constants.KEY, "ui", "us", "analytics_tags", "beacon", "section", "_dt");
        Intrinsics.checkNotNullExpressionValue(optionsOf, "of(\"quiz_id\", \"quiz_vers…eacon\", \"section\", \"_dt\")");
        this.options = optionsOf;
        EmptySet emptySet = EmptySet.f31178a;
        JsonAdapter<String> jsonAdapterAdapter = moshi.adapter(String.class, emptySet, "quizId");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "moshi.adapter(String::cl…ptySet(),\n      \"quizId\")");
        this.stringAdapter = jsonAdapterAdapter;
        JsonAdapter<Integer> jsonAdapterAdapter2 = moshi.adapter(Integer.class, emptySet, "resultPage");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter2, "moshi.adapter(Int::class…emptySet(), \"resultPage\")");
        this.nullableIntAdapter = jsonAdapterAdapter2;
        JsonAdapter<String> jsonAdapterAdapter3 = moshi.adapter(String.class, emptySet, "resultId");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter3, "moshi.adapter(String::cl…  emptySet(), \"resultId\")");
        this.nullableStringAdapter = jsonAdapterAdapter3;
        JsonAdapter<Integer> jsonAdapterAdapter4 = moshi.adapter(Integer.TYPE, emptySet, "s");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter4, "moshi.adapter(Int::class.java, emptySet(), \"s\")");
        this.intAdapter = jsonAdapterAdapter4;
        JsonAdapter<List<String>> jsonAdapterAdapter5 = moshi.adapter(Types.newParameterizedType(List.class, String.class), emptySet, "us");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter5, "moshi.adapter(Types.newP…, emptySet(),\n      \"us\")");
        this.listOfNullableStringAdapter = jsonAdapterAdapter5;
        JsonAdapter<Map<String, String>> jsonAdapterAdapter6 = moshi.adapter(Types.newParameterizedType(Map.class, String.class, String.class), emptySet, "analyticsTags");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter6, "moshi.adapter(Types.newP…tySet(), \"analyticsTags\")");
        this.nullableMapOfStringStringAdapter = jsonAdapterAdapter6;
        JsonAdapter<Boolean> jsonAdapterAdapter7 = moshi.adapter(Boolean.class, emptySet, "beacon");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter7, "moshi.adapter(Boolean::c…pe, emptySet(), \"beacon\")");
        this.nullableBooleanAdapter = jsonAdapterAdapter7;
        JsonAdapter<Long> jsonAdapterAdapter8 = moshi.adapter(Long.class, emptySet, "_dt");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter8, "moshi.adapter(Long::clas…\n      emptySet(), \"_dt\")");
        this.nullableLongAdapter = jsonAdapterAdapter8;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.moshi.JsonAdapter
    @NotNull
    public QuizResultLoadRequestBody fromJson(@NotNull JsonReader reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.beginObject();
        Integer numFromJson = null;
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        Integer numFromJson2 = null;
        Integer numFromJson3 = null;
        String strFromJson5 = null;
        String strFromJson6 = null;
        String strFromJson7 = null;
        String strFromJson8 = null;
        String strFromJson9 = null;
        List<String> listFromJson = null;
        Map<String, String> mapFromJson = null;
        Boolean boolFromJson = null;
        String strFromJson10 = null;
        Long lFromJson = null;
        while (true) {
            String str = strFromJson9;
            String str2 = strFromJson5;
            Integer num = numFromJson3;
            Integer num2 = numFromJson2;
            String str3 = strFromJson8;
            Integer num3 = numFromJson;
            String str4 = strFromJson7;
            String str5 = strFromJson6;
            String str6 = strFromJson4;
            String str7 = strFromJson3;
            String str8 = strFromJson2;
            if (!reader.hasNext()) {
                reader.endObject();
                if (strFromJson == null) {
                    JsonDataException jsonDataExceptionMissingProperty = Util.missingProperty("quizId", "quiz_id", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty, "missingProperty(\"quizId\", \"quiz_id\", reader)");
                    throw jsonDataExceptionMissingProperty;
                }
                if (str8 == null) {
                    JsonDataException jsonDataExceptionMissingProperty2 = Util.missingProperty("quizVersionId", "quiz_version_id", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty2, "missingProperty(\"quizVer…quiz_version_id\", reader)");
                    throw jsonDataExceptionMissingProperty2;
                }
                if (str7 == null) {
                    JsonDataException jsonDataExceptionMissingProperty3 = Util.missingProperty("quizSessionId", "quiz_session_id", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty3, "missingProperty(\"quizSes…quiz_session_id\", reader)");
                    throw jsonDataExceptionMissingProperty3;
                }
                if (str6 == null) {
                    JsonDataException jsonDataExceptionMissingProperty4 = Util.missingProperty("url", "url", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty4, "missingProperty(\"url\", \"url\", reader)");
                    throw jsonDataExceptionMissingProperty4;
                }
                if (str5 == null) {
                    JsonDataException jsonDataExceptionMissingProperty5 = Util.missingProperty("c", "c", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty5, "missingProperty(\"c\", \"c\", reader)");
                    throw jsonDataExceptionMissingProperty5;
                }
                if (str4 == null) {
                    JsonDataException jsonDataExceptionMissingProperty6 = Util.missingProperty("i", "i", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty6, "missingProperty(\"i\", \"i\", reader)");
                    throw jsonDataExceptionMissingProperty6;
                }
                if (num3 == null) {
                    JsonDataException jsonDataExceptionMissingProperty7 = Util.missingProperty("s", "s", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty7, "missingProperty(\"s\", \"s\", reader)");
                    throw jsonDataExceptionMissingProperty7;
                }
                int iIntValue = num3.intValue();
                if (str3 == null) {
                    JsonDataException jsonDataExceptionMissingProperty8 = Util.missingProperty(Constants.KEY, Constants.KEY, reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty8, "missingProperty(\"key\", \"key\", reader)");
                    throw jsonDataExceptionMissingProperty8;
                }
                if (listFromJson != null) {
                    return new QuizResultLoadRequestBody(strFromJson, str8, str7, str6, num2, num, str2, str5, str4, iIntValue, str3, str, listFromJson, mapFromJson, boolFromJson, strFromJson10, lFromJson);
                }
                JsonDataException jsonDataExceptionMissingProperty9 = Util.missingProperty("us", "us", reader);
                Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty9, "missingProperty(\"us\", \"us\", reader)");
                throw jsonDataExceptionMissingProperty9;
            }
            switch (reader.selectName(this.options)) {
                case -1:
                    reader.skipName();
                    reader.skipValue();
                    strFromJson9 = str;
                    strFromJson5 = str2;
                    numFromJson3 = num;
                    numFromJson2 = num2;
                    strFromJson8 = str3;
                    numFromJson = num3;
                    strFromJson7 = str4;
                    strFromJson6 = str5;
                    strFromJson4 = str6;
                    strFromJson3 = str7;
                    strFromJson2 = str8;
                    break;
                case 0:
                    strFromJson = this.stringAdapter.fromJson(reader);
                    if (strFromJson == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull = Util.unexpectedNull("quizId", "quiz_id", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull, "unexpectedNull(\"quizId\",…       \"quiz_id\", reader)");
                        throw jsonDataExceptionUnexpectedNull;
                    }
                    strFromJson9 = str;
                    strFromJson5 = str2;
                    numFromJson3 = num;
                    numFromJson2 = num2;
                    strFromJson8 = str3;
                    numFromJson = num3;
                    strFromJson7 = str4;
                    strFromJson6 = str5;
                    strFromJson4 = str6;
                    strFromJson3 = str7;
                    strFromJson2 = str8;
                    break;
                case 1:
                    strFromJson2 = this.stringAdapter.fromJson(reader);
                    if (strFromJson2 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull2 = Util.unexpectedNull("quizVersionId", "quiz_version_id", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull2, "unexpectedNull(\"quizVers…quiz_version_id\", reader)");
                        throw jsonDataExceptionUnexpectedNull2;
                    }
                    strFromJson9 = str;
                    strFromJson5 = str2;
                    numFromJson3 = num;
                    numFromJson2 = num2;
                    strFromJson8 = str3;
                    numFromJson = num3;
                    strFromJson7 = str4;
                    strFromJson6 = str5;
                    strFromJson4 = str6;
                    strFromJson3 = str7;
                    break;
                    break;
                case 2:
                    strFromJson3 = this.stringAdapter.fromJson(reader);
                    if (strFromJson3 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull3 = Util.unexpectedNull("quizSessionId", "quiz_session_id", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull3, "unexpectedNull(\"quizSess…quiz_session_id\", reader)");
                        throw jsonDataExceptionUnexpectedNull3;
                    }
                    strFromJson9 = str;
                    strFromJson5 = str2;
                    numFromJson3 = num;
                    numFromJson2 = num2;
                    strFromJson8 = str3;
                    numFromJson = num3;
                    strFromJson7 = str4;
                    strFromJson6 = str5;
                    strFromJson4 = str6;
                    strFromJson2 = str8;
                    break;
                    break;
                case 3:
                    strFromJson4 = this.stringAdapter.fromJson(reader);
                    if (strFromJson4 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull4 = Util.unexpectedNull("url", "url", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull4, "unexpectedNull(\"url\", \"url\", reader)");
                        throw jsonDataExceptionUnexpectedNull4;
                    }
                    strFromJson9 = str;
                    strFromJson5 = str2;
                    numFromJson3 = num;
                    numFromJson2 = num2;
                    strFromJson8 = str3;
                    numFromJson = num3;
                    strFromJson7 = str4;
                    strFromJson6 = str5;
                    strFromJson3 = str7;
                    strFromJson2 = str8;
                    break;
                    break;
                case 4:
                    numFromJson2 = this.nullableIntAdapter.fromJson(reader);
                    strFromJson9 = str;
                    strFromJson5 = str2;
                    numFromJson3 = num;
                    strFromJson8 = str3;
                    numFromJson = num3;
                    strFromJson7 = str4;
                    strFromJson6 = str5;
                    strFromJson4 = str6;
                    strFromJson3 = str7;
                    strFromJson2 = str8;
                    break;
                case 5:
                    numFromJson3 = this.nullableIntAdapter.fromJson(reader);
                    strFromJson9 = str;
                    strFromJson5 = str2;
                    numFromJson2 = num2;
                    strFromJson8 = str3;
                    numFromJson = num3;
                    strFromJson7 = str4;
                    strFromJson6 = str5;
                    strFromJson4 = str6;
                    strFromJson3 = str7;
                    strFromJson2 = str8;
                    break;
                case 6:
                    strFromJson5 = this.nullableStringAdapter.fromJson(reader);
                    strFromJson9 = str;
                    numFromJson3 = num;
                    numFromJson2 = num2;
                    strFromJson8 = str3;
                    numFromJson = num3;
                    strFromJson7 = str4;
                    strFromJson6 = str5;
                    strFromJson4 = str6;
                    strFromJson3 = str7;
                    strFromJson2 = str8;
                    break;
                case 7:
                    strFromJson6 = this.stringAdapter.fromJson(reader);
                    if (strFromJson6 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull5 = Util.unexpectedNull("c", "c", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull5, "unexpectedNull(\"c\", \"c\", reader)");
                        throw jsonDataExceptionUnexpectedNull5;
                    }
                    strFromJson9 = str;
                    strFromJson5 = str2;
                    numFromJson3 = num;
                    numFromJson2 = num2;
                    strFromJson8 = str3;
                    numFromJson = num3;
                    strFromJson7 = str4;
                    strFromJson4 = str6;
                    strFromJson3 = str7;
                    strFromJson2 = str8;
                    break;
                    break;
                case 8:
                    strFromJson7 = this.stringAdapter.fromJson(reader);
                    if (strFromJson7 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull6 = Util.unexpectedNull("i", "i", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull6, "unexpectedNull(\"i\", \"i\", reader)");
                        throw jsonDataExceptionUnexpectedNull6;
                    }
                    strFromJson9 = str;
                    strFromJson5 = str2;
                    numFromJson3 = num;
                    numFromJson2 = num2;
                    strFromJson8 = str3;
                    numFromJson = num3;
                    strFromJson6 = str5;
                    strFromJson4 = str6;
                    strFromJson3 = str7;
                    strFromJson2 = str8;
                    break;
                    break;
                case 9:
                    numFromJson = this.intAdapter.fromJson(reader);
                    if (numFromJson == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull7 = Util.unexpectedNull("s", "s", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull7, "unexpectedNull(\"s\", \"s\", reader)");
                        throw jsonDataExceptionUnexpectedNull7;
                    }
                    strFromJson9 = str;
                    strFromJson5 = str2;
                    numFromJson3 = num;
                    numFromJson2 = num2;
                    strFromJson8 = str3;
                    strFromJson7 = str4;
                    strFromJson6 = str5;
                    strFromJson4 = str6;
                    strFromJson3 = str7;
                    strFromJson2 = str8;
                    break;
                    break;
                case 10:
                    strFromJson8 = this.stringAdapter.fromJson(reader);
                    if (strFromJson8 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull8 = Util.unexpectedNull(Constants.KEY, Constants.KEY, reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull8, "unexpectedNull(\"key\", \"key\",\n            reader)");
                        throw jsonDataExceptionUnexpectedNull8;
                    }
                    strFromJson9 = str;
                    strFromJson5 = str2;
                    numFromJson3 = num;
                    numFromJson2 = num2;
                    numFromJson = num3;
                    strFromJson7 = str4;
                    strFromJson6 = str5;
                    strFromJson4 = str6;
                    strFromJson3 = str7;
                    strFromJson2 = str8;
                    break;
                    break;
                case 11:
                    strFromJson9 = this.nullableStringAdapter.fromJson(reader);
                    strFromJson5 = str2;
                    numFromJson3 = num;
                    numFromJson2 = num2;
                    strFromJson8 = str3;
                    numFromJson = num3;
                    strFromJson7 = str4;
                    strFromJson6 = str5;
                    strFromJson4 = str6;
                    strFromJson3 = str7;
                    strFromJson2 = str8;
                    break;
                case 12:
                    listFromJson = this.listOfNullableStringAdapter.fromJson(reader);
                    if (listFromJson == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull9 = Util.unexpectedNull("us", "us", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull9, "unexpectedNull(\"us\",\n            \"us\", reader)");
                        throw jsonDataExceptionUnexpectedNull9;
                    }
                    strFromJson9 = str;
                    strFromJson5 = str2;
                    numFromJson3 = num;
                    numFromJson2 = num2;
                    strFromJson8 = str3;
                    numFromJson = num3;
                    strFromJson7 = str4;
                    strFromJson6 = str5;
                    strFromJson4 = str6;
                    strFromJson3 = str7;
                    strFromJson2 = str8;
                    break;
                case 13:
                    mapFromJson = this.nullableMapOfStringStringAdapter.fromJson(reader);
                    strFromJson9 = str;
                    strFromJson5 = str2;
                    numFromJson3 = num;
                    numFromJson2 = num2;
                    strFromJson8 = str3;
                    numFromJson = num3;
                    strFromJson7 = str4;
                    strFromJson6 = str5;
                    strFromJson4 = str6;
                    strFromJson3 = str7;
                    strFromJson2 = str8;
                    break;
                case 14:
                    boolFromJson = this.nullableBooleanAdapter.fromJson(reader);
                    strFromJson9 = str;
                    strFromJson5 = str2;
                    numFromJson3 = num;
                    numFromJson2 = num2;
                    strFromJson8 = str3;
                    numFromJson = num3;
                    strFromJson7 = str4;
                    strFromJson6 = str5;
                    strFromJson4 = str6;
                    strFromJson3 = str7;
                    strFromJson2 = str8;
                    break;
                case 15:
                    strFromJson10 = this.nullableStringAdapter.fromJson(reader);
                    strFromJson9 = str;
                    strFromJson5 = str2;
                    numFromJson3 = num;
                    numFromJson2 = num2;
                    strFromJson8 = str3;
                    numFromJson = num3;
                    strFromJson7 = str4;
                    strFromJson6 = str5;
                    strFromJson4 = str6;
                    strFromJson3 = str7;
                    strFromJson2 = str8;
                    break;
                case 16:
                    lFromJson = this.nullableLongAdapter.fromJson(reader);
                    strFromJson9 = str;
                    strFromJson5 = str2;
                    numFromJson3 = num;
                    numFromJson2 = num2;
                    strFromJson8 = str3;
                    numFromJson = num3;
                    strFromJson7 = str4;
                    strFromJson6 = str5;
                    strFromJson4 = str6;
                    strFromJson3 = str7;
                    strFromJson2 = str8;
                    break;
                default:
                    strFromJson9 = str;
                    strFromJson5 = str2;
                    numFromJson3 = num;
                    numFromJson2 = num2;
                    strFromJson8 = str3;
                    numFromJson = num3;
                    strFromJson7 = str4;
                    strFromJson6 = str5;
                    strFromJson4 = str6;
                    strFromJson3 = str7;
                    strFromJson2 = str8;
                    break;
            }
        }
    }

    @Override // com.squareup.moshi.JsonAdapter
    public void toJson(@NotNull JsonWriter writer, @Nullable QuizResultLoadRequestBody value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.beginObject();
        writer.name("quiz_id");
        this.stringAdapter.toJson(writer, value_.getQuizId());
        writer.name("quiz_version_id");
        this.stringAdapter.toJson(writer, value_.getQuizVersionId());
        writer.name("quiz_session_id");
        this.stringAdapter.toJson(writer, value_.getQuizSessionId());
        writer.name("url");
        this.stringAdapter.toJson(writer, value_.getUrl());
        writer.name("result_page");
        this.nullableIntAdapter.toJson(writer, value_.getResultPage());
        writer.name("result_count");
        this.nullableIntAdapter.toJson(writer, value_.getResultCount());
        writer.name("result_id");
        this.nullableStringAdapter.toJson(writer, value_.getResultId());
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
        writer.name("analytics_tags");
        this.nullableMapOfStringStringAdapter.toJson(writer, value_.getAnalyticsTags());
        writer.name("beacon");
        this.nullableBooleanAdapter.toJson(writer, value_.getBeacon());
        writer.name("section");
        this.nullableStringAdapter.toJson(writer, value_.getSection());
        writer.name("_dt");
        this.nullableLongAdapter.toJson(writer, value_.get_dt());
        writer.endObject();
    }

    @NotNull
    public String toString() {
        return i.g(47, "GeneratedJsonAdapter(QuizResultLoadRequestBody)", "StringBuilder(capacity).…builderAction).toString()");
    }
}
