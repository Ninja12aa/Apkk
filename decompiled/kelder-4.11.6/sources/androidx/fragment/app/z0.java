package androidx.fragment.app;

import android.view.View;
import java.lang.reflect.Field;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class z0 implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f6109S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ ArrayList f6110T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ ArrayList f6111U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ ArrayList f6112V;

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ ArrayList f6113W;

    public z0(int i5, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4) {
        this.f6109S = i5;
        this.f6110T = arrayList;
        this.f6111U = arrayList2;
        this.f6112V = arrayList3;
        this.f6113W = arrayList4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        for (int i5 = 0; i5 < this.f6109S; i5++) {
            View view = (View) this.f6110T.get(i5);
            String str = (String) this.f6111U.get(i5);
            Field field = w0.I.f12291a;
            view.setTransitionName(str);
            ((View) this.f6112V.get(i5)).setTransitionName((String) this.f6113W.get(i5));
        }
    }
}
