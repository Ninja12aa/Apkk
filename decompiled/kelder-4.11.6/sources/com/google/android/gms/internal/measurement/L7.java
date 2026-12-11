package com.google.android.gms.internal.measurement;

import B.C0028p;
import java.util.function.Consumer;

/* loaded from: classes.dex */
public final /* synthetic */ class L7 implements Consumer {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7028a;

    public /* synthetic */ L7(int i5) {
        this.f7028a = i5;
    }

    @Override // java.util.function.Consumer
    public final /* synthetic */ void accept(Object obj) {
        switch (this.f7028a) {
            case 0:
                if (obj != null) {
                    throw new ClassCastException();
                }
                C0028p c0028p = M7.f7039Y;
                throw null;
            default:
                obj.getClass();
                throw new ClassCastException();
        }
    }
}
