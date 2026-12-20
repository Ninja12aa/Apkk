package io.constructor.data.model.quiz;

import B.l;
import Dc.a;
import com.medallia.digital.mobilesdk.S0;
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

/* JADX INFO: compiled from: QuizConversionRequestBody.kt */
/* JADX INFO: loaded from: classes3.dex */
@JsonClass(generateAdapter = BuildConfig.RELEASE)
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b4\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B÷\u0001\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0001\u0010\n\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0001\u0010\u0012\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0001\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0015\u0012\u0016\b\u0001\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0017\u0012\n\b\u0001\u0010\u0018\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u001a\u001a\u0004\u0018\u00010\u001b¢\u0006\u0002\u0010\u001cJ\t\u00108\u001a\u00020\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0011HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010?\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0015HÆ\u0003J\u0017\u0010@\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0017HÆ\u0003J\u0010\u0010A\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010%J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010C\u001a\u00020\u0003HÆ\u0003J\u0010\u0010D\u001a\u0004\u0018\u00010\u001bHÆ\u0003¢\u0006\u0002\u0010 J\t\u0010E\u001a\u00020\u0003HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010H\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010%J\t\u0010I\u001a\u00020\u0003HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0080\u0002\u0010L\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0003\u0010\n\u001a\u00020\u00032\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\u000e\u001a\u00020\u00032\b\b\u0003\u0010\u000f\u001a\u00020\u00032\b\b\u0003\u0010\u0010\u001a\u00020\u00112\b\b\u0003\u0010\u0012\u001a\u00020\u00032\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00152\u0016\b\u0003\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00172\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÆ\u0001¢\u0006\u0002\u0010MJ\u0013\u0010N\u001a\u00020\t2\b\u0010O\u001a\u0004\u0018\u00010PHÖ\u0003J\t\u0010Q\u001a\u00020\u0011HÖ\u0001J\t\u0010R\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0015\u0010\u001a\u001a\u0004\u0018\u00010\u001b¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\u001f\u0010 R\u001f\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0015\u0010\u0018\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010&\u001a\u0004\b$\u0010%R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001eR\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001eR\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010&\u001a\u0004\b\b\u0010%R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001eR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001eR\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001eR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\u001eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u001eR\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\u001eR\u0019\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0015¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u0010\u001e¨\u0006S"}, d2 = {"Lio/constructor/data/model/quiz/QuizConversionRequestBody;", "Ljava/io/Serializable;", "quizId", "", "quizVersionId", "quizSessionId", "displayName", S0.f24292a, "isCustomType", "", "itemId", "itemName", "variationId", "Revenue", "c", "i", "s", "", Constants.KEY, "ui", "us", "", "analyticsTags", "", "beacon", "section", "_dt", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Long;)V", "getRevenue", "()Ljava/lang/String;", "get_dt", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getAnalyticsTags", "()Ljava/util/Map;", "getBeacon", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getC", "getDisplayName", "getI", "getItemId", "getItemName", "getKey", "getQuizId", "getQuizSessionId", "getQuizVersionId", "getS", "()I", "getSection", "getType", "getUi", "getUs", "()Ljava/util/List;", "getVariationId", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Long;)Lio/constructor/data/model/quiz/QuizConversionRequestBody;", "equals", "other", "", "hashCode", "toString", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class QuizConversionRequestBody implements Serializable {

    @Nullable
    private final String Revenue;

    @Nullable
    private final Long _dt;

    @Nullable
    private final Map<String, String> analyticsTags;

    @Nullable
    private final Boolean beacon;

    @NotNull
    private final String c;

    @Nullable
    private final String displayName;

    @NotNull
    private final String i;

    @Nullable
    private final Boolean isCustomType;

    @NotNull
    private final String itemId;

    @Nullable
    private final String itemName;

    @NotNull
    private final String key;

    @NotNull
    private final String quizId;

    @NotNull
    private final String quizSessionId;

    @NotNull
    private final String quizVersionId;
    private final int s;

    @Nullable
    private final String section;

    @Nullable
    private final String type;

    @Nullable
    private final String ui;

    @NotNull
    private final List<String> us;

    @Nullable
    private final String variationId;

    public QuizConversionRequestBody(@Json(name = "quiz_id") @NotNull String quizId, @Json(name = "quiz_version_id") @NotNull String quizVersionId, @Json(name = "quiz_session_id") @NotNull String quizSessionId, @Json(name = "display_name") @Nullable String str, @Json(name = S0.f24292a) @Nullable String str2, @Json(name = "is_custom_type") @Nullable Boolean bool, @Json(name = "item_id") @NotNull String itemId, @Json(name = "item_name") @Nullable String str3, @Json(name = "variation_id") @Nullable String str4, @Json(name = "revenue") @Nullable String str5, @Json(name = "c") @NotNull String c10, @Json(name = "i") @NotNull String i10, @Json(name = "s") int i11, @Json(name = Constants.KEY) @NotNull String key, @Json(name = "ui") @Nullable String str6, @Json(name = "us") @NotNull List<String> us, @Json(name = "analytics_tags") @Nullable Map<String, String> map, @Json(name = "beacon") @Nullable Boolean bool2, @Json(name = "section") @Nullable String str7, @Json(name = "_dt") @Nullable Long l9) {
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
        this.displayName = str;
        this.type = str2;
        this.isCustomType = bool;
        this.itemId = itemId;
        this.itemName = str3;
        this.variationId = str4;
        this.Revenue = str5;
        this.c = c10;
        this.i = i10;
        this.s = i11;
        this.key = key;
        this.ui = str6;
        this.us = us;
        this.analyticsTags = map;
        this.beacon = bool2;
        this.section = str7;
        this._dt = l9;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getQuizId() {
        return this.quizId;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getRevenue() {
        return this.Revenue;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getC() {
        return this.c;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getI() {
        return this.i;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final int getS() {
        return this.s;
    }

    @NotNull
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getUi() {
        return this.ui;
    }

    @NotNull
    public final List<String> component16() {
        return this.us;
    }

    @Nullable
    public final Map<String, String> component17() {
        return this.analyticsTags;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Boolean getBeacon() {
        return this.beacon;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getSection() {
        return this.section;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getQuizVersionId() {
        return this.quizVersionId;
    }

    @Nullable
    /* JADX INFO: renamed from: component20, reason: from getter */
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
    public final String getDisplayName() {
        return this.displayName;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getIsCustomType() {
        return this.isCustomType;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getItemId() {
        return this.itemId;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getItemName() {
        return this.itemName;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getVariationId() {
        return this.variationId;
    }

    @NotNull
    public final QuizConversionRequestBody copy(@Json(name = "quiz_id") @NotNull String quizId, @Json(name = "quiz_version_id") @NotNull String quizVersionId, @Json(name = "quiz_session_id") @NotNull String quizSessionId, @Json(name = "display_name") @Nullable String displayName, @Json(name = S0.f24292a) @Nullable String type, @Json(name = "is_custom_type") @Nullable Boolean isCustomType, @Json(name = "item_id") @NotNull String itemId, @Json(name = "item_name") @Nullable String itemName, @Json(name = "variation_id") @Nullable String variationId, @Json(name = "revenue") @Nullable String Revenue, @Json(name = "c") @NotNull String c10, @Json(name = "i") @NotNull String i10, @Json(name = "s") int s10, @Json(name = Constants.KEY) @NotNull String key, @Json(name = "ui") @Nullable String ui, @Json(name = "us") @NotNull List<String> us, @Json(name = "analytics_tags") @Nullable Map<String, String> analyticsTags, @Json(name = "beacon") @Nullable Boolean beacon, @Json(name = "section") @Nullable String section, @Json(name = "_dt") @Nullable Long _dt) {
        Intrinsics.checkNotNullParameter(quizId, "quizId");
        Intrinsics.checkNotNullParameter(quizVersionId, "quizVersionId");
        Intrinsics.checkNotNullParameter(quizSessionId, "quizSessionId");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(c10, "c");
        Intrinsics.checkNotNullParameter(i10, "i");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(us, "us");
        return new QuizConversionRequestBody(quizId, quizVersionId, quizSessionId, displayName, type, isCustomType, itemId, itemName, variationId, Revenue, c10, i10, s10, key, ui, us, analyticsTags, beacon, section, _dt);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuizConversionRequestBody)) {
            return false;
        }
        QuizConversionRequestBody quizConversionRequestBody = (QuizConversionRequestBody) other;
        return Intrinsics.a(this.quizId, quizConversionRequestBody.quizId) && Intrinsics.a(this.quizVersionId, quizConversionRequestBody.quizVersionId) && Intrinsics.a(this.quizSessionId, quizConversionRequestBody.quizSessionId) && Intrinsics.a(this.displayName, quizConversionRequestBody.displayName) && Intrinsics.a(this.type, quizConversionRequestBody.type) && Intrinsics.a(this.isCustomType, quizConversionRequestBody.isCustomType) && Intrinsics.a(this.itemId, quizConversionRequestBody.itemId) && Intrinsics.a(this.itemName, quizConversionRequestBody.itemName) && Intrinsics.a(this.variationId, quizConversionRequestBody.variationId) && Intrinsics.a(this.Revenue, quizConversionRequestBody.Revenue) && Intrinsics.a(this.c, quizConversionRequestBody.c) && Intrinsics.a(this.i, quizConversionRequestBody.i) && this.s == quizConversionRequestBody.s && Intrinsics.a(this.key, quizConversionRequestBody.key) && Intrinsics.a(this.ui, quizConversionRequestBody.ui) && Intrinsics.a(this.us, quizConversionRequestBody.us) && Intrinsics.a(this.analyticsTags, quizConversionRequestBody.analyticsTags) && Intrinsics.a(this.beacon, quizConversionRequestBody.beacon) && Intrinsics.a(this.section, quizConversionRequestBody.section) && Intrinsics.a(this._dt, quizConversionRequestBody._dt);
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

    @Nullable
    public final String getDisplayName() {
        return this.displayName;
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
    public final String getRevenue() {
        return this.Revenue;
    }

    public final int getS() {
        return this.s;
    }

    @Nullable
    public final String getSection() {
        return this.section;
    }

    @Nullable
    public final String getType() {
        return this.type;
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
        String str = this.displayName;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.type;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.isCustomType;
        int iA2 = i.a((iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31, 31, this.itemId);
        String str3 = this.itemName;
        int iHashCode3 = (iA2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.variationId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.Revenue;
        int iA3 = i.a(h.e(this.s, i.a(i.a((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31, 31, this.c), 31, this.i), 31), 31, this.key);
        String str6 = this.ui;
        int iH = a.h((iA3 + (str6 == null ? 0 : str6.hashCode())) * 31, 31, this.us);
        Map<String, String> map = this.analyticsTags;
        int iHashCode5 = (iH + (map == null ? 0 : map.hashCode())) * 31;
        Boolean bool2 = this.beacon;
        int iHashCode6 = (iHashCode5 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str7 = this.section;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Long l9 = this._dt;
        return iHashCode7 + (l9 != null ? l9.hashCode() : 0);
    }

    @Nullable
    public final Boolean isCustomType() {
        return this.isCustomType;
    }

    @NotNull
    public String toString() {
        String str = this.quizId;
        String str2 = this.quizVersionId;
        String str3 = this.quizSessionId;
        String str4 = this.displayName;
        String str5 = this.type;
        Boolean bool = this.isCustomType;
        String str6 = this.itemId;
        String str7 = this.itemName;
        String str8 = this.variationId;
        String str9 = this.Revenue;
        String str10 = this.c;
        String str11 = this.i;
        int i10 = this.s;
        String str12 = this.key;
        String str13 = this.ui;
        List<String> list = this.us;
        Map<String, String> map = this.analyticsTags;
        Boolean bool2 = this.beacon;
        String str14 = this.section;
        Long l9 = this._dt;
        StringBuilder sbM = l.m("QuizConversionRequestBody(quizId=", str, ", quizVersionId=", str2, ", quizSessionId=");
        a.q(sbM, str3, ", displayName=", str4, ", type=");
        sbM.append(str5);
        sbM.append(", isCustomType=");
        sbM.append(bool);
        sbM.append(", itemId=");
        a.q(sbM, str6, ", itemName=", str7, ", variationId=");
        a.q(sbM, str8, ", Revenue=", str9, ", c=");
        a.q(sbM, str10, ", i=", str11, ", s=");
        sbM.append(i10);
        sbM.append(", key=");
        sbM.append(str12);
        sbM.append(", ui=");
        sbM.append(str13);
        sbM.append(", us=");
        sbM.append(list);
        sbM.append(", analyticsTags=");
        sbM.append(map);
        sbM.append(", beacon=");
        sbM.append(bool2);
        sbM.append(", section=");
        sbM.append(str14);
        sbM.append(", _dt=");
        sbM.append(l9);
        sbM.append(")");
        return sbM.toString();
    }
}
