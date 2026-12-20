package Rd;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JvmMemberSignature.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class d {

    /* JADX INFO: compiled from: JvmMemberSignature.kt */
    public static final class a extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f6621a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final String f6622b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull String name, @NotNull String desc) {
            super(null);
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(desc, "desc");
            this.f6621a = name;
            this.f6622b = desc;
        }

        @Override // Rd.d
        @NotNull
        public final String a() {
            return this.f6621a + ':' + this.f6622b;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.a(this.f6621a, aVar.f6621a) && Intrinsics.a(this.f6622b, aVar.f6622b);
        }

        public final int hashCode() {
            return this.f6622b.hashCode() + (this.f6621a.hashCode() * 31);
        }
    }

    /* JADX INFO: compiled from: JvmMemberSignature.kt */
    public static final class b extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f6623a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final String f6624b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull String name, @NotNull String desc) {
            super(null);
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(desc, "desc");
            this.f6623a = name;
            this.f6624b = desc;
        }

        @Override // Rd.d
        @NotNull
        public final String a() {
            return this.f6623a + this.f6624b;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.a(this.f6623a, bVar.f6623a) && Intrinsics.a(this.f6624b, bVar.f6624b);
        }

        public final int hashCode() {
            return this.f6624b.hashCode() + (this.f6623a.hashCode() * 31);
        }
    }

    private d() {
    }

    public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public abstract String a();

    @NotNull
    public final String toString() {
        return a();
    }
}
