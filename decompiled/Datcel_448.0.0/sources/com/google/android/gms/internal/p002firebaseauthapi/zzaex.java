package com.google.android.gms.internal.p002firebaseauthapi;

import Q4.i;
import X4.AbstractC0304d;
import X4.AbstractC0315o;
import X4.x;
import Y4.InterfaceC0337o;
import android.app.Activity;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.AbstractC0552k;
import com.google.android.gms.common.api.internal.InterfaceC0553l;
import com.google.android.gms.common.internal.D;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class zzaex<ResultT, CallbackT> implements zzafi<ResultT> {
    protected final int zza;
    protected i zzc;
    protected AbstractC0315o zzd;
    protected CallbackT zze;
    protected InterfaceC0337o zzf;
    protected zzaey<ResultT> zzg;
    protected Executor zzi;
    protected zzahn zzj;
    protected zzahc zzk;
    protected zzagn zzl;
    protected zzahx zzm;
    protected AbstractC0304d zzn;
    protected String zzo;
    protected String zzp;
    protected zzaaj zzq;
    protected zzahk zzr;
    protected zzahj zzs;
    protected zzaij zzt;
    private boolean zzu;
    protected final zzaez zzb = new zzaez(this);
    protected final List<x> zzh = new ArrayList();

    public static class zza extends AbstractC0552k {
        private final List<x> zza;

        private zza(InterfaceC0553l interfaceC0553l, List<x> list) {
            super(interfaceC0553l);
            this.mLifecycleFragment.c("PhoneAuthActivityStopCallback", this);
            this.zza = list;
        }

        public static void zza(Activity activity, List<x> list) {
            InterfaceC0553l fragment = AbstractC0552k.getFragment(activity);
            if (((zza) fragment.d(zza.class, "PhoneAuthActivityStopCallback")) == null) {
                new zza(fragment, list);
            }
        }

        @Override // com.google.android.gms.common.api.internal.AbstractC0552k
        public void onStop() {
            synchronized (this.zza) {
                this.zza.clear();
            }
        }
    }

    public zzaex(int i9) {
        this.zza = i9;
    }

    public abstract void zzb();

    public final void zzb(ResultT resultt) {
        this.zzu = true;
        this.zzg.zza(resultt, null);
    }

    public final zzaex<ResultT, CallbackT> zza(CallbackT callbackt) {
        D.h(callbackt, "external callback cannot be null");
        this.zze = callbackt;
        return this;
    }

    public final zzaex<ResultT, CallbackT> zza(InterfaceC0337o interfaceC0337o) {
        D.h(interfaceC0337o, "external failure callback cannot be null");
        this.zzf = interfaceC0337o;
        return this;
    }

    public final zzaex<ResultT, CallbackT> zza(i iVar) {
        D.h(iVar, "firebaseApp cannot be null");
        this.zzc = iVar;
        return this;
    }

    public final zzaex<ResultT, CallbackT> zza(AbstractC0315o abstractC0315o) {
        D.h(abstractC0315o, "firebaseUser cannot be null");
        this.zzd = abstractC0315o;
        return this;
    }

    public final zzaex<ResultT, CallbackT> zza(x xVar, Activity activity, Executor executor, String str) {
        x zza2 = zzaft.zza(str, xVar, this);
        synchronized (this.zzh) {
            List<x> list = this.zzh;
            D.g(zza2);
            list.add(zza2);
        }
        if (activity != null) {
            zza.zza(activity, this.zzh);
        }
        D.g(executor);
        this.zzi = executor;
        return this;
    }

    public static /* synthetic */ void zza(zzaex zzaexVar) {
        zzaexVar.zzb();
        D.i("no success or failure set on method implementation", zzaexVar.zzu);
    }

    public static /* synthetic */ void zza(zzaex zzaexVar, Status status) {
        InterfaceC0337o interfaceC0337o = zzaexVar.zzf;
        if (interfaceC0337o != null) {
            interfaceC0337o.zza(status);
        }
    }

    public final void zza(Status status) {
        this.zzu = true;
        this.zzg.zza(null, status);
    }
}
