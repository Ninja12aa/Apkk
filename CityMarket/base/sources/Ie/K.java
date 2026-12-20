package Ie;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: compiled from: PrimitiveArraysSerializers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0016\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0003B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LIe/K;", "LEe/b;", "", "LIe/Z;", "", "LIe/J;", "<init>", "()V", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class K extends Z<Long, long[], J> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final K f3261c = new K();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private K() {
        super(L.f3262a);
        Intrinsics.checkNotNullParameter(LongCompanionObject.f31258a, "<this>");
    }

    @Override // Ie.AbstractC0658a
    public final int h(Object obj) {
        long[] jArr = (long[]) obj;
        Intrinsics.checkNotNullParameter(jArr, "<this>");
        return jArr.length;
    }

    @Override // Ie.AbstractC0673p, Ie.AbstractC0658a
    public final void j(He.c decoder, int i10, Object obj, boolean z10) {
        J builder = (J) obj;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        long jQ = decoder.q(this.f3295b, i10);
        builder.getClass();
        builder.b(builder.getF3260b() + 1);
        long[] jArr = builder.f3259a;
        int i11 = builder.f3260b;
        builder.f3260b = i11 + 1;
        jArr[i11] = jQ;
    }

    @Override // Ie.AbstractC0658a
    public final Object k(Object obj) {
        long[] jArr = (long[]) obj;
        Intrinsics.checkNotNullParameter(jArr, "<this>");
        return new J(jArr);
    }

    @Override // Ie.Z
    public final long[] n() {
        return new long[0];
    }

    @Override // Ie.Z
    public final void o(He.d encoder, long[] jArr, int i10) {
        long[] content = jArr;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.s(this.f3295b, i11, content[i11]);
        }
    }
}
