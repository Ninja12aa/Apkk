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

/* JADX INFO: compiled from: QuizResultLoadRequestBody.kt */
/* JADX INFO: loaded from: classes3.dex */
@JsonClass(generateAdapter = BuildConfig.RELEASE)
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b1\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001BÓ\u0001\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0001\u0010\f\u001a\u00020\u0003\u0012\b\b\u0001\u0010\r\u001a\u00020\b\u0012\b\b\u0001\u0010\u000e\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0001\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0011\u0012\u0016\b\u0001\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0013\u0012\n\b\u0001\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0001\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\u0002\u0010\u0019J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\bHÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u00109\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0011HÆ\u0003J\u0017\u0010:\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0013HÆ\u0003J\u0010\u0010;\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0002\u0010 J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010=\u001a\u0004\u0018\u00010\u0018HÆ\u0003¢\u0006\u0002\u0010\u001bJ\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\u0010\u0010A\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010*J\u0010\u0010B\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010*J\u000b\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010D\u001a\u00020\u0003HÆ\u0003J\t\u0010E\u001a\u00020\u0003HÆ\u0003JÜ\u0001\u0010F\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\u000b\u001a\u00020\u00032\b\b\u0003\u0010\f\u001a\u00020\u00032\b\b\u0003\u0010\r\u001a\u00020\b2\b\b\u0003\u0010\u000e\u001a\u00020\u00032\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00112\u0016\b\u0003\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00132\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÆ\u0001¢\u0006\u0002\u0010GJ\u0013\u0010H\u001a\u00020\u00152\b\u0010I\u001a\u0004\u0018\u00010JHÖ\u0003J\t\u0010K\u001a\u00020\bHÖ\u0001J\t\u0010L\u001a\u00020\u0003HÖ\u0001R\u0015\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u001f\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010#R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010#R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010#R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010#R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010#R\u0015\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010+\u001a\u0004\b)\u0010*R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010#R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010+\u001a\u0004\b-\u0010*R\u0011\u0010\r\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010#R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010#R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010#R\u0019\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0011¢\u0006\b\n\u0000\u001a\u0004\b3\u00104¨\u0006M"}, d2 = {"Lio/constructor/data/model/quiz/QuizResultLoadRequestBody;", "Ljava/io/Serializable;", "quizId", "", "quizVersionId", "quizSessionId", "url", "resultPage", "", "resultCount", "resultId", "c", "i", "s", Constants.KEY, "ui", "us", "", "analyticsTags", "", "beacon", "", "section", "_dt", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Long;)V", "get_dt", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getAnalyticsTags", "()Ljava/util/Map;", "getBeacon", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getC", "()Ljava/lang/String;", "getI", "getKey", "getQuizId", "getQuizSessionId", "getQuizVersionId", "getResultCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getResultId", "getResultPage", "getS", "()I", "getSection", "getUi", "getUrl", "getUs", "()Ljava/util/List;", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Long;)Lio/constructor/data/model/quiz/QuizResultLoadRequestBody;", "equals", "other", "", "hashCode", "toString", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class QuizResultLoadRequestBody implements Serializable {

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
    private final String key;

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
    private final int s;

    @Nullable
    private final String section;

    @Nullable
    private final String ui;

    @NotNull
    private final String url;

    @NotNull
    private final List<String> us;

    public QuizResultLoadRequestBody(@Json(name = "quiz_id") @NotNull String quizId, @Json(name = "quiz_version_id") @NotNull String quizVersionId, @Json(name = "quiz_session_id") @NotNull String quizSessionId, @Json(name = "url") @NotNull String url, @Json(name = "result_page") @Nullable Integer num, @Json(name = "result_count") @Nullable Integer num2, @Json(name = "result_id") @Nullable String str, @Json(name = "c") @NotNull String c10, @Json(name = "i") @NotNull String i10, @Json(name = "s") int i11, @Json(name = Constants.KEY) @NotNull String key, @Json(name = "ui") @Nullable String str2, @Json(name = "us") @NotNull List<String> us, @Json(name = "analytics_tags") @Nullable Map<String, String> map, @Json(name = "beacon") @Nullable Boolean bool, @Json(name = "section") @Nullable String str3, @Json(name = "_dt") @Nullable Long l9) {
        Intrinsics.checkNotNullParameter(quizId, "quizId");
        Intrinsics.checkNotNullParameter(quizVersionId, "quizVersionId");
        Intrinsics.checkNotNullParameter(quizSessionId, "quizSessionId");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(c10, "c");
        Intrinsics.checkNotNullParameter(i10, "i");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(us, "us");
        this.quizId = quizId;
        this.quizVersionId = quizVersionId;
        this.quizSessionId = quizSessionId;
        this.url = url;
        this.resultPage = num;
        this.resultCount = num2;
        this.resultId = str;
        this.c = c10;
        this.i = i10;
        this.s = i11;
        this.key = key;
        this.ui = str2;
        this.us = us;
        this.analyticsTags = map;
        this.beacon = bool;
        this.section = str3;
        this._dt = l9;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getQuizId() {
        return this.quizId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getS() {
        return this.s;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getUi() {
        return this.ui;
    }

    @NotNull
    public final List<String> component13() {
        return this.us;
    }

    @Nullable
    public final Map<String, String> component14() {
        return this.analyticsTags;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Boolean getBeacon() {
        return this.beacon;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getSection() {
        return this.section;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Long get_dt() {
        return this._dt;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getQuizVersionId() {
        return this.quizVersionId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getQuizSessionId() {
        return this.quizSessionId;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getResultPage() {
        return this.resultPage;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getResultCount() {
        return this.resultCount;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getResultId() {
        return this.resultId;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getC() {
        return this.c;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getI() {
        return this.i;
    }

    @NotNull
    public final QuizResultLoadRequestBody copy(@Json(name = "quiz_id") @NotNull String quizId, @Json(name = "quiz_version_id") @NotNull String quizVersionId, @Json(name = "quiz_session_id") @NotNull String quizSessionId, @Json(name = "url") @NotNull String url, @Json(name = "result_page") @Nullable Integer resultPage, @Json(name = "result_count") @Nullable Integer resultCount, @Json(name = "result_id") @Nullable String resultId, @Json(name = "c") @NotNull String c10, @Json(name = "i") @NotNull String i10, @Json(name = "s") int s10, @Json(name = Constants.KEY) @NotNull String key, @Json(name = "ui") @Nullable String ui, @Json(name = "us") @NotNull List<String> us, @Json(name = "analytics_tags") @Nullable Map<String, String> analyticsTags, @Json(name = "beacon") @Nullable Boolean beacon, @Json(name = "section") @Nullable String section, @Json(name = "_dt") @Nullable Long _dt) {
        Intrinsics.checkNotNullParameter(quizId, "quizId");
        Intrinsics.checkNotNullParameter(quizVersionId, "quizVersionId");
        Intrinsics.checkNotNullParameter(quizSessionId, "quizSessionId");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(c10, "c");
        Intrinsics.checkNotNullParameter(i10, "i");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(us, "us");
        return new QuizResultLoadRequestBody(quizId, quizVersionId, quizSessionId, url, resultPage, resultCount, resultId, c10, i10, s10, key, ui, us, analyticsTags, beacon, section, _dt);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuizResultLoadRequestBody)) {
            return false;
        }
        QuizResultLoadRequestBody quizResultLoadRequestBody = (QuizResultLoadRequestBody) other;
        return Intrinsics.a(this.quizId, quizResultLoadRequestBody.quizId) && Intrinsics.a(this.quizVersionId, quizResultLoadRequestBody.quizVersionId) && Intrinsics.a(this.quizSessionId, quizResultLoadRequestBody.quizSessionId) && Intrinsics.a(this.url, quizResultLoadRequestBody.url) && Intrinsics.a(this.resultPage, quizResultLoadRequestBody.resultPage) && Intrinsics.a(this.resultCount, quizResultLoadRequestBody.resultCount) && Intrinsics.a(this.resultId, quizResultLoadRequestBody.resultId) && Intrinsics.a(this.c, quizResultLoadRequestBody.c) && Intrinsics.a(this.i, quizResultLoadRequestBody.i) && this.s == quizResultLoadRequestBody.s && Intrinsics.a(this.key, quizResultLoadRequestBody.key) && Intrinsics.a(this.ui, quizResultLoadRequestBody.ui) && Intrinsics.a(this.us, quizResultLoadRequestBody.us) && Intrinsics.a(this.analyticsTags, quizResultLoadRequestBody.analyticsTags) && Intrinsics.a(this.beacon, quizResultLoadRequestBody.beacon) && Intrinsics.a(this.section, quizResultLoadRequestBody.section) && Intrinsics.a(this._dt, quizResultLoadRequestBody._dt);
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
    public final String getKey() {
        return this.key;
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
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    public final List<String> getUs() {
        return this.us;
    }

    @Nullable
    public final Long get_dt() {
        return this._dt;
    }

    public int hashCode() {
        int iA = i.a(i.a(i.a(this.quizId.hashCode() * 31, 31, this.quizVersionId), 31, this.quizSessionId), 31, this.url);
        Integer num = this.resultPage;
        int iHashCode = (iA + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.resultCount;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.resultId;
        int iA2 = i.a(h.e(this.s, i.a(i.a((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31, 31, this.c), 31, this.i), 31), 31, this.key);
        String str2 = this.ui;
        int iH = a.h((iA2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.us);
        Map<String, String> map = this.analyticsTags;
        int iHashCode3 = (iH + (map == null ? 0 : map.hashCode())) * 31;
        Boolean bool = this.beacon;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.section;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l9 = this._dt;
        return iHashCode5 + (l9 != null ? l9.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.quizId;
        String str2 = this.quizVersionId;
        String str3 = this.quizSessionId;
        String str4 = this.url;
        Integer num = this.resultPage;
        Integer num2 = this.resultCount;
        String str5 = this.resultId;
        String str6 = this.c;
        String str7 = this.i;
        int i10 = this.s;
        String str8 = this.key;
        String str9 = this.ui;
        List<String> list = this.us;
        Map<String, String> map = this.analyticsTags;
        Boolean bool = this.beacon;
        String str10 = this.section;
        Long l9 = this._dt;
        StringBuilder sbM = l.m("QuizResultLoadRequestBody(quizId=", str, ", quizVersionId=", str2, ", quizSessionId=");
        a.q(sbM, str3, ", url=", str4, ", resultPage=");
        sbM.append(num);
        sbM.append(", resultCount=");
        sbM.append(num2);
        sbM.append(", resultId=");
        a.q(sbM, str5, ", c=", str6, ", i=");
        sbM.append(str7);
        sbM.append(", s=");
        sbM.append(i10);
        sbM.append(", key=");
        a.q(sbM, str8, ", ui=", str9, ", us=");
        sbM.append(list);
        sbM.append(", analyticsTags=");
        sbM.append(map);
        sbM.append(", beacon=");
        sbM.append(bool);
        sbM.append(", section=");
        sbM.append(str10);
        sbM.append(", _dt=");
        sbM.append(l9);
        sbM.append(")");
        return sbM.toString();
    }
}
