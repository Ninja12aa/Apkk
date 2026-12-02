package B0;

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: B0.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0041d implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f541H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ C0052o f542L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ k0 f543M;

    public /* synthetic */ RunnableC0041d(C0052o c0052o, k0 k0Var, int i6) {
        this.f541H = i6;
        this.f542L = c0052o;
        this.f543M = k0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f541H) {
            case 0:
                C0052o c0052o = this.f542L;
                G5.i.f("this$0", c0052o);
                k0 k0Var = this.f543M;
                G5.i.f("$operation", k0Var);
                c0052o.a(k0Var);
                return;
            case 1:
                C0052o c0052o2 = this.f542L;
                ArrayList arrayList = c0052o2.f605b;
                k0 k0Var2 = this.f543M;
                if (arrayList.contains(k0Var2)) {
                    o0 o0Var = k0Var2.f590a;
                    View view = k0Var2.f592c.f392z0;
                    G5.i.e("operation.fragment.mView", view);
                    o0Var.a(view, c0052o2.f604a);
                    return;
                }
                return;
            default:
                C0052o c0052o3 = this.f542L;
                ArrayList arrayList2 = c0052o3.f605b;
                k0 k0Var3 = this.f543M;
                arrayList2.remove(k0Var3);
                c0052o3.f606c.remove(k0Var3);
                return;
        }
    }
}
