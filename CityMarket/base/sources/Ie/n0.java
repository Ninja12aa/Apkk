package Ie;

import kotlin.UInt;
import kotlin.UIntArray;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PrimitiveArraysSerializers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0003B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LIe/n0;", "LEe/b;", "LZc/y;", "LIe/Z;", "LZc/x;", "LIe/m0;", "<init>", "()V", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class n0 extends Z<UInt, UIntArray, m0> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final n0 f3332c = new n0();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private n0() {
        super(o0.f3335a);
        Intrinsics.checkNotNullParameter(UInt.f10368b, "<this>");
    }

    @Override // Ie.AbstractC0658a
    public final int h(Object obj) {
        int[] collectionSize = ((UIntArray) obj).f10370a;
        Intrinsics.checkNotNullParameter(collectionSize, "$this$collectionSize");
        return collectionSize.length;
    }

    @Override // Ie.AbstractC0673p, Ie.AbstractC0658a
    public final void j(He.c decoder, int i10, Object obj, boolean z10) {
        m0 builder = (m0) obj;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        int iO = decoder.k(this.f3295b, i10).o();
        UInt.a aVar = UInt.f10368b;
        builder.getClass();
        builder.b(builder.getF3330b() + 1);
        int[] iArr = builder.f3329a;
        int i11 = builder.f3330b;
        builder.f3330b = i11 + 1;
        iArr[i11] = iO;
    }

    @Override // Ie.AbstractC0658a
    public final Object k(Object obj) {
        int[] toBuilder = ((UIntArray) obj).f10370a;
        Intrinsics.checkNotNullParameter(toBuilder, "$this$toBuilder");
        return new m0(toBuilder, null);
    }

    @Override // Ie.Z
    public final UIntArray n() {
        int[] storage = new int[0];
        Intrinsics.checkNotNullParameter(storage, "storage");
        return UIntArray.b(storage);
    }

    @Override // Ie.Z
    public final void o(He.d encoder, UIntArray uIntArray, int i10) {
        int[] content = uIntArray.f10370a;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            He.f fVarU = encoder.u(this.f3295b, i11);
            int i12 = content[i11];
            UInt.a aVar = UInt.f10368b;
            fVarU.x(i12);
        }
    }
}
