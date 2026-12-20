package io.constructor.data.model.quiz;

import B.l;
import Dc.a;
import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import io.flutter.BuildConfig;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.h;
import p183l7.i;

/* JADX INFO: compiled from: QuizResultClickRequestBody.kt */
/* JADX INFO: loaded from: classes3.dex */
@JsonClass(generateAdapter = BuildConfig.RELEASE)
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b9\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u0083\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\f\u001a\u00020\u0003\u0012\n\b\u0001\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0011\u001a\u00020\u0007\u0012\b\b\u0001\u0010\u0012\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0001\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0015\u0012\u0016\b\u0001\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0017\u0012\n\b\u0001\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0001\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u001b\u001a\u0004\u0018\u00010\u001c¢\u0006\u0002\u0010\u001dJ\t\u0010=\u001a\u00020\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\t\u0010B\u001a\u00020\u0007HÆ\u0003J\t\u0010C\u001a\u00020\u0003HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010E\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0015HÆ\u0003J\u0017\u0010F\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0017HÆ\u0003J\u0010\u0010G\u001a\u0004\u0018\u00010\u0019HÆ\u0003¢\u0006\u0002\u0010$J\t\u0010H\u001a\u00020\u0003HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010J\u001a\u0004\u0018\u00010\u001cHÆ\u0003¢\u0006\u0002\u0010\u001fJ\t\u0010K\u001a\u00020\u0003HÆ\u0003J\u0010\u0010L\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010-J\u0010\u0010M\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010-J\u0010\u0010N\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010-J\u0010\u0010O\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010-J\u000b\u0010P\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010Q\u001a\u00020\u0003HÆ\u0003J\u008c\u0002\u0010R\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\f\u001a\u00020\u00032\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\u000f\u001a\u00020\u00032\b\b\u0003\u0010\u0010\u001a\u00020\u00032\b\b\u0003\u0010\u0011\u001a\u00020\u00072\b\b\u0003\u0010\u0012\u001a\u00020\u00032\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00152\u0016\b\u0003\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00172\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0003\u0010\u001a\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÆ\u0001¢\u0006\u0002\u0010SJ\u0013\u0010T\u001a\u00020\u00192\b\u0010U\u001a\u0004\u0018\u00010VHÖ\u0003J\t\u0010W\u001a\u00020\u0007HÖ\u0001J\t\u0010X\u001a\u00020\u0003HÖ\u0001R\u0015\u0010\u001b\u001a\u0004\u0018\u00010\u001c¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001fR\u001f\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0015\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\n\n\u0002\u0010%\u001a\u0004\b#\u0010$R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010'R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010'R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010'R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010'R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010.\u001a\u0004\b,\u0010-R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010'R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010'R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010'R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010.\u001a\u0004\b2\u0010-R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010'R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010.\u001a\u0004\b4\u0010-R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010.\u001a\u0004\b5\u0010-R\u0011\u0010\u0011\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u0010'R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b9\u0010'R\u0019\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0015¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b<\u0010'¨\u0006Y"}, d2 = {"Lio/constructor/data/model/quiz/QuizResultClickRequestBody;", "Ljava/io/Serializable;", "quizId", "", "quizVersionId", "quizSessionId", "resultPage", "", "resultCount", "numResultsPerPage", "resultPositionOnPage", "resultId", "itemId", "itemName", "variationId", "c", "i", "s", Constants.KEY, "ui", "us", "", "analyticsTags", "", "beacon", "", "section", "_dt", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Long;)V", "get_dt", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getAnalyticsTags", "()Ljava/util/Map;", "getBeacon", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getC", "()Ljava/lang/String;", "getI", "getItemId", "getItemName", "getKey", "getNumResultsPerPage", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getQuizId", "getQuizSessionId", "getQuizVersionId", "getResultCount", "getResultId", "getResultPage", "getResultPositionOnPage", "getS", "()I", "getSection", "getUi", "getUs", "()Ljava/util/List;", "getVariationId", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Long;)Lio/constructor/data/model/quiz/QuizResultClickRequestBody;", "equals", "other", "", "hashCode", "toString", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class QuizResultClickRequestBody implements Serializable {

    @Nullable
    private final Long _dt;

    @Nullable
    private final Map<String, String> analyticsTags;

    @Nullable
    private final Boolean beacon;

    @NotNull
    private final String c;

    @NotNull
    private final String i;

    @NotNull
    private final String itemId;

    @Nullable
    private final String itemName;

    @NotNull
    private final String key;

    @Nullable
    private final Integer numResultsPerPage;

    @NotNull
    private final String quizId;

    @NotNull
    private final String quizSessionId;

    @NotNull
    private final String quizVersionId;

    @Nullable
    private final Integer resultCount;

    @Nullable
    private final String resultId;

    @Nullable
    private final Integer resultPage;

    @Nullable
    private final Integer resultPositionOnPage;
    private final int s;

    @Nullable
    private final String section;

    @Nullable
    private final String ui;

    @NotNull
    private final List<String> us;

    @Nullable
    private final String variationId;

    public QuizResultClickRequestBody(@Json(name = "quiz_id") @NotNull String quizId, @Json(name = "quiz_version_id") @NotNull String quizVersionId, @Json(name = "quiz_session_id") @NotNull String quizSessionId, @Json(name = "result_page") @Nullable Integer num, @Json(name = "result_count") @Nullable Integer num2, @Json(name = "num_results_per_page") @Nullable Integer num3, @Json(name = "result_position_on_page") @Nullable Integer num4, @Json(name = "result_id") @Nullable String str, @Json(name = "item_id") @NotNull String itemId, @Json(name = "item_name") @Nullable String str2, @Json(name = "variation_id") @Nullable String str3, @Json(name = "c") @NotNull String c10, @Json(name = "i") @NotNull String i10, @Json(name = "s") int i11, @Json(name = Constants.KEY) @NotNull String key, @Json(name = "ui") @Nullable String str4, @Json(name = "us") @NotNull List<String> us, @Json(name = "analytics_tags") @Nullable Map<String, String> map, @Json(name = "beacon") @Nullable Boolean bool, @Json(name = "section") @Nullable String str5, @Json(name = "_dt") @Nullable Long l9) {
        Intrinsics.checkNotNullParameter(quizId, "quizId");
        Intrinsics.checkNotNullParameter(quizVersionId, "quizVersionId");
        Intrinsics.checkNotNullParameter(quizSessionId, "quizSessionId");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(c10, "c");
        Intrinsics.checkNotNullParameter(i10, "i");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(us, "us");
        this.quizId = quizId;
        this.quizVersionId = quizVersionId;
        this.quizSessionId = quizSessionId;
        this.resultPage = num;
        this.resultCount = num2;
        this.numResultsPerPage = num3;
        this.resultPositionOnPage = num4;
        this.resultId = str;
        this.itemId = itemId;
        this.itemName = str2;
        this.variationId = str3;
        this.c = c10;
        this.i = i10;
        this.s = i11;
        this.key = key;
        this.ui = str4;
        this.us = us;
        this.analyticsTags = map;
        this.beacon = bool;
        this.section = str5;
        this._dt = l9;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getQuizId() {
        return this.quizId;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getItemName() {
        return this.itemName;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getVariationId() {
        return this.variationId;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getC() {
        return this.c;
    }

    @NotNull
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getI() {
        return this.i;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final int getS() {
        return this.s;
    }

    @NotNull
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getUi() {
        return this.ui;
    }

    @NotNull
    public final List<String> component17() {
        return this.us;
    }

    @Nullable
    public final Map<String, String> component18() {
        return this.analyticsTags;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final Boolean getBeacon() {
        return this.beacon;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getQuizVersionId() {
        return this.quizVersionId;
    }

    @Nullable
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getSection() {
        return this.section;
    }

    @Nullable
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final Long get_dt() {
        return this._dt;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getQuizSessionId() {
        return this.quizSessionId;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getResultPage() {
        return this.resultPage;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getResultCount() {
        return this.resultCount;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getNumResultsPerPage() {
        return this.numResultsPerPage;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getResultPositionOnPage() {
        return this.resultPositionOnPage;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getResultId() {
        return this.resultId;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getItemId() {
        return this.itemId;
    }

    @NotNull
    public final QuizResultClickRequestBody copy(@Json(name = "quiz_id") @NotNull String quizId, @Json(name = "quiz_version_id") @NotNull String quizVersionId, @Json(name = "quiz_session_id") @NotNull String quizSessionId, @Json(name = "result_page") @Nullable Integer resultPage, @Json(name = "result_count") @Nullable Integer resultCount, @Json(name = "num_results_per_page") @Nullable Integer numResultsPerPage, @Json(name = "result_position_on_page") @Nullable Integer resultPositionOnPage, @Json(name = "result_id") @Nullable String resultId, @Json(name = "item_id") @NotNull String itemId, @Json(name = "item_name") @Nullable String itemName, @Json(name = "variation_id") @Nullable String variationId, @Json(name = "c") @NotNull String c10, @Json(name = "i") @NotNull String i10, @Json(name = "s") int s10, @Json(name = Constants.KEY) @NotNull String key, @Json(name = "ui") @Nullable String ui, @Json(name = "us") @NotNull List<String> us, @Json(name = "analytics_tags") @Nullable Map<String, String> analyticsTags, @Json(name = "beacon") @Nullable Boolean beacon, @Json(name = "section") @Nullable String section, @Json(name = "_dt") @Nullable Long _dt) {
        Intrinsics.checkNotNullParameter(quizId, "quizId");
        Intrinsics.checkNotNullParameter(quizVersionId, "quizVersionId");
        Intrinsics.checkNotNullParameter(quizSessionId, "quizSessionId");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(c10, "c");
        Intrinsics.checkNotNullParameter(i10, "i");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(us, "us");
        return new QuizResultClickRequestBody(quizId, quizVersionId, quizSessionId, resultPage, resultCount, numResultsPerPage, resultPositionOnPage, resultId, itemId, itemName, variationId, c10, i10, s10, key, ui, us, analyticsTags, beacon, section, _dt);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuizResultClickRequestBody)) {
            return false;
        }
        QuizResultClickRequestBody quizResultClickRequestBody = (QuizResultClickRequestBody) other;
        return Intrinsics.a(this.quizId, quizResultClickRequestBody.quizId) && Intrinsics.a(this.quizVersionId, quizResultClickRequestBody.quizVersionId) && Intrinsics.a(this.quizSessionId, quizResultClickRequestBody.quizSessionId) && Intrinsics.a(this.resultPage, quizResultClickRequestBody.resultPage) && Intrinsics.a(this.resultCount, quizResultClickRequestBody.resultCount) && Intrinsics.a(this.numResultsPerPage, quizResultClickRequestBody.numResultsPerPage) && Intrinsics.a(this.resultPositionOnPage, quizResultClickRequestBody.resultPositionOnPage) && Intrinsics.a(this.resultId, quizResultClickRequestBody.resultId) && Intrinsics.a(this.itemId, quizResultClickRequestBody.itemId) && Intrinsics.a(this.itemName, quizResultClickRequestBody.itemName) && Intrinsics.a(this.variationId, quizResultClickRequestBody.variationId) && Intrinsics.a(this.c, quizResultClickRequestBody.c) && Intrinsics.a(this.i, quizResultClickRequestBody.i) && this.s == quizResultClickRequestBody.s && Intrinsics.a(this.key, quizResultClickRequestBody.key) && Intrinsics.a(this.ui, quizResultClickRequestBody.ui) && Intrinsics.a(this.us, quizResultClickRequestBody.us) && Intrinsics.a(this.analyticsTags, quizResultClickRequestBody.analyticsTags) && Intrinsics.a(this.beacon, quizResultClickRequestBody.beacon) && Intrinsics.a(this.section, quizResultClickRequestBody.section) && Intrinsics.a(this._dt, quizResultClickRequestBody._dt);
    }

    @Nullable
    public final Map<String, String> getAnalyticsTags() {
        return this.analyticsTags;
    }

    @Nullable
    public final Boolean getBeacon() {
        return this.beacon;
    }

    @NotNull
    public final String getC() {
        return this.c;
    }

    @NotNull
    public final String getI() {
        return this.i;
    }

    @NotNull
    public final String getItemId() {
        return this.itemId;
    }

    @Nullable
    public final String getItemName() {
        return this.itemName;
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }

    @Nullable
    public final Integer getNumResultsPerPage() {
        return this.numResultsPerPage;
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
    public final Integer getResultCount() {
        return this.resultCount;
    }

    @Nullable
    public final String getResultId() {
        return this.resultId;
    }

    @Nullable
    public final Integer getResultPage() {
        return this.resultPage;
    }

    @Nullable
    public final Integer getResultPositionOnPage() {
        return this.resultPositionOnPage;
    }

    public final int getS() {
        return this.s;
    }

    @Nullable
    public final String getSection() {
        return this.section;
    }

    @Nullable
    public final String getUi() {
        return this.ui;
    }

    @NotNull
    public final List<String> getUs() {
        return this.us;
    }

    @Nullable
    public final String getVariationId() {
        return this.variationId;
    }

    @Nullable
    public final Long get_dt() {
        return this._dt;
    }

    public int hashCode() {
        int iA = i.a(i.a(this.quizId.hashCode() * 31, 31, this.quizVersionId), 31, this.quizSessionId);
        Integer num = this.resultPage;
        int iHashCode = (iA + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.resultCount;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.numResultsPerPage;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.resultPositionOnPage;
        int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str = this.resultId;
        int iA2 = i.a((iHashCode4 + (str == null ? 0 : str.hashCode())) * 31, 31, this.itemId);
        String str2 = this.itemName;
        int iHashCode5 = (iA2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.variationId;
        int iA3 = i.a(h.e(this.s, i.a(i.a((iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.c), 31, this.i), 31), 31, this.key);
        String str4 = this.ui;
        int iH = a.h((iA3 + (str4 == null ? 0 : str4.hashCode())) * 31, 31, this.us);
        Map<String, String> map = this.analyticsTags;
        int iHashCode6 = (iH + (map == null ? 0 : map.hashCode())) * 31;
        Boolean bool = this.beacon;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str5 = this.section;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Long l9 = this._dt;
        return iHashCode8 + (l9 != null ? l9.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.quizId;
        String str2 = this.quizVersionId;
        String str3 = this.quizSessionId;
        Integer num = this.resultPage;
        Integer num2 = this.resultCount;
        Integer num3 = this.numResultsPerPage;
        Integer num4 = this.resultPositionOnPage;
        String str4 = this.resultId;
        String str5 = this.itemId;
        String str6 = this.itemName;
        String str7 = this.variationId;
        String str8 = this.c;
        String str9 = this.i;
        int i10 = this.s;
        String str10 = this.key;
        String str11 = this.ui;
        List<String> list = this.us;
        Map<String, String> map = this.analyticsTags;
        Boolean bool = this.beacon;
        String str12 = this.section;
        Long l9 = this._dt;
        StringBuilder sbM = l.m("QuizResultClickRequestBody(quizId=", str, ", quizVersionId=", str2, ", quizSessionId=");
        sbM.append(str3);
        sbM.append(", resultPage=");
        sbM.append(num);
        sbM.append(", resultCount=");
        sbM.append(num2);
        sbM.append(", numResultsPerPage=");
        sbM.append(num3);
        sbM.append(", resultPositionOnPage=");
        sbM.append(num4);
        sbM.append(", resultId=");
        sbM.append(str4);
        sbM.append(", itemId=");
        a.q(sbM, str5, ", itemName=", str6, ", variationId=");
        a.q(sbM, str7, ", c=", str8, ", i=");
        sbM.append(str9);
        sbM.append(", s=");
        sbM.append(i10);
        sbM.append(", key=");
        a.q(sbM, str10, ", ui=", str11, ", us=");
        sbM.append(list);
        sbM.append(", analyticsTags=");
        sbM.append(map);
        sbM.append(", beacon=");
        sbM.append(bool);
        sbM.append(", section=");
        sbM.append(str12);
        sbM.append(", _dt=");
        sbM.append(l9);
        sbM.append(")");
        return sbM.toString();
    }
}
