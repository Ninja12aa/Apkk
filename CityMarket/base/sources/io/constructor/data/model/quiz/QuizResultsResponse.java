package io.constructor.data.model.quiz;

import Dc.a;
import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import io.flutter.BuildConfig;
import java.io.Serializable;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.i;

/* JADX INFO: compiled from: QuizResultsResponse.kt */
/* JADX INFO: loaded from: classes3.dex */
@JsonClass(generateAdapter = BuildConfig.RELEASE)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\u0014\b\u0001\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0001\u0010\b\u001a\u00020\u0004\u0012\b\b\u0001\u0010\t\u001a\u00020\u0004\u0012\b\b\u0001\u0010\n\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u000b\u001a\u00020\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\rJ\u0015\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0004HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0004HÆ\u0003J]\u0010!\u001a\u00020\u00002\u0014\b\u0003\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u00072\b\b\u0003\u0010\b\u001a\u00020\u00042\b\b\u0003\u0010\t\u001a\u00020\u00042\b\b\u0003\u0010\n\u001a\u00020\u00042\b\b\u0003\u0010\u000b\u001a\u00020\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0005HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0004HÖ\u0001R\u0011\u0010\u000b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\n\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u000f¨\u0006("}, d2 = {"Lio/constructor/data/model/quiz/QuizResultsResponse;", "Ljava/io/Serializable;", "request", "", "", "", "response", "Lio/constructor/data/model/quiz/QuizResultsResponseInner;", "resultId", "quizVersionId", "quizSessionId", "quizId", "rawData", "(Ljava/util/Map;Lio/constructor/data/model/quiz/QuizResultsResponseInner;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getQuizId", "()Ljava/lang/String;", "getQuizSessionId", "getQuizVersionId", "getRawData", "setRawData", "(Ljava/lang/String;)V", "getRequest", "()Ljava/util/Map;", "getResponse", "()Lio/constructor/data/model/quiz/QuizResultsResponseInner;", "getResultId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class QuizResultsResponse implements Serializable {

    @NotNull
    private final String quizId;

    @NotNull
    private final String quizSessionId;

    @NotNull
    private final String quizVersionId;

    @Nullable
    private String rawData;

    @NotNull
    private final Map<String, Object> request;

    @NotNull
    private final QuizResultsResponseInner response;

    @NotNull
    private final String resultId;

    public QuizResultsResponse(@Json(name = "request") @NotNull Map<String, ? extends Object> request, @Json(name = "response") @NotNull QuizResultsResponseInner response, @Json(name = "result_id") @NotNull String resultId, @Json(name = "quiz_version_id") @NotNull String quizVersionId, @Json(name = "quiz_session_id") @NotNull String quizSessionId, @Json(name = "quiz_id") @NotNull String quizId, @Nullable String str) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(resultId, "resultId");
        Intrinsics.checkNotNullParameter(quizVersionId, "quizVersionId");
        Intrinsics.checkNotNullParameter(quizSessionId, "quizSessionId");
        Intrinsics.checkNotNullParameter(quizId, "quizId");
        this.request = request;
        this.response = response;
        this.resultId = resultId;
        this.quizVersionId = quizVersionId;
        this.quizSessionId = quizSessionId;
        this.quizId = quizId;
        this.rawData = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ QuizResultsResponse copy$default(QuizResultsResponse quizResultsResponse, Map map, QuizResultsResponseInner quizResultsResponseInner, String str, String str2, String str3, String str4, String str5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            map = quizResultsResponse.request;
        }
        if ((i10 & 2) != 0) {
            quizResultsResponseInner = quizResultsResponse.response;
        }
        QuizResultsResponseInner quizResultsResponseInner2 = quizResultsResponseInner;
        if ((i10 & 4) != 0) {
            str = quizResultsResponse.resultId;
        }
        String str6 = str;
        if ((i10 & 8) != 0) {
            str2 = quizResultsResponse.quizVersionId;
        }
        String str7 = str2;
        if ((i10 & 16) != 0) {
            str3 = quizResultsResponse.quizSessionId;
        }
        String str8 = str3;
        if ((i10 & 32) != 0) {
            str4 = quizResultsResponse.quizId;
        }
        String str9 = str4;
        if ((i10 & 64) != 0) {
            str5 = quizResultsResponse.rawData;
        }
        return quizResultsResponse.copy(map, quizResultsResponseInner2, str6, str7, str8, str9, str5);
    }

    @NotNull
    public final Map<String, Object> component1() {
        return this.request;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final QuizResultsResponseInner getResponse() {
        return this.response;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getResultId() {
        return this.resultId;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getQuizVersionId() {
        return this.quizVersionId;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getQuizSessionId() {
        return this.quizSessionId;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getQuizId() {
        return this.quizId;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getRawData() {
        return this.rawData;
    }

    @NotNull
    public final QuizResultsResponse copy(@Json(name = "request") @NotNull Map<String, ? extends Object> request, @Json(name = "response") @NotNull QuizResultsResponseInner response, @Json(name = "result_id") @NotNull String resultId, @Json(name = "quiz_version_id") @NotNull String quizVersionId, @Json(name = "quiz_session_id") @NotNull String quizSessionId, @Json(name = "quiz_id") @NotNull String quizId, @Nullable String rawData) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(resultId, "resultId");
        Intrinsics.checkNotNullParameter(quizVersionId, "quizVersionId");
        Intrinsics.checkNotNullParameter(quizSessionId, "quizSessionId");
        Intrinsics.checkNotNullParameter(quizId, "quizId");
        return new QuizResultsResponse(request, response, resultId, quizVersionId, quizSessionId, quizId, rawData);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuizResultsResponse)) {
            return false;
        }
        QuizResultsResponse quizResultsResponse = (QuizResultsResponse) other;
        return Intrinsics.a(this.request, quizResultsResponse.request) && Intrinsics.a(this.response, quizResultsResponse.response) && Intrinsics.a(this.resultId, quizResultsResponse.resultId) && Intrinsics.a(this.quizVersionId, quizResultsResponse.quizVersionId) && Intrinsics.a(this.quizSessionId, quizResultsResponse.quizSessionId) && Intrinsics.a(this.quizId, quizResultsResponse.quizId) && Intrinsics.a(this.rawData, quizResultsResponse.rawData);
    }

    @NotNull
    public final String getQuizId() {
        return this.quizId;
    }

    @NotNull
    public final String getQuizSessionId() {
        return this.quizSessionId;
    }

    @NotNull
    public final String getQuizVersionId() {
        return this.quizVersionId;
    }

    @Nullable
    public final String getRawData() {
        return this.rawData;
    }

    @NotNull
    public final Map<String, Object> getRequest() {
        return this.request;
    }

    @NotNull
    public final QuizResultsResponseInner getResponse() {
        return this.response;
    }

    @NotNull
    public final String getResultId() {
        return this.resultId;
    }

    public int hashCode() {
        int iA = i.a(i.a(i.a(i.a((this.response.hashCode() + (this.request.hashCode() * 31)) * 31, 31, this.resultId), 31, this.quizVersionId), 31, this.quizSessionId), 31, this.quizId);
        String str = this.rawData;
        return iA + (str == null ? 0 : str.hashCode());
    }

    public final void setRawData(@Nullable String str) {
        this.rawData = str;
    }

    @NotNull
    public String toString() {
        Map<String, Object> map = this.request;
        QuizResultsResponseInner quizResultsResponseInner = this.response;
        String str = this.resultId;
        String str2 = this.quizVersionId;
        String str3 = this.quizSessionId;
        String str4 = this.quizId;
        String str5 = this.rawData;
        StringBuilder sb2 = new StringBuilder("QuizResultsResponse(request=");
        sb2.append(map);
        sb2.append(", response=");
        sb2.append(quizResultsResponseInner);
        sb2.append(", resultId=");
        a.q(sb2, str, ", quizVersionId=", str2, ", quizSessionId=");
        a.q(sb2, str3, ", quizId=", str4, ", rawData=");
        return p246p8.a.h(str5, ")", sb2);
    }
}
