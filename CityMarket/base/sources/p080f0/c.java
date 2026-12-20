package p080f0;

import java.util.ConcurrentModificationException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p095g0.a;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ArraySet.kt */
/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static final <E> void a(@NotNull b<E> bVar, int i10) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        int[] iArr = new int[i10];
        bVar.getClass();
        Intrinsics.checkNotNullParameter(iArr, "<set-?>");
        bVar.f27194a = iArr;
        Object[] objArr = new Object[i10];
        Intrinsics.checkNotNullParameter(objArr, "<set-?>");
        bVar.f27195b = objArr;
    }

    public static final <E> int b(@NotNull b<E> bVar, @Nullable Object obj, int i10) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        int i11 = bVar.f27196c;
        if (i11 == 0) {
            return -1;
        }
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        try {
            int iA = a.a(bVar.f27196c, i10, bVar.f27194a);
            if (iA < 0 || Intrinsics.a(obj, bVar.f27195b[iA])) {
                return iA;
            }
            int i12 = iA + 1;
            while (i12 < i11 && bVar.f27194a[i12] == i10) {
                if (Intrinsics.a(obj, bVar.f27195b[i12])) {
                    return i12;
                }
                i12++;
            }
            for (int i13 = iA - 1; i13 >= 0 && bVar.f27194a[i13] == i10; i13--) {
                if (Intrinsics.a(obj, bVar.f27195b[i13])) {
                    return i13;
                }
            }
            return ~i12;
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }
}
