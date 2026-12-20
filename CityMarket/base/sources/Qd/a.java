package Qd;

import androidx.camera.camera2.pipe.internal.j;
import com.huawei.hms.android.SystemUtils;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.collections.C2976k;
import p174kotlin.collections.C2978n;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BinaryVersion.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final int[] f6357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6359c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f6360d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final List<Integer> f6361e;

    /* JADX INFO: renamed from: Qd.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BinaryVersion.kt */
    public static final class C0100a {
        private C0100a() {
        }

        public /* synthetic */ C0100a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new C0100a(null);
    }

    public a(@NotNull int... numbers) {
        List<Integer> listI0;
        Intrinsics.checkNotNullParameter(numbers, "numbers");
        this.f6357a = numbers;
        Integer numW = C2978n.w(numbers, 0);
        this.f6358b = numW != null ? numW.intValue() : -1;
        Integer numW2 = C2978n.w(numbers, 1);
        this.f6359c = numW2 != null ? numW2.intValue() : -1;
        Integer numW3 = C2978n.w(numbers, 2);
        this.f6360d = numW3 != null ? numW3.intValue() : -1;
        if (numbers.length <= 3) {
            listI0 = EmptyList.f31207a;
        } else {
            if (numbers.length > 1024) {
                throw new IllegalArgumentException(j.o(new StringBuilder("BinaryVersion with length more than 1024 are not supported. Provided length "), numbers.length, '.'));
            }
            Intrinsics.checkNotNullParameter(numbers, "<this>");
            listI0 = CollectionsKt.i0(new C2976k(numbers).subList(3, numbers.length));
        }
        this.f6361e = listI0;
    }

    public final boolean a(int i10, int i11, int i12) {
        int i13 = this.f6358b;
        if (i13 > i10) {
            return true;
        }
        if (i13 < i10) {
            return false;
        }
        int i14 = this.f6359c;
        if (i14 > i11) {
            return true;
        }
        return i14 >= i11 && this.f6360d >= i12;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj != null && getClass().equals(obj.getClass())) {
            a aVar = (a) obj;
            if (this.f6358b == aVar.f6358b && this.f6359c == aVar.f6359c && this.f6360d == aVar.f6360d && Intrinsics.a(this.f6361e, aVar.f6361e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10 = this.f6358b;
        int i11 = (i10 * 31) + this.f6359c + i10;
        int i12 = (i11 * 31) + this.f6360d + i11;
        return this.f6361e.hashCode() + (i12 * 31) + i12;
    }

    @NotNull
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        for (int i10 : this.f6357a) {
            if (i10 == -1) {
                break;
            }
            arrayList.add(Integer.valueOf(i10));
        }
        return arrayList.isEmpty() ? SystemUtils.UNKNOWN : CollectionsKt.N(arrayList, ".", null, null, 0, null, 62);
    }
}
