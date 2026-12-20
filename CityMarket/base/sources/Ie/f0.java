package Ie;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.ShortCompanionObject;

/* JADX INFO: compiled from: PrimitiveArraysSerializers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0017\n\u0002\u0018\u0002\n\u0002\u0010\n\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0003B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LIe/f0;", "LEe/b;", "", "LIe/Z;", "", "LIe/e0;", "<init>", "()V", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class f0 extends Z<Short, short[], e0> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final f0 f3307c = new f0();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private f0() {
        super(g0.f3309a);
        Intrinsics.checkNotNullParameter(ShortCompanionObject.f31223a, "<this>");
    }

    @Override // Ie.AbstractC0658a
    public final int h(Object obj) {
        short[] sArr = (short[]) obj;
        Intrinsics.checkNotNullParameter(sArr, "<this>");
        return sArr.length;
    }

    @Override // Ie.AbstractC0673p, Ie.AbstractC0658a
    public final void j(He.c decoder, int i10, Object obj, boolean z10) {
        e0 builder = (e0) obj;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        short s10 = decoder.s(this.f3295b, i10);
        builder.getClass();
        builder.b(builder.getF3304b() + 1);
        short[] sArr = builder.f3303a;
        int i11 = builder.f3304b;
        builder.f3304b = i11 + 1;
        sArr[i11] = s10;
    }

    @Override // Ie.AbstractC0658a
    public final Object k(Object obj) {
        short[] sArr = (short[]) obj;
        Intrinsics.checkNotNullParameter(sArr, "<this>");
        return new e0(sArr);
    }

    @Override // Ie.Z
    public final short[] n() {
        return new short[0];
    }

    @Override // Ie.Z
    public final void o(He.d encoder, short[] sArr, int i10) {
        short[] content = sArr;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.o(this.f3295b, i11, content[i11]);
        }
    }
}
