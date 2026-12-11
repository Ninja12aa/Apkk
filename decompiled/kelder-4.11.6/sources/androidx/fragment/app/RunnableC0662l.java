package androidx.fragment.app;

import android.graphics.Rect;
import android.util.Log;
import android.view.View;

/* renamed from: androidx.fragment.app.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0662l implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f5996S = 1;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Object f5997T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ Object f5998U;

    public /* synthetic */ RunnableC0662l(A0 a02, View view, Rect rect) {
        this.f5997T = view;
        this.f5998U = rect;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f5996S) {
            case 0:
                F0 operation = (F0) this.f5997T;
                kotlin.jvm.internal.l.f(operation, "$operation");
                C0664n this$0 = (C0664n) this.f5998U;
                kotlin.jvm.internal.l.f(this$0, "this$0");
                if (j0.J(2)) {
                    Log.v("FragmentManager", "Transition for operation " + operation + " has completed");
                }
                operation.c(this$0);
                break;
            default:
                A0.g((View) this.f5997T, (Rect) this.f5998U);
                break;
        }
    }

    public /* synthetic */ RunnableC0662l(F0 f02, C0664n c0664n) {
        this.f5997T = f02;
        this.f5998U = c0664n;
    }
}
