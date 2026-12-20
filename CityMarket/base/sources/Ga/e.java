package Ga;

import java.util.Arrays;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.collections.l;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.n;

/* JADX INFO: compiled from: ProtoWriter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"LGa/e;", "", "<init>", "()V", "a", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public byte[] f2436a = new byte[64];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2437b;

    /* JADX INFO: compiled from: ProtoWriter.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0006¨\u0006\u000b"}, d2 = {"LGa/e$a;", "", "<init>", "()V", "", "INITIAL_CAPACITY", "I", "VARINT_MAX_BYTES", "WIRE_TYPE_FIXED64", "WIRE_TYPE_LENGTH_DELIMITED", "WIRE_TYPE_VARINT", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
    }

    public final void a(int i10) {
        int i11 = this.f2437b + i10;
        byte[] bArr = this.f2436a;
        if (i11 <= bArr.length) {
            return;
        }
        int length = bArr.length;
        do {
            length *= 2;
        } while (length < this.f2437b + i10);
        byte[] bArrCopyOf = Arrays.copyOf(this.f2436a, length);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        this.f2436a = bArrCopyOf;
    }

    @NotNull
    public final byte[] b() {
        byte[] bArrCopyOf = Arrays.copyOf(this.f2436a, this.f2437b);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    public final void c(int i10, long j10) {
        f((i10 << 3) | 1);
        a(8);
        for (int i11 = 0; i11 < 8; i11++) {
            byte[] bArr = this.f2436a;
            int i12 = this.f2437b;
            this.f2437b = i12 + 1;
            bArr[i12] = (byte) (255 & j10);
            j10 >>>= 8;
        }
    }

    public final void d(int i10, @NotNull byte[] value) {
        Intrinsics.checkNotNullParameter(value, "value");
        f((i10 << 3) | 2);
        f(value.length);
        a(value.length);
        l.f(value, this.f2436a, this.f2437b, 0, 0, 12);
        this.f2437b += value.length;
    }

    public final void e(int i10, @NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        d(i10, n.h(value));
    }

    public final void f(long j10) {
        a(10);
        while (true) {
            int i10 = (int) (127 & j10);
            j10 >>>= 7;
            if (j10 == 0) {
                byte[] bArr = this.f2436a;
                int i11 = this.f2437b;
                this.f2437b = i11 + 1;
                bArr[i11] = (byte) i10;
                return;
            }
            byte[] bArr2 = this.f2436a;
            int i12 = this.f2437b;
            this.f2437b = i12 + 1;
            bArr2[i12] = (byte) (i10 | 128);
        }
    }
}
