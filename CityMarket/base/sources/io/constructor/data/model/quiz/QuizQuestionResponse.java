package io.constructor.data.model.quiz;

import Dc.a;
import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import io.flutter.BuildConfig;
import java.io.Serializable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.i;

/* JADX INFO: compiled from: QuizQuestionResponse.kt */
/* JADX INFO: loaded from: classes3.dex */
@JsonClass(generateAdapter = BuildConfig.RELEASE)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\tJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003JC\u0010\u0018\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0003\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u001c\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u0012¨\u0006 "}, d2 = {"Lio/constructor/data/model/quiz/QuizQuestionResponse;", "Ljava/io/Serializable;", "nextQuestion", "Lio/constructor/data/model/quiz/QuizQuestion;", "quizVersionId", "", "quizSessionId", "quizId", "rawData", "(Lio/constructor/data/model/quiz/QuizQuestion;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getNextQuestion", "()Lio/constructor/data/model/quiz/QuizQuestion;", "getQuizId", "()Ljava/lang/String;", "getQuizSessionId", "getQuizVersionId", "getRawData", "setRawData", "(Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class QuizQuestionResponse implements Serializable {

    @Nullable
    private final QuizQuestion nextQuestion;

    @NotNull
    private final String quizId;

    @Nullable
    private final String quizSessionId;

    @Nullable
    private final String quizVersionId;

    @Nullable
    private String rawData;

    public QuizQuestionResponse(@Json(name = "next_question") @Nullable QuizQuestion quizQuestion, @Json(name = "quiz_version_id") @Nullable String str, @Json(name = "quiz_session_id") @Nullable String str2, @Json(name = "quiz_id") @NotNull String quizId, @Nullable String str3) {
        Intrinsics.checkNotNullParameter(quizId, "quizId");
        this.nextQuestion = quizQuestion;
        this.quizVersionId = str;
        this.quizSessionId = str2;
        this.quizId = quizId;
        this.rawData = str3;
    }

    public static /* synthetic */ QuizQuestionResponse copy$default(QuizQuestionResponse quizQuestionResponse, QuizQuestion quizQuestion, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            quizQuestion = quizQuestionResponse.nextQuestion;
        }
        if ((i10 & 2) != 0) {
            str = quizQuestionResponse.quizVersionId;
        }
        String str5 = str;
        if ((i10 & 4) != 0) {
            str2 = quizQuestionResponse.quizSessionId;
        }
        String str6 = str2;
        if ((i10 & 8) != 0) {
            str3 = quizQuestionResponse.quizId;
        }
        String str7 = str3;
        if ((i10 & 16) != 0) {
            str4 = quizQuestionResponse.rawData;
        }
        return quizQuestionResponse.copy(quizQuestion, str5, str6, str7, str4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final QuizQuestion getNextQuestion() {
        return this.nextQuestion;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getQuizVersionId() {
        return this.quizVersionId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getQuizSessionId() {
        return this.quizSessionId;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getQuizId() {
        return this.quizId;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRawData() {
        return this.rawData;
    }

    @NotNull
    public final QuizQuestionResponse copy(@Json(name = "next_question") @Nullable QuizQuestion nextQuestion, @Json(name = "quiz_version_id") @Nullable String quizVersionId, @Json(name = "quiz_session_id") @Nullable String quizSessionId, @Json(name = "quiz_id") @NotNull String quizId, @Nullable String rawData) {
        Intrinsics.checkNotNullParameter(quizId, "quizId");
        return new QuizQuestionResponse(nextQuestion, quizVersionId, quizSessionId, quizId, rawData);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuizQuestionResponse)) {
            return false;
        }
        QuizQuestionResponse quizQuestionResponse = (QuizQuestionResponse) other;
        return Intrinsics.a(this.nextQuestion, quizQuestionResponse.nextQuestion) && Intrinsics.a(this.quizVersionId, quizQuestionResponse.quizVersionId) && Intrinsics.a(this.quizSessionId, quizQuestionResponse.quizSessionId) && Intrinsics.a(this.quizId, quizQuestionResponse.quizId) && Intrinsics.a(this.rawData, quizQuestionResponse.rawData);
    }

    @Nullable
    public final QuizQuestion getNextQuestion() {
        return this.nextQuestion;
    }

    @NotNull
    public final String getQuizId() {
        return this.quizId;
    }

    @Nullable
    public final String getQuizSessionId() {
        return this.quizSessionId;
    }

    @Nullable
    public final String getQuizVersionId() {
        return this.quizVersionId;
    }

    @Nullable
    public final String getRawData() {
        return this.rawData;
    }

    public int hashCode() {
        QuizQuestion quizQuestion = this.nextQuestion;
        int iHashCode = (quizQuestion == null ? 0 : quizQuestion.hashCode()) * 31;
        String str = this.quizVersionId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.quizSessionId;
        int iA = i.a((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.quizId);
        String str3 = this.rawData;
        return iA + (str3 != null ? str3.hashCode() : 0);
    }

    public final void setRawData(@Nullable String str) {
        this.rawData = str;
    }

    @NotNull
    public String toString() {
        QuizQuestion quizQuestion = this.nextQuestion;
        String str = this.quizVersionId;
        String str2 = this.quizSessionId;
        String str3 = this.quizId;
        String str4 = this.rawData;
        StringBuilder sb2 = new StringBuilder("QuizQuestionResponse(nextQuestion=");
        sb2.append(quizQuestion);
        sb2.append(", quizVersionId=");
        sb2.append(str);
        sb2.append(", quizSessionId=");
        a.q(sb2, str2, ", quizId=", str3, ", rawData=");
        return p246p8.a.h(str4, ")", sb2);
    }
}
