package Ke;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JsonPath.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"LKe/u;", "", "<init>", "()V", "a", "kotlinx-serialization-json"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public Object[] f4489a = new Object[8];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public int[] f4490b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4491c;

    /* JADX INFO: compiled from: JsonPath.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LKe/u$a;", "", "<init>", "()V", "kotlinx-serialization-json"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final a f4492a = new a();

        private a() {
        }
    }

    public u() {
        int[] iArr = new int[8];
        for (int i10 = 0; i10 < 8; i10++) {
            iArr[i10] = -1;
        }
        this.f4490b = iArr;
        this.f4491c = -1;
    }

    @NotNull
    public final String a() {
        StringBuilder sb2 = new StringBuilder("$");
        int i10 = this.f4491c + 1;
        for (int i11 = 0; i11 < i10; i11++) {
            Object obj = this.f4489a[i11];
            if (obj instanceof Ge.f) {
                Ge.f fVar = (Ge.f) obj;
                if (!Intrinsics.a(fVar.f(), Ge.l.b.f2505a)) {
                    int i12 = this.f4490b[i11];
                    if (i12 >= 0) {
                        sb2.append(".");
                        sb2.append(fVar.k(i12));
                    }
                } else if (this.f4490b[i11] != -1) {
                    sb2.append("[");
                    sb2.append(this.f4490b[i11]);
                    sb2.append("]");
                }
            } else if (obj != a.f4492a) {
                sb2.append("['");
                sb2.append(obj);
                sb2.append("']");
            }
        }
        return sb2.toString();
    }

    @NotNull
    public final String toString() {
        return a();
    }
}
