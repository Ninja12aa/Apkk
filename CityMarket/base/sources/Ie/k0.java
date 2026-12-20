package Ie;

import kotlin.UByte;
import kotlin.UByteArray;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PrimitiveArraysSerializers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0003B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LIe/k0;", "LEe/b;", "LZc/w;", "LIe/Z;", "LZc/v;", "LIe/j0;", "<init>", "()V", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class k0 extends Z<UByte, UByteArray, j0> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final k0 f3324c = new k0();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private k0() {
        super(l0.f3325a);
        Intrinsics.checkNotNullParameter(UByte.f10363b, "<this>");
    }

    @Override // Ie.AbstractC0658a
    public final int h(Object obj) {
        byte[] collectionSize = ((UByteArray) obj).f10365a;
        Intrinsics.checkNotNullParameter(collectionSize, "$this$collectionSize");
        return collectionSize.length;
    }

    @Override // Ie.AbstractC0673p, Ie.AbstractC0658a
    public final void j(He.c decoder, int i10, Object obj, boolean z10) {
        j0 builder = (j0) obj;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        byte bY = decoder.k(this.f3295b, i10).y();
        UByte.a aVar = UByte.f10363b;
        builder.getClass();
        builder.b(builder.getF3321b() + 1);
        byte[] bArr = builder.f3320a;
        int i11 = builder.f3321b;
        builder.f3321b = i11 + 1;
        bArr[i11] = bY;
    }

    @Override // Ie.AbstractC0658a
    public final Object k(Object obj) {
        byte[] toBuilder = ((UByteArray) obj).f10365a;
        Intrinsics.checkNotNullParameter(toBuilder, "$this$toBuilder");
        return new j0(toBuilder, null);
    }

    @Override // Ie.Z
    public final UByteArray n() {
        byte[] storage = new byte[0];
        Intrinsics.checkNotNullParameter(storage, "storage");
        return UByteArray.b(storage);
    }

    @Override // Ie.Z
    public final void o(He.d encoder, UByteArray uByteArray, int i10) {
        byte[] content = uByteArray.f10365a;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            He.f fVarU = encoder.u(this.f3295b, i11);
            byte b10 = content[i11];
            UByte.a aVar = UByte.f10363b;
            fVarU.i(b10);
        }
    }
}
