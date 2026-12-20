package io.constructor.data.model.quiz;

import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.JsonDataException;
import com.squareup.moshi.JsonReader;
import com.squareup.moshi.JsonWriter;
import com.squareup.moshi.Moshi;
import com.squareup.moshi.internal.Util;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.EmptySet;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.i;

/* JADX INFO: compiled from: QuizQuestionResponseJsonAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u001a\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\u0015\u001a\u00020\tH\u0016R\u0016\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lio/constructor/data/model/quiz/QuizQuestionResponseJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lio/constructor/data/model/quiz/QuizQuestionResponse;", "moshi", "Lcom/squareup/moshi/Moshi;", "(Lcom/squareup/moshi/Moshi;)V", "nullableQuizQuestionAdapter", "Lio/constructor/data/model/quiz/QuizQuestion;", "nullableStringAdapter", "", "options", "Lcom/squareup/moshi/JsonReader$Options;", "stringAdapter", "fromJson", "reader", "Lcom/squareup/moshi/JsonReader;", "toJson", "", "writer", "Lcom/squareup/moshi/JsonWriter;", "value_", "toString", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class QuizQuestionResponseJsonAdapter extends JsonAdapter<QuizQuestionResponse> {

    @NotNull
    private final JsonAdapter<QuizQuestion> nullableQuizQuestionAdapter;

    @NotNull
    private final JsonAdapter<String> nullableStringAdapter;

    @NotNull
    private final JsonReader.Options options;

    @NotNull
    private final JsonAdapter<String> stringAdapter;

    public QuizQuestionResponseJsonAdapter(@NotNull Moshi moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        JsonReader.Options optionsOf = JsonReader.Options.of("next_question", "quiz_version_id", "quiz_session_id", "quiz_id", "rawData");
        Intrinsics.checkNotNullExpressionValue(optionsOf, "of(\"next_question\",\n    …d\", \"quiz_id\", \"rawData\")");
        this.options = optionsOf;
        EmptySet emptySet = EmptySet.f31178a;
        JsonAdapter<QuizQuestion> jsonAdapterAdapter = moshi.adapter(QuizQuestion.class, emptySet, "nextQuestion");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "moshi.adapter(QuizQuesti…ptySet(), \"nextQuestion\")");
        this.nullableQuizQuestionAdapter = jsonAdapterAdapter;
        JsonAdapter<String> jsonAdapterAdapter2 = moshi.adapter(String.class, emptySet, "quizVersionId");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter2, "moshi.adapter(String::cl…tySet(), \"quizVersionId\")");
        this.nullableStringAdapter = jsonAdapterAdapter2;
        JsonAdapter<String> jsonAdapterAdapter3 = moshi.adapter(String.class, emptySet, "quizId");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter3, "moshi.adapter(String::cl…ptySet(),\n      \"quizId\")");
        this.stringAdapter = jsonAdapterAdapter3;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.moshi.JsonAdapter
    @NotNull
    public QuizQuestionResponse fromJson(@NotNull JsonReader reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.beginObject();
        QuizQuestion quizQuestionFromJson = null;
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        while (reader.hasNext()) {
            int iSelectName = reader.selectName(this.options);
            if (iSelectName == -1) {
                reader.skipName();
                reader.skipValue();
            } else if (iSelectName == 0) {
                quizQuestionFromJson = this.nullableQuizQuestionAdapter.fromJson(reader);
            } else if (iSelectName == 1) {
                strFromJson = this.nullableStringAdapter.fromJson(reader);
            } else if (iSelectName == 2) {
                strFromJson2 = this.nullableStringAdapter.fromJson(reader);
            } else if (iSelectName == 3) {
                strFromJson3 = this.stringAdapter.fromJson(reader);
                if (strFromJson3 == null) {
                    JsonDataException jsonDataExceptionUnexpectedNull = Util.unexpectedNull("quizId", "quiz_id", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull, "unexpectedNull(\"quizId\",…       \"quiz_id\", reader)");
                    throw jsonDataExceptionUnexpectedNull;
                }
            } else if (iSelectName == 4) {
                strFromJson4 = this.nullableStringAdapter.fromJson(reader);
            }
        }
        reader.endObject();
        if (strFromJson3 != null) {
            return new QuizQuestionResponse(quizQuestionFromJson, strFromJson, strFromJson2, strFromJson3, strFromJson4);
        }
        JsonDataException jsonDataExceptionMissingProperty = Util.missingProperty("quizId", "quiz_id", reader);
        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty, "missingProperty(\"quizId\", \"quiz_id\", reader)");
        throw jsonDataExceptionMissingProperty;
    }

    @Override // com.squareup.moshi.JsonAdapter
    public void toJson(@NotNull JsonWriter writer, @Nullable QuizQuestionResponse value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.beginObject();
        writer.name("next_question");
        this.nullableQuizQuestionAdapter.toJson(writer, value_.getNextQuestion());
        writer.name("quiz_version_id");
        this.nullableStringAdapter.toJson(writer, value_.getQuizVersionId());
        writer.name("quiz_session_id");
        this.nullableStringAdapter.toJson(writer, value_.getQuizSessionId());
        writer.name("quiz_id");
        this.stringAdapter.toJson(writer, value_.getQuizId());
        writer.name("rawData");
        this.nullableStringAdapter.toJson(writer, value_.getRawData());
        writer.endObject();
    }

    @NotNull
    public String toString() {
        return i.g(42, "GeneratedJsonAdapter(QuizQuestionResponse)", "StringBuilder(capacity).…builderAction).toString()");
    }
}
