package Ie;

import java.util.Arrays;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Ie.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PrimitiveArraysSerializers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0014\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LIe/w;", "LIe/X;", "", "bufferWithData", "<init>", "([F)V", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0679w extends X<float[]> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public float[] f3362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3363b;

    public C0679w(@NotNull float[] bufferWithData) {
        Intrinsics.checkNotNullParameter(bufferWithData, "bufferWithData");
        this.f3362a = bufferWithData;
        this.f3363b = bufferWithData.length;
        b(10);
    }

    @Override // Ie.X
    public final float[] a() {
        float[] fArrCopyOf = Arrays.copyOf(this.f3362a, this.f3363b);
        Intrinsics.checkNotNullExpressionValue(fArrCopyOf, "copyOf(...)");
        return fArrCopyOf;
    }

    @Override // Ie.X
    public final void b(int i10) {
        float[] fArr = this.f3362a;
        if (fArr.length < i10) {
            int length = fArr.length * 2;
            if (i10 < length) {
                i10 = length;
            }
            float[] fArrCopyOf = Arrays.copyOf(fArr, i10);
            Intrinsics.checkNotNullExpressionValue(fArrCopyOf, "copyOf(...)");
            this.f3362a = fArrCopyOf;
        }
    }

    @Override // Ie.X
    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getF3363b() {
        return this.f3363b;
    }
}
