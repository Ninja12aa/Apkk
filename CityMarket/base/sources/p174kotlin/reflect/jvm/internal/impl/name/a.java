package p174kotlin.reflect.jvm.internal.impl.name;

import com.medallia.digital.mobilesdk.W0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.n;

/* JADX INFO: compiled from: CallableId.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final c f32381a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final c f32382b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final f f32383c;

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.name.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CallableId.kt */
    public static final class C0403a {
        private C0403a() {
        }

        public /* synthetic */ C0403a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new C0403a(null);
        f fVar = h.f32409g;
        c.f32388c.getClass();
        c.a.a(fVar);
    }

    private a(c cVar, c cVar2, f fVar, b bVar, c cVar3) {
        this.f32381a = cVar;
        this.f32382b = cVar2;
        this.f32383c = fVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(@NotNull c packageName, @NotNull f callableName) {
        this(packageName, null, callableName, null, null);
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(callableName, "callableName");
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (Intrinsics.a(this.f32381a, aVar.f32381a) && Intrinsics.a(this.f32382b, aVar.f32382b) && Intrinsics.a(this.f32383c, aVar.f32383c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f32381a.hashCode() + 527) * 31;
        c cVar = this.f32382b;
        return this.f32383c.hashCode() + ((iHashCode + (cVar != null ? cVar.hashCode() : 0)) * 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(n.n(this.f32381a.f32390a.f32394a, '.', '/'));
        sb2.append(W0.f24417c);
        c cVar = this.f32382b;
        if (cVar != null) {
            sb2.append(cVar);
            sb2.append(".");
        }
        sb2.append(this.f32383c);
        return sb2.toString();
    }
}
