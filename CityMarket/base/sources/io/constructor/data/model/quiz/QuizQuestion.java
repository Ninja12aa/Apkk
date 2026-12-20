package io.constructor.data.model.quiz;

import Dc.a;
import com.medallia.digital.mobilesdk.S0;
import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import io.flutter.BuildConfig;
import java.io.Serializable;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QuizQuestion.kt */
/* JADX INFO: loaded from: classes3.dex */
@JsonClass(generateAdapter = BuildConfig.RELEASE)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001Bk\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0010\b\u0001\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0014J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0011\u0010#\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003Jt\u0010%\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\n2\u0010\b\u0003\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010&J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0003J\t\u0010+\u001a\u00020\u0003HÖ\u0001J\t\u0010,\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0011¨\u0006-"}, d2 = {"Lio/constructor/data/model/quiz/QuizQuestion;", "Ljava/io/Serializable;", "id", "", "title", "", "description", S0.f24292a, "ctaText", "images", "Lio/constructor/data/model/quiz/QuizImages;", "options", "", "Lio/constructor/data/model/quiz/QuizOption;", "inputPlaceholder", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lio/constructor/data/model/quiz/QuizImages;Ljava/util/List;Ljava/lang/String;)V", "getCtaText", "()Ljava/lang/String;", "getDescription", "getId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getImages", "()Lio/constructor/data/model/quiz/QuizImages;", "getInputPlaceholder", "getOptions", "()Ljava/util/List;", "getTitle", "getType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lio/constructor/data/model/quiz/QuizImages;Ljava/util/List;Ljava/lang/String;)Lio/constructor/data/model/quiz/QuizQuestion;", "equals", "", "other", "", "hashCode", "toString", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class QuizQuestion implements Serializable {

    @Nullable
    private final String ctaText;

    @Nullable
    private final String description;

    @Nullable
    private final Integer id;

    @Nullable
    private final QuizImages images;

    @Nullable
    private final String inputPlaceholder;

    @Nullable
    private final List<QuizOption> options;

    @Nullable
    private final String title;

    @Nullable
    private final String type;

    public QuizQuestion(@Json(name = "id") @Nullable Integer num, @Json(name = "title") @Nullable String str, @Json(name = "description") @Nullable String str2, @Json(name = S0.f24292a) @Nullable String str3, @Json(name = "cta_text") @Nullable String str4, @Json(name = "images") @Nullable QuizImages quizImages, @Json(name = "options") @Nullable List<QuizOption> list, @Json(name = "input_placeholder") @Nullable String str5) {
        this.id = num;
        this.title = str;
        this.description = str2;
        this.type = str3;
        this.ctaText = str4;
        this.images = quizImages;
        this.options = list;
        this.inputPlaceholder = str5;
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCtaText() {
        return this.ctaText;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final QuizImages getImages() {
        return this.images;
    }

    @Nullable
    public final List<QuizOption> component7() {
        return this.options;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getInputPlaceholder() {
        return this.inputPlaceholder;
    }

    @NotNull
    public final QuizQuestion copy(@Json(name = "id") @Nullable Integer id2, @Json(name = "title") @Nullable String title, @Json(name = "description") @Nullable String description, @Json(name = S0.f24292a) @Nullable String type, @Json(name = "cta_text") @Nullable String ctaText, @Json(name = "images") @Nullable QuizImages images, @Json(name = "options") @Nullable List<QuizOption> options, @Json(name = "input_placeholder") @Nullable String inputPlaceholder) {
        return new QuizQuestion(id2, title, description, type, ctaText, images, options, inputPlaceholder);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuizQuestion)) {
            return false;
        }
        QuizQuestion quizQuestion = (QuizQuestion) other;
        return Intrinsics.a(this.id, quizQuestion.id) && Intrinsics.a(this.title, quizQuestion.title) && Intrinsics.a(this.description, quizQuestion.description) && Intrinsics.a(this.type, quizQuestion.type) && Intrinsics.a(this.ctaText, quizQuestion.ctaText) && Intrinsics.a(this.images, quizQuestion.images) && Intrinsics.a(this.options, quizQuestion.options) && Intrinsics.a(this.inputPlaceholder, quizQuestion.inputPlaceholder);
    }

    @Nullable
    public final String getCtaText() {
        return this.ctaText;
    }

    @Nullable
    public final String getDescription() {
        return this.description;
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
    public final String getInputPlaceholder() {
        return this.inputPlaceholder;
    }

    @Nullable
    public final List<QuizOption> getOptions() {
        return this.options;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        Integer num = this.id;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.description;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.type;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.ctaText;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        QuizImages quizImages = this.images;
        int iHashCode6 = (iHashCode5 + (quizImages == null ? 0 : quizImages.hashCode())) * 31;
        List<QuizOption> list = this.options;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        String str5 = this.inputPlaceholder;
        return iHashCode7 + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        Integer num = this.id;
        String str = this.title;
        String str2 = this.description;
        String str3 = this.type;
        String str4 = this.ctaText;
        QuizImages quizImages = this.images;
        List<QuizOption> list = this.options;
        String str5 = this.inputPlaceholder;
        StringBuilder sb2 = new StringBuilder("QuizQuestion(id=");
        sb2.append(num);
        sb2.append(", title=");
        sb2.append(str);
        sb2.append(", description=");
        a.q(sb2, str2, ", type=", str3, ", ctaText=");
        sb2.append(str4);
        sb2.append(", images=");
        sb2.append(quizImages);
        sb2.append(", options=");
        sb2.append(list);
        sb2.append(", inputPlaceholder=");
        sb2.append(str5);
        sb2.append(")");
        return sb2.toString();
    }
}
