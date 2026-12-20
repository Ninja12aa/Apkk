package io.constructor.data.model.quiz;

import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.JsonReader;
import com.squareup.moshi.JsonWriter;
import com.squareup.moshi.Moshi;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.EmptySet;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.i;

/* JADX INFO: compiled from: QuizOptionJsonAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u001a\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\u0018\u001a\u00020\rH\u0016R\u0016\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lio/constructor/data/model/quiz/QuizOptionJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lio/constructor/data/model/quiz/QuizOption;", "moshi", "Lcom/squareup/moshi/Moshi;", "(Lcom/squareup/moshi/Moshi;)V", "nullableIntAdapter", "", "nullableQuizImagesAdapter", "Lio/constructor/data/model/quiz/QuizImages;", "nullableQuizOptionAttributeAdapter", "Lio/constructor/data/model/quiz/QuizOptionAttribute;", "nullableStringAdapter", "", "options", "Lcom/squareup/moshi/JsonReader$Options;", "fromJson", "reader", "Lcom/squareup/moshi/JsonReader;", "toJson", "", "writer", "Lcom/squareup/moshi/JsonWriter;", "value_", "toString", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class QuizOptionJsonAdapter extends JsonAdapter<QuizOption> {

    @NotNull
    private final JsonAdapter<Integer> nullableIntAdapter;

    @NotNull
    private final JsonAdapter<QuizImages> nullableQuizImagesAdapter;

    @NotNull
    private final JsonAdapter<QuizOptionAttribute> nullableQuizOptionAttributeAdapter;

    @NotNull
    private final JsonAdapter<String> nullableStringAdapter;

    @NotNull
    private final JsonReader.Options options;

    public QuizOptionJsonAdapter(@NotNull Moshi moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        JsonReader.Options optionsOf = JsonReader.Options.of("id", "value", "attribute", "images");
        Intrinsics.checkNotNullExpressionValue(optionsOf, "of(\"id\", \"value\", \"attribute\",\n      \"images\")");
        this.options = optionsOf;
        EmptySet emptySet = EmptySet.f31178a;
        JsonAdapter<Integer> jsonAdapterAdapter = moshi.adapter(Integer.class, emptySet, "id");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "moshi.adapter(Int::class…,\n      emptySet(), \"id\")");
        this.nullableIntAdapter = jsonAdapterAdapter;
        JsonAdapter<String> jsonAdapterAdapter2 = moshi.adapter(String.class, emptySet, "value");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter2, "moshi.adapter(String::cl…     emptySet(), \"value\")");
        this.nullableStringAdapter = jsonAdapterAdapter2;
        JsonAdapter<QuizOptionAttribute> jsonAdapterAdapter3 = moshi.adapter(QuizOptionAttribute.class, emptySet, "attribute");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter3, "moshi.adapter(QuizOption… emptySet(), \"attribute\")");
        this.nullableQuizOptionAttributeAdapter = jsonAdapterAdapter3;
        JsonAdapter<QuizImages> jsonAdapterAdapter4 = moshi.adapter(QuizImages.class, emptySet, "images");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter4, "moshi.adapter(QuizImages…va, emptySet(), \"images\")");
        this.nullableQuizImagesAdapter = jsonAdapterAdapter4;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.moshi.JsonAdapter
    @NotNull
    public QuizOption fromJson(@NotNull JsonReader reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.beginObject();
        Integer numFromJson = null;
        String strFromJson = null;
        QuizOptionAttribute quizOptionAttributeFromJson = null;
        QuizImages quizImagesFromJson = null;
        while (reader.hasNext()) {
            int iSelectName = reader.selectName(this.options);
            if (iSelectName == -1) {
                reader.skipName();
                reader.skipValue();
            } else if (iSelectName == 0) {
                numFromJson = this.nullableIntAdapter.fromJson(reader);
            } else if (iSelectName == 1) {
                strFromJson = this.nullableStringAdapter.fromJson(reader);
            } else if (iSelectName == 2) {
                quizOptionAttributeFromJson = this.nullableQuizOptionAttributeAdapter.fromJson(reader);
            } else if (iSelectName == 3) {
                quizImagesFromJson = this.nullableQuizImagesAdapter.fromJson(reader);
            }
        }
        reader.endObject();
        return new QuizOption(numFromJson, strFromJson, quizOptionAttributeFromJson, quizImagesFromJson);
    }

    @Override // com.squareup.moshi.JsonAdapter
    public void toJson(@NotNull JsonWriter writer, @Nullable QuizOption value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.beginObject();
        writer.name("id");
        this.nullableIntAdapter.toJson(writer, value_.getId());
        writer.name("value");
        this.nullableStringAdapter.toJson(writer, value_.getValue());
        writer.name("attribute");
        this.nullableQuizOptionAttributeAdapter.toJson(writer, value_.getAttribute());
        writer.name("images");
        this.nullableQuizImagesAdapter.toJson(writer, value_.getImages());
        writer.endObject();
    }

    @NotNull
    public String toString() {
        return i.g(32, "GeneratedJsonAdapter(QuizOption)", "StringBuilder(capacity).…builderAction).toString()");
    }
}
