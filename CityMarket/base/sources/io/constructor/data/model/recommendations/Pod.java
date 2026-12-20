package io.constructor.data.model.recommendations;

import androidx.camera.camera2.pipe.internal.j;
import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import io.flutter.BuildConfig;
import java.io.Serializable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Pod.kt */
/* JADX INFO: loaded from: classes3.dex */
@JsonClass(generateAdapter = BuildConfig.RELEASE)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000b\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0013"}, d2 = {"Lio/constructor/data/model/recommendations/Pod;", "Ljava/io/Serializable;", "response", "", "resultId", "(Ljava/lang/String;Ljava/lang/String;)V", "getResponse", "()Ljava/lang/String;", "getResultId", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class Pod implements Serializable {

    @Nullable
    private final String response;

    @Nullable
    private final String resultId;

    public Pod(@Json(name = "id") @Nullable String str, @Json(name = "display_name") @Nullable String str2) {
        this.response = str;
        this.resultId = str2;
    }

    public static /* synthetic */ Pod copy$default(Pod pod, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = pod.response;
        }
        if ((i10 & 2) != 0) {
            str2 = pod.resultId;
        }
        return pod.copy(str, str2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getResponse() {
        return this.response;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getResultId() {
        return this.resultId;
    }

    @NotNull
    public final Pod copy(@Json(name = "id") @Nullable String response, @Json(name = "display_name") @Nullable String resultId) {
        return new Pod(response, resultId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Pod)) {
            return false;
        }
        Pod pod = (Pod) other;
        return Intrinsics.a(this.response, pod.response) && Intrinsics.a(this.resultId, pod.resultId);
    }

    @Nullable
    public final String getResponse() {
        return this.response;
    }

    @Nullable
    public final String getResultId() {
        return this.resultId;
    }

    public int hashCode() {
        String str = this.response;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.resultId;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return j.n("Pod(response=", this.response, ", resultId=", this.resultId, ")");
    }
}
