package O3;

import com.medallia.digital.mobilesdk.S0;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.i;

/* JADX INFO: compiled from: ActionModel.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u0017\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003JI\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\tHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u001f\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/emarsys/mobileengage/api/action/CustomEventActionModel;", "Lcom/emarsys/mobileengage/api/action/ActionModel;", "id", "", "title", S0.f24292a, Constants.NAME, "payload", "", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getId", "()Ljava/lang/String;", "getTitle", "getType", "getName", "getPayload", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "mobile-engage-api_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class c extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f5448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f5449b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f5450c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f5451d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final Map<String, Object> f5452e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(@NotNull String id2, @NotNull String title, @NotNull String type, @NotNull String name, @Nullable Map<String, ? extends Object> map) {
        super(null);
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(name, "name");
        this.f5448a = id2;
        this.f5449b = title;
        this.f5450c = type;
        this.f5451d = name;
        this.f5452e = map;
    }

    @Override // O3.a
    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getF5456a() {
        return this.f5448a;
    }

    @Override // O3.a
    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getF5457b() {
        return this.f5449b;
    }

    @Override // O3.a
    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getF5458c() {
        return this.f5450c;
    }

    public final boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof c)) {
            return false;
        }
        c cVar = (c) other;
        return Intrinsics.a(this.f5448a, cVar.f5448a) && Intrinsics.a(this.f5449b, cVar.f5449b) && Intrinsics.a(this.f5450c, cVar.f5450c) && Intrinsics.a(this.f5451d, cVar.f5451d) && Intrinsics.a(this.f5452e, cVar.f5452e);
    }

    public final int hashCode() {
        int iA = i.a(i.a(i.a(this.f5448a.hashCode() * 31, 31, this.f5449b), 31, this.f5450c), 31, this.f5451d);
        Map<String, Object> map = this.f5452e;
        return iA + (map == null ? 0 : map.hashCode());
    }

    @NotNull
    public final String toString() {
        return "CustomEventActionModel(id=" + this.f5448a + ", title=" + this.f5449b + ", type=" + this.f5450c + ", name=" + this.f5451d + ", payload=" + this.f5452e + ")";
    }
}
