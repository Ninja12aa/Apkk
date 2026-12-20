package p174kotlin.reflect.jvm.internal.impl.load.java;

import Ed.E;
import Ed.u;
import Md.g;
import java.util.Arrays;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.name.b;
import p174kotlin.reflect.jvm.internal.impl.name.c;

/* JADX INFO: compiled from: JavaClassFinder.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface r {

    /* JADX INFO: compiled from: JavaClassFinder.kt */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final b f31685a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final byte[] f31686b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final g f31687c;

        public a(@NotNull b classId, @Nullable byte[] bArr, @Nullable g gVar) {
            Intrinsics.checkNotNullParameter(classId, "classId");
            this.f31685a = classId;
            this.f31686b = bArr;
            this.f31687c = gVar;
        }

        public /* synthetic */ a(b bVar, byte[] bArr, g gVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(bVar, (i10 & 2) != 0 ? null : bArr, (i10 & 4) != 0 ? null : gVar);
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.a(this.f31685a, aVar.f31685a) && Intrinsics.a(this.f31686b, aVar.f31686b) && Intrinsics.a(this.f31687c, aVar.f31687c);
        }

        public final int hashCode() {
            int iHashCode = this.f31685a.hashCode() * 31;
            byte[] bArr = this.f31686b;
            int iHashCode2 = (iHashCode + (bArr == null ? 0 : Arrays.hashCode(bArr))) * 31;
            g gVar = this.f31687c;
            return iHashCode2 + (gVar != null ? gVar.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            return "Request(classId=" + this.f31685a + ", previouslyFoundClassFileContent=" + Arrays.toString(this.f31686b) + ", outerClass=" + this.f31687c + ')';
        }
    }

    @Nullable
    u a(@NotNull a aVar);

    @Nullable
    E b(@NotNull c cVar);

    @Nullable
    void c(@NotNull c cVar);
}
