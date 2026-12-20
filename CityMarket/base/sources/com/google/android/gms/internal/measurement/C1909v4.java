package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.v4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1909v4 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f18430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1926w4 f18431b;

    public C1909v4(C1926w4 c1926w4) {
        Objects.requireNonNull(c1926w4);
        this.f18431b = c1926w4;
        this.f18430a = 0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f18430a < this.f18431b.f18440a.length();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        C1926w4 c1926w4 = this.f18431b;
        String str = c1926w4.f18440a;
        int i10 = this.f18430a;
        if (i10 >= str.length()) {
            throw new NoSuchElementException();
        }
        this.f18430a = i10 + 1;
        return new C1926w4(String.valueOf(c1926w4.f18440a.charAt(i10)));
    }
}
