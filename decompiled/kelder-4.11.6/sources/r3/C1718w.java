package r3;

import Y2.AbstractC0483n0;
import java.util.Set;

/* renamed from: r3.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1718w extends AbstractC0483n0 {
    @Override // Y2.AbstractC0483n0
    public final void a(B b2, Set set) {
        synchronized (b2) {
            if (b2.f11697Z == null) {
                b2.f11697Z = set;
            }
        }
    }

    @Override // Y2.AbstractC0483n0
    public final int b(B b2) {
        int i5;
        synchronized (b2) {
            i5 = b2.f11698a0 - 1;
            b2.f11698a0 = i5;
        }
        return i5;
    }
}
