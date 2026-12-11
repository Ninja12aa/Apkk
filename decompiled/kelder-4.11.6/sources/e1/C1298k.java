package e1;

import android.view.View;
import java.util.ArrayList;

/* renamed from: e1.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1298k implements r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f8565a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f8566b;

    public C1298k(View view, ArrayList arrayList) {
        this.f8565a = view;
        this.f8566b = arrayList;
    }

    @Override // e1.r
    public final void d(s sVar) {
        sVar.z(this);
        sVar.b(this);
    }

    @Override // e1.r
    public final void e(s sVar) {
        sVar.z(this);
        this.f8565a.setVisibility(8);
        ArrayList arrayList = this.f8566b;
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            ((View) arrayList.get(i5)).setVisibility(0);
        }
    }

    @Override // e1.r
    public final void a() {
    }

    @Override // e1.r
    public final void b() {
    }

    @Override // e1.r
    public final void c() {
    }
}
