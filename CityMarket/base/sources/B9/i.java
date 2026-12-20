package B9;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OptionalHeaders.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"LB9/i;", "", "", "cacheKey", "rywToken", "", "retryCount", "", "sessionDuration", "jwt", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final String f602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f603b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final Integer f604c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final Long f605d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final String f606e;

    public i() {
        this(null, null, null, null, null, 31, null);
    }

    public i(@Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable Long l9, @Nullable String str3) {
        this.f602a = str;
        this.f603b = str2;
        this.f604c = num;
        this.f605d = l9;
        this.f606e = str3;
    }

    public /* synthetic */ i(String str, String str2, Integer num, Long l9, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : num, (i10 & 8) != 0 ? null : l9, (i10 & 16) != 0 ? null : str3);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.a(this.f602a, iVar.f602a) && Intrinsics.a(this.f603b, iVar.f603b) && Intrinsics.a(this.f604c, iVar.f604c) && Intrinsics.a(this.f605d, iVar.f605d) && Intrinsics.a(this.f606e, iVar.f606e);
    }

    public final int hashCode() {
        String str = this.f602a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f603b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.f604c;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Long l9 = this.f605d;
        int iHashCode4 = (iHashCode3 + (l9 == null ? 0 : l9.hashCode())) * 31;
        String str3 = this.f606e;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("OptionalHeaders(cacheKey=");
        sb2.append(this.f602a);
        sb2.append(", rywToken=");
        sb2.append(this.f603b);
        sb2.append(", retryCount=");
        sb2.append(this.f604c);
        sb2.append(", sessionDuration=");
        sb2.append(this.f605d);
        sb2.append(", jwt=");
        return p183l7.h.h(sb2, this.f606e, ')');
    }
}
