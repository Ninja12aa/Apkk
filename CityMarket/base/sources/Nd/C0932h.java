package Nd;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.MutabilityQualifier;
import p174kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier;

/* JADX INFO: renamed from: Nd.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: typeQualifiers.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C0932h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final a f5201e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final C0932h f5202f = new C0932h(null, null, false, false, 8, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final NullabilityQualifier f5203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final MutabilityQualifier f5204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f5205c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f5206d;

    /* JADX INFO: renamed from: Nd.h$a */
    /* JADX INFO: compiled from: typeQualifiers.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public C0932h(@Nullable NullabilityQualifier nullabilityQualifier, @Nullable MutabilityQualifier mutabilityQualifier, boolean z10, boolean z11) {
        this.f5203a = nullabilityQualifier;
        this.f5204b = mutabilityQualifier;
        this.f5205c = z10;
        this.f5206d = z11;
    }

    public /* synthetic */ C0932h(NullabilityQualifier nullabilityQualifier, MutabilityQualifier mutabilityQualifier, boolean z10, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(nullabilityQualifier, mutabilityQualifier, z10, (i10 & 8) != 0 ? false : z11);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0932h)) {
            return false;
        }
        C0932h c0932h = (C0932h) obj;
        return this.f5203a == c0932h.f5203a && this.f5204b == c0932h.f5204b && this.f5205c == c0932h.f5205c && this.f5206d == c0932h.f5206d;
    }

    public final int hashCode() {
        NullabilityQualifier nullabilityQualifier = this.f5203a;
        int iHashCode = (nullabilityQualifier == null ? 0 : nullabilityQualifier.hashCode()) * 31;
        MutabilityQualifier mutabilityQualifier = this.f5204b;
        return Boolean.hashCode(this.f5206d) + p183l7.h.f((iHashCode + (mutabilityQualifier != null ? mutabilityQualifier.hashCode() : 0)) * 31, 31, this.f5205c);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("JavaTypeQualifiers(nullability=");
        sb2.append(this.f5203a);
        sb2.append(", mutability=");
        sb2.append(this.f5204b);
        sb2.append(", definitelyNotNull=");
        sb2.append(this.f5205c);
        sb2.append(", isNullabilityQualifierForWarning=");
        return p183l7.i.j(sb2, this.f5206d, ')');
    }
}
