package p288s2;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.h;

/* JADX INFO: compiled from: ChannelSettings.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003JE\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0011R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/emarsys/core/api/notification/ChannelSettings;", "", "channelId", "", "importance", "", "isCanBypassDnd", "", "isCanShowBadge", "isShouldVibrate", "isShouldShowLights", "<init>", "(Ljava/lang/String;IZZZZ)V", "getChannelId", "()Ljava/lang/String;", "getImportance", "()I", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "core-api_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f35753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f35754b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f35755c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f35756d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f35757e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f35758f;

    public a(@NotNull String channelId, int i10, boolean z10, boolean z11, boolean z12, boolean z13) {
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        this.f35753a = channelId;
        this.f35754b = i10;
        this.f35755c = z10;
        this.f35756d = z11;
        this.f35757e = z12;
        this.f35758f = z13;
    }

    public /* synthetic */ a(String str, int i10, boolean z10, boolean z11, boolean z12, boolean z13, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i11 & 2) != 0 ? -1000 : i10, (i11 & 4) != 0 ? false : z10, (i11 & 8) != 0 ? false : z11, (i11 & 16) != 0 ? false : z12, (i11 & 32) != 0 ? false : z13);
    }

    public final boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof a)) {
            return false;
        }
        a aVar = (a) other;
        return Intrinsics.a(this.f35753a, aVar.f35753a) && this.f35754b == aVar.f35754b && this.f35755c == aVar.f35755c && this.f35756d == aVar.f35756d && this.f35757e == aVar.f35757e && this.f35758f == aVar.f35758f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f35758f) + h.f(h.f(h.f(h.e(this.f35754b, this.f35753a.hashCode() * 31, 31), 31, this.f35755c), 31, this.f35756d), 31, this.f35757e);
    }

    @NotNull
    public final String toString() {
        return "ChannelSettings(channelId=" + this.f35753a + ", importance=" + this.f35754b + ", isCanBypassDnd=" + this.f35755c + ", isCanShowBadge=" + this.f35756d + ", isShouldVibrate=" + this.f35757e + ", isShouldShowLights=" + this.f35758f + ")";
    }
}
