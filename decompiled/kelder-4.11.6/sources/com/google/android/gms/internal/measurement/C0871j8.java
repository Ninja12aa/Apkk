package com.google.android.gms.internal.measurement;

import java.util.Arrays;

/* renamed from: com.google.android.gms.internal.measurement.j8, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0871j8 extends AbstractC0842h {

    /* renamed from: e, reason: collision with root package name */
    public Object[] f7402e;

    /* renamed from: f, reason: collision with root package name */
    public int f7403f;

    @Override // com.google.android.gms.internal.measurement.AbstractC0842h
    public final int a() {
        return this.f7403f;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0842h
    public final r8 h(int i5) {
        if (i5 < this.f7403f) {
            return (r8) this.f7402e[i5 + i5];
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0842h
    public final Object i(int i5) {
        if (i5 < this.f7403f) {
            return this.f7402e[i5 + i5 + 1];
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0842h
    public final Object j(r8 r8Var) {
        int l6 = l(r8Var);
        if (l6 == -1) {
            return null;
        }
        return r8Var.f7538b.cast(this.f7402e[l6 + l6 + 1]);
    }

    public final void k(r8 r8Var, Object obj) {
        int l6;
        if (!r8Var.f7539c && (l6 = l(r8Var)) != -1) {
            AbstractC0868j5.b(obj, "metadata value");
            this.f7402e[l6 + l6 + 1] = obj;
            return;
        }
        int i5 = this.f7403f + 1;
        Object[] objArr = this.f7402e;
        int length = objArr.length;
        if (i5 + i5 > length) {
            this.f7402e = Arrays.copyOf(objArr, length + length);
        }
        Object[] objArr2 = this.f7402e;
        int i6 = this.f7403f;
        int i7 = i6 + i6;
        objArr2[i7] = r8Var;
        AbstractC0868j5.b(obj, "metadata value");
        objArr2[i7 + 1] = obj;
        this.f7403f++;
    }

    public final int l(r8 r8Var) {
        for (int i5 = 0; i5 < this.f7403f; i5++) {
            if (this.f7402e[i5 + i5].equals(r8Var)) {
                return i5;
            }
        }
        return -1;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Metadata{");
        for (int i5 = 0; i5 < this.f7403f; i5++) {
            sb.append(" '");
            sb.append(h(i5));
            sb.append("': ");
            sb.append(i(i5));
        }
        sb.append(" }");
        return sb.toString();
    }
}
