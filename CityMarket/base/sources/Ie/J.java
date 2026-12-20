package Ie;

import java.util.Arrays;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PrimitiveArraysSerializers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0016\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LIe/J;", "LIe/X;", "", "bufferWithData", "<init>", "([J)V", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class J extends X<long[]> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public long[] f3259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3260b;

    public J(@NotNull long[] bufferWithData) {
        Intrinsics.checkNotNullParameter(bufferWithData, "bufferWithData");
        this.f3259a = bufferWithData;
        this.f3260b = bufferWithData.length;
        b(10);
    }

    @Override // Ie.X
    public final long[] a() {
        long[] jArrCopyOf = Arrays.copyOf(this.f3259a, this.f3260b);
        Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
        return jArrCopyOf;
    }

    @Override // Ie.X
    public final void b(int i10) {
        long[] jArr = this.f3259a;
        if (jArr.length < i10) {
            int length = jArr.length * 2;
            if (i10 < length) {
                i10 = length;
            }
            long[] jArrCopyOf = Arrays.copyOf(jArr, i10);
            Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
            this.f3259a = jArrCopyOf;
        }
    }

    @Override // Ie.X
    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getF3260b() {
        return this.f3260b;
    }
}
