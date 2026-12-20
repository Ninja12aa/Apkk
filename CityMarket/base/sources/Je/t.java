package Je;

import Ke.K;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JsonElement.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B%\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"LJe/t;", "LJe/D;", "", "body", "", "isString", "LGe/f;", "coerceToInlineType", "<init>", "(Ljava/lang/Object;ZLGe/f;)V", "kotlinx-serialization-json"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class t extends D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f4093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final Ge.f f4094b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f4095c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(@NotNull Object body, boolean z10, @Nullable Ge.f fVar) {
        super(null);
        Intrinsics.checkNotNullParameter(body, "body");
        this.f4093a = z10;
        this.f4094b = fVar;
        this.f4095c = body.toString();
        if (fVar != null && !fVar.isInline()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    public /* synthetic */ t(Object obj, boolean z10, Ge.f fVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, z10, (i10 & 4) != 0 ? null : fVar);
    }

    @Override // Je.D
    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getF4095c() {
        return this.f4095c;
    }

    @Override // Je.D
    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getF4093a() {
        return this.f4093a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || t.class != obj.getClass()) {
            return false;
        }
        t tVar = (t) obj;
        return this.f4093a == tVar.f4093a && Intrinsics.a(this.f4095c, tVar.f4095c);
    }

    public final int hashCode() {
        return this.f4095c.hashCode() + (Boolean.hashCode(this.f4093a) * 31);
    }

    @Override // Je.D
    @NotNull
    public final String toString() {
        String str = this.f4095c;
        if (!this.f4093a) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        K.a(sb2, str);
        return sb2.toString();
    }
}
