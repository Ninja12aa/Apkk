package Ie;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.IntCompanionObject;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PrimitiveArraysSerializers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0015\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0003B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LIe/E;", "LEe/b;", "", "LIe/Z;", "", "LIe/D;", "<init>", "()V", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class E extends Z<Integer, int[], D> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final E f3253c = new E();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private E() {
        super(F.f3254a);
        Intrinsics.checkNotNullParameter(IntCompanionObject.f31257a, "<this>");
    }

    @Override // Ie.AbstractC0658a
    public final int h(Object obj) {
        int[] iArr = (int[]) obj;
        Intrinsics.checkNotNullParameter(iArr, "<this>");
        return iArr.length;
    }

    @Override // Ie.AbstractC0673p, Ie.AbstractC0658a
    public final void j(He.c decoder, int i10, Object obj, boolean z10) {
        D builder = (D) obj;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        int iZ = decoder.z(this.f3295b, i10);
        builder.getClass();
        builder.b(builder.getF3252b() + 1);
        int[] iArr = builder.f3251a;
        int i11 = builder.f3252b;
        builder.f3252b = i11 + 1;
        iArr[i11] = iZ;
    }

    @Override // Ie.AbstractC0658a
    public final Object k(Object obj) {
        int[] iArr = (int[]) obj;
        Intrinsics.checkNotNullParameter(iArr, "<this>");
        return new D(iArr);
    }

    @Override // Ie.Z
    public final int[] n() {
        return new int[0];
    }

    @Override // Ie.Z
    public final void o(He.d encoder, int[] iArr, int i10) {
        int[] content = iArr;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.r(i11, content[i11], this.f3295b);
        }
    }
}
