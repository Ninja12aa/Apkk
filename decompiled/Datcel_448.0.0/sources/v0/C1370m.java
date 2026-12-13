package v0;

import android.util.SparseBooleanArray;
import y0.AbstractC1506a;

/* renamed from: v0.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1370m {

    /* renamed from: a, reason: collision with root package name */
    public final SparseBooleanArray f16905a;

    public C1370m(SparseBooleanArray sparseBooleanArray) {
        this.f16905a = sparseBooleanArray;
    }

    public final int a(int i9) {
        SparseBooleanArray sparseBooleanArray = this.f16905a;
        AbstractC1506a.f(i9, sparseBooleanArray.size());
        return sparseBooleanArray.keyAt(i9);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1370m) {
            return this.f16905a.equals(((C1370m) obj).f16905a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f16905a.hashCode();
    }
}
