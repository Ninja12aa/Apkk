package com.genexus.android.core.controls.grids;

import x3.x;

/* loaded from: classes.dex */
class f {

    /* renamed from: a, reason: collision with root package name */
    private final x f6793a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6794b;

    /* renamed from: c, reason: collision with root package name */
    public final int f6795c;

    /* renamed from: d, reason: collision with root package name */
    public final int f6796d;

    public f(int i10, int i11, int i12) {
        this.f6794b = i10;
        this.f6795c = i11;
        this.f6796d = i12;
        this.f6793a = new x(Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f) {
            return this.f6793a.equals(((f) obj).f6793a);
        }
        return false;
    }

    public int hashCode() {
        return this.f6793a.hashCode();
    }
}
