package p275r5;

import android.content.Context;
import android.util.SparseIntArray;
import androidx.annotation.NonNull;
import p227o5.C3128e;
import p227o5.C3129f;
import p243p5.a;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseIntArray f35488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3129f f35489b;

    public J() {
        this(C3128e.f33900e);
    }

    public J(@NonNull C3129f c3129f) {
        this.f35488a = new SparseIntArray();
        C3247p.h(c3129f);
        this.f35489b = c3129f;
    }

    public final int a(@NonNull Context context, @NonNull a.f fVar) {
        int i10;
        int iC;
        C3247p.h(context);
        C3247p.h(fVar);
        int i11 = 0;
        if (!fVar.k()) {
            return 0;
        }
        int iL = fVar.l();
        SparseIntArray sparseIntArray = this.f35488a;
        synchronized (sparseIntArray) {
            i10 = sparseIntArray.get(iL, -1);
        }
        if (i10 != -1) {
            return i10;
        }
        SparseIntArray sparseIntArray2 = this.f35488a;
        synchronized (sparseIntArray2) {
            int i12 = 0;
            while (true) {
                try {
                    if (i12 >= sparseIntArray2.size()) {
                        i11 = -1;
                        break;
                    }
                    int iKeyAt = sparseIntArray2.keyAt(i12);
                    if (iKeyAt > iL && sparseIntArray2.get(iKeyAt) == 0) {
                        break;
                    }
                    i12++;
                } catch (Throwable th) {
                    throw th;
                }
            }
            iC = i11 == -1 ? this.f35489b.c(context, iL) : i11;
            sparseIntArray2.put(iL, iC);
        }
        return iC;
    }
}
