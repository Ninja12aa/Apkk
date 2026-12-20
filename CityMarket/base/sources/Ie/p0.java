package Ie;

import java.util.Arrays;
import kotlin.ULongArray;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PrimitiveArraysSerializers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LIe/p0;", "LIe/X;", "LZc/A;", "bufferWithData", "<init>", "([JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class p0 extends X<ULongArray> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public long[] f3338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3339b;

    private p0(long[] bufferWithData) {
        Intrinsics.checkNotNullParameter(bufferWithData, "bufferWithData");
        this.f3338a = bufferWithData;
        this.f3339b = bufferWithData.length;
        b(10);
    }

    public /* synthetic */ p0(long[] jArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(jArr);
    }

    @Override // Ie.X
    public final ULongArray a() {
        long[] storage = Arrays.copyOf(this.f3338a, this.f3339b);
        Intrinsics.checkNotNullExpressionValue(storage, "copyOf(...)");
        Intrinsics.checkNotNullParameter(storage, "storage");
        return ULongArray.b(storage);
    }

    @Override // Ie.X
    public final void b(int i10) {
        long[] jArr = this.f3338a;
        if (jArr.length < i10) {
            int length = jArr.length * 2;
            if (i10 < length) {
                i10 = length;
            }
            long[] storage = Arrays.copyOf(jArr, i10);
            Intrinsics.checkNotNullExpressionValue(storage, "copyOf(...)");
            Intrinsics.checkNotNullParameter(storage, "storage");
            this.f3338a = storage;
        }
    }

    @Override // Ie.X
    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getF3339b() {
        return this.f3339b;
    }
}
