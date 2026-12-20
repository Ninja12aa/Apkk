package O;

import android.content.Intent;
import android.content.IntentSender;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: renamed from: O.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0974z implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5418a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f5419b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5420c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f5421d;

    public /* synthetic */ RunnableC0974z(A a10, List list, int i10) {
        this.f5420c = a10;
        this.f5421d = list;
        this.f5419b = i10;
    }

    public /* synthetic */ RunnableC0974z(androidx.profileinstaller.b bVar, int i10, Serializable serializable) {
        this.f5420c = bVar;
        this.f5419b = i10;
        this.f5421d = serializable;
    }

    public /* synthetic */ RunnableC0974z(f.j.g gVar, int i10, IntentSender.SendIntentException sendIntentException) {
        this.f5420c = gVar;
        this.f5419b = i10;
        this.f5421d = sendIntentException;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f5419b;
        Object obj = this.f5420c;
        ?? r10 = this.f5421d;
        switch (this.f5418a) {
            case 0:
                A a10 = (A) obj;
                a10.f5248a.execute(new RunnableC0971w(a10, (List) r10, i10));
                break;
            case 1:
                ((androidx.profileinstaller.b) obj).f15417c.a(i10, (Serializable) r10);
                break;
            default:
                int i11 = f.j.g.f27138j;
                ((f.j.g) obj).a(i10, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) r10));
                break;
        }
    }
}
