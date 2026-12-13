package com.google.android.recaptcha;

import A7.a;
import android.app.Application;
import com.google.android.gms.tasks.Task;
import com.google.android.recaptcha.internal.zzcq;
import com.google.android.recaptcha.internal.zzdc;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
public final class Recaptcha {
    public static final Recaptcha INSTANCE = new Recaptcha();

    private Recaptcha() {
    }

    public static final Task<RecaptchaTasksClient> fetchTaskClient(Application application, String str) {
        return zzcq.zze(application, str);
    }

    /* renamed from: getClient-BWLJW6A$default, reason: not valid java name */
    public static /* synthetic */ Object m0getClientBWLJW6A$default(Recaptcha recaptcha, Application application, String str, long j9, InterfaceC1572f interfaceC1572f, int i9, Object obj) {
        if ((i9 & 4) != 0) {
            j9 = 10000;
        }
        return recaptcha.m1getClientBWLJW6A(application, str, j9, interfaceC1572f);
    }

    public static final Task<RecaptchaTasksClient> getTasksClient(Application application, String str) {
        return zzcq.zzc(application, str, 10000L);
    }

    public final Object fetchClient(Application application, String str, InterfaceC1572f interfaceC1572f) {
        return zzcq.zzd(application, str, interfaceC1572f);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /* renamed from: getClient-BWLJW6A, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m1getClientBWLJW6A(Application application, String str, long j9, InterfaceC1572f interfaceC1572f) {
        Recaptcha$getClient$1 recaptcha$getClient$1;
        int i9;
        try {
            if (interfaceC1572f instanceof Recaptcha$getClient$1) {
                recaptcha$getClient$1 = (Recaptcha$getClient$1) interfaceC1572f;
                int i10 = recaptcha$getClient$1.zzc;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    recaptcha$getClient$1.zzc = i10 - Integer.MIN_VALUE;
                    Object obj = recaptcha$getClient$1.zza;
                    a aVar = a.f168a;
                    i9 = recaptcha$getClient$1.zzc;
                    if (i9 != 0) {
                        p8.a.B(obj);
                        recaptcha$getClient$1.zzc = 1;
                        obj = zzcq.zzb(application, str, j9, recaptcha$getClient$1);
                        if (obj == aVar) {
                            return aVar;
                        }
                    } else {
                        if (i9 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p8.a.B(obj);
                    }
                    return (zzdc) obj;
                }
            }
            if (i9 != 0) {
            }
            return (zzdc) obj;
        } catch (Throwable th) {
            return p8.a.e(th);
        }
        recaptcha$getClient$1 = new Recaptcha$getClient$1(this, interfaceC1572f);
        Object obj2 = recaptcha$getClient$1.zza;
        a aVar2 = a.f168a;
        i9 = recaptcha$getClient$1.zzc;
    }

    public static final Task<RecaptchaTasksClient> getTasksClient(Application application, String str, long j9) {
        return zzcq.zzc(application, str, j9);
    }
}
