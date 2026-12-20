package com.google.android.gms.internal.identity;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.a;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import p243p5.b;
import p259q5.InterfaceC3187d;

/* JADX INFO: renamed from: com.google.android.gms.internal.location.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1533i implements OnCompleteListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3187d f17233a;

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        boolean zIsSuccessful = task.isSuccessful();
        InterfaceC3187d interfaceC3187d = this.f17233a;
        if (zIsSuccessful) {
            interfaceC3187d.a(Status.f17118e);
            return;
        }
        if (task.j()) {
            ((a) interfaceC3187d).k(Status.f17121h);
            return;
        }
        Exception exception = task.getException();
        if (exception instanceof b) {
            ((a) interfaceC3187d).k(((b) exception).f34408a);
        } else {
            ((a) interfaceC3187d).k(Status.f17119f);
        }
    }
}
