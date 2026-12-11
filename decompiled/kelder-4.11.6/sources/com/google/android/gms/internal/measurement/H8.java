package com.google.android.gms.internal.measurement;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class H8 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6879a;

    public /* synthetic */ H8(int i5) {
        this.f6879a = i5;
    }

    public final void a(r8 r8Var, Iterator it, D8 d8) {
        switch (this.f6879a) {
            case 0:
                return;
            default:
                if (!r8Var.f7539c) {
                    throw new IllegalStateException("non repeating key");
                }
                if (!r8Var.f7540d || ((F) F.f6811T.get()).f6812S <= 20) {
                    r8Var.a(it, d8);
                    return;
                } else {
                    while (it.hasNext()) {
                        d8.a(it.next(), r8Var.f7537a);
                    }
                    return;
                }
        }
    }

    private final void b(r8 r8Var, Iterator it, D8 d8) {
    }
}
