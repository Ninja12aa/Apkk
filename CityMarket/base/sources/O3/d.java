package O3;

import com.medallia.digital.mobilesdk.S0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.i;

/* JADX INFO: compiled from: ActionModel.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/emarsys/mobileengage/api/action/DismissActionModel;", "Lcom/emarsys/mobileengage/api/action/ActionModel;", "id", "", "title", S0.f24292a, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getTitle", "getType", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "mobile-engage-api_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class d extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f5453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f5454b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f5455c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(@NotNull String id2, @NotNull String title, @NotNull String type) {
        super(null);
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(type, "type");
        this.f5453a = id2;
        this.f5454b = title;
        this.f5455c = type;
    }

    @Override // O3.a
    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getF5453a() {
        return this.f5453a;
    }

    @Override // O3.a
    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getF5454b() {
        return this.f5454b;
    }

    @Override // O3.a
    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getF5455c() {
        return this.f5455c;
    }

    public final boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof d)) {
            return false;
        }
        d dVar = (d) other;
        return Intrinsics.a(this.f5453a, dVar.f5453a) && Intrinsics.a(this.f5454b, dVar.f5454b) && Intrinsics.a(this.f5455c, dVar.f5455c);
    }

    public final int hashCode() {
        return this.f5455c.hashCode() + i.a(this.f5453a.hashCode() * 31, 31, this.f5454b);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DismissActionModel(id=");
        sb2.append(this.f5453a);
        sb2.append(", title=");
        sb2.append(this.f5454b);
        sb2.append(", type=");
        return p246p8.a.h(this.f5455c, ")", sb2);
    }
}
