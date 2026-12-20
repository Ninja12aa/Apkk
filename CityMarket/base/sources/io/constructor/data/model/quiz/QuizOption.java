package io.constructor.data.model.quiz;

import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import io.flutter.BuildConfig;
import java.io.Serializable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QuizOption.kt */
/* JADX INFO: loaded from: classes3.dex */
@JsonClass(generateAdapter = BuildConfig.RELEASE)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003J>\u0010\u0018\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lio/constructor/data/model/quiz/QuizOption;", "Ljava/io/Serializable;", "id", "", "value", "", "attribute", "Lio/constructor/data/model/quiz/QuizOptionAttribute;", "images", "Lio/constructor/data/model/quiz/QuizImages;", "(Ljava/lang/Integer;Ljava/lang/String;Lio/constructor/data/model/quiz/QuizOptionAttribute;Lio/constructor/data/model/quiz/QuizImages;)V", "getAttribute", "()Lio/constructor/data/model/quiz/QuizOptionAttribute;", "getId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getImages", "()Lio/constructor/data/model/quiz/QuizImages;", "getValue", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Lio/constructor/data/model/quiz/QuizOptionAttribute;Lio/constructor/data/model/quiz/QuizImages;)Lio/constructor/data/model/quiz/QuizOption;", "equals", "", "other", "", "hashCode", "toString", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class QuizOption implements Serializable {

    @Nullable
    private final QuizOptionAttribute attribute;

    @Nullable
    private final Integer id;

    @Nullable
    private final QuizImages images;

    @Nullable
    private final String value;

    public QuizOption(@Json(name = "id") @Nullable Integer num, @Json(name = "value") @Nullable String str, @Json(name = "attribute") @Nullable QuizOptionAttribute quizOptionAttribute, @Json(name = "images") @Nullable QuizImages quizImages) {
        this.id = num;
        this.value = str;
        this.attribute = quizOptionAttribute;
        this.images = quizImages;
    }

    public static /* synthetic */ QuizOption copy$default(QuizOption quizOption, Integer num, String str, QuizOptionAttribute quizOptionAttribute, QuizImages quizImages, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = quizOption.id;
        }
        if ((i10 & 2) != 0) {
            str = quizOption.value;
        }
        if ((i10 & 4) != 0) {
            quizOptionAttribute = quizOption.attribute;
        }
        if ((i10 & 8) != 0) {
            quizImages = quizOption.images;
        }
        return quizOption.copy(num, str, quizOptionAttribute, quizImages);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final QuizOptionAttribute getAttribute() {
        return this.attribute;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final QuizImages getImages() {
        return this.images;
    }

    @NotNull
    public final QuizOption copy(@Json(name = "id") @Nullable Integer id2, @Json(name = "value") @Nullable String value, @Json(name = "attribute") @Nullable QuizOptionAttribute attribute, @Json(name = "images") @Nullable QuizImages images) {
        return new QuizOption(id2, value, attribute, images);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuizOption)) {
            return false;
        }
        QuizOption quizOption = (QuizOption) other;
        return Intrinsics.a(this.id, quizOption.id) && Intrinsics.a(this.value, quizOption.value) && Intrinsics.a(this.attribute, quizOption.attribute) && Intrinsics.a(this.images, quizOption.images);
    }

    @Nullable
    public final QuizOptionAttribute getAttribute() {
        return this.attribute;
    }

    @Nullable
    public final Integer getId() {
        return this.id;
    }

    @Nullable
    public final QuizImages getImages() {
        return this.images;
    }

    @Nullable
    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        Integer num = this.id;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.value;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        QuizOptionAttribute quizOptionAttribute = this.attribute;
        int iHashCode3 = (iHashCode2 + (quizOptionAttribute == null ? 0 : quizOptionAttribute.hashCode())) * 31;
        QuizImages quizImages = this.images;
        return iHashCode3 + (quizImages != null ? quizImages.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "QuizOption(id=" + this.id + ", value=" + this.value + ", attribute=" + this.attribute + ", images=" + this.images + ")";
    }
}
