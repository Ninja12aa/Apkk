package Ie;

import kotlin.UShort;
import kotlin.UShortArray;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PrimitiveArraysSerializers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0003B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LIe/t0;", "LEe/b;", "LZc/D;", "LIe/Z;", "LZc/C;", "LIe/s0;", "<init>", "()V", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class t0 extends Z<UShort, UShortArray, s0> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final t0 f3350c = new t0();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private t0() {
        super(u0.f3353a);
        Intrinsics.checkNotNullParameter(UShort.f10328b, "<this>");
    }

    @Override // Ie.AbstractC0658a
    public final int h(Object obj) {
        short[] collectionSize = ((UShortArray) obj).f10330a;
        Intrinsics.checkNotNullParameter(collectionSize, "$this$collectionSize");
        return collectionSize.length;
    }

    @Override // Ie.AbstractC0673p, Ie.AbstractC0658a
    public final void j(He.c decoder, int i10, Object obj, boolean z10) {
        s0 builder = (s0) obj;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        short sA = decoder.k(this.f3295b, i10).A();
        UShort.a aVar = UShort.f10328b;
        builder.getClass();
        builder.b(builder.getF3347b() + 1);
        short[] sArr = builder.f3346a;
        int i11 = builder.f3347b;
        builder.f3347b = i11 + 1;
        sArr[i11] = sA;
    }

    @Override // Ie.AbstractC0658a
    public final Object k(Object obj) {
        short[] toBuilder = ((UShortArray) obj).f10330a;
        Intrinsics.checkNotNullParameter(toBuilder, "$this$toBuilder");
        return new s0(toBuilder, null);
    }

    @Override // Ie.Z
    public final UShortArray n() {
        short[] storage = new short[0];
        Intrinsics.checkNotNullParameter(storage, "storage");
        return UShortArray.b(storage);
    }

    @Override // Ie.Z
    public final void o(He.d encoder, UShortArray uShortArray, int i10) {
        short[] content = uShortArray.f10330a;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            He.f fVarU = encoder.u(this.f3295b, i11);
            short s10 = content[i11];
            UShort.a aVar = UShort.f10328b;
            fVarU.h(s10);
        }
    }
}
