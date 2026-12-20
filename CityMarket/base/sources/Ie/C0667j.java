package Ie;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.ByteCompanionObject;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Ie.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PrimitiveArraysSerializers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0003B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LIe/j;", "LEe/b;", "", "LIe/Z;", "", "LIe/i;", "<init>", "()V", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0667j extends Z<Byte, byte[], C0666i> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final C0667j f3319c = new C0667j();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private C0667j() {
        super(C0668k.f3322a);
        Intrinsics.checkNotNullParameter(ByteCompanionObject.f31248a, "<this>");
    }

    @Override // Ie.AbstractC0658a
    public final int h(Object obj) {
        byte[] bArr = (byte[]) obj;
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        return bArr.length;
    }

    @Override // Ie.AbstractC0673p, Ie.AbstractC0658a
    public final void j(He.c decoder, int i10, Object obj, boolean z10) {
        C0666i builder = (C0666i) obj;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        byte bI = decoder.i(this.f3295b, i10);
        builder.getClass();
        builder.b(builder.getF3316b() + 1);
        byte[] bArr = builder.f3315a;
        int i11 = builder.f3316b;
        builder.f3316b = i11 + 1;
        bArr[i11] = bI;
    }

    @Override // Ie.AbstractC0658a
    public final Object k(Object obj) {
        byte[] bArr = (byte[]) obj;
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        return new C0666i(bArr);
    }

    @Override // Ie.Z
    public final byte[] n() {
        return new byte[0];
    }

    @Override // Ie.Z
    public final void o(He.d encoder, byte[] bArr, int i10) {
        byte[] content = bArr;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.w(this.f3295b, i11, content[i11]);
        }
    }
}
