package p174kotlin.reflect.jvm.internal.impl.load.java;

import Nd.C0934j;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier;
import p183l7.i;

/* JADX INFO: compiled from: JavaDefaultQualifiers.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final C0934j f31689a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Collection<AnnotationQualifierApplicabilityType> f31690b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f31691c;

    /* JADX WARN: Multi-variable type inference failed */
    public t(@NotNull C0934j nullabilityQualifier, @NotNull Collection<? extends AnnotationQualifierApplicabilityType> qualifierApplicabilityTypes, boolean z10) {
        Intrinsics.checkNotNullParameter(nullabilityQualifier, "nullabilityQualifier");
        Intrinsics.checkNotNullParameter(qualifierApplicabilityTypes, "qualifierApplicabilityTypes");
        this.f31689a = nullabilityQualifier;
        this.f31690b = qualifierApplicabilityTypes;
        this.f31691c = z10;
    }

    public t(C0934j c0934j, Collection collection, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(c0934j, collection, (i10 & 4) != 0 ? c0934j.f5210a == NullabilityQualifier.NOT_NULL : z10);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return Intrinsics.a(this.f31689a, tVar.f31689a) && Intrinsics.a(this.f31690b, tVar.f31690b) && this.f31691c == tVar.f31691c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f31691c) + ((this.f31690b.hashCode() + (this.f31689a.hashCode() * 31)) * 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("JavaDefaultQualifiers(nullabilityQualifier=");
        sb2.append(this.f31689a);
        sb2.append(", qualifierApplicabilityTypes=");
        sb2.append(this.f31690b);
        sb2.append(", definitelyNotNull=");
        return i.j(sb2, this.f31691c, ')');
    }
}
