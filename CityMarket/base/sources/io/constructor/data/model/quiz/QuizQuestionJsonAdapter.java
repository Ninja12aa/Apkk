package io.constructor.data.model.quiz;

import com.medallia.digital.mobilesdk.S0;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.JsonReader;
import com.squareup.moshi.JsonWriter;
import com.squareup.moshi.Moshi;
import com.squareup.moshi.Types;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.EmptySet;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.i;

/* JADX INFO: compiled from: QuizQuestionJsonAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u001a\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\u0019\u001a\u00020\u000eH\u0016R\u0016\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lio/constructor/data/model/quiz/QuizQuestionJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lio/constructor/data/model/quiz/QuizQuestion;", "moshi", "Lcom/squareup/moshi/Moshi;", "(Lcom/squareup/moshi/Moshi;)V", "nullableIntAdapter", "", "nullableListOfQuizOptionAdapter", "", "Lio/constructor/data/model/quiz/QuizOption;", "nullableQuizImagesAdapter", "Lio/constructor/data/model/quiz/QuizImages;", "nullableStringAdapter", "", "options", "Lcom/squareup/moshi/JsonReader$Options;", "fromJson", "reader", "Lcom/squareup/moshi/JsonReader;", "toJson", "", "writer", "Lcom/squareup/moshi/JsonWriter;", "value_", "toString", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class QuizQuestionJsonAdapter extends JsonAdapter<QuizQuestion> {

    @NotNull
    private final JsonAdapter<Integer> nullableIntAdapter;

    @NotNull
    private final JsonAdapter<List<QuizOption>> nullableListOfQuizOptionAdapter;

    @NotNull
    private final JsonAdapter<QuizImages> nullableQuizImagesAdapter;

    @NotNull
    private final JsonAdapter<String> nullableStringAdapter;

    @NotNull
    private final JsonReader.Options options;

    public QuizQuestionJsonAdapter(@NotNull Moshi moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        JsonReader.Options optionsOf = JsonReader.Options.of("id", "title", "description", S0.f24292a, "cta_text", "images", "options", "input_placeholder");
        Intrinsics.checkNotNullExpressionValue(optionsOf, "of(\"id\", \"title\", \"descr…ns\", \"input_placeholder\")");
        this.options = optionsOf;
        EmptySet emptySet = EmptySet.f31178a;
        JsonAdapter<Integer> jsonAdapterAdapter = moshi.adapter(Integer.class, emptySet, "id");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "moshi.adapter(Int::class…,\n      emptySet(), \"id\")");
        this.nullableIntAdapter = jsonAdapterAdapter;
        JsonAdapter<String> jsonAdapterAdapter2 = moshi.adapter(String.class, emptySet, "title");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter2, "moshi.adapter(String::cl…     emptySet(), \"title\")");
        this.nullableStringAdapter = jsonAdapterAdapter2;
        JsonAdapter<QuizImages> jsonAdapterAdapter3 = moshi.adapter(QuizImages.class, emptySet, "images");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter3, "moshi.adapter(QuizImages…va, emptySet(), \"images\")");
        this.nullableQuizImagesAdapter = jsonAdapterAdapter3;
        JsonAdapter<List<QuizOption>> jsonAdapterAdapter4 = moshi.adapter(Types.newParameterizedType(List.class, QuizOption.class), emptySet, "options");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter4, "moshi.adapter(Types.newP…   emptySet(), \"options\")");
        this.nullableListOfQuizOptionAdapter = jsonAdapterAdapter4;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.moshi.JsonAdapter
    @NotNull
    public QuizQuestion fromJson(@NotNull JsonReader reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.beginObject();
        Integer numFromJson = null;
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        QuizImages quizImagesFromJson = null;
        List<QuizOption> listFromJson = null;
        String strFromJson5 = null;
        while (reader.hasNext()) {
            switch (reader.selectName(this.options)) {
                case -1:
                    reader.skipName();
                    reader.skipValue();
                    break;
                case 0:
                    numFromJson = this.nullableIntAdapter.fromJson(reader);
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
                    strFromJson4 = this.nullableStringAdapter.fromJson(reader);
                    break;
                case 5:
                    quizImagesFromJson = this.nullableQuizImagesAdapter.fromJson(reader);
                    break;
                case 6:
                    listFromJson = this.nullableListOfQuizOptionAdapter.fromJson(reader);
                    break;
                case 7:
                    strFromJson5 = this.nullableStringAdapter.fromJson(reader);
                    break;
            }
        }
        reader.endObject();
        return new QuizQuestion(numFromJson, strFromJson, strFromJson2, strFromJson3, strFromJson4, quizImagesFromJson, listFromJson, strFromJson5);
    }

    @Override // com.squareup.moshi.JsonAdapter
    public void toJson(@NotNull JsonWriter writer, @Nullable QuizQuestion value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.beginObject();
        writer.name("id");
        this.nullableIntAdapter.toJson(writer, value_.getId());
        writer.name("title");
        this.nullableStringAdapter.toJson(writer, value_.getTitle());
        writer.name("description");
        this.nullableStringAdapter.toJson(writer, value_.getDescription());
        writer.name(S0.f24292a);
        this.nullableStringAdapter.toJson(writer, value_.getType());
        writer.name("cta_text");
        this.nullableStringAdapter.toJson(writer, value_.getCtaText());
        writer.name("images");
        this.nullableQuizImagesAdapter.toJson(writer, value_.getImages());
        writer.name("options");
        this.nullableListOfQuizOptionAdapter.toJson(writer, value_.getOptions());
        writer.name("input_placeholder");
        this.nullableStringAdapter.toJson(writer, value_.getInputPlaceholder());
        writer.endObject();
    }

    @NotNull
    public String toString() {
        return i.g(34, "GeneratedJsonAdapter(QuizQuestion)", "StringBuilder(capacity).…builderAction).toString()");
    }
}
