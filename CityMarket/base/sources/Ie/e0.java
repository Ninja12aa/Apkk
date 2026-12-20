package Ie;

import java.util.Arrays;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PrimitiveArraysSerializers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0017\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LIe/e0;", "LIe/X;", "", "bufferWithData", "<init>", "([S)V", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class e0 extends X<short[]> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public short[] f3303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3304b;

    public e0(@NotNull short[] bufferWithData) {
        Intrinsics.checkNotNullParameter(bufferWithData, "bufferWithData");
        this.f3303a = bufferWithData;
        this.f3304b = bufferWithData.length;
        b(10);
    }

    @Override // Ie.X
    public final short[] a() {
        short[] sArrCopyOf = Arrays.copyOf(this.f3303a, this.f3304b);
        Intrinsics.checkNotNullExpressionValue(sArrCopyOf, "copyOf(...)");
        return sArrCopyOf;
    }

    @Override // Ie.X
    public final void b(int i10) {
        short[] sArr = this.f3303a;
        if (sArr.length < i10) {
            int length = sArr.length * 2;
            if (i10 < length) {
                i10 = length;
            }
            short[] sArrCopyOf = Arrays.copyOf(sArr, i10);
            Intrinsics.checkNotNullExpressionValue(sArrCopyOf, "copyOf(...)");
            this.f3303a = sArrCopyOf;
        }
    }

    @Override // Ie.X
    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getF3304b() {
        return this.f3304b;
    }
}
