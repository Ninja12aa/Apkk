package Ie;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.FloatCompanionObject;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Ie.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PrimitiveArraysSerializers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0003B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LIe/x;", "LEe/b;", "", "LIe/Z;", "", "LIe/w;", "<init>", "()V", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0680x extends Z<Float, float[], C0679w> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final C0680x f3366c = new C0680x();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private C0680x() {
        super(C0681y.f3367a);
        Intrinsics.checkNotNullParameter(FloatCompanionObject.f31256a, "<this>");
    }

    @Override // Ie.AbstractC0658a
    public final int h(Object obj) {
        float[] fArr = (float[]) obj;
        Intrinsics.checkNotNullParameter(fArr, "<this>");
        return fArr.length;
    }

    @Override // Ie.AbstractC0673p, Ie.AbstractC0658a
    public final void j(He.c decoder, int i10, Object obj, boolean z10) {
        C0679w builder = (C0679w) obj;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        float fT = decoder.t(this.f3295b, i10);
        builder.getClass();
        builder.b(builder.getF3363b() + 1);
        float[] fArr = builder.f3362a;
        int i11 = builder.f3363b;
        builder.f3363b = i11 + 1;
        fArr[i11] = fT;
    }

    @Override // Ie.AbstractC0658a
    public final Object k(Object obj) {
        float[] fArr = (float[]) obj;
        Intrinsics.checkNotNullParameter(fArr, "<this>");
        return new C0679w(fArr);
    }

    @Override // Ie.Z
    public final float[] n() {
        return new float[0];
    }

    @Override // Ie.Z
    public final void o(He.d encoder, float[] fArr, int i10) {
        float[] content = fArr;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.m(this.f3295b, i11, content[i11]);
        }
    }
}
