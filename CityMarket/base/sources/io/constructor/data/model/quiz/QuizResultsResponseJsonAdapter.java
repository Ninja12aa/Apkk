package io.constructor.data.model.quiz;

import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.JsonDataException;
import com.squareup.moshi.JsonReader;
import com.squareup.moshi.JsonWriter;
import com.squareup.moshi.Moshi;
import com.squareup.moshi.Types;
import com.squareup.moshi.internal.Util;
import java.lang.reflect.ParameterizedType;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.EmptySet;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.i;

/* JADX INFO: compiled from: QuizResultsResponseJsonAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u001a\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\u0018\u001a\u00020\bH\u0016R \u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00070\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lio/constructor/data/model/quiz/QuizResultsResponseJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lio/constructor/data/model/quiz/QuizResultsResponse;", "moshi", "Lcom/squareup/moshi/Moshi;", "(Lcom/squareup/moshi/Moshi;)V", "mapOfStringAnyAdapter", "", "", "", "nullableStringAdapter", "options", "Lcom/squareup/moshi/JsonReader$Options;", "quizResultsResponseInnerAdapter", "Lio/constructor/data/model/quiz/QuizResultsResponseInner;", "stringAdapter", "fromJson", "reader", "Lcom/squareup/moshi/JsonReader;", "toJson", "", "writer", "Lcom/squareup/moshi/JsonWriter;", "value_", "toString", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class QuizResultsResponseJsonAdapter extends JsonAdapter<QuizResultsResponse> {

    @NotNull
    private final JsonAdapter<Map<String, Object>> mapOfStringAnyAdapter;

    @NotNull
    private final JsonAdapter<String> nullableStringAdapter;

    @NotNull
    private final JsonReader.Options options;

    @NotNull
    private final JsonAdapter<QuizResultsResponseInner> quizResultsResponseInnerAdapter;

    @NotNull
    private final JsonAdapter<String> stringAdapter;

    public QuizResultsResponseJsonAdapter(@NotNull Moshi moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        JsonReader.Options optionsOf = JsonReader.Options.of("request", "response", "result_id", "quiz_version_id", "quiz_session_id", "quiz_id", "rawData");
        Intrinsics.checkNotNullExpressionValue(optionsOf, "of(\"request\", \"response\"…d\", \"quiz_id\", \"rawData\")");
        this.options = optionsOf;
        ParameterizedType parameterizedTypeNewParameterizedType = Types.newParameterizedType(Map.class, String.class, Object.class);
        EmptySet emptySet = EmptySet.f31178a;
        JsonAdapter<Map<String, Object>> jsonAdapterAdapter = moshi.adapter(parameterizedTypeNewParameterizedType, emptySet, "request");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "moshi.adapter(Types.newP…), emptySet(), \"request\")");
        this.mapOfStringAnyAdapter = jsonAdapterAdapter;
        JsonAdapter<QuizResultsResponseInner> jsonAdapterAdapter2 = moshi.adapter(QuizResultsResponseInner.class, emptySet, "response");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter2, "moshi.adapter(QuizResult…, emptySet(), \"response\")");
        this.quizResultsResponseInnerAdapter = jsonAdapterAdapter2;
        JsonAdapter<String> jsonAdapterAdapter3 = moshi.adapter(String.class, emptySet, "resultId");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter3, "moshi.adapter(String::cl…ySet(),\n      \"resultId\")");
        this.stringAdapter = jsonAdapterAdapter3;
        JsonAdapter<String> jsonAdapterAdapter4 = moshi.adapter(String.class, emptySet, "rawData");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter4, "moshi.adapter(String::cl…   emptySet(), \"rawData\")");
        this.nullableStringAdapter = jsonAdapterAdapter4;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.moshi.JsonAdapter
    @NotNull
    public QuizResultsResponse fromJson(@NotNull JsonReader reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.beginObject();
        Map<String, Object> mapFromJson = null;
        QuizResultsResponseInner quizResultsResponseInnerFromJson = null;
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        String str = null;
        String strFromJson4 = null;
        while (true) {
            String str2 = strFromJson4;
            String str3 = str;
            String str4 = strFromJson3;
            String str5 = strFromJson2;
            if (!reader.hasNext()) {
                reader.endObject();
                if (mapFromJson == null) {
                    JsonDataException jsonDataExceptionMissingProperty = Util.missingProperty("request", "request", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty, "missingProperty(\"request\", \"request\", reader)");
                    throw jsonDataExceptionMissingProperty;
                }
                if (quizResultsResponseInnerFromJson == null) {
                    JsonDataException jsonDataExceptionMissingProperty2 = Util.missingProperty("response", "response", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty2, "missingProperty(\"response\", \"response\", reader)");
                    throw jsonDataExceptionMissingProperty2;
                }
                if (strFromJson == null) {
                    JsonDataException jsonDataExceptionMissingProperty3 = Util.missingProperty("resultId", "result_id", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty3, "missingProperty(\"resultId\", \"result_id\", reader)");
                    throw jsonDataExceptionMissingProperty3;
                }
                if (str5 == null) {
                    JsonDataException jsonDataExceptionMissingProperty4 = Util.missingProperty("quizVersionId", "quiz_version_id", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty4, "missingProperty(\"quizVer…quiz_version_id\", reader)");
                    throw jsonDataExceptionMissingProperty4;
                }
                if (str4 == null) {
                    JsonDataException jsonDataExceptionMissingProperty5 = Util.missingProperty("quizSessionId", "quiz_session_id", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty5, "missingProperty(\"quizSes…quiz_session_id\", reader)");
                    throw jsonDataExceptionMissingProperty5;
                }
                if (str3 != null) {
                    return new QuizResultsResponse(mapFromJson, quizResultsResponseInnerFromJson, strFromJson, str5, str4, str3, str2);
                }
                JsonDataException jsonDataExceptionMissingProperty6 = Util.missingProperty("quizId", "quiz_id", reader);
                Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty6, "missingProperty(\"quizId\", \"quiz_id\", reader)");
                throw jsonDataExceptionMissingProperty6;
            }
            switch (reader.selectName(this.options)) {
                case -1:
                    reader.skipName();
                    reader.skipValue();
                    strFromJson4 = str2;
                    str = str3;
                    strFromJson3 = str4;
                    strFromJson2 = str5;
                    break;
                case 0:
                    mapFromJson = this.mapOfStringAnyAdapter.fromJson(reader);
                    if (mapFromJson == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull = Util.unexpectedNull("request", "request", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull, "unexpectedNull(\"request\", \"request\", reader)");
                        throw jsonDataExceptionUnexpectedNull;
                    }
                    strFromJson4 = str2;
                    str = str3;
                    strFromJson3 = str4;
                    strFromJson2 = str5;
                    break;
                case 1:
                    quizResultsResponseInnerFromJson = this.quizResultsResponseInnerAdapter.fromJson(reader);
                    if (quizResultsResponseInnerFromJson == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull2 = Util.unexpectedNull("response", "response", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull2, "unexpectedNull(\"response\", \"response\", reader)");
                        throw jsonDataExceptionUnexpectedNull2;
                    }
                    strFromJson4 = str2;
                    str = str3;
                    strFromJson3 = str4;
                    strFromJson2 = str5;
                    break;
                case 2:
                    strFromJson = this.stringAdapter.fromJson(reader);
                    if (strFromJson == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull3 = Util.unexpectedNull("resultId", "result_id", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull3, "unexpectedNull(\"resultId…     \"result_id\", reader)");
                        throw jsonDataExceptionUnexpectedNull3;
                    }
                    strFromJson4 = str2;
                    str = str3;
                    strFromJson3 = str4;
                    strFromJson2 = str5;
                    break;
                case 3:
                    strFromJson2 = this.stringAdapter.fromJson(reader);
                    if (strFromJson2 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull4 = Util.unexpectedNull("quizVersionId", "quiz_version_id", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull4, "unexpectedNull(\"quizVers…quiz_version_id\", reader)");
                        throw jsonDataExceptionUnexpectedNull4;
                    }
                    strFromJson4 = str2;
                    str = str3;
                    strFromJson3 = str4;
                    break;
                    break;
                case 4:
                    strFromJson3 = this.stringAdapter.fromJson(reader);
                    if (strFromJson3 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull5 = Util.unexpectedNull("quizSessionId", "quiz_session_id", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull5, "unexpectedNull(\"quizSess…quiz_session_id\", reader)");
                        throw jsonDataExceptionUnexpectedNull5;
                    }
                    strFromJson4 = str2;
                    str = str3;
                    strFromJson2 = str5;
                    break;
                    break;
                case 5:
                    String strFromJson5 = this.stringAdapter.fromJson(reader);
                    if (strFromJson5 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull6 = Util.unexpectedNull("quizId", "quiz_id", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull6, "unexpectedNull(\"quizId\",…       \"quiz_id\", reader)");
                        throw jsonDataExceptionUnexpectedNull6;
                    }
                    str = strFromJson5;
                    strFromJson4 = str2;
                    strFromJson3 = str4;
                    strFromJson2 = str5;
                    break;
                    break;
                case 6:
                    strFromJson4 = this.nullableStringAdapter.fromJson(reader);
                    str = str3;
                    strFromJson3 = str4;
                    strFromJson2 = str5;
                    break;
                default:
                    strFromJson4 = str2;
                    str = str3;
                    strFromJson3 = str4;
                    strFromJson2 = str5;
                    break;
            }
        }
    }

    @Override // com.squareup.moshi.JsonAdapter
    public void toJson(@NotNull JsonWriter writer, @Nullable QuizResultsResponse value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.beginObject();
        writer.name("request");
        this.mapOfStringAnyAdapter.toJson(writer, value_.getRequest());
        writer.name("response");
        this.quizResultsResponseInnerAdapter.toJson(writer, value_.getResponse());
        writer.name("result_id");
        this.stringAdapter.toJson(writer, value_.getResultId());
        writer.name("quiz_version_id");
        this.stringAdapter.toJson(writer, value_.getQuizVersionId());
        writer.name("quiz_session_id");
        this.stringAdapter.toJson(writer, value_.getQuizSessionId());
        writer.name("quiz_id");
        this.stringAdapter.toJson(writer, value_.getQuizId());
        writer.name("rawData");
        this.nullableStringAdapter.toJson(writer, value_.getRawData());
        writer.endObject();
    }

    @NotNull
    public String toString() {
        return i.g(41, "GeneratedJsonAdapter(QuizResultsResponse)", "StringBuilder(capacity).…builderAction).toString()");
    }
}
