package Ie;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.BooleanCompanionObject;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Ie.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PrimitiveArraysSerializers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0003B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LIe/g;", "LEe/b;", "", "LIe/Z;", "", "LIe/f;", "<init>", "()V", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0664g extends Z<Boolean, boolean[], C0663f> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final C0664g f3308c = new C0664g();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private C0664g() {
        super(C0665h.f3311a);
        Intrinsics.checkNotNullParameter(BooleanCompanionObject.f31247a, "<this>");
    }

    @Override // Ie.AbstractC0658a
    public final int h(Object obj) {
        boolean[] zArr = (boolean[]) obj;
        Intrinsics.checkNotNullParameter(zArr, "<this>");
        return zArr.length;
    }

    @Override // Ie.AbstractC0673p, Ie.AbstractC0658a
    public final void j(He.c decoder, int i10, Object obj, boolean z10) {
        C0663f builder = (C0663f) obj;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        boolean zJ = decoder.j(this.f3295b, i10);
        builder.getClass();
        builder.b(builder.getF3306b() + 1);
        boolean[] zArr = builder.f3305a;
        int i11 = builder.f3306b;
        builder.f3306b = i11 + 1;
        zArr[i11] = zJ;
    }

    @Override // Ie.AbstractC0658a
    public final Object k(Object obj) {
        boolean[] zArr = (boolean[]) obj;
        Intrinsics.checkNotNullParameter(zArr, "<this>");
        return new C0663f(zArr);
    }

    @Override // Ie.Z
    public final boolean[] n() {
        return new boolean[0];
    }

    @Override // Ie.Z
    public final void o(He.d encoder, boolean[] zArr, int i10) {
        boolean[] content = zArr;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.B(this.f3295b, i11, content[i11]);
        }
    }
}
