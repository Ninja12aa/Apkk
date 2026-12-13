package f7;

import android.net.Uri;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import e7.w;
import j7.C0879a;
import java.util.HashMap;
import r2.AbstractC1192f;

/* loaded from: classes.dex */
public final /* synthetic */ class c implements OnCompleteListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12015a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f12016b;

    public /* synthetic */ c(Object obj, int i9) {
        this.f12015a = i9;
        this.f12016b = obj;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        Object obj = this.f12016b;
        switch (this.f12015a) {
            case 0:
                HashMap hashMap = d.f12017c;
                w wVar = (w) obj;
                if (!task.isSuccessful()) {
                    wVar.b(task.getException());
                    break;
                } else {
                    wVar.f(task.getResult());
                    break;
                }
            case 1:
                HashMap hashMap2 = C0879a.f13419c;
                w wVar2 = (w) obj;
                if (!task.isSuccessful()) {
                    wVar2.a(AbstractC1192f.m(task.getException()));
                    break;
                } else {
                    wVar2.f(null);
                    break;
                }
            case 2:
                HashMap hashMap3 = C0879a.f13419c;
                w wVar3 = (w) obj;
                if (!task.isSuccessful()) {
                    wVar3.a(AbstractC1192f.m(task.getException()));
                    break;
                } else {
                    wVar3.f((byte[]) task.getResult());
                    break;
                }
            default:
                HashMap hashMap4 = C0879a.f13419c;
                w wVar4 = (w) obj;
                if (!task.isSuccessful()) {
                    wVar4.a(AbstractC1192f.m(task.getException()));
                    break;
                } else {
                    wVar4.f(((Uri) task.getResult()).toString());
                    break;
                }
        }
    }
}
