package Ie;

import java.util.Arrays;
import kotlin.UByteArray;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PrimitiveArraysSerializers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LIe/j0;", "LIe/X;", "LZc/w;", "bufferWithData", "<init>", "([BLkotlin/jvm/internal/DefaultConstructorMarker;)V", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class j0 extends X<UByteArray> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public byte[] f3320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3321b;

    private j0(byte[] bufferWithData) {
        Intrinsics.checkNotNullParameter(bufferWithData, "bufferWithData");
        this.f3320a = bufferWithData;
        this.f3321b = bufferWithData.length;
        b(10);
    }

    public /* synthetic */ j0(byte[] bArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(bArr);
    }

    @Override // Ie.X
    public final UByteArray a() {
        byte[] storage = Arrays.copyOf(this.f3320a, this.f3321b);
        Intrinsics.checkNotNullExpressionValue(storage, "copyOf(...)");
        Intrinsics.checkNotNullParameter(storage, "storage");
        return UByteArray.b(storage);
    }

    @Override // Ie.X
    public final void b(int i10) {
        byte[] bArr = this.f3320a;
        if (bArr.length < i10) {
            int length = bArr.length * 2;
            if (i10 < length) {
                i10 = length;
            }
            byte[] storage = Arrays.copyOf(bArr, i10);
            Intrinsics.checkNotNullExpressionValue(storage, "copyOf(...)");
            Intrinsics.checkNotNullParameter(storage, "storage");
            this.f3320a = storage;
        }
    }

    @Override // Ie.X
    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getF3321b() {
        return this.f3321b;
    }
}
