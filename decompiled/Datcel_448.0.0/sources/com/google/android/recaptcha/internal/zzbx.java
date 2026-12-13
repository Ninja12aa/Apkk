package com.google.android.recaptcha.internal;

import Q7.C0240t;
import Q7.E;
import Q7.H;
import Q7.InterfaceC0239s;
import Q7.u0;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import z7.InterfaceC1575i;

/* loaded from: classes.dex */
public final class zzbx {
    public static final H zza(Task task) {
        final C0240t a2 = E.a();
        task.addOnCompleteListener(zzbv.zza, new OnCompleteListener() { // from class: com.google.android.recaptcha.internal.zzbu
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task2) {
                InterfaceC1575i interfaceC1575i = InterfaceC0239s.this;
                Exception exception = task2.getException();
                if (exception != null) {
                    ((C0240t) interfaceC1575i).O(exception);
                } else if (task2.isCanceled()) {
                    ((u0) interfaceC1575i).cancel(null);
                } else {
                    ((C0240t) interfaceC1575i).C(task2.getResult());
                }
            }
        });
        return new zzbw(a2);
    }
}
