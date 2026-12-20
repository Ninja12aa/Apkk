package Ie;

import java.util.Arrays;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PrimitiveArraysSerializers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0013\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LIe/r;", "LIe/X;", "", "bufferWithData", "<init>", "([D)V", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class r extends X<double[]> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public double[] f3341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3342b;

    public r(@NotNull double[] bufferWithData) {
        Intrinsics.checkNotNullParameter(bufferWithData, "bufferWithData");
        this.f3341a = bufferWithData;
        this.f3342b = bufferWithData.length;
        b(10);
    }

    @Override // Ie.X
    public final double[] a() {
        double[] dArrCopyOf = Arrays.copyOf(this.f3341a, this.f3342b);
        Intrinsics.checkNotNullExpressionValue(dArrCopyOf, "copyOf(...)");
        return dArrCopyOf;
    }

    @Override // Ie.X
    public final void b(int i10) {
        double[] dArr = this.f3341a;
        if (dArr.length < i10) {
            int length = dArr.length * 2;
            if (i10 < length) {
                i10 = length;
            }
            double[] dArrCopyOf = Arrays.copyOf(dArr, i10);
            Intrinsics.checkNotNullExpressionValue(dArrCopyOf, "copyOf(...)");
            this.f3341a = dArrCopyOf;
        }
    }

    @Override // Ie.X
    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getF3363b() {
        return this.f3342b;
    }
}
