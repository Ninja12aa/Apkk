package Ke;

import kotlin.UByte;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.UShort;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Ke.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Composers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LKe/j;", "LKe/h;", "LKe/m;", "writer", "", "forceQuoting", "<init>", "(LKe/m;Z)V", "kotlinx-serialization-json"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0891j extends C0889h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f4480c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0891j(@NotNull m writer, boolean z10) {
        super(writer);
        Intrinsics.checkNotNullParameter(writer, "writer");
        this.f4480c = z10;
    }

    @Override // Ke.C0889h
    public final void d(byte b10) {
        if (this.f4480c) {
            UByte.a aVar = UByte.f10363b;
            j(String.valueOf(b10 & 255));
        } else {
            UByte.a aVar2 = UByte.f10363b;
            h(String.valueOf(b10 & 255));
        }
    }

    @Override // Ke.C0889h
    public final void f(int i10) {
        if (this.f4480c) {
            UInt.a aVar = UInt.f10368b;
            j(Integer.toUnsignedString(i10));
        } else {
            UInt.a aVar2 = UInt.f10368b;
            h(Integer.toUnsignedString(i10));
        }
    }

    @Override // Ke.C0889h
    public final void g(long j10) {
        if (this.f4480c) {
            ULong.a aVar = ULong.f10373b;
            j(Long.toUnsignedString(j10));
        } else {
            ULong.a aVar2 = ULong.f10373b;
            h(Long.toUnsignedString(j10));
        }
    }

    @Override // Ke.C0889h
    public final void i(short s10) {
        if (this.f4480c) {
            UShort.a aVar = UShort.f10328b;
            j(String.valueOf(s10 & 65535));
        } else {
            UShort.a aVar2 = UShort.f10328b;
            h(String.valueOf(s10 & 65535));
        }
    }
}
