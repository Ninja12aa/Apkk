package p174kotlin.reflect.jvm.internal.impl.resolve.constants;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.name.b;

/* JADX INFO: compiled from: ClassLiteralValue.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final b f32640a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f32641b;

    public f(@NotNull b classId, int i10) {
        Intrinsics.checkNotNullParameter(classId, "classId");
        this.f32640a = classId;
        this.f32641b = i10;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.a(this.f32640a, fVar.f32640a) && this.f32641b == fVar.f32641b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f32641b) + (this.f32640a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        int i10;
        StringBuilder sb2 = new StringBuilder();
        int i11 = 0;
        while (true) {
            i10 = this.f32641b;
            if (i11 >= i10) {
                break;
            }
            sb2.append("kotlin/Array<");
            i11++;
        }
        sb2.append(this.f32640a);
        for (int i12 = 0; i12 < i10; i12++) {
            sb2.append(">");
        }
        return sb2.toString();
    }
}
