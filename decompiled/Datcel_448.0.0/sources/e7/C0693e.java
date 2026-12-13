package e7;

import X4.AbstractC0315o;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import r2.AbstractC1198l;

/* renamed from: e7.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0693e implements OnCompleteListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11784a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0704p f11785b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AbstractC0315o f11786c;

    public /* synthetic */ C0693e(AbstractC0315o abstractC0315o, C0704p c0704p) {
        this.f11786c = abstractC0315o;
        this.f11785b = c0704p;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        switch (this.f11784a) {
            case 0:
                boolean isSuccessful = task.isSuccessful();
                C0704p c0704p = this.f11785b;
                if (!isSuccessful) {
                    c0704p.a(AbstractC1198l.v(task.getException()));
                    break;
                } else {
                    AbstractC0315o abstractC0315o = this.f11786c;
                    abstractC0315o.j().addOnCompleteListener(new C0693e(c0704p, abstractC0315o));
                    break;
                }
            default:
                boolean isSuccessful2 = task.isSuccessful();
                C0704p c0704p2 = this.f11785b;
                if (!isSuccessful2) {
                    c0704p2.a(AbstractC1198l.v(task.getException()));
                    break;
                } else {
                    c0704p2.c(t2.c.w(this.f11786c));
                    break;
                }
        }
    }

    public /* synthetic */ C0693e(C0704p c0704p, AbstractC0315o abstractC0315o) {
        this.f11785b = c0704p;
        this.f11786c = abstractC0315o;
    }
}
