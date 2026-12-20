package p174kotlin.reflect.jvm.internal.impl.load.kotlin;

import Qd.c;
import Rd.d;
import androidx.camera.camera2.pipe.internal.j;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import p183l7.h;

/* JADX INFO: compiled from: MemberSignature.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class A {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a f31711b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f31712a;

    /* JADX INFO: compiled from: MemberSignature.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public static A a(@NotNull String name, @NotNull String desc) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(desc, "desc");
            return new A(name + '#' + desc, null);
        }

        @NotNull
        public static A b(@NotNull d signature) {
            Intrinsics.checkNotNullParameter(signature, "signature");
            if (signature instanceof d.b) {
                d.b bVar = (d.b) signature;
                return d(bVar.f6623a, bVar.f6624b);
            }
            if (!(signature instanceof d.a)) {
                throw new NoWhenBranchMatchedException();
            }
            d.a aVar = (d.a) signature;
            return a(aVar.f6621a, aVar.f6622b);
        }

        @NotNull
        public static A c(@NotNull c nameResolver, @NotNull JvmProtoBuf.c signature) {
            Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
            Intrinsics.checkNotNullParameter(signature, "signature");
            return d(nameResolver.getString(signature.f32330c), nameResolver.getString(signature.f32331d));
        }

        @NotNull
        public static A d(@NotNull String name, @NotNull String desc) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(desc, "desc");
            return new A(j.l(name, desc), null);
        }

        @NotNull
        public static A e(@NotNull A signature, int i10) {
            Intrinsics.checkNotNullParameter(signature, "signature");
            return new A(signature.f31712a + '@' + i10, null);
        }
    }

    private A(String str) {
        this.f31712a = str;
    }

    public /* synthetic */ A(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof A) && Intrinsics.a(this.f31712a, ((A) obj).f31712a);
    }

    public final int hashCode() {
        return this.f31712a.hashCode();
    }

    @NotNull
    public final String toString() {
        return h.h(new StringBuilder("MemberSignature(signature="), this.f31712a, ')');
    }
}
