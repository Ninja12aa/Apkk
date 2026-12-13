package com.google.android.recaptcha.internal;

import A7.a;
import I7.p;
import P7.g;
import Q7.E;
import com.google.android.gms.tasks.Task;
import com.google.android.recaptcha.RecaptchaAction;
import com.google.android.recaptcha.RecaptchaClient;
import com.google.android.recaptcha.RecaptchaTasksClient;
import java.util.UUID;
import kotlin.jvm.internal.k;
import x7.C1498g;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
public final class zzdc implements RecaptchaClient, RecaptchaTasksClient {
    private static final g zza = new g("^[a-zA-Z0-9/_]{0,100}$");
    private final zzcn zzb;
    private final String zzc;
    private final zzek zzd;
    private final zzbi zze;

    public zzdc(zzcn zzcnVar, String str, zzbi zzbiVar, zzek zzekVar) {
        this.zzb = zzcnVar;
        this.zzc = str;
        this.zze = zzbiVar;
        this.zzd = zzekVar;
    }

    public static final void zze(zzdc zzdcVar, long j9, RecaptchaAction recaptchaAction) {
        g gVar = zza;
        String input = recaptchaAction.getAction();
        gVar.getClass();
        k.f(input, "input");
        zzbd zzbdVar = !gVar.f5367a.matcher(input).matches() ? new zzbd(zzbb.zzg, zzba.zzh, null) : null;
        if (j9 < 5000) {
            zzbdVar = new zzbd(zzbb.zzb, zzba.zzI, null);
        }
        if (zzbdVar != null) {
            throw zzbdVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzf(RecaptchaAction recaptchaAction, long j9, InterfaceC1572f interfaceC1572f) {
        zzcy zzcyVar;
        int i9;
        String uuid;
        zzbd zzbdVar;
        if (interfaceC1572f instanceof zzcy) {
            zzcyVar = (zzcy) interfaceC1572f;
            int i10 = zzcyVar.zzc;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                zzcyVar.zzc = i10 - Integer.MIN_VALUE;
                Object obj = zzcyVar.zza;
                Object obj2 = a.f168a;
                i9 = zzcyVar.zzc;
                if (i9 != 0) {
                    p8.a.B(obj);
                    try {
                        uuid = UUID.randomUUID().toString();
                    } catch (zzbd e9) {
                        e = e9;
                        zzbdVar = e;
                        return p8.a.e(zzbdVar.zzc());
                    }
                    try {
                        p zzczVar = new zzcz(this, j9, recaptchaAction, uuid, null);
                        zzcyVar.zzc = 1;
                        obj = zzg(uuid, zzczVar, zzcyVar);
                        if (obj == obj2) {
                            return obj2;
                        }
                    } catch (zzbd e10) {
                        e = e10;
                        zzbdVar = e;
                        return p8.a.e(zzbdVar.zzc());
                    }
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    try {
                        p8.a.B(obj);
                    } catch (zzbd e11) {
                        zzbdVar = e11;
                        return p8.a.e(zzbdVar.zzc());
                    }
                }
                return ((C1498g) obj).f17661a;
            }
        }
        zzcyVar = new zzcy(this, interfaceC1572f);
        Object obj3 = zzcyVar.zza;
        Object obj22 = a.f168a;
        i9 = zzcyVar.zzc;
        if (i9 != 0) {
        }
        return ((C1498g) obj3).f17661a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /* JADX WARN: Type inference failed for: r5v5, types: [com.google.android.recaptcha.internal.zzen] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzg(String str, p pVar, InterfaceC1572f interfaceC1572f) {
        zzdb zzdbVar;
        int i9;
        try {
            if (interfaceC1572f instanceof zzdb) {
                zzdbVar = (zzdb) interfaceC1572f;
                int i10 = zzdbVar.zzc;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    zzdbVar.zzc = i10 - Integer.MIN_VALUE;
                    Object obj = zzdbVar.zza;
                    Object obj2 = a.f168a;
                    i9 = zzdbVar.zzc;
                    if (i9 != 0) {
                        p8.a.B(obj);
                        zzek zza2 = this.zzd.zza();
                        zza2.zzc(str);
                        zzen zzf = zza2.zzf(9);
                        zzdbVar.zzd = zzf;
                        zzdbVar.zzc = 1;
                        obj = pVar.invoke(zza2, zzdbVar);
                        str = zzf;
                        if (obj == obj2) {
                            return obj2;
                        }
                    } else {
                        if (i9 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        zzen zzenVar = zzdbVar.zzd;
                        p8.a.B(obj);
                        str = zzenVar;
                    }
                    str.zza();
                    return obj;
                }
            }
            if (i9 != 0) {
            }
            str.zza();
            return obj;
        } catch (zzbd e9) {
            str.zzb(e9);
            throw e9;
        } catch (Exception e10) {
            zzbd zzbdVar = new zzbd(zzbb.zzb, zzba.zzX, e10.getMessage());
            str.zzb(zzbdVar);
            throw zzbdVar;
        }
        zzdbVar = new zzdb(this, interfaceC1572f);
        Object obj3 = zzdbVar.zza;
        Object obj22 = a.f168a;
        i9 = zzdbVar.zzc;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // com.google.android.recaptcha.RecaptchaClient
    /* renamed from: execute-0E7RQCE */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo2execute0E7RQCE(RecaptchaAction recaptchaAction, long j9, InterfaceC1572f interfaceC1572f) {
        zzcw zzcwVar;
        int i9;
        if (interfaceC1572f instanceof zzcw) {
            zzcwVar = (zzcw) interfaceC1572f;
            int i10 = zzcwVar.zzc;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                zzcwVar.zzc = i10 - Integer.MIN_VALUE;
                Object obj = zzcwVar.zza;
                Object obj2 = a.f168a;
                i9 = zzcwVar.zzc;
                if (i9 == 0) {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p8.a.B(obj);
                    return ((C1498g) obj).f17661a;
                }
                p8.a.B(obj);
                zzcwVar.zzc = 1;
                Object zzf = zzf(recaptchaAction, j9, zzcwVar);
                return zzf == obj2 ? obj2 : zzf;
            }
        }
        zzcwVar = new zzcw(this, interfaceC1572f);
        Object obj3 = zzcwVar.zza;
        Object obj22 = a.f168a;
        i9 = zzcwVar.zzc;
        if (i9 == 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // com.google.android.recaptcha.RecaptchaClient
    /* renamed from: execute-gIAlu-s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo3executegIAlus(RecaptchaAction recaptchaAction, InterfaceC1572f interfaceC1572f) {
        zzcx zzcxVar;
        int i9;
        if (interfaceC1572f instanceof zzcx) {
            zzcxVar = (zzcx) interfaceC1572f;
            int i10 = zzcxVar.zzc;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                zzcxVar.zzc = i10 - Integer.MIN_VALUE;
                Object obj = zzcxVar.zza;
                Object obj2 = a.f168a;
                i9 = zzcxVar.zzc;
                if (i9 == 0) {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p8.a.B(obj);
                    return ((C1498g) obj).f17661a;
                }
                p8.a.B(obj);
                zzcxVar.zzc = 1;
                Object mo2execute0E7RQCE = mo2execute0E7RQCE(recaptchaAction, 10000L, zzcxVar);
                return mo2execute0E7RQCE == obj2 ? obj2 : mo2execute0E7RQCE;
            }
        }
        zzcxVar = new zzcx(this, interfaceC1572f);
        Object obj3 = zzcxVar.zza;
        Object obj22 = a.f168a;
        i9 = zzcxVar.zzc;
        if (i9 == 0) {
        }
    }

    @Override // com.google.android.recaptcha.RecaptchaTasksClient
    public final Task<String> executeTask(RecaptchaAction recaptchaAction) {
        return zzas.zza(E.c(this.zze.zzb(), new zzda(this, recaptchaAction, 10000L, null)));
    }

    public final String zzd() {
        return this.zzc;
    }

    @Override // com.google.android.recaptcha.RecaptchaTasksClient
    public final Task<String> executeTask(RecaptchaAction recaptchaAction, long j9) {
        return zzas.zza(E.c(this.zze.zzb(), new zzda(this, recaptchaAction, j9, null)));
    }
}
