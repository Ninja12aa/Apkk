package com.google.firebase.storage;

import android.util.Log;
import com.google.android.gms.common.internal.D;
import com.google.android.gms.tasks.TaskCompletionSource;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class i implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11024a;

    /* renamed from: b, reason: collision with root package name */
    public final n f11025b;

    /* renamed from: c, reason: collision with root package name */
    public final TaskCompletionSource f11026c;

    /* renamed from: d, reason: collision with root package name */
    public final M5.e f11027d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f11028e;

    /* renamed from: f, reason: collision with root package name */
    public Object f11029f;

    public i(n nVar, TaskCompletionSource taskCompletionSource, k kVar) {
        this.f11024a = 1;
        this.f11029f = null;
        this.f11025b = nVar;
        this.f11026c = taskCompletionSource;
        this.f11028e = kVar;
        f fVar = nVar.f11047b;
        Q4.i iVar = fVar.f11009a;
        iVar.b();
        this.f11027d = new M5.e(iVar.f5448a, fVar.b(), fVar.a(), fVar.f11015g);
    }

    @Override // java.lang.Runnable
    public final void run() {
        h a2;
        switch (this.f11024a) {
            case 0:
                n nVar = this.f11025b;
                s3.k b9 = nVar.b();
                f fVar = nVar.f11047b;
                N5.b bVar = new N5.b(b9, fVar.f11009a, (Integer) this.f11029f, (String) this.f11028e);
                this.f11027d.a(bVar, true);
                boolean l = bVar.l();
                TaskCompletionSource taskCompletionSource = this.f11026c;
                if (l) {
                    try {
                        a2 = h.a(fVar, bVar.i());
                    } catch (JSONException e9) {
                        Log.e("ListTask", "Unable to parse response body. " + bVar.f4757f, e9);
                        taskCompletionSource.setException(j.b(e9, 0));
                        return;
                    }
                } else {
                    a2 = null;
                }
                if (taskCompletionSource != null) {
                    bVar.a(taskCompletionSource, a2);
                    break;
                }
                break;
            default:
                n nVar2 = this.f11025b;
                N5.g gVar = new N5.g(nVar2.b(), nVar2.f11047b.f11009a, ((k) this.f11028e).a());
                this.f11027d.a(gVar, true);
                boolean l8 = gVar.l();
                TaskCompletionSource taskCompletionSource2 = this.f11026c;
                if (l8) {
                    try {
                        this.f11029f = new D2.p(gVar.i(), nVar2).b();
                    } catch (JSONException e10) {
                        Log.e("UpdateMetadataTask", "Unable to parse a valid JSON object from resulting metadata:" + gVar.f4757f, e10);
                        taskCompletionSource2.setException(j.b(e10, 0));
                        return;
                    }
                }
                gVar.a(taskCompletionSource2, (k) this.f11029f);
                break;
        }
    }

    public i(n nVar, Integer num, String str, TaskCompletionSource taskCompletionSource) {
        this.f11024a = 0;
        D.g(nVar);
        this.f11025b = nVar;
        this.f11029f = num;
        this.f11028e = str;
        this.f11026c = taskCompletionSource;
        f fVar = nVar.f11047b;
        Q4.i iVar = fVar.f11009a;
        iVar.b();
        this.f11027d = new M5.e(iVar.f5448a, fVar.b(), fVar.a(), fVar.f11014f);
    }
}
