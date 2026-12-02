package com.easytrip.user.core.models.myroute.searchplace;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TitleObject.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0010\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J&\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\rJ\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\t\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/easytrip/user/core/models/myroute/searchplace/TitleObject;", "", "start", "", "end", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "getEnd", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getStart", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/easytrip/user/core/models/myroute/searchplace/TitleObject;", "equals", "", "other", "hashCode", "toString", "", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TitleObject {

    @SerializedName("end")
    private final Integer end;

    @SerializedName("start")
    private final Integer start;

    public static /* synthetic */ TitleObject copy$default(TitleObject titleObject, Integer num, Integer num2, int i, Object obj) {
        if ((i & 1) != 0) {
            num = titleObject.start;
        }
        if ((i & 2) != 0) {
            num2 = titleObject.end;
        }
        return titleObject.copy(num, num2);
    }

    /* renamed from: component1, reason: from getter */
    public final Integer getStart() {
        return this.start;
    }

    /* renamed from: component2, reason: from getter */
    public final Integer getEnd() {
        return this.end;
    }

    public final TitleObject copy(Integer start, Integer end) {
        return new TitleObject(start, end);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TitleObject)) {
            return false;
        }
        TitleObject titleObject = (TitleObject) other;
        return Intrinsics.areEqual(this.start, titleObject.start) && Intrinsics.areEqual(this.end, titleObject.end);
    }

    public int hashCode() {
        Integer num = this.start;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.end;
        return hashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        return "TitleObject(start=" + this.start + ", end=" + this.end + ")";
    }

    public TitleObject(Integer num, Integer num2) {
        this.start = num;
        this.end = num2;
    }

    public final Integer getStart() {
        return this.start;
    }

    public final Integer getEnd() {
        return this.end;
    }
}
