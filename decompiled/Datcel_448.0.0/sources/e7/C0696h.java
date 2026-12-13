package e7;

import X4.AbstractC0315o;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import r2.AbstractC1198l;

/* renamed from: e7.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0696h implements OnCompleteListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11793a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractC0315o f11794b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0704p f11795c;

    public /* synthetic */ C0696h(AbstractC0315o abstractC0315o, C0704p c0704p) {
        this.f11794b = abstractC0315o;
        this.f11795c = c0704p;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        switch (this.f11793a) {
            case 0:
                boolean isSuccessful = task.isSuccessful();
                C0704p c0704p = this.f11795c;
                if (!isSuccessful) {
                    c0704p.a(AbstractC1198l.v(task.getException()));
                    break;
                } else {
                    c0704p.c(t2.c.w(this.f11794b));
                    break;
                }
            default:
                boolean isSuccessful2 = task.isSuccessful();
                C0704p c0704p2 = this.f11795c;
                if (!isSuccessful2) {
                    c0704p2.a(AbstractC1198l.v(task.getException()));
                    break;
                } else {
                    AbstractC0315o abstractC0315o = this.f11794b;
                    abstractC0315o.j().addOnCompleteListener(new C0696h(c0704p2, abstractC0315o));
                    break;
                }
        }
    }

    public /* synthetic */ C0696h(C0704p c0704p, AbstractC0315o abstractC0315o) {
        this.f11795c = c0704p;
        this.f11794b = abstractC0315o;
    }
}
