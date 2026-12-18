package com.android.billingclient.api;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import com.android.billingclient.api.BillingClient;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.android.gms.internal.play_billing.zzje;
import com.google.android.gms.internal.play_billing.zzjg;
import com.google.android.gms.internal.play_billing.zzji;
import com.google.android.gms.internal.play_billing.zzjk;
import com.google.android.gms.internal.play_billing.zzjl;
import com.google.android.gms.internal.play_billing.zzjn;
import com.google.android.gms.internal.play_billing.zzjp;
import com.google.android.gms.internal.play_billing.zzjs;
import com.google.android.gms.internal.play_billing.zzkz;
import com.google.android.gms.internal.play_billing.zzlb;
import com.google.android.gms.internal.play_billing.zzlf;
import com.google.android.gms.internal.play_billing.zzlg;
import com.google.android.gms.internal.play_billing.zzli;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.android.billingclient:billing@@9.0.0 */
/* loaded from: classes.dex */
public final class zzbw implements ServiceConnection {
    final /* synthetic */ BillingClientImpl zza;
    private final BillingClientStateListener zzb;
    private final com.google.android.gms.internal.play_billing.zzbn zzc;
    private final com.google.android.gms.internal.play_billing.zzbn zzd;
    private final int zze;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzbw(BillingClientImpl billingClientImpl, BillingClientStateListener billingClientStateListener, int i, zzci zzciVar) {
        com.google.android.gms.internal.play_billing.zzbq zzbqVar;
        com.google.android.gms.internal.play_billing.zzbq zzbqVar2;
        Objects.requireNonNull(billingClientImpl);
        this.zza = billingClientImpl;
        zzbqVar = billingClientImpl.zzM;
        this.zzc = com.google.android.gms.internal.play_billing.zzbn.zzc(zzbqVar);
        zzbqVar2 = billingClientImpl.zzM;
        this.zzd = com.google.android.gms.internal.play_billing.zzbn.zzc(zzbqVar2);
        this.zzb = billingClientStateListener;
        this.zze = i;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:38|39|(3:87|88|(1:90))|41|(4:(3:73|74|(11:76|77|78|44|45|46|47|48|49|50|52))|49|50|52)|43|44|45|46|47|48) */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0139, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x014a, code lost:
    
        r2 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0135, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0136, code lost:
    
        r1 = 25;
     */
    /* JADX WARN: Removed duplicated region for block: B:56:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01ad A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object zza(zzbw zzbwVar) {
        Object obj;
        int i;
        int i2;
        Bundle bundle;
        Object obj2;
        com.google.android.gms.internal.play_billing.zzar zzarVar;
        Context context;
        int i3;
        int i4;
        zzjn zzjnVar;
        int zzc;
        int i5;
        Context context2;
        Context context3;
        Context context4;
        Context context5;
        int i6;
        long j;
        char c;
        BillingClientImpl billingClientImpl;
        long j2;
        long j3;
        long j4;
        Context context6;
        String str;
        String str2;
        Long l;
        PendingPurchasesParams pendingPurchasesParams;
        PendingPurchasesParams pendingPurchasesParams2;
        PendingPurchasesParams pendingPurchasesParams3;
        PendingPurchasesParams pendingPurchasesParams4;
        Context context7;
        String str3;
        String str4;
        Long l2;
        BillingClientImpl billingClientImpl2 = zzbwVar.zza;
        obj = billingClientImpl2.zza;
        synchronized (obj) {
            i = billingClientImpl2.zzb;
            if (i != 3) {
                i2 = billingClientImpl2.zzb;
                boolean z = i2 == 1;
                if (TextUtils.isEmpty(null)) {
                    bundle = null;
                } else {
                    bundle = new Bundle();
                    bundle.putString("accountName", null);
                    str3 = billingClientImpl2.zzc;
                    str4 = billingClientImpl2.zzd;
                    l2 = billingClientImpl2.zzL;
                    com.google.android.gms.internal.play_billing.zzc.zzc(bundle, str3, str4, l2.longValue());
                }
                zzjn zzjnVar2 = zzjn.REASON_UNSPECIFIED;
                obj2 = billingClientImpl2.zza;
                synchronized (obj2) {
                    zzarVar = billingClientImpl2.zzi;
                }
                if (zzarVar == null) {
                    BillingClientImpl billingClientImpl3 = zzbwVar.zza;
                    billingClientImpl3.zzbj(0);
                    int i7 = zzbwVar.zze;
                    zzjn zzjnVar3 = zzjn.SERVICE_RESET_TO_NULL;
                    BillingResult billingResult = zzdc.zzj;
                    billingClientImpl3.zzbi(zzjnVar3, billingResult, i7);
                    zzbwVar.zzk(billingResult);
                } else {
                    context = zzbwVar.zza.zzg;
                    String packageName = context.getPackageName();
                    try {
                        char c2 = 25;
                        if (zzarVar.zzb(25, packageName, BillingClient.ProductType.INAPP) == 0) {
                            BillingClientImpl billingClientImpl4 = zzbwVar.zza;
                            context2 = billingClientImpl4.zzg;
                            long zzb = zzem.zzb(context2);
                            context3 = billingClientImpl4.zzg;
                            long zzc2 = zzem.zzc(context3);
                            context4 = billingClientImpl4.zzg;
                            double zza = zzem.zza(context4);
                            context5 = billingClientImpl4.zzg;
                            long zzd = zzem.zzd(context5);
                            int i8 = 0;
                            long j5 = zzc2;
                            Exception e = null;
                            while (true) {
                                long j6 = i8;
                                if (j6 > zzb) {
                                    break;
                                }
                                try {
                                    try {
                                        Boolean valueOf = Boolean.valueOf(z);
                                        try {
                                            Bundle bundle2 = new Bundle();
                                            context6 = billingClientImpl4.zzg;
                                            try {
                                                bundle2.putString("callingPackage", context6.getPackageName());
                                                str = billingClientImpl4.zzc;
                                                str2 = billingClientImpl4.zzd;
                                                l = billingClientImpl4.zzL;
                                                long j7 = j5;
                                                int i9 = i8;
                                                try {
                                                    try {
                                                        com.google.android.gms.internal.play_billing.zzc.zzc(bundle2, str, str2, l.longValue());
                                                        pendingPurchasesParams = billingClientImpl4.zzF;
                                                        if (pendingPurchasesParams != null) {
                                                            try {
                                                                pendingPurchasesParams2 = billingClientImpl4.zzF;
                                                                if (pendingPurchasesParams2.isEnabledForOneTimeProducts()) {
                                                                    bundle2.putBoolean(InAppPurchaseConstants.METHOD_ENABLE_PENDING_PURCHASES, true);
                                                                }
                                                            } catch (SecurityException e2) {
                                                                e = e2;
                                                                i8 = i9;
                                                                zzbwVar.zzl(e, z, i8);
                                                                return null;
                                                            }
                                                        }
                                                        pendingPurchasesParams3 = billingClientImpl4.zzF;
                                                    } catch (SecurityException e3) {
                                                        e = e3;
                                                        i6 = i9;
                                                    }
                                                    try {
                                                        if (pendingPurchasesParams3 != null) {
                                                            try {
                                                                pendingPurchasesParams4 = billingClientImpl4.zzF;
                                                                if (pendingPurchasesParams4.isEnabledForPrepaidPlans()) {
                                                                    bundle2.putBoolean("enablePendingPurchaseForSubscriptions", true);
                                                                    context7 = billingClientImpl4.zzg;
                                                                    String packageName2 = context7.getPackageName();
                                                                    BillingClientImpl billingClientImpl5 = billingClientImpl4;
                                                                    j = j7;
                                                                    i6 = i9;
                                                                    billingClientImpl = billingClientImpl4;
                                                                    j2 = zzb;
                                                                    j3 = zzd;
                                                                    c = 25;
                                                                    zzarVar.zzq(25, packageName2, bundle2, new zzcd(billingClientImpl5, zzbwVar, valueOf, i6, null));
                                                                    break;
                                                                }
                                                            } catch (Exception e4) {
                                                                e = e4;
                                                                j2 = zzb;
                                                                j = j7;
                                                                c = 25;
                                                                i6 = i9;
                                                                billingClientImpl = billingClientImpl4;
                                                                j3 = zzd;
                                                                if (j6 == zzb) {
                                                                }
                                                            }
                                                        }
                                                        zzarVar.zzq(25, packageName2, bundle2, new zzcd(billingClientImpl5, zzbwVar, valueOf, i6, null));
                                                        break;
                                                        break;
                                                    } catch (Exception e5) {
                                                        e = e5;
                                                        if (j6 == zzb) {
                                                            StringBuilder sb = new StringBuilder("Transient error during initialize(), retrying in ");
                                                            j4 = j;
                                                            sb.append(j4);
                                                            sb.append("ms");
                                                            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", sb.toString(), e);
                                                            try {
                                                                Thread.sleep(j4);
                                                                j5 = (long) Math.min(j4 * zza, j3);
                                                                i8 = i6 + 1;
                                                                c2 = c;
                                                                zzd = j3;
                                                                billingClientImpl4 = billingClientImpl;
                                                                zzb = j2;
                                                            } catch (InterruptedException e6) {
                                                                Thread.currentThread().interrupt();
                                                                zzbwVar.zzl(e6, z, i6);
                                                            }
                                                        } else {
                                                            i8 = i6;
                                                            zzbwVar.zzl(e, z, i8);
                                                            return null;
                                                        }
                                                    }
                                                    context7 = billingClientImpl4.zzg;
                                                    String packageName22 = context7.getPackageName();
                                                    BillingClientImpl billingClientImpl52 = billingClientImpl4;
                                                    j = j7;
                                                    i6 = i9;
                                                    billingClientImpl = billingClientImpl4;
                                                    j2 = zzb;
                                                    j3 = zzd;
                                                    c = 25;
                                                } catch (Exception e7) {
                                                    e = e7;
                                                }
                                            } catch (Exception e8) {
                                                e = e8;
                                                i6 = i8;
                                                j = j5;
                                                billingClientImpl = billingClientImpl4;
                                                j2 = zzb;
                                                c = 25;
                                            }
                                        } catch (SecurityException e9) {
                                            e = e9;
                                        }
                                    } catch (Exception e10) {
                                        e = e10;
                                        i6 = i8;
                                        j = j5;
                                        c = c2;
                                        billingClientImpl = billingClientImpl4;
                                        j2 = zzb;
                                    }
                                } catch (SecurityException e11) {
                                    e = e11;
                                }
                                j5 = (long) Math.min(j4 * zza, j3);
                                i8 = i6 + 1;
                                c2 = c;
                                zzd = j3;
                                billingClientImpl4 = billingClientImpl;
                                zzb = j2;
                            }
                            zzbwVar.zzl(e, z, i8);
                        } else {
                            int i10 = 28;
                            int i11 = 3;
                            int i12 = 28;
                            while (true) {
                                if (i12 < 3) {
                                    i12 = 0;
                                    break;
                                }
                                try {
                                    com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "trying subs apiVersion: " + i12);
                                    if (bundle == null) {
                                        i11 = zzarVar.zzb(i12, packageName, BillingClient.ProductType.SUBS);
                                    } else {
                                        i11 = zzarVar.zzc(i12, packageName, BillingClient.ProductType.SUBS, bundle);
                                    }
                                    if (i11 == 0) {
                                        com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "highestLevelSupportedForSubs: " + i12);
                                        break;
                                    }
                                    i12--;
                                } catch (Exception e12) {
                                    zzbwVar.zzm(e12, z);
                                }
                            }
                            BillingClientImpl billingClientImpl6 = zzbwVar.zza;
                            billingClientImpl6.zzl = i12 >= 5;
                            billingClientImpl6.zzk = i12 >= 3;
                            if (i12 < 3) {
                                zzjnVar2 = zzjn.SUBSCRIPTIONS_NOT_SUPPORTED;
                                com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "In-app billing API does not support subscription on this device.");
                            }
                            while (true) {
                                if (i10 < 3) {
                                    break;
                                }
                                com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "trying inapp apiVersion: " + i10);
                                if (bundle == null) {
                                    zzc = zzarVar.zzb(i10, packageName, BillingClient.ProductType.INAPP);
                                } else {
                                    zzc = zzarVar.zzc(i10, packageName, BillingClient.ProductType.INAPP, bundle);
                                }
                                i11 = zzc;
                                if (i11 == 0) {
                                    billingClientImpl6.zzm = i10;
                                    i5 = billingClientImpl6.zzm;
                                    com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "mHighestLevelSupportedForInApp: " + i5);
                                    break;
                                }
                                i10--;
                            }
                            i3 = billingClientImpl6.zzm;
                            BillingClientImpl.zzao(billingClientImpl6, i3);
                            i4 = billingClientImpl6.zzm;
                            if (i4 < 3) {
                                zzjn zzjnVar4 = zzjn.ONE_TIME_PRODUCT_NOT_SUPPORTED;
                                com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "In-app billing API version 3 is not supported on this device.");
                                zzjnVar = zzjnVar4;
                            } else {
                                zzjnVar = zzjnVar2;
                            }
                            BillingClientImpl.zzaq(billingClientImpl6, i11);
                            if (i11 == 0) {
                                zzbwVar.zzj(z, 0);
                                zzbwVar.zzk(zzdc.zzi);
                            } else {
                                BillingResult billingResult2 = zzdc.zzb;
                                zzbwVar.zzi(billingResult2, zzjnVar, null, z, 0);
                                zzbwVar.zzk(billingResult2);
                            }
                        }
                    } catch (Exception e13) {
                        zzbwVar.zzm(e13, z);
                    }
                    return null;
                }
            }
        }
        return null;
    }

    public static /* synthetic */ void zzb(zzbw zzbwVar) {
        BillingClientImpl billingClientImpl = zzbwVar.zza;
        billingClientImpl.zzbj(0);
        zzjn zzjnVar = zzjn.EXECUTE_ASYNC_TIMEOUT;
        BillingResult billingResult = zzdc.zzk;
        billingClientImpl.zzbi(zzjnVar, billingResult, zzbwVar.zze);
        zzbwVar.zzk(billingResult);
    }

    private final Long zzh(boolean z) {
        Object obj;
        Object obj2;
        try {
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Exception getting connection establishment duration.", th);
        }
        if (z) {
            obj2 = this.zza.zza;
            synchronized (obj2) {
                com.google.android.gms.internal.play_billing.zzbn zzbnVar = this.zzc;
                if (!zzbnVar.zzg()) {
                    return null;
                }
                zzbnVar.zzf();
                return Long.valueOf(zzbnVar.zza(TimeUnit.MILLISECONDS));
            }
        }
        obj = this.zza.zza;
        synchronized (obj) {
            com.google.android.gms.internal.play_billing.zzbn zzbnVar2 = this.zzd;
            if (!zzbnVar2.zzg()) {
                return null;
            }
            zzbnVar2.zzf();
            return Long.valueOf(zzbnVar2.zza(TimeUnit.MILLISECONDS));
        }
        com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Exception getting connection establishment duration.", th);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzi(BillingResult billingResult, zzjn zzjnVar, String str, boolean z, int i) {
        zzcz zzczVar;
        try {
            zzjl zza = zzjp.zza();
            zza.zzp(billingResult.getResponseCode());
            zza.zzb(billingResult.getDebugMessage());
            zza.zze(zzjnVar);
            zza.zzc(i);
            if (str != null) {
                zza.zza(str);
            }
            Long zzh = zzh(z);
            if (z) {
                zzlg zza2 = zzli.zza();
                int i2 = this.zze;
                zza2.zza(i2 > 0);
                zza2.zzb(i2);
                zza2.zzd(i);
                if (zzh != null) {
                    zza2.zzc(zzh.longValue());
                }
                BillingClientImpl billingClientImpl = this.zza;
                zzje zza3 = zzjg.zza();
                zza3.zzb(zza);
                zza3.zzp(6);
                zza3.zze(zza2);
                billingClientImpl.zzbf((zzjg) zza3.zzi());
                return;
            }
            zzkz zza4 = zzlb.zza();
            zza4.zza(zza);
            if (zzh != null) {
                zza4.zzb(zzh.longValue());
            }
            zzczVar = this.zza.zzh;
            zzczVar.zzm((zzlb) zza4.zzi());
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Unable to log.", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzj(boolean z, int i) {
        zzcz zzczVar;
        try {
            Long zzh = zzh(z);
            if (z) {
                zzji zza = zzjk.zza();
                zza.zze(6);
                zzlg zza2 = zzli.zza();
                int i2 = this.zze;
                zza2.zza(i2 > 0);
                zza2.zzb(i2);
                zza2.zzd(i);
                if (zzh != null) {
                    zza2.zzc(zzh.longValue());
                }
                BillingClientImpl billingClientImpl = this.zza;
                zza.zzd(zza2);
                billingClientImpl.zzbh((zzjk) zza.zzi());
                return;
            }
            zzkz zza3 = zzlb.zza();
            zzjl zza4 = zzjp.zza();
            zza4.zzp(0);
            zza4.zzc(i);
            zza3.zza(zza4);
            if (zzh != null) {
                zza3.zzb(zzh.longValue());
            }
            zzczVar = this.zza.zzh;
            zzczVar.zzm((zzlb) zza3.zzi());
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Unable to log.", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzk(BillingResult billingResult) {
        Object obj;
        int i;
        BillingClientImpl billingClientImpl = this.zza;
        obj = billingClientImpl.zza;
        synchronized (obj) {
            i = billingClientImpl.zzb;
            if (i == 3) {
                return;
            }
            try {
                this.zzb.onBillingSetupFinished(billingResult);
            } catch (Throwable th) {
                com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Exception while calling onBillingSetupFinished.", th);
            }
        }
    }

    private final void zzl(Exception exc, boolean z, int i) {
        zzjn zzjnVar;
        com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Exception while invoking initialize AIDL method", exc);
        if (exc instanceof DeadObjectException) {
            zzjnVar = zzjn.INITIALIZE_DEAD_OBJECT_EXCEPTION;
        } else if (exc instanceof RemoteException) {
            zzjnVar = zzjn.INITIALIZE_REMOTE_EXCEPTION;
        } else {
            zzjnVar = exc instanceof SecurityException ? zzjn.INITIALIZE_SECURITY_EXCEPTION : zzjn.INITIALIZE_SERVICE_CALL_EXCEPTION;
        }
        zzjn zzjnVar2 = zzjnVar;
        String zza = zzcy.zza(exc);
        this.zza.zzbj(0);
        zzi(BillingClientImpl.zzn(exc), zzjnVar2, zza, z, i);
        zzk(BillingClientImpl.zzn(exc));
    }

    private final void zzm(Exception exc, boolean z) {
        zzjn zzjnVar;
        com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Exception while checking if billing is supported; try to reconnect", exc);
        if (exc instanceof DeadObjectException) {
            zzjnVar = zzjn.IS_BILLING_SUPPORTED_DEAD_OBJECT_EXCEPTION;
        } else if (exc instanceof RemoteException) {
            zzjnVar = zzjn.IS_BILLING_SUPPORTED_REMOTE_EXCEPTION;
        } else {
            zzjnVar = exc instanceof SecurityException ? zzjn.IS_BILLING_SUPPORTED_SECURITY_EXCEPTION : zzjn.IS_BILLING_SUPPORTED_SERVICE_CALL_EXCEPTION;
        }
        zzjn zzjnVar2 = zzjnVar;
        String zza = zzjnVar2.equals(zzjn.IS_BILLING_SUPPORTED_SERVICE_CALL_EXCEPTION) ? zzcy.zza(exc) : null;
        this.zza.zzbj(0);
        zzi(BillingClientImpl.zzn(exc), zzjnVar2, zza, z, 0);
        zzk(BillingClientImpl.zzn(exc));
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        Object obj;
        int i;
        int i2;
        zzcz zzczVar;
        zzcz zzczVar2;
        com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Billing service died.");
        try {
            BillingClientImpl billingClientImpl = this.zza;
            if (BillingClientImpl.zzau(billingClientImpl)) {
                zzczVar2 = billingClientImpl.zzh;
                zzje zza = zzjg.zza();
                zza.zzp(6);
                zzjl zza2 = zzjp.zza();
                zza2.zze(zzjn.BINDING_DIED);
                zza.zzb(zza2);
                zzlg zza3 = zzli.zza();
                int i3 = this.zze;
                zza3.zza(i3 > 0);
                zza3.zzb(i3);
                zza.zze(zza3);
                zzczVar2.zza((zzjg) zza.zzi());
            } else {
                zzczVar = billingClientImpl.zzh;
                zzczVar.zzi(zzjs.zzb());
            }
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Unable to log.", th);
        }
        BillingClientImpl billingClientImpl2 = this.zza;
        obj = billingClientImpl2.zza;
        synchronized (obj) {
            i = billingClientImpl2.zzb;
            if (i != 3) {
                i2 = billingClientImpl2.zzb;
                if (i2 != 0) {
                    billingClientImpl2.zzbj(0);
                    billingClientImpl2.zzbm();
                    try {
                        this.zzb.onBillingServiceDisconnected();
                    } catch (Throwable th2) {
                        com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
                    }
                }
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Object obj;
        int i;
        Handler zzaz;
        BillingResult zzaC;
        com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Billing service connected.");
        BillingClientImpl billingClientImpl = this.zza;
        obj = billingClientImpl.zza;
        synchronized (obj) {
            i = billingClientImpl.zzb;
            if (i == 3) {
                return;
            }
            billingClientImpl.zzi = com.google.android.gms.internal.play_billing.zzaq.zzu(iBinder);
            Callable callable = new Callable() { // from class: com.android.billingclient.api.zzbu
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    zzbw.zza(zzbw.this);
                    return null;
                }
            };
            Runnable runnable = new Runnable() { // from class: com.android.billingclient.api.zzbv
                @Override // java.lang.Runnable
                public final void run() {
                    zzbw.zzb(zzbw.this);
                }
            };
            zzaz = billingClientImpl.zzaz();
            if (BillingClientImpl.zzN(callable, 30000L, runnable, zzaz, billingClientImpl.zzM()) == null) {
                int i2 = this.zze;
                zzaC = billingClientImpl.zzaC();
                billingClientImpl.zzbi(zzjn.MISSING_RESULT_FROM_EXECUTE_ASYNC, zzaC, i2);
                zzk(zzaC);
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        Object obj;
        int i;
        zzcz zzczVar;
        zzcz zzczVar2;
        com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Billing service disconnected.");
        try {
            BillingClientImpl billingClientImpl = this.zza;
            if (BillingClientImpl.zzau(billingClientImpl)) {
                zzczVar2 = billingClientImpl.zzh;
                zzje zza = zzjg.zza();
                zza.zzp(6);
                zzjl zza2 = zzjp.zza();
                zza2.zze(zzjn.SERVICE_DISCONNECTED);
                zza.zzb(zza2);
                zzlg zza3 = zzli.zza();
                int i2 = this.zze;
                zza3.zza(i2 > 0);
                zza3.zzb(i2);
                zza.zze(zza3);
                zzczVar2.zza((zzjg) zza.zzi());
            } else {
                zzczVar = billingClientImpl.zzh;
                zzczVar.zzn(zzlf.zzb());
            }
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Unable to log.", th);
        }
        BillingClientImpl billingClientImpl2 = this.zza;
        obj = billingClientImpl2.zza;
        synchronized (obj) {
            com.google.android.gms.internal.play_billing.zzbn zzbnVar = this.zzd;
            zzbnVar.zzd();
            zzbnVar.zze();
            i = billingClientImpl2.zzb;
            if (i == 3) {
                return;
            }
            billingClientImpl2.zzbj(0);
            try {
                this.zzb.onBillingServiceDisconnected();
            } catch (Throwable th2) {
                com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
            }
        }
    }

    public final void zzf() {
        Object obj;
        obj = this.zza.zza;
        synchronized (obj) {
            com.google.android.gms.internal.play_billing.zzbn zzbnVar = this.zzc;
            zzbnVar.zzd();
            zzbnVar.zze();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean zzg() {
        return this.zze > 0;
    }
}
