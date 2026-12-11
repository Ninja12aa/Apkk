package com.google.android.gms.internal.measurement;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: com.google.android.gms.internal.measurement.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0964u implements Iterator {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f7585S;

    /* renamed from: T, reason: collision with root package name */
    public int f7586T = 0;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ AbstractSet f7587U;

    public /* synthetic */ C0964u(AbstractSet abstractSet, int i5) {
        this.f7585S = i5;
        this.f7587U = abstractSet;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f7585S) {
            case 0:
                int i5 = this.f7586T;
                C0973v c0973v = (C0973v) this.f7587U;
                if (i5 < c0973v.b() - c0973v.a()) {
                }
                break;
            default:
                if (this.f7586T < ((L8) ((androidx.datastore.preferences.protobuf.d0) this.f7587U).f5726T).f7032e) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f7585S) {
            case 0:
                int i5 = this.f7586T;
                C0973v c0973v = (C0973v) this.f7587U;
                if (i5 >= c0973v.b() - c0973v.a()) {
                    throw new NoSuchElementException();
                }
                Object obj = c0973v.f7603T.f7627S[c0973v.a() + i5];
                this.f7586T = i5 + 1;
                return obj;
            default:
                int i6 = this.f7586T;
                this.f7586T = i6 + 1;
                L8 l8 = (L8) ((androidx.datastore.preferences.protobuf.d0) this.f7587U).f5726T;
                return l8.d(l8.f7031d[i6] & 31);
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f7585S) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }
}
