package O3;

import com.medallia.digital.mobilesdk.S0;
import java.net.URL;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.i;

/* JADX INFO: compiled from: ActionModel.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/emarsys/mobileengage/api/action/OpenExternalUrlActionModel;", "Lcom/emarsys/mobileengage/api/action/ActionModel;", "id", "", "title", S0.f24292a, "url", "Ljava/net/URL;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/net/URL;)V", "getId", "()Ljava/lang/String;", "getTitle", "getType", "getUrl", "()Ljava/net/URL;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "mobile-engage-api_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class e extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f5456a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f5457b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f5458c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final URL f5459d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(@NotNull String id2, @NotNull String title, @NotNull String type, @NotNull URL url) {
        super(null);
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(url, "url");
        this.f5456a = id2;
        this.f5457b = title;
        this.f5458c = type;
        this.f5459d = url;
    }

    @Override // O3.a
    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getF5456a() {
        return this.f5456a;
    }

    @Override // O3.a
    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getF5457b() {
        return this.f5457b;
    }

    @Override // O3.a
    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getF5458c() {
        return this.f5458c;
    }

    public final boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof e)) {
            return false;
        }
        e eVar = (e) other;
        return Intrinsics.a(this.f5456a, eVar.f5456a) && Intrinsics.a(this.f5457b, eVar.f5457b) && Intrinsics.a(this.f5458c, eVar.f5458c) && Intrinsics.a(this.f5459d, eVar.f5459d);
    }

    public final int hashCode() {
        return this.f5459d.hashCode() + i.a(i.a(this.f5456a.hashCode() * 31, 31, this.f5457b), 31, this.f5458c);
    }

    @NotNull
    public final String toString() {
        return "OpenExternalUrlActionModel(id=" + this.f5456a + ", title=" + this.f5457b + ", type=" + this.f5458c + ", url=" + this.f5459d + ")";
    }
}
