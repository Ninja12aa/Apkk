package androidx.fragment.app;

import java.util.ArrayList;

/* renamed from: androidx.fragment.app.h0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0658h0 implements InterfaceC0656g0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f5950a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j0 f5951b;

    public C0658h0(j0 j0Var, int i5) {
        this.f5951b = j0Var;
        this.f5950a = i5;
    }

    @Override // androidx.fragment.app.InterfaceC0656g0
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        j0 j0Var = this.f5951b;
        H h6 = j0Var.f5993y;
        int i5 = this.f5950a;
        if (h6 == null || i5 >= 0 || !h6.getChildFragmentManager().P()) {
            return j0Var.Q(arrayList, arrayList2, i5, 1);
        }
        return false;
    }
}
