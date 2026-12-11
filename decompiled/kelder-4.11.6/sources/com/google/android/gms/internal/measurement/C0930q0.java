package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.q0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0930q0 extends AbstractList {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f7508S;

    /* renamed from: T, reason: collision with root package name */
    public final List f7509T;

    /* renamed from: U, reason: collision with root package name */
    public final Object f7510U;

    public /* synthetic */ C0930q0(List list, Object obj, int i5) {
        this.f7508S = i5;
        this.f7509T = list;
        this.f7510U = obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i5) {
        switch (this.f7508S) {
            case 0:
                int c6 = ((C0873k0) ((InterfaceC0912o0) this.f7509T)).c(i5);
                ((C0833g0) ((InterfaceC0921p0) this.f7510U)).getClass();
                K a3 = K.a(c6);
                return a3 == null ? K.UNKNOWN : a3;
            default:
                return ((com.google.protobuf.S) this.f7510U).convert(this.f7509T.get(i5));
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        switch (this.f7508S) {
            case 0:
                return ((C0873k0) ((InterfaceC0912o0) this.f7509T)).f7408U;
            default:
                return this.f7509T.size();
        }
    }
}
