package Ie;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.CharCompanionObject;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Ie.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PrimitiveArraysSerializers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0019\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0003B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LIe/n;", "LEe/b;", "", "LIe/Z;", "", "LIe/m;", "<init>", "()V", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0671n extends Z<Character, char[], C0670m> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final C0671n f3331c = new C0671n();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private C0671n() {
        super(C0672o.f3333a);
        Intrinsics.checkNotNullParameter(CharCompanionObject.f31250a, "<this>");
    }

    @Override // Ie.AbstractC0658a
    public final int h(Object obj) {
        char[] cArr = (char[]) obj;
        Intrinsics.checkNotNullParameter(cArr, "<this>");
        return cArr.length;
    }

    @Override // Ie.AbstractC0673p, Ie.AbstractC0658a
    public final void j(He.c decoder, int i10, Object obj, boolean z10) {
        C0670m builder = (C0670m) obj;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        char cE = decoder.e(this.f3295b, i10);
        builder.getClass();
        builder.b(builder.getF3342b() + 1);
        char[] cArr = builder.f3327a;
        int i11 = builder.f3328b;
        builder.f3328b = i11 + 1;
        cArr[i11] = cE;
    }

    @Override // Ie.AbstractC0658a
    public final Object k(Object obj) {
        char[] cArr = (char[]) obj;
        Intrinsics.checkNotNullParameter(cArr, "<this>");
        return new C0670m(cArr);
    }

    @Override // Ie.Z
    public final char[] n() {
        return new char[0];
    }

    @Override // Ie.Z
    public final void o(He.d encoder, char[] cArr, int i10) {
        char[] content = cArr;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.q(this.f3295b, i11, content[i11]);
        }
    }
}
