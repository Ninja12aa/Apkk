package io.constructor.data.model.common;

import B.l;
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

/* JADX INFO: compiled from: Feature.kt */
/* JADX INFO: loaded from: classes3.dex */
@JsonClass(generateAdapter = BuildConfig.RELEASE)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0016\b\u0001\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\u0010\nJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0017\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003JH\u0010\u0017\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0016\b\u0003\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\tHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u001f\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lio/constructor/data/model/common/Feature;", "Ljava/io/Serializable;", "featureName", "", "displayName", "min", "", "variant", "", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/Map;)V", "getDisplayName", "()Ljava/lang/String;", "getFeatureName", "getMin", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getVariant", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/Map;)Lio/constructor/data/model/common/Feature;", "equals", "other", "hashCode", "", "toString", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class Feature implements Serializable {

    @NotNull
    private final String displayName;

    @Nullable
    private final String featureName;

    @Nullable
    private final Boolean min;

    @Nullable
    private final Map<String, Object> variant;

    public Feature(@Json(name = "feature_name") @Nullable String str, @Json(name = "display_name") @NotNull String displayName, @Json(name = "enabled") @Nullable Boolean bool, @Json(name = "variant") @Nullable Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        this.featureName = str;
        this.displayName = displayName;
        this.min = bool;
        this.variant = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Feature copy$default(Feature feature, String str, String str2, Boolean bool, Map map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = feature.featureName;
        }
        if ((i10 & 2) != 0) {
            str2 = feature.displayName;
        }
        if ((i10 & 4) != 0) {
            bool = feature.min;
        }
        if ((i10 & 8) != 0) {
            map = feature.variant;
        }
        return feature.copy(str, str2, bool, map);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFeatureName() {
        return this.featureName;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getMin() {
        return this.min;
    }

    @Nullable
    public final Map<String, Object> component4() {
        return this.variant;
    }

    @NotNull
    public final Feature copy(@Json(name = "feature_name") @Nullable String featureName, @Json(name = "display_name") @NotNull String displayName, @Json(name = "enabled") @Nullable Boolean min, @Json(name = "variant") @Nullable Map<String, ? extends Object> variant) {
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        return new Feature(featureName, displayName, min, variant);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Feature)) {
            return false;
        }
        Feature feature = (Feature) other;
        return Intrinsics.a(this.featureName, feature.featureName) && Intrinsics.a(this.displayName, feature.displayName) && Intrinsics.a(this.min, feature.min) && Intrinsics.a(this.variant, feature.variant);
    }

    @NotNull
    public final String getDisplayName() {
        return this.displayName;
    }

    @Nullable
    public final String getFeatureName() {
        return this.featureName;
    }

    @Nullable
    public final Boolean getMin() {
        return this.min;
    }

    @Nullable
    public final Map<String, Object> getVariant() {
        return this.variant;
    }

    public int hashCode() {
        String str = this.featureName;
        int iA = i.a((str == null ? 0 : str.hashCode()) * 31, 31, this.displayName);
        Boolean bool = this.min;
        int iHashCode = (iA + (bool == null ? 0 : bool.hashCode())) * 31;
        Map<String, Object> map = this.variant;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.featureName;
        String str2 = this.displayName;
        Boolean bool = this.min;
        Map<String, Object> map = this.variant;
        StringBuilder sbM = l.m("Feature(featureName=", str, ", displayName=", str2, ", min=");
        sbM.append(bool);
        sbM.append(", variant=");
        sbM.append(map);
        sbM.append(")");
        return sbM.toString();
    }
}
