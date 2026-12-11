package com.google.android.gms.internal.measurement;

import B.AbstractC0020i;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class U7 {

    /* renamed from: a, reason: collision with root package name */
    public int f7145a;

    /* renamed from: b, reason: collision with root package name */
    public final int f7146b;

    /* renamed from: c, reason: collision with root package name */
    public U7 f7147c;

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f7148d = new HashMap(0);

    public U7(int i5, int i6) {
        if (i5 > i6) {
            throw new IllegalArgumentException();
        }
        this.f7145a = i5;
        this.f7146b = i6;
        this.f7147c = null;
    }

    public final String toString() {
        int identityHashCode = System.identityHashCode(this);
        return AbstractC0020i.l(new StringBuilder(String.valueOf(identityHashCode).length() + 4), "Node", identityHashCode);
    }
}
