package Ie;

import io.flutter.plugins.firebase.analytics.Constants;
import java.util.Arrays;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InlineClassDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LIe/A;", "LIe/W;", "", Constants.NAME, "LIe/z;", "generatedSerializer", "<init>", "(Ljava/lang/String;LIe/z;)V", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class A extends W {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f3248l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(@NotNull String name, @NotNull InterfaceC0682z<?> generatedSerializer) {
        super(name, generatedSerializer, 1);
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(generatedSerializer, "generatedSerializer");
        this.f3248l = true;
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [Zc.l, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v2, types: [Zc.l, java.lang.Object] */
    @Override // Ie.W
    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof A) {
            Ge.f fVar = (Ge.f) obj;
            if (Intrinsics.a(this.f3283a, fVar.getF3283a())) {
                A a10 = (A) obj;
                if (a10.f3248l && Arrays.equals((Ge.f[]) this.f3292j.getValue(), (Ge.f[]) a10.f3292j.getValue())) {
                    int f3285c = fVar.getF3285c();
                    int i10 = this.f3285c;
                    if (i10 == f3285c) {
                        for (int i11 = 0; i11 < i10; i11++) {
                            if (Intrinsics.a(m(i11).getF3283a(), fVar.m(i11).getF3283a()) && Intrinsics.a(m(i11).getF2488b(), fVar.m(i11).getF2488b())) {
                            }
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // Ie.W
    public final int hashCode() {
        return super.hashCode() * 31;
    }

    @Override // Ge.f
    /* JADX INFO: renamed from: isInline, reason: from getter */
    public final boolean getF3248l() {
        return this.f3248l;
    }
}
