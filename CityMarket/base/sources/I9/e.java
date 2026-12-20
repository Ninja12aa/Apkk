package I9;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PermissionsResultHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0080\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"LI9/e;", "", "", "permissionRequestType", "permission", "", "fallbackToSettings", "rationaleBefore", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZ)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final String f3114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f3115b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f3116c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f3117d;

    public e(@Nullable String str, @Nullable String str2, boolean z10, boolean z11) {
        this.f3114a = str;
        this.f3115b = str2;
        this.f3116c = z10;
        this.f3117d = z11;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.a(this.f3114a, eVar.f3114a) && Intrinsics.a(this.f3115b, eVar.f3115b) && this.f3116c == eVar.f3116c && this.f3117d == eVar.f3117d;
    }

    public final int hashCode() {
        String str = this.f3114a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f3115b;
        return Boolean.hashCode(this.f3117d) + p183l7.h.f((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.f3116c);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PermissionPromptRequest(permissionRequestType=");
        sb2.append(this.f3114a);
        sb2.append(", permission=");
        sb2.append(this.f3115b);
        sb2.append(", fallbackToSettings=");
        sb2.append(this.f3116c);
        sb2.append(", rationaleBefore=");
        return p183l7.i.j(sb2, this.f3117d, ')');
    }
}
