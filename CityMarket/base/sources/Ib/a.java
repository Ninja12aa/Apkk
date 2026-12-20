package Ib;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppIdResolution.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LIb/a;", "", "", "appId", "", "forceCreateUser", "failed", "<init>", "(Ljava/lang/String;ZZ)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final String f3145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f3146b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f3147c;

    public a(@Nullable String str, boolean z10, boolean z11) {
        this.f3145a = str;
        this.f3146b = z10;
        this.f3147c = z11;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.a(this.f3145a, aVar.f3145a) && this.f3146b == aVar.f3146b && this.f3147c == aVar.f3147c;
    }

    public final int hashCode() {
        String str = this.f3145a;
        return Boolean.hashCode(this.f3147c) + p183l7.h.f((str == null ? 0 : str.hashCode()) * 31, 31, this.f3146b);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AppIdResolution(appId=");
        sb2.append(this.f3145a);
        sb2.append(", forceCreateUser=");
        sb2.append(this.f3146b);
        sb2.append(", failed=");
        return p183l7.i.j(sb2, this.f3147c, ')');
    }
}
