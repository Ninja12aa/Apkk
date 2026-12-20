package Ie;

import kotlin.ULong;
import kotlin.ULongArray;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PrimitiveArraysSerializers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0003B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LIe/q0;", "LEe/b;", "LZc/A;", "LIe/Z;", "LZc/z;", "LIe/p0;", "<init>", "()V", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class q0 extends Z<ULong, ULongArray, p0> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final q0 f3340c = new q0();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private q0() {
        super(r0.f3343a);
        Intrinsics.checkNotNullParameter(ULong.f10373b, "<this>");
    }

    @Override // Ie.AbstractC0658a
    public final int h(Object obj) {
        long[] collectionSize = ((ULongArray) obj).f10324a;
        Intrinsics.checkNotNullParameter(collectionSize, "$this$collectionSize");
        return collectionSize.length;
    }

    @Override // Ie.AbstractC0673p, Ie.AbstractC0658a
    public final void j(He.c decoder, int i10, Object obj, boolean z10) {
        p0 builder = (p0) obj;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        long jU = decoder.k(this.f3295b, i10).u();
        ULong.a aVar = ULong.f10373b;
        builder.getClass();
        builder.b(builder.getF3339b() + 1);
        long[] jArr = builder.f3338a;
        int i11 = builder.f3339b;
        builder.f3339b = i11 + 1;
        jArr[i11] = jU;
    }

    @Override // Ie.AbstractC0658a
    public final Object k(Object obj) {
        long[] toBuilder = ((ULongArray) obj).f10324a;
        Intrinsics.checkNotNullParameter(toBuilder, "$this$toBuilder");
        return new p0(toBuilder, null);
    }

    @Override // Ie.Z
    public final ULongArray n() {
        long[] storage = new long[0];
        Intrinsics.checkNotNullParameter(storage, "storage");
        return ULongArray.b(storage);
    }

    @Override // Ie.Z
    public final void o(He.d encoder, ULongArray uLongArray, int i10) {
        long[] content = uLongArray.f10324a;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            He.f fVarU = encoder.u(this.f3295b, i11);
            long j10 = content[i11];
            ULong.a aVar = ULong.f10373b;
            fVarU.z(j10);
        }
    }
}
