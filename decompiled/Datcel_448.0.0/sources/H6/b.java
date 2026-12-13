package H6;

import Y6.i;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import kotlin.jvm.internal.k;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements OnCompleteListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2862a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f2863b;

    public /* synthetic */ b(i iVar, int i9) {
        this.f2862a = i9;
        this.f2863b = iVar;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        switch (this.f2862a) {
            case 0:
                k.f(task, "task");
                boolean isSuccessful = task.isSuccessful();
                i iVar = this.f2863b;
                if (!isSuccessful) {
                    iVar.c(Boolean.FALSE);
                    break;
                } else {
                    iVar.c(Boolean.TRUE);
                    break;
                }
            default:
                k.f(task, "it");
                this.f2863b.c(null);
                break;
        }
    }
}
