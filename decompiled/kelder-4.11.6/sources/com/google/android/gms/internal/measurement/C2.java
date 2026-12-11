package com.google.android.gms.internal.measurement;

import B.AbstractC0020i;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* loaded from: classes.dex */
public final class C2 implements Iterator {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f6765S;

    /* renamed from: T, reason: collision with root package name */
    public int f6766T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ Object f6767U;

    public /* synthetic */ C2(int i5, Object obj) {
        this.f6765S = i5;
        this.f6767U = obj;
        this.f6766T = 0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f6765S) {
            case 0:
                if (this.f6766T < ((D2) this.f6767U).f6784S.length()) {
                }
                break;
            case 1:
                if (this.f6766T < ((D2) this.f6767U).f6784S.length()) {
                }
                break;
            default:
                if (this.f6766T < ((C0903n0) this.f6767U).s()) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        switch (this.f6765S) {
            case 0:
                String str = ((D2) this.f6767U).f6784S;
                int i5 = this.f6766T;
                if (i5 >= str.length()) {
                    throw new NoSuchElementException();
                }
                this.f6766T = i5 + 1;
                return new D2(String.valueOf(i5));
            case 1:
                D2 d22 = (D2) this.f6767U;
                String str2 = d22.f6784S;
                int i6 = this.f6766T;
                if (i6 >= str2.length()) {
                    throw new NoSuchElementException();
                }
                this.f6766T = i6 + 1;
                return new D2(String.valueOf(d22.f6784S.charAt(i6)));
            default:
                int i7 = this.f6766T;
                C0903n0 c0903n0 = (C0903n0) this.f6767U;
                if (i7 >= c0903n0.s()) {
                    int i8 = this.f6766T;
                    throw new NoSuchElementException(AbstractC0020i.l(new StringBuilder(String.valueOf(i8).length() + 21), "Out of bounds index: ", i8));
                }
                int i9 = this.f6766T;
                this.f6766T = i9 + 1;
                return c0903n0.t(i9);
        }
    }

    public C2(D2 d22) {
        this.f6765S = 0;
        Objects.requireNonNull(d22);
        this.f6767U = d22;
        this.f6766T = 0;
    }
}
