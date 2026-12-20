package Ie;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DoubleCompanionObject;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Ie.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PrimitiveArraysSerializers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0013\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0003B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LIe/s;", "LEe/b;", "", "LIe/Z;", "", "LIe/r;", "<init>", "()V", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0675s extends Z<Double, double[], r> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final C0675s f3345c = new C0675s();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private C0675s() {
        super(C0676t.f3348a);
        Intrinsics.checkNotNullParameter(DoubleCompanionObject.f31255a, "<this>");
    }

    @Override // Ie.AbstractC0658a
    public final int h(Object obj) {
        double[] dArr = (double[]) obj;
        Intrinsics.checkNotNullParameter(dArr, "<this>");
        return dArr.length;
    }

    @Override // Ie.AbstractC0673p, Ie.AbstractC0658a
    public final void j(He.c decoder, int i10, Object obj, boolean z10) {
        r builder = (r) obj;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        double dM = decoder.m(this.f3295b, i10);
        builder.getClass();
        builder.b(builder.getF3363b() + 1);
        double[] dArr = builder.f3341a;
        int i11 = builder.f3342b;
        builder.f3342b = i11 + 1;
        dArr[i11] = dM;
    }

    @Override // Ie.AbstractC0658a
    public final Object k(Object obj) {
        double[] dArr = (double[]) obj;
        Intrinsics.checkNotNullParameter(dArr, "<this>");
        return new r(dArr);
    }

    @Override // Ie.Z
    public final double[] n() {
        return new double[0];
    }

    @Override // Ie.Z
    public final void o(He.d encoder, double[] dArr, int i10) {
        double[] content = dArr;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.t(this.f3295b, i11, content[i11]);
        }
    }
}
