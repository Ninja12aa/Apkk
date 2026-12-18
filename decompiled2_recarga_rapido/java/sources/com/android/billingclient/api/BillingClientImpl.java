package com.android.billingclient.api;

import android.R;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.view.View;
import androidx.core.app.BundleCompat;
import com.android.billingclient.BuildConfig;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingFlowParams;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.QueryProductDetailsParams;
import com.facebook.appevents.AppEventsConstants;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.android.gms.internal.play_billing.zzie;
import com.google.android.gms.internal.play_billing.zzih;
import com.google.android.gms.internal.play_billing.zziy;
import com.google.android.gms.internal.play_billing.zzja;
import com.google.android.gms.internal.play_billing.zzje;
import com.google.android.gms.internal.play_billing.zzjg;
import com.google.android.gms.internal.play_billing.zzji;
import com.google.android.gms.internal.play_billing.zzjk;
import com.google.android.gms.internal.play_billing.zzjl;
import com.google.android.gms.internal.play_billing.zzjn;
import com.google.android.gms.internal.play_billing.zzjp;
import com.google.android.gms.internal.play_billing.zzju;
import com.google.android.gms.internal.play_billing.zzjz;
import com.google.android.gms.internal.play_billing.zzkb;
import com.google.android.gms.internal.play_billing.zzkf;
import com.google.android.gms.internal.play_billing.zzki;
import com.google.android.gms.internal.play_billing.zzlg;
import com.google.android.gms.internal.play_billing.zzli;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: com.android.billingclient:billing@@9.0.0 */
/* loaded from: classes.dex */
public class BillingClientImpl extends BillingClient {
    private boolean zzA;
    private boolean zzB;
    private boolean zzC;
    private boolean zzD;
    private boolean zzE;
    private PendingPurchasesParams zzF;
    private boolean zzG;
    private boolean zzH;
    private com.google.android.gms.internal.play_billing.zzcf zzI;
    private volatile BillingClientStateListener zzJ;
    private ExecutorService zzK;
    private final Long zzL;
    private final com.google.android.gms.internal.play_billing.zzbq zzM;
    private final Object zza;
    private volatile int zzb;
    private final String zzc;
    private final String zzd;
    private final Handler zze;
    private volatile zzab zzf;
    private Context zzg;
    private zzcz zzh;
    private volatile com.google.android.gms.internal.play_billing.zzar zzi;
    private volatile zzbw zzj;
    private boolean zzk;
    private boolean zzl;
    private int zzm;
    private boolean zzn;
    private boolean zzo;
    private boolean zzp;
    private boolean zzq;
    private boolean zzr;
    private boolean zzs;
    private boolean zzt;
    private boolean zzu;
    private boolean zzv;
    private boolean zzw;
    private boolean zzx;
    private boolean zzy;
    private boolean zzz;

    public BillingClientImpl(String str, Context context, zzcz zzczVar, ExecutorService executorService, BillingClient.Builder builder) {
        this.zza = new Object();
        this.zzb = 0;
        this.zze = new Handler(Looper.getMainLooper());
        this.zzm = 0;
        this.zzI = com.google.android.gms.internal.play_billing.zzcf.zzk();
        Long valueOf = Long.valueOf(new Random().nextLong());
        this.zzL = valueOf;
        this.zzM = com.google.android.gms.internal.play_billing.zzbf.zza();
        this.zzc = BuildConfig.VERSION_NAME;
        String zzaI = zzaI();
        this.zzd = zzaI;
        this.zzg = context.getApplicationContext();
        zzjz zza = zzkb.zza();
        zza.zzx(BuildConfig.VERSION_NAME);
        if (zzaI != null) {
            zza.zzy(zzaI);
        }
        zza.zzq(this.zzg.getPackageName());
        zza.zzd(valueOf.longValue());
        zza.zzw(builder.zza);
        zza.zza(Build.VERSION.SDK_INT);
        zza.zzp(912213584L);
        zzbr(zza, context);
        try {
            zza.zzb(this.zzg.getPackageManager().getPackageInfo(this.zzg.getPackageName(), 0).versionCode);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Error getting app version code.", th);
        }
        this.zzh = new zzdm(this.zzg, (zzkb) zza.zzi());
        this.zzg.getPackageName();
        com.google.android.gms.internal.play_billing.zzbq zzbqVar = builder.zzb;
        this.zzG = builder.zza;
    }

    private void initialize(Context context, PurchasesUpdatedListener purchasesUpdatedListener, PendingPurchasesParams pendingPurchasesParams, zzb zzbVar, String str, zzcz zzczVar, BillingClient.Builder builder) {
        this.zzg = context.getApplicationContext();
        zzjz zza = zzkb.zza();
        zza.zzx(str);
        String str2 = this.zzd;
        if (str2 != null) {
            zza.zzy(str2);
        }
        zza.zzq(this.zzg.getPackageName());
        zza.zzd(this.zzL.longValue());
        zza.zzw(builder.zza);
        zza.zza(Build.VERSION.SDK_INT);
        zza.zzp(912213584L);
        zzbr(zza, context);
        try {
            zza.zzb(this.zzg.getPackageManager().getPackageInfo(this.zzg.getPackageName(), 0).versionCode);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Error getting app version code.", th);
        }
        if (zzczVar != null) {
            this.zzh = zzczVar;
        } else {
            this.zzh = new zzdm(this.zzg, (zzkb) zza.zzi());
        }
        if (purchasesUpdatedListener == null) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.zzf = new zzab(this.zzg, purchasesUpdatedListener, null, zzbVar, null, null, this.zzh);
        this.zzF = pendingPurchasesParams;
        this.zzH = zzbVar != null;
        this.zzg.getPackageName();
        com.google.android.gms.internal.play_billing.zzbq zzbqVar = builder.zzb;
        this.zzG = builder.zza;
    }

    public static /* synthetic */ Void zzD(BillingClientImpl billingClientImpl, AlternativeBillingOnlyInformationDialogListener alternativeBillingOnlyInformationDialogListener, Activity activity, ResultReceiver resultReceiver) {
        billingClientImpl.zzaO(alternativeBillingOnlyInformationDialogListener, activity, resultReceiver);
        return null;
    }

    public static /* synthetic */ Void zzE(BillingClientImpl billingClientImpl, ExternalOfferAvailabilityListener externalOfferAvailabilityListener) {
        billingClientImpl.zzaN(externalOfferAvailabilityListener);
        return null;
    }

    public static /* synthetic */ Void zzF(BillingClientImpl billingClientImpl, BillingProgramAvailabilityListener billingProgramAvailabilityListener, int i) {
        billingClientImpl.zzaM(billingProgramAvailabilityListener, i);
        return null;
    }

    public static /* synthetic */ Void zzG(BillingClientImpl billingClientImpl, LaunchExternalLinkResponseListener launchExternalLinkResponseListener, LaunchExternalLinkParams launchExternalLinkParams, Activity activity) {
        com.google.android.gms.internal.play_billing.zzar zzarVar;
        try {
            if (!billingClientImpl.zzbo(zzdl.zzb())) {
                billingClientImpl.zzbc(launchExternalLinkResponseListener, zzdc.zzj, zzjn.SERVICE_CONNECTION_NOT_READY, null);
            } else if (billingClientImpl.zzD) {
                synchronized (billingClientImpl.zza) {
                    zzarVar = billingClientImpl.zzi;
                }
                if (zzarVar == null) {
                    billingClientImpl.zzbc(launchExternalLinkResponseListener, zzdc.zzj, zzjn.SERVICE_RESET_TO_NULL, null);
                } else {
                    String packageName = billingClientImpl.zzg.getPackageName();
                    String str = billingClientImpl.zzd;
                    long longValue = billingClientImpl.zzL.longValue();
                    int i = com.google.android.gms.internal.play_billing.zzc.zza;
                    Bundle bundle = new Bundle();
                    com.google.android.gms.internal.play_billing.zzc.zzc(bundle, BuildConfig.VERSION_NAME, str, longValue);
                    zzie zza = zzih.zza();
                    zziy zza2 = zzja.zza();
                    zza2.zza(launchExternalLinkParams.getLinkUri().toString());
                    zza.zza("externalOfferUri", (zzja) zza2.zzi());
                    zziy zza3 = zzja.zza();
                    zza3.zza(String.valueOf(launchExternalLinkParams.getLaunchMode()));
                    zza.zza("externalOfferLaunchMode", (zzja) zza3.zzi());
                    zziy zza4 = zzja.zza();
                    zza4.zza(String.valueOf(launchExternalLinkParams.getLinkType()));
                    zza.zza("externalOfferLinkType", (zzja) zza4.zzi());
                    zziy zza5 = zzja.zza();
                    zza5.zza(String.valueOf(launchExternalLinkParams.getBillingProgram()));
                    zza.zza("externalOfferBillingProgram", (zzja) zza5.zzi());
                    if (!TextUtils.isEmpty(null)) {
                        zziy zza6 = zzja.zza();
                        zza6.zza(null);
                        zza.zza("externalTransactionToken", (zzja) zza6.zzi());
                    }
                    bundle.putByteArray("REQUEST_PARAMS", ((zzih) zza.zzi()).zzQ());
                    zzarVar.zzp(27, packageName, bundle, new zzcc(billingClientImpl, new WeakReference(activity), launchExternalLinkResponseListener, null));
                }
            } else {
                com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Current client doesn't support launch external link.");
                billingClientImpl.zzbc(launchExternalLinkResponseListener, zzdc.zzH, zzjn.LAUNCH_EXTERNAL_LINK_NOT_SUPPORTED, null);
            }
        } catch (RuntimeException e) {
            billingClientImpl.zzbc(launchExternalLinkResponseListener, zzdc.zzh, zzjn.SERVICE_CALL_EXCEPTION, e);
        }
        return null;
    }

    public static /* synthetic */ Void zzH(BillingClientImpl billingClientImpl, ExternalOfferReportingDetailsListener externalOfferReportingDetailsListener) {
        billingClientImpl.zzaL(externalOfferReportingDetailsListener);
        return null;
    }

    public static /* synthetic */ Void zzI(BillingClientImpl billingClientImpl, ExternalOfferInformationDialogListener externalOfferInformationDialogListener, Activity activity, ResultReceiver resultReceiver) {
        billingClientImpl.zzaP(externalOfferInformationDialogListener, activity, resultReceiver);
        return null;
    }

    public static /* synthetic */ Void zzJ(BillingClientImpl billingClientImpl, AlternativeBillingOnlyReportingDetailsListener alternativeBillingOnlyReportingDetailsListener) {
        billingClientImpl.zzaJ(alternativeBillingOnlyReportingDetailsListener);
        return null;
    }

    public static /* synthetic */ Void zzK(BillingClientImpl billingClientImpl, BillingProgramReportingDetailsListener billingProgramReportingDetailsListener, BillingProgramReportingDetailsParams billingProgramReportingDetailsParams) {
        billingClientImpl.zzaK(billingProgramReportingDetailsListener, billingProgramReportingDetailsParams);
        return null;
    }

    public static /* synthetic */ Void zzL(BillingClientImpl billingClientImpl, AlternativeBillingOnlyAvailabilityListener alternativeBillingOnlyAvailabilityListener) {
        BillingResult billingResult;
        com.google.android.gms.internal.play_billing.zzar zzarVar;
        try {
            if (!billingClientImpl.zzbo(zzdl.zzb())) {
                billingClientImpl.zzaT(alternativeBillingOnlyAvailabilityListener, zzdc.zzj, zzjn.SERVICE_CONNECTION_NOT_READY, null);
            } else if (billingClientImpl.zzy) {
                synchronized (billingClientImpl.zza) {
                    zzarVar = billingClientImpl.zzi;
                }
                if (zzarVar == null) {
                    billingClientImpl.zzaT(alternativeBillingOnlyAvailabilityListener, zzdc.zzj, zzjn.SERVICE_RESET_TO_NULL, null);
                } else {
                    zzarVar.zzr(21, billingClientImpl.zzg.getPackageName(), com.google.android.gms.internal.play_billing.zzc.zzh(billingClientImpl.zzc, billingClientImpl.zzd, billingClientImpl.zzL.longValue()), new zzce(alternativeBillingOnlyAvailabilityListener, billingClientImpl.zzh, billingClientImpl.zzm, null));
                }
            } else {
                com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Current client doesn't support alternative billing only.");
                billingClientImpl.zzaT(alternativeBillingOnlyAvailabilityListener, zzdc.zzD, zzjn.ALTERNATIVE_BILLING_ONLY_NOT_SUPPORTED, null);
            }
        } catch (Exception e) {
            if (e instanceof DeadObjectException) {
                billingResult = zzdc.zzj;
            } else {
                billingResult = zzdc.zzh;
            }
            billingClientImpl.zzaT(alternativeBillingOnlyAvailabilityListener, billingResult, zzjn.IS_ALTERNATIVE_BILLING_ONLY_AVAILABLE_SERVICE_CALL_EXCEPTION, e);
        }
        return null;
    }

    public static Future zzN(Callable callable, long j, final Runnable runnable, Handler handler, ExecutorService executorService) {
        try {
            final Future submit = executorService.submit(callable);
            handler.postDelayed(new Runnable() { // from class: com.android.billingclient.api.zzbb
                @Override // java.lang.Runnable
                public final void run() {
                    Future future = submit;
                    if (future.isDone() || future.isCancelled()) {
                        return;
                    }
                    Runnable runnable2 = runnable;
                    future.cancel(true);
                    com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Async task is taking too long, cancel it!");
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                }
            }, (long) (j * 0.95d));
            return submit;
        } catch (Exception e) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Async task throws exception!", e);
            return null;
        }
    }

    public static /* synthetic */ void zzO(BillingClientImpl billingClientImpl, ConsumeResponseListener consumeResponseListener, ConsumeParams consumeParams) {
        zzjn zzjnVar = zzjn.EXECUTE_ASYNC_TIMEOUT;
        BillingResult billingResult = zzdc.zzk;
        billingClientImpl.zzbv(zzjnVar, 4, billingResult);
        consumeResponseListener.onConsumeResponse(billingResult, consumeParams.getPurchaseToken());
    }

    public static /* synthetic */ void zzP(BillingClientImpl billingClientImpl, PurchasesResponseListener purchasesResponseListener) {
        zzjn zzjnVar = zzjn.EXECUTE_ASYNC_TIMEOUT;
        BillingResult billingResult = zzdc.zzk;
        billingClientImpl.zzbv(zzjnVar, 9, billingResult);
        purchasesResponseListener.onQueryPurchasesResponse(billingResult, com.google.android.gms.internal.play_billing.zzca.zzk());
    }

    public static /* synthetic */ void zzQ(BillingClientImpl billingClientImpl, BillingConfigResponseListener billingConfigResponseListener) {
        zzjn zzjnVar = zzjn.EXECUTE_ASYNC_TIMEOUT;
        BillingResult billingResult = zzdc.zzk;
        billingClientImpl.zzbv(zzjnVar, 13, billingResult);
        billingConfigResponseListener.onBillingConfigResponse(billingResult, null);
    }

    public static /* synthetic */ void zzU(BillingClientImpl billingClientImpl, AcknowledgePurchaseResponseListener acknowledgePurchaseResponseListener) {
        zzjn zzjnVar = zzjn.EXECUTE_ASYNC_TIMEOUT;
        BillingResult billingResult = zzdc.zzk;
        billingClientImpl.zzbv(zzjnVar, 3, billingResult);
        acknowledgePurchaseResponseListener.onAcknowledgePurchaseResponse(billingResult);
    }

    public static /* synthetic */ void zzW(BillingClientImpl billingClientImpl, ProductDetailsResponseListener productDetailsResponseListener) {
        zzjn zzjnVar = zzjn.EXECUTE_ASYNC_TIMEOUT;
        BillingResult billingResult = zzdc.zzk;
        billingClientImpl.zzbv(zzjnVar, 7, billingResult);
        productDetailsResponseListener.onProductDetailsResponse(billingResult, new QueryProductDetailsResult(com.google.android.gms.internal.play_billing.zzca.zzk(), com.google.android.gms.internal.play_billing.zzca.zzk()));
    }

    public static /* synthetic */ void zzY(BillingClientImpl billingClientImpl, BillingResult billingResult) {
        if (billingClientImpl.zzf.zzf() != null) {
            billingClientImpl.zzf.zzf().onPurchasesUpdated(billingResult, null);
        } else {
            zzab zzabVar = billingClientImpl.zzf;
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "No valid listener is set in BroadcastManager");
        }
    }

    private final zzch zzaA(BillingResult billingResult, zzjn zzjnVar, String str, Exception exc) {
        com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", str, exc);
        zzbx(zzjnVar, 7, billingResult, zzcy.zza(exc));
        return new zzch(billingResult.getResponseCode(), billingResult.getDebugMessage(), new ArrayList(), new ArrayList());
    }

    private final BillingResult zzaB(int i) {
        com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Service connection is valid. No need to re-initialize.");
        zzji zza = zzjk.zza();
        zza.zze(6);
        zzlg zza2 = zzli.zza();
        zza2.zze(true);
        zza2.zza(i > 0);
        zza2.zzb(i);
        zza.zzd(zza2);
        zzbh((zzjk) zza.zzi());
        return zzdc.zzi;
    }

    public final BillingResult zzaC() {
        BillingResult billingResult;
        int i = 0;
        int[] iArr = {0, 3};
        synchronized (this.zza) {
            while (true) {
                if (i < 2) {
                    if (this.zzb == iArr[i]) {
                        billingResult = zzdc.zzj;
                        break;
                    }
                    i++;
                } else {
                    billingResult = zzdc.zzh;
                    break;
                }
            }
        }
        return billingResult;
    }

    private final com.google.android.gms.internal.play_billing.zzdk zzaD(final int i) {
        if (this.zzG && !zzbp()) {
            return com.google.android.gms.internal.play_billing.zzu.zza(new com.google.android.gms.internal.play_billing.zzr() { // from class: com.android.billingclient.api.zzad
                @Override // com.google.android.gms.internal.play_billing.zzr
                public final Object zza(com.google.android.gms.internal.play_billing.zzp zzpVar) {
                    return BillingClientImpl.zzu(BillingClientImpl.this, i, zzpVar);
                }
            });
        }
        com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Already connected or not opted into auto reconnection.");
        return com.google.android.gms.internal.play_billing.zzdf.zza(zzdc.zzi);
    }

    private final /* synthetic */ Object zzaE(AcknowledgePurchaseResponseListener acknowledgePurchaseResponseListener, AcknowledgePurchaseParams acknowledgePurchaseParams) throws Exception {
        com.google.android.gms.internal.play_billing.zzar zzarVar;
        try {
            if (!zzbo(zzdl.zzb())) {
                zzjn zzjnVar = zzjn.SERVICE_CONNECTION_NOT_READY;
                BillingResult billingResult = zzdc.zzj;
                zzbv(zzjnVar, 3, billingResult);
                acknowledgePurchaseResponseListener.onAcknowledgePurchaseResponse(billingResult);
            } else if (TextUtils.isEmpty(acknowledgePurchaseParams.getPurchaseToken())) {
                com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Please provide a valid purchase token.");
                zzjn zzjnVar2 = zzjn.EMPTY_PURCHASE_TOKEN;
                BillingResult billingResult2 = zzdc.zzg;
                zzbv(zzjnVar2, 3, billingResult2);
                acknowledgePurchaseResponseListener.onAcknowledgePurchaseResponse(billingResult2);
            } else if (this.zzp) {
                synchronized (this.zza) {
                    zzarVar = this.zzi;
                }
                if (zzarVar == null) {
                    zzaS(acknowledgePurchaseResponseListener, zzdc.zzj, zzjn.SERVICE_RESET_TO_NULL, null);
                } else {
                    String packageName = this.zzg.getPackageName();
                    String purchaseToken = acknowledgePurchaseParams.getPurchaseToken();
                    String str = this.zzd;
                    long longValue = this.zzL.longValue();
                    int i = com.google.android.gms.internal.play_billing.zzc.zza;
                    Bundle bundle = new Bundle();
                    com.google.android.gms.internal.play_billing.zzc.zzc(bundle, BuildConfig.VERSION_NAME, str, longValue);
                    Bundle zzd = zzarVar.zzd(9, packageName, purchaseToken, bundle);
                    acknowledgePurchaseResponseListener.onAcknowledgePurchaseResponse(zzdc.zza(com.google.android.gms.internal.play_billing.zzc.zzb(zzd, "BillingClient"), com.google.android.gms.internal.play_billing.zzc.zzk(zzd, "BillingClient")));
                    return null;
                }
            } else {
                zzjn zzjnVar3 = zzjn.API_VERSION_NOT_V9;
                BillingResult billingResult3 = zzdc.zza;
                zzbv(zzjnVar3, 3, billingResult3);
                acknowledgePurchaseResponseListener.onAcknowledgePurchaseResponse(billingResult3);
            }
            return null;
        } catch (DeadObjectException e) {
            zzaS(acknowledgePurchaseResponseListener, zzdc.zzj, zzjn.ACKNOWLEDGE_PURCHASE_SERVICE_CALL_EXCEPTION, e);
            return null;
        } catch (Exception e2) {
            zzaS(acknowledgePurchaseResponseListener, zzdc.zzh, zzjn.ACKNOWLEDGE_PURCHASE_SERVICE_CALL_EXCEPTION, e2);
            return null;
        }
    }

    private final /* synthetic */ Object zzaF(BillingConfigResponseListener billingConfigResponseListener) throws Exception {
        com.google.android.gms.internal.play_billing.zzar zzarVar;
        try {
            if (!zzbo(zzdl.zzb())) {
                com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Service disconnected.");
                zzjn zzjnVar = zzjn.SERVICE_CONNECTION_NOT_READY;
                BillingResult billingResult = zzdc.zzj;
                zzbv(zzjnVar, 13, billingResult);
                billingConfigResponseListener.onBillingConfigResponse(billingResult, null);
            } else if (this.zzv) {
                synchronized (this.zza) {
                    zzarVar = this.zzi;
                }
                if (zzarVar == null) {
                    zzbb(billingConfigResponseListener, zzdc.zzj, zzjn.SERVICE_RESET_TO_NULL, null);
                } else if (zzdl.zzh() && this.zzB) {
                    String str = this.zzc;
                    com.google.android.gms.internal.play_billing.zzej zzb = zzdg.zzb(str, 24, this.zzg, zzdf.GET_BILLING_CONFIG.zza());
                    zzie zza = zzih.zza();
                    zziy zza2 = zzja.zza();
                    zza2.zza(str);
                    zza.zza("PLAY_BILLING_LIBRARY_VERSION", (zzja) zza2.zzi());
                    zziy zza3 = zzja.zza();
                    zza3.zza(this.zzg.getPackageName());
                    zza.zza("CALLING_PACKAGE", (zzja) zza3.zzi());
                    Bundle zza4 = zzdg.zza(zzb, (zzih) zza.zzi());
                    if (!TextUtils.isEmpty(null)) {
                        zza4.putString("accountName", null);
                    }
                    zzarVar.zzm(zza4, new zzdq(billingConfigResponseListener, this.zzh, this.zzm));
                } else {
                    String packageName = this.zzg.getPackageName();
                    String str2 = this.zzd;
                    long longValue = this.zzL.longValue();
                    int i = com.google.android.gms.internal.play_billing.zzc.zza;
                    Bundle bundle = new Bundle();
                    com.google.android.gms.internal.play_billing.zzc.zzc(bundle, BuildConfig.VERSION_NAME, str2, longValue);
                    if (!TextUtils.isEmpty(null)) {
                        bundle.putString("accountName", null);
                    }
                    zzarVar.zzo(18, packageName, bundle, new zzca(billingConfigResponseListener, this.zzh, this.zzm, null));
                }
            } else {
                com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Current client doesn't support get billing config.");
                zzjn zzjnVar2 = zzjn.GET_BILLING_CONFIG_NOT_SUPPORTED;
                BillingResult billingResult2 = zzdc.zzz;
                zzbv(zzjnVar2, 13, billingResult2);
                billingConfigResponseListener.onBillingConfigResponse(billingResult2, null);
            }
        } catch (DeadObjectException e) {
            zzbb(billingConfigResponseListener, zzdc.zzj, zzjn.GET_BILLING_CONFIG_SERVICE_CALL_EXCEPTION, e);
        } catch (Exception e2) {
            zzbb(billingConfigResponseListener, zzdc.zzh, zzjn.GET_BILLING_CONFIG_SERVICE_CALL_EXCEPTION, e2);
        }
        return null;
    }

    private final /* synthetic */ Object zzaG(Bundle bundle, Activity activity, ResultReceiver resultReceiver) throws Exception {
        com.google.android.gms.internal.play_billing.zzar zzarVar;
        try {
            synchronized (this.zza) {
                zzarVar = this.zzi;
            }
            if (zzarVar == null) {
                zzbe(-1, zzjn.SERVICE_RESET_TO_NULL, null);
            } else {
                zzarVar.zzt(12, this.zzg.getPackageName(), bundle, new zzcg(new WeakReference(activity), resultReceiver, null));
            }
        } catch (DeadObjectException e) {
            zzbe(-1, zzjn.SERVICE_CALL_EXCEPTION, e);
        } catch (Exception e2) {
            zzbe(6, zzjn.SERVICE_CALL_EXCEPTION, e2);
        }
        return null;
    }

    private final String zzaH(QueryProductDetailsParams queryProductDetailsParams) {
        if (TextUtils.isEmpty(null)) {
            return this.zzg.getPackageName();
        }
        return null;
    }

    private static String zzaI() {
        try {
            return (String) Class.forName("com.android.billingclient.ktx.BuildConfig").getField("VERSION_NAME").get(null);
        } catch (Exception unused) {
            return null;
        }
    }

    private final /* synthetic */ Void zzaJ(AlternativeBillingOnlyReportingDetailsListener alternativeBillingOnlyReportingDetailsListener) throws Exception {
        com.google.android.gms.internal.play_billing.zzar zzarVar;
        try {
            if (!zzbo(zzdl.zzb())) {
                zzaW(alternativeBillingOnlyReportingDetailsListener, zzdc.zzj, zzjn.SERVICE_CONNECTION_NOT_READY, null);
            } else if (this.zzy) {
                synchronized (this.zza) {
                    zzarVar = this.zzi;
                }
                if (zzarVar == null) {
                    zzaW(alternativeBillingOnlyReportingDetailsListener, zzdc.zzj, zzjn.SERVICE_RESET_TO_NULL, null);
                } else {
                    zzarVar.zzk(21, this.zzg.getPackageName(), com.google.android.gms.internal.play_billing.zzc.zzh(this.zzc, this.zzd, this.zzL.longValue()), new zzbx(alternativeBillingOnlyReportingDetailsListener, this.zzh, this.zzm, null));
                }
            } else {
                com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Current client doesn't support alternative billing only.");
                zzaW(alternativeBillingOnlyReportingDetailsListener, zzdc.zzD, zzjn.ALTERNATIVE_BILLING_ONLY_NOT_SUPPORTED, null);
            }
        } catch (DeadObjectException e) {
            zzaW(alternativeBillingOnlyReportingDetailsListener, zzdc.zzj, zzjn.CREATE_ALTERNATIVE_BILLING_ONLY_TOKEN_SERVICE_CALL_EXCEPTION, e);
        } catch (Exception e2) {
            zzaW(alternativeBillingOnlyReportingDetailsListener, zzdc.zzh, zzjn.CREATE_ALTERNATIVE_BILLING_ONLY_TOKEN_SERVICE_CALL_EXCEPTION, e2);
        }
        return null;
    }

    private final /* synthetic */ Void zzaK(BillingProgramReportingDetailsListener billingProgramReportingDetailsListener, BillingProgramReportingDetailsParams billingProgramReportingDetailsParams) throws Exception {
        com.google.android.gms.internal.play_billing.zzar zzarVar;
        try {
            if (!zzbo(zzdl.zzb())) {
                zzaX(billingProgramReportingDetailsListener, zzdc.zzj, zzjn.SERVICE_CONNECTION_NOT_READY, null);
            } else if (this.zzD) {
                synchronized (this.zza) {
                    zzarVar = this.zzi;
                }
                if (zzarVar != null) {
                    String str = this.zzc;
                    com.google.android.gms.internal.play_billing.zzej zzb = zzdg.zzb(str, 24, this.zzg, zzdf.CREATE_BILLING_PROGRAM_REPORTING_DETAILS_ASYNC.zza());
                    zzie zza = zzih.zza();
                    zziy zza2 = zzja.zza();
                    zza2.zza(str);
                    zza.zza("PLAY_BILLING_LIBRARY_VERSION", (zzja) zza2.zzi());
                    zziy zza3 = zzja.zza();
                    zza3.zza(this.zzg.getPackageName());
                    zza.zza("CALLING_PACKAGE", (zzja) zza3.zzi());
                    zziy zza4 = zzja.zza();
                    zza4.zza(String.valueOf(billingProgramReportingDetailsParams.getBillingProgram()));
                    zza.zza("BILLING_PROGRAM", (zzja) zza4.zzi());
                    zziy zza5 = zzja.zza();
                    zza5.zza("RESPONSE_FORMAT_PROTO");
                    zza.zza("RESPONSE_FORMAT", (zzja) zza5.zzi());
                    if (billingProgramReportingDetailsParams.getBillingProgram() == 3) {
                        zziy zza6 = zzja.zza();
                        zza6.zza(String.valueOf(this.zzg.getPackageManager().getPackageInfo(this.zzg.getPackageName(), 0).firstInstallTime));
                        zza.zza("APP_INSTALL_TIME_MILLIS", (zzja) zza6.zzi());
                    } else if (billingProgramReportingDetailsParams.getBillingProgram() == 5) {
                        zziy zza7 = zzja.zza();
                        zza7.zza(AppEventsConstants.EVENT_PARAM_VALUE_NO);
                        zza.zza("DEVELOPER_BILLING_TYPE", (zzja) zza7.zzi());
                    }
                    zzarVar.zzm(zzdg.zza(zzb, (zzih) zza.zzi()), new CreateBillingProgramReportingDetailsDelegateToBackendCallback(billingProgramReportingDetailsListener, billingProgramReportingDetailsParams.getBillingProgram(), this.zzh, this.zzm, zzaz(), zzM()));
                } else {
                    zzaX(billingProgramReportingDetailsListener, zzdc.zzj, zzjn.SERVICE_RESET_TO_NULL, null);
                }
            } else {
                com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Current client doesn't support the provided billing program.");
                zzaX(billingProgramReportingDetailsListener, zzdc.zzG, zzjn.BILLING_PROGRAM_NOT_SUPPORTED, null);
            }
        } catch (DeadObjectException e) {
            zzaX(billingProgramReportingDetailsListener, zzdc.zzj, zzjn.SERVICE_CALL_EXCEPTION, e);
        } catch (RuntimeException e2) {
            zzaX(billingProgramReportingDetailsListener, zzdc.zzh, zzjn.SERVICE_CALL_EXCEPTION, e2);
        }
        return null;
    }

    private final /* synthetic */ Void zzaL(ExternalOfferReportingDetailsListener externalOfferReportingDetailsListener) throws Exception {
        com.google.android.gms.internal.play_billing.zzar zzarVar;
        try {
            if (!zzbo(zzdl.zzb())) {
                zzaY(externalOfferReportingDetailsListener, zzdc.zzj, zzjn.SERVICE_CONNECTION_NOT_READY, null);
            } else if (this.zzz) {
                synchronized (this.zza) {
                    zzarVar = this.zzi;
                }
                if (zzarVar == null) {
                    zzaY(externalOfferReportingDetailsListener, zzdc.zzj, zzjn.SERVICE_RESET_TO_NULL, null);
                } else {
                    String packageName = this.zzg.getPackageName();
                    long j = this.zzg.getPackageManager().getPackageInfo(this.zzg.getPackageName(), 0).firstInstallTime;
                    String str = this.zzd;
                    long longValue = this.zzL.longValue();
                    int i = com.google.android.gms.internal.play_billing.zzc.zza;
                    Bundle bundle = new Bundle();
                    com.google.android.gms.internal.play_billing.zzc.zzc(bundle, BuildConfig.VERSION_NAME, str, longValue);
                    bundle.putLong("appInstallTimeMillis", j);
                    zzarVar.zzl(22, packageName, bundle, new zzby(externalOfferReportingDetailsListener, this.zzh, this.zzm, null));
                }
            } else {
                com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Current client doesn't support external offer.");
                zzaY(externalOfferReportingDetailsListener, zzdc.zzu, zzjn.EXTERNAL_OFFER_NOT_SUPPORTED, null);
            }
        } catch (DeadObjectException e) {
            zzaY(externalOfferReportingDetailsListener, zzdc.zzj, zzjn.CREATE_EXTERNAL_PAYMENT_REPORTING_DETAILS_SERVICE_CALL_EXCEPTION, e);
        } catch (Exception e2) {
            zzaY(externalOfferReportingDetailsListener, zzdc.zzh, zzjn.CREATE_EXTERNAL_PAYMENT_REPORTING_DETAILS_SERVICE_CALL_EXCEPTION, e2);
        }
        return null;
    }

    private final /* synthetic */ Void zzaM(BillingProgramAvailabilityListener billingProgramAvailabilityListener, int i) throws Exception {
        com.google.android.gms.internal.play_billing.zzar zzarVar;
        try {
            if (!zzbo(zzdl.zzb())) {
                zzaU(billingProgramAvailabilityListener, i, zzdc.zzj, zzjn.SERVICE_CONNECTION_NOT_READY, null);
                return null;
            }
            if (!this.zzD) {
                com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Current client doesn't support the provided billing program.");
                zzaU(billingProgramAvailabilityListener, i, zzdc.zzG, zzjn.BILLING_PROGRAM_NOT_SUPPORTED, null);
                return null;
            }
            synchronized (this.zza) {
                zzarVar = this.zzi;
            }
            if (zzarVar != null) {
                String str = this.zzc;
                com.google.android.gms.internal.play_billing.zzej zzb = zzdg.zzb(str, 24, this.zzg, zzdf.IS_BILLING_PROGRAM_AVAILABLE_ASYNC.zza());
                zzie zza = zzih.zza();
                zziy zza2 = zzja.zza();
                zza2.zza(str);
                zza.zza("PLAY_BILLING_LIBRARY_VERSION", (zzja) zza2.zzi());
                zziy zza3 = zzja.zza();
                zza3.zza(this.zzg.getPackageName());
                zza.zza("CALLING_PACKAGE", (zzja) zza3.zzi());
                zziy zza4 = zzja.zza();
                zza4.zza(String.valueOf(i));
                zza.zza("BILLING_PROGRAM", (zzja) zza4.zzi());
                zzarVar.zzm(zzdg.zza(zzb, (zzih) zza.zzi()), new IsBillingProgramAvailableDelegateToBackendCallback(billingProgramAvailabilityListener, i, this.zzh, this.zzm, zzaz(), zzM()));
                return null;
            }
            zzaU(billingProgramAvailabilityListener, i, zzdc.zzj, zzjn.SERVICE_RESET_TO_NULL, null);
            return null;
        } catch (DeadObjectException e) {
            zzaU(billingProgramAvailabilityListener, i, zzdc.zzj, zzjn.GET_BILLING_CONFIG_SERVICE_CALL_EXCEPTION, e);
            return null;
        } catch (Exception e2) {
            zzaU(billingProgramAvailabilityListener, i, zzdc.zzh, zzjn.SERVICE_CALL_EXCEPTION, e2);
            return null;
        }
    }

    private final /* synthetic */ Void zzaN(ExternalOfferAvailabilityListener externalOfferAvailabilityListener) throws Exception {
        com.google.android.gms.internal.play_billing.zzar zzarVar;
        try {
            if (!zzbo(zzdl.zzb())) {
                zzaZ(externalOfferAvailabilityListener, zzdc.zzj, zzjn.SERVICE_CONNECTION_NOT_READY, null);
            } else if (this.zzB) {
                synchronized (this.zza) {
                    zzarVar = this.zzi;
                }
                if (zzarVar == null) {
                    zzaZ(externalOfferAvailabilityListener, zzdc.zzj, zzjn.SERVICE_RESET_TO_NULL, null);
                } else {
                    zzarVar.zzs(24, this.zzg.getPackageName(), com.google.android.gms.internal.play_billing.zzc.zzh(this.zzc, this.zzd, this.zzL.longValue()), new zzcf(externalOfferAvailabilityListener, this.zzh, this.zzm, null));
                }
            } else {
                com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Current client doesn't support external offer.");
                zzaZ(externalOfferAvailabilityListener, zzdc.zzu, zzjn.EXTERNAL_OFFER_NOT_SUPPORTED, null);
            }
        } catch (DeadObjectException e) {
            zzaZ(externalOfferAvailabilityListener, zzdc.zzj, zzjn.IS_EXTERNAL_PAYMENT_AVAILABLE_SERVICE_CALL_EXCEPTION, e);
        } catch (Exception e2) {
            zzaZ(externalOfferAvailabilityListener, zzdc.zzh, zzjn.IS_EXTERNAL_PAYMENT_AVAILABLE_SERVICE_CALL_EXCEPTION, e2);
        }
        return null;
    }

    private final /* synthetic */ Void zzaO(AlternativeBillingOnlyInformationDialogListener alternativeBillingOnlyInformationDialogListener, Activity activity, ResultReceiver resultReceiver) throws Exception {
        com.google.android.gms.internal.play_billing.zzar zzarVar;
        try {
            synchronized (this.zza) {
                zzarVar = this.zzi;
            }
            if (zzarVar == null) {
                zzbd(alternativeBillingOnlyInformationDialogListener, zzdc.zzj, zzjn.SERVICE_RESET_TO_NULL, null);
            } else {
                zzarVar.zzn(21, this.zzg.getPackageName(), com.google.android.gms.internal.play_billing.zzc.zzh(this.zzc, this.zzd, this.zzL.longValue()), new zzbz(new WeakReference(activity), resultReceiver, null));
            }
        } catch (DeadObjectException e) {
            zzbd(alternativeBillingOnlyInformationDialogListener, zzdc.zzj, zzjn.SHOW_ALTERNATIVE_BILLING_ONLY_DIALOG_SERVICE_CALL_EXCEPTION, e);
        } catch (Exception e2) {
            zzbd(alternativeBillingOnlyInformationDialogListener, zzdc.zzh, zzjn.SHOW_ALTERNATIVE_BILLING_ONLY_DIALOG_SERVICE_CALL_EXCEPTION, e2);
        }
        return null;
    }

    private final /* synthetic */ Void zzaP(ExternalOfferInformationDialogListener externalOfferInformationDialogListener, Activity activity, ResultReceiver resultReceiver) throws Exception {
        com.google.android.gms.internal.play_billing.zzar zzarVar;
        try {
            synchronized (this.zza) {
                zzarVar = this.zzi;
            }
            if (zzarVar == null) {
                zzba(externalOfferInformationDialogListener, zzdc.zzj, zzjn.SERVICE_RESET_TO_NULL, null);
            } else {
                zzarVar.zzp(22, this.zzg.getPackageName(), com.google.android.gms.internal.play_billing.zzc.zzh(this.zzc, this.zzd, this.zzL.longValue()), new zzcb(new WeakReference(activity), resultReceiver, null));
            }
        } catch (DeadObjectException e) {
            zzba(externalOfferInformationDialogListener, zzdc.zzj, zzjn.SHOW_EXTERNAL_PAYMENT_DIALOG_SERVICE_CALL_EXCEPTION, e);
        } catch (Exception e2) {
            zzba(externalOfferInformationDialogListener, zzdc.zzh, zzjn.SHOW_EXTERNAL_PAYMENT_DIALOG_SERVICE_CALL_EXCEPTION, e2);
        }
        return null;
    }

    private final Future zzaQ(Callable callable, long j, final Runnable runnable, Handler handler) throws Exception {
        try {
            final Future submit = zzM().submit(callable);
            handler.postDelayed(new Runnable() { // from class: com.android.billingclient.api.zzbk
                @Override // java.lang.Runnable
                public final void run() {
                    Future future = submit;
                    if (future.isDone() || future.isCancelled()) {
                        return;
                    }
                    Runnable runnable2 = runnable;
                    future.cancel(true);
                    com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Async task is taking too long, cancel it!");
                    runnable2.run();
                }
            }, 28500L);
            return submit;
        } catch (Exception e) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Async task throws exception!", e);
            throw e;
        }
    }

    private final void zzaR(ConsumeParams consumeParams, ConsumeResponseListener consumeResponseListener) {
        com.google.android.gms.internal.play_billing.zzar zzarVar;
        int zza;
        String str;
        String purchaseToken = consumeParams.getPurchaseToken();
        try {
            com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Consuming purchase with token: " + purchaseToken);
            synchronized (this.zza) {
                zzarVar = this.zzi;
            }
            if (zzarVar == null) {
                zzaV(consumeResponseListener, purchaseToken, zzdc.zzj, zzjn.SERVICE_RESET_TO_NULL, "Service has been reset to null.", null);
                return;
            }
            if (this.zzp) {
                String packageName = this.zzg.getPackageName();
                boolean z = this.zzp;
                String str2 = this.zzd;
                long longValue = this.zzL.longValue();
                Bundle bundle = new Bundle();
                if (z) {
                    com.google.android.gms.internal.play_billing.zzc.zzc(bundle, BuildConfig.VERSION_NAME, str2, longValue);
                }
                Bundle zze = zzarVar.zze(9, packageName, purchaseToken, bundle);
                zza = zze.getInt("RESPONSE_CODE");
                str = com.google.android.gms.internal.play_billing.zzc.zzk(zze, "BillingClient");
            } else {
                zza = zzarVar.zza(3, this.zzg.getPackageName(), purchaseToken);
                str = "";
            }
            BillingResult zza2 = zzdc.zza(zza, str);
            if (zza != 0) {
                zzaV(consumeResponseListener, purchaseToken, zza2, zzjn.BILLING_RESULT_RECEIVED_FROM_PHONESKY, "Error consuming purchase with token. Response code: " + zza, null);
                return;
            }
            com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Successfully consumed purchase.");
            consumeResponseListener.onConsumeResponse(zza2, purchaseToken);
        } catch (DeadObjectException e) {
            zzaV(consumeResponseListener, purchaseToken, zzdc.zzj, zzjn.CONSUME_PURCHASE_SERVICE_CALL_EXCEPTION, "Error consuming purchase!", e);
        } catch (Exception e2) {
            zzaV(consumeResponseListener, purchaseToken, zzdc.zzh, zzjn.CONSUME_PURCHASE_SERVICE_CALL_EXCEPTION, "Error consuming purchase!", e2);
        }
    }

    private final void zzaS(AcknowledgePurchaseResponseListener acknowledgePurchaseResponseListener, BillingResult billingResult, zzjn zzjnVar, Exception exc) {
        com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Error in acknowledge purchase!", exc);
        zzbx(zzjnVar, 3, billingResult, zzcy.zza(exc));
        acknowledgePurchaseResponseListener.onAcknowledgePurchaseResponse(billingResult);
    }

    public final void zzaT(AlternativeBillingOnlyAvailabilityListener alternativeBillingOnlyAvailabilityListener, BillingResult billingResult, zzjn zzjnVar, Exception exc) {
        zzbx(zzjnVar, 14, billingResult, zzcy.zza(exc));
        alternativeBillingOnlyAvailabilityListener.onAlternativeBillingOnlyAvailabilityResponse(billingResult);
    }

    public final void zzaU(BillingProgramAvailabilityListener billingProgramAvailabilityListener, int i, BillingResult billingResult, zzjn zzjnVar, Exception exc) {
        zzbx(zzjnVar, 33, billingResult, zzcy.zza(exc));
        billingProgramAvailabilityListener.onBillingProgramAvailabilityResponse(billingResult, new BillingProgramAvailabilityDetails(i));
    }

    private final void zzaV(ConsumeResponseListener consumeResponseListener, String str, BillingResult billingResult, zzjn zzjnVar, String str2, Exception exc) {
        com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", str2, exc);
        zzbx(zzjnVar, 4, billingResult, zzcy.zza(exc));
        consumeResponseListener.onConsumeResponse(billingResult, str);
    }

    public final void zzaW(AlternativeBillingOnlyReportingDetailsListener alternativeBillingOnlyReportingDetailsListener, BillingResult billingResult, zzjn zzjnVar, Exception exc) {
        zzbx(zzjnVar, 15, billingResult, zzcy.zza(exc));
        alternativeBillingOnlyReportingDetailsListener.onAlternativeBillingOnlyTokenResponse(billingResult, null);
    }

    public final void zzaX(BillingProgramReportingDetailsListener billingProgramReportingDetailsListener, BillingResult billingResult, zzjn zzjnVar, Exception exc) {
        zzbx(zzjnVar, 35, billingResult, zzcy.zza(exc));
        billingProgramReportingDetailsListener.onCreateBillingProgramReportingDetailsResponse(billingResult, null);
    }

    public final void zzaY(ExternalOfferReportingDetailsListener externalOfferReportingDetailsListener, BillingResult billingResult, zzjn zzjnVar, Exception exc) {
        zzbx(zzjnVar, 24, billingResult, zzcy.zza(exc));
        externalOfferReportingDetailsListener.onExternalOfferReportingDetailsResponse(billingResult, null);
    }

    public final void zzaZ(ExternalOfferAvailabilityListener externalOfferAvailabilityListener, BillingResult billingResult, zzjn zzjnVar, Exception exc) {
        zzbx(zzjnVar, 23, billingResult, zzcy.zza(exc));
        externalOfferAvailabilityListener.onExternalOfferAvailabilityResponse(billingResult);
    }

    public static /* bridge */ /* synthetic */ void zzao(BillingClientImpl billingClientImpl, int i) {
        billingClientImpl.zzm = i;
        billingClientImpl.zzE = i >= 28;
        billingClientImpl.zzD = i >= 27;
        billingClientImpl.zzC = i >= 26;
        billingClientImpl.zzB = i >= 24;
        billingClientImpl.zzA = i >= 23;
        billingClientImpl.zzz = i >= 22;
        billingClientImpl.zzy = i >= 21;
        billingClientImpl.zzx = i >= 20;
        billingClientImpl.zzw = i >= 19;
        billingClientImpl.zzv = i >= 18;
        billingClientImpl.zzu = i >= 17;
        billingClientImpl.zzt = i >= 16;
        billingClientImpl.zzs = i >= 15;
        billingClientImpl.zzr = i >= 14;
        billingClientImpl.zzq = i >= 12;
        billingClientImpl.zzp = i >= 9;
        billingClientImpl.zzo = i >= 8;
        billingClientImpl.zzn = i >= 6;
    }

    public static /* bridge */ /* synthetic */ void zzaq(BillingClientImpl billingClientImpl, int i) {
        if (i == 0) {
            synchronized (billingClientImpl.zza) {
                if (billingClientImpl.zzb == 3) {
                    return;
                }
                billingClientImpl.zzbj(2);
                zzab zzabVar = billingClientImpl.zzf != null ? billingClientImpl.zzf : null;
                if (zzabVar != null) {
                    zzabVar.zzj(billingClientImpl.zzy);
                    return;
                }
                return;
            }
        }
        billingClientImpl.zzbj(0);
    }

    public static /* bridge */ /* synthetic */ boolean zzau(BillingClientImpl billingClientImpl) {
        boolean z;
        synchronized (billingClientImpl.zza) {
            z = true;
            if (billingClientImpl.zzb != 1) {
                z = false;
            }
        }
        return z;
    }

    public final /* synthetic */ Bundle zzax(int i, String str, String str2, BillingFlowParams billingFlowParams, Bundle bundle) throws Exception {
        com.google.android.gms.internal.play_billing.zzar zzarVar;
        try {
            synchronized (this.zza) {
                zzarVar = this.zzi;
            }
            if (zzarVar == null) {
                return com.google.android.gms.internal.play_billing.zzc.zzd(zzdc.zzj, zzjn.SERVICE_RESET_TO_NULL);
            }
            return zzarVar.zzg(i, this.zzg.getPackageName(), str, str2, null, bundle);
        } catch (DeadObjectException e) {
            return com.google.android.gms.internal.play_billing.zzc.zze(zzdc.zzj, zzjn.LAUNCH_BILLING_FLOW_EXCEPTION, zzcy.zza(e));
        } catch (Exception e2) {
            return com.google.android.gms.internal.play_billing.zzc.zze(zzdc.zzh, zzjn.LAUNCH_BILLING_FLOW_EXCEPTION, zzcy.zza(e2));
        }
    }

    public final /* synthetic */ Bundle zzay(String str, String str2) throws Exception {
        com.google.android.gms.internal.play_billing.zzar zzarVar;
        try {
            synchronized (this.zza) {
                zzarVar = this.zzi;
            }
            if (zzarVar == null) {
                return com.google.android.gms.internal.play_billing.zzc.zzd(zzdc.zzj, zzjn.SERVICE_RESET_TO_NULL);
            }
            return zzarVar.zzf(3, this.zzg.getPackageName(), str, str2, null);
        } catch (DeadObjectException e) {
            return com.google.android.gms.internal.play_billing.zzc.zze(zzdc.zzj, zzjn.LAUNCH_BILLING_FLOW_EXCEPTION, zzcy.zza(e));
        } catch (Exception e2) {
            return com.google.android.gms.internal.play_billing.zzc.zze(zzdc.zzh, zzjn.LAUNCH_BILLING_FLOW_EXCEPTION, zzcy.zza(e2));
        }
    }

    public final Handler zzaz() {
        return Looper.myLooper() == null ? this.zze : new Handler(Looper.myLooper());
    }

    private void zzbA(int i) {
        try {
            int i2 = zzcy.zza;
            zzbh(zzcy.zzc(i, zzju.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Unable to log.", th);
        }
    }

    public final void zzba(ExternalOfferInformationDialogListener externalOfferInformationDialogListener, BillingResult billingResult, zzjn zzjnVar, Exception exc) {
        zzbx(zzjnVar, 25, billingResult, zzcy.zza(exc));
        externalOfferInformationDialogListener.onExternalOfferInformationDialogResponse(billingResult);
    }

    private final void zzbb(BillingConfigResponseListener billingConfigResponseListener, BillingResult billingResult, zzjn zzjnVar, Exception exc) {
        com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "getBillingConfig got an exception.", exc);
        zzbx(zzjnVar, 13, billingResult, zzcy.zza(exc));
        billingConfigResponseListener.onBillingConfigResponse(billingResult, null);
    }

    public final void zzbc(LaunchExternalLinkResponseListener launchExternalLinkResponseListener, BillingResult billingResult, zzjn zzjnVar, Exception exc) {
        zzbx(zzjnVar, 37, billingResult, zzcy.zza(exc));
        launchExternalLinkResponseListener.onLaunchExternalLinkResponse(billingResult);
    }

    public final void zzbd(AlternativeBillingOnlyInformationDialogListener alternativeBillingOnlyInformationDialogListener, BillingResult billingResult, zzjn zzjnVar, Exception exc) {
        zzbx(zzjnVar, 16, billingResult, zzcy.zza(exc));
        alternativeBillingOnlyInformationDialogListener.onAlternativeBillingOnlyInformationDialogResponse(billingResult);
    }

    private final void zzbe(int i, zzjn zzjnVar, Exception exc) {
        zzjg zzjgVar;
        com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "showInAppMessages error.", exc);
        zzcz zzczVar = this.zzh;
        String zza = zzcy.zza(exc);
        try {
            zzjl zza2 = zzjp.zza();
            zza2.zzp(i);
            if (zzjnVar != null) {
                zza2.zze(zzjnVar);
            }
            if (zza != null) {
                zza2.zza(zza);
            }
            zzje zza3 = zzjg.zza();
            zza3.zzb(zza2);
            zza3.zzp(30);
            zzjgVar = (zzjg) zza3.zzi();
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingLogger", "Unable to create logging payload", th);
            zzjgVar = null;
        }
        zzczVar.zza(zzjgVar);
    }

    public final void zzbf(zzjg zzjgVar) {
        try {
            this.zzh.zzb(zzjgVar, this.zzm);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Unable to log.", th);
        }
    }

    private final void zzbg(zzjg zzjgVar, long j, boolean z) {
        try {
            this.zzh.zze(zzjgVar, this.zzm, j, z);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Unable to log.", th);
        }
    }

    public final void zzbh(zzjk zzjkVar) {
        try {
            this.zzh.zzg(zzjkVar, this.zzm);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Unable to log.", th);
        }
    }

    public final void zzbi(zzjn zzjnVar, BillingResult billingResult, int i) {
        try {
            int i2 = zzcy.zza;
            zzje zzjeVar = (zzje) zzcy.zzb(zzjnVar, 6, billingResult, null, zzju.BROADCAST_ACTION_UNSPECIFIED).zzq();
            zzlg zza = zzli.zza();
            zza.zza(i > 0);
            zza.zzb(i);
            zzjeVar.zze(zza);
            zzbf((zzjg) zzjeVar.zzi());
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Unable to log.", th);
        }
    }

    public final void zzbj(int i) {
        synchronized (this.zza) {
            if (this.zzb == 3) {
                return;
            }
            com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Setting clientState from " + zzbq(this.zzb) + " to " + zzbq(i));
            this.zzb = i;
        }
    }

    private final synchronized void zzbk() {
        ExecutorService executorService = this.zzK;
        if (executorService != null) {
            executorService.shutdownNow();
            this.zzK = null;
        }
    }

    private final void zzbl(BillingClientStateListener billingClientStateListener, int i) {
        zzjn zzjnVar;
        BillingResult billingResult;
        boolean bindService;
        BillingResult billingResult2;
        synchronized (this.zza) {
            if (zzbp()) {
                billingResult = zzaB(i);
            } else {
                if (this.zzb == 1) {
                    com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Client is already in the process of connecting to billing service.");
                    zzjn zzjnVar2 = zzjn.BILLING_CLIENT_CONNECTING;
                    billingResult2 = zzdc.zzd;
                    zzbi(zzjnVar2, billingResult2, i);
                } else if (this.zzb == 3) {
                    com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
                    zzjn zzjnVar3 = zzjn.BILLING_CLIENT_CLOSED;
                    billingResult2 = zzdc.zzj;
                    zzbi(zzjnVar3, billingResult2, i);
                } else {
                    zzbj(1);
                    if (i == 0) {
                        this.zzJ = billingClientStateListener;
                        i = 0;
                    }
                    zzbm();
                    com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Starting in-app billing setup.");
                    this.zzj = new zzbw(this, billingClientStateListener, i, null);
                    this.zzj.zzf();
                    Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND");
                    intent.setPackage("com.android.vending");
                    List<ResolveInfo> queryIntentServices = this.zzg.getPackageManager().queryIntentServices(intent, 0);
                    if (queryIntentServices == null || queryIntentServices.isEmpty()) {
                        zzjnVar = zzjn.INTENT_SERVICE_NOT_FOUND;
                    } else {
                        ResolveInfo resolveInfo = queryIntentServices.get(0);
                        if (resolveInfo.serviceInfo != null) {
                            String str = resolveInfo.serviceInfo.packageName;
                            String str2 = resolveInfo.serviceInfo.name;
                            if (Objects.equals(str, "com.android.vending") && str2 != null) {
                                ComponentName componentName = new ComponentName(str, str2);
                                Intent intent2 = new Intent(intent);
                                intent2.setComponent(componentName);
                                intent2.putExtra("playBillingLibraryVersion", this.zzc);
                                synchronized (this.zza) {
                                    if (this.zzb == 2) {
                                        billingResult = zzaB(i);
                                    } else if (this.zzb != 1) {
                                        com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Client state no longer CONNECTING, returning service disconnected.");
                                        zzjn zzjnVar4 = zzjn.BILLING_CLIENT_TRANSITIONED_OUT_OF_CONNECTING;
                                        billingResult2 = zzdc.zzj;
                                        zzbi(zzjnVar4, billingResult2, i);
                                    } else {
                                        zzbw zzbwVar = this.zzj;
                                        if (i > 0 && Build.VERSION.SDK_INT >= 29) {
                                            bindService = this.zzg.bindService(intent2, 1, zzM(), zzbwVar);
                                        } else {
                                            bindService = this.zzg.bindService(intent2, zzbwVar, 1);
                                        }
                                        if (bindService) {
                                            com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Service was bonded successfully.");
                                            billingResult = null;
                                        } else {
                                            zzjnVar = zzjn.BILLING_SERVICE_BLOCKED;
                                            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Connection to Billing service is blocked.");
                                        }
                                    }
                                }
                            } else {
                                zzjnVar = zzjn.INVALID_PHONESKY_PACKAGE;
                                com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "The device doesn't have valid Play Store.");
                            }
                        } else {
                            zzjnVar = zzjn.INVALID_PHONESKY_PACKAGE;
                            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "The device doesn't have valid Play Store.");
                        }
                    }
                    zzbj(0);
                    com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Billing service unavailable on device.");
                    BillingResult billingResult3 = zzdc.zzb;
                    zzbi(zzjnVar, billingResult3, i);
                    billingResult = billingResult3;
                }
                billingResult = billingResult2;
            }
        }
        if (billingResult != null) {
            billingClientStateListener.onBillingSetupFinished(billingResult);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zzbm() {
        synchronized (this.zza) {
            if (this.zzj != null) {
                try {
                    this.zzg.unbindService(this.zzj);
                } catch (Throwable th) {
                    try {
                        com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "There was an exception while unbinding service!", th);
                        this.zzi = null;
                        this.zzj = null;
                    } finally {
                        this.zzi = null;
                        this.zzj = null;
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean zzbn(long j) {
        try {
            if (Build.VERSION.SDK_INT < 29) {
                j = 0;
            }
            BillingResult billingResult = (BillingResult) zzaD(1).get(j, TimeUnit.MILLISECONDS);
            if (billingResult.getResponseCode() == 0) {
                com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Reconnection succeeded with result: " + billingResult.getResponseCode());
            } else {
                com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Reconnection failed with result: " + billingResult.getResponseCode());
            }
        } catch (Exception e) {
            if (e instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Error during reconnection attempt: ", e);
        }
        return zzbp();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean zzbo(long j) {
        long max;
        com.google.android.gms.internal.play_billing.zzbn zzb = com.google.android.gms.internal.play_billing.zzbn.zzb(this.zzM);
        int zza = zzdl.zza();
        long j2 = j;
        for (int i = 1; i <= zza; i++) {
            try {
                max = Math.max(0L, j2);
            } catch (Exception e) {
                if (e instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Error during reconnection attempt: ", e);
            }
            if (max <= 0) {
                com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "No time remaining for reconnection attempt.");
                return zzbp();
            }
            BillingResult billingResult = (BillingResult) zzaD(i).get(max, TimeUnit.MILLISECONDS);
            if (billingResult.getResponseCode() == 0) {
                com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Reconnection succeeded with result: " + billingResult.getResponseCode());
                return zzbp();
            }
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Reconnection failed with result: " + billingResult.getResponseCode());
            j2 = j - zzb.zza(TimeUnit.MILLISECONDS);
            long pow = ((long) Math.pow(2.0d, i - 1)) * 1000;
            if (j2 < pow) {
                com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Reconnection failed due to timeout limit reached.");
                return zzbp();
            }
            if (i < zza && pow > 0) {
                try {
                    Thread.sleep(pow);
                    j2 = j - zzb.zza(TimeUnit.MILLISECONDS);
                } catch (InterruptedException e2) {
                    Thread.currentThread().interrupt();
                    com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Error sleeping during reconnection attempt: ", e2);
                }
            }
        }
        com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Max retries reached.");
        return zzbp();
    }

    private final boolean zzbp() {
        boolean z;
        synchronized (this.zza) {
            z = false;
            if (this.zzb == 2 && this.zzi != null && this.zzj != null) {
                z = true;
            }
        }
        return z;
    }

    private static final String zzbq(int i) {
        return i != 0 ? i != 1 ? i != 2 ? "CLOSED" : "CONNECTED" : "CONNECTING" : "DISCONNECTED";
    }

    private static final void zzbr(zzjz zzjzVar, Context context) {
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager != null) {
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                activityManager.getMemoryInfo(memoryInfo);
                zzjzVar.zzv((int) (memoryInfo.totalMem / 1048576));
                zzjzVar.zzr(Build.BRAND);
                zzjzVar.zzu(Build.MODEL);
                zzjzVar.zzt(Build.MANUFACTURER);
                zzjzVar.zzs(Build.FINGERPRINT);
            }
        } catch (RuntimeException e) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Runtime error while populating device info.", e);
        }
    }

    private final zzed zzbs(int i, BillingResult billingResult, zzjn zzjnVar, String str, Exception exc) {
        zzbx(zzjnVar, 9, billingResult, zzcy.zza(exc));
        com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", str, exc);
        return new zzed(billingResult, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0186 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zzed zzbt(String str, boolean z, int i) {
        com.google.android.gms.internal.play_billing.zzar zzarVar;
        int i2;
        int i3;
        Bundle zzi;
        zzjn zzjnVar;
        BillingResult billingResult;
        zzjn zzjnVar2;
        com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Querying owned items, item type: ".concat(String.valueOf(str)));
        ArrayList arrayList = new ArrayList();
        boolean z2 = this.zzp;
        boolean z3 = this.zzw;
        boolean isEnabledForOneTimeProducts = this.zzF.isEnabledForOneTimeProducts();
        boolean isEnabledForPrepaidPlans = this.zzF.isEnabledForPrepaidPlans();
        long longValue = this.zzL.longValue();
        Bundle bundle = new Bundle();
        com.google.android.gms.internal.play_billing.zzc.zzc(bundle, BuildConfig.VERSION_NAME, this.zzd, longValue);
        int i4 = 1;
        if (z2 && isEnabledForOneTimeProducts) {
            bundle.putBoolean(InAppPurchaseConstants.METHOD_ENABLE_PENDING_PURCHASES, true);
        }
        if (z3 && isEnabledForPrepaidPlans) {
            bundle.putBoolean("enablePendingPurchaseForSubscriptions", true);
        }
        if (z) {
            bundle.putBoolean("includeSuspendedSubscriptions", true);
        }
        String str2 = null;
        while (true) {
            try {
                synchronized (this.zza) {
                    zzarVar = this.zzi;
                }
                if (zzarVar == null) {
                    return zzbs(9, zzdc.zzj, zzjn.SERVICE_RESET_TO_NULL, "Service has been reset to null", null);
                }
                if (!z || this.zzC) {
                    if (!this.zzp) {
                        zzi = zzarVar.zzh(3, this.zzg.getPackageName(), str, str2);
                    } else {
                        if (this.zzC) {
                            i3 = 26;
                        } else if (this.zzB) {
                            i3 = 24;
                        } else if (this.zzw) {
                            i3 = 19;
                        } else {
                            i2 = 9;
                            zzi = zzarVar.zzi(i2, this.zzg.getPackageName(), str, str2, bundle);
                        }
                        i2 = i3;
                        zzi = zzarVar.zzi(i2, this.zzg.getPackageName(), str, str2, bundle);
                    }
                    BillingResult billingResult2 = zzdc.zzh;
                    if (zzi == null) {
                        Object[] objArr = new Object[i4];
                        objArr[0] = "getPurchase()";
                        com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", String.format("%s got null owned items list", objArr));
                        zzjnVar = zzjn.NULL_OWNED_ITEMS_LIST;
                    } else {
                        int zzb = com.google.android.gms.internal.play_billing.zzc.zzb(zzi, "BillingClient");
                        String zzk = com.google.android.gms.internal.play_billing.zzc.zzk(zzi, "BillingClient");
                        BillingResult.Builder newBuilder = BillingResult.newBuilder();
                        newBuilder.setResponseCode(zzb);
                        newBuilder.setDebugMessage(zzk);
                        BillingResult build = newBuilder.build();
                        if (zzb != 0) {
                            Integer valueOf = Integer.valueOf(zzb);
                            Object[] objArr2 = new Object[2];
                            objArr2[0] = "getPurchase()";
                            objArr2[i4] = valueOf;
                            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", String.format("%s failed. Response code: %s", objArr2));
                            zzjnVar2 = zzjn.BILLING_RESULT_RECEIVED_FROM_PHONESKY;
                            billingResult = build;
                        } else if (!zzi.containsKey("INAPP_PURCHASE_ITEM_LIST") || !zzi.containsKey("INAPP_PURCHASE_DATA_LIST") || !zzi.containsKey("INAPP_DATA_SIGNATURE_LIST")) {
                            Object[] objArr3 = new Object[i4];
                            objArr3[0] = "getPurchase()";
                            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", String.format("Bundle returned from %s doesn't contain required fields.", objArr3));
                            zzjnVar = zzjn.MISSING_REQUIRED_PURCHASE_KEY;
                        } else {
                            ArrayList<String> stringArrayList = zzi.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                            ArrayList<String> stringArrayList2 = zzi.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                            ArrayList<String> stringArrayList3 = zzi.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                            if (stringArrayList == null) {
                                Object[] objArr4 = new Object[i4];
                                objArr4[0] = "getPurchase()";
                                com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", String.format("Bundle returned from %s contains null SKUs list.", objArr4));
                                zzjnVar = zzjn.NULL_SKUS_LIST;
                            } else if (stringArrayList2 == null) {
                                Object[] objArr5 = new Object[i4];
                                objArr5[0] = "getPurchase()";
                                com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", String.format("Bundle returned from %s contains null purchases list.", objArr5));
                                zzjnVar = zzjn.NULL_PURCHASES_LIST;
                            } else if (stringArrayList3 == null) {
                                Object[] objArr6 = new Object[i4];
                                objArr6[0] = "getPurchase()";
                                com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", String.format("Bundle returned from %s contains null signatures list.", objArr6));
                                zzjnVar = zzjn.NULL_SIGNATURES_LIST;
                            } else {
                                billingResult = zzdc.zzi;
                                zzjnVar2 = zzjn.REASON_UNSPECIFIED;
                            }
                        }
                        if (billingResult != zzdc.zzi) {
                            ArrayList<String> stringArrayList4 = zzi.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                            ArrayList<String> stringArrayList5 = zzi.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                            ArrayList<String> stringArrayList6 = zzi.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                            boolean z4 = false;
                            for (int i5 = 0; i5 < stringArrayList5.size(); i5++) {
                                String str3 = stringArrayList5.get(i5);
                                String str4 = stringArrayList6.get(i5);
                                com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Sku is owned: ".concat(String.valueOf(stringArrayList4.get(i5))));
                                try {
                                    Purchase purchase = new Purchase(str3, str4);
                                    this.zzI.isEmpty();
                                    if (TextUtils.isEmpty(purchase.getPurchaseToken())) {
                                        com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "BUG: empty/null token!");
                                        z4 = true;
                                    }
                                    arrayList.add(purchase);
                                } catch (JSONException e) {
                                    return zzbs(9, zzdc.zzh, zzjn.ERROR_DECODING_PURCHASE_DATA, "Got an exception trying to decode the purchase!", e);
                                }
                            }
                            if (z4) {
                                zzbv(zzjn.EMPTY_PURCHASE_TOKEN, 9, billingResult2);
                            }
                            str2 = zzi.getString("INAPP_CONTINUATION_TOKEN");
                            com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Continuation token: ".concat(String.valueOf(str2)));
                            if (TextUtils.isEmpty(str2)) {
                                return new zzed(zzdc.zzi, arrayList);
                            }
                            i4 = 1;
                        } else {
                            return zzbs(9, billingResult, zzjnVar2, "Purchase bundle invalid", null);
                        }
                    }
                    zzjnVar2 = zzjnVar;
                    billingResult = billingResult2;
                    if (billingResult != zzdc.zzi) {
                    }
                } else {
                    return zzbs(9, zzdc.zzx, zzjn.INCLUDE_SUSPENDED_SUBSCRIPTIONS_NOT_SUPPORTED, "Include suspended subscriptions is not supported", null);
                }
            } catch (DeadObjectException e2) {
                return zzbs(9, zzdc.zzj, zzjn.GET_PURCHASE_SERVICE_CALL_EXCEPTION, "Got exception trying to get purchases try to reconnect", e2);
            } catch (Exception e3) {
                return zzbs(9, zzdc.zzh, zzjn.GET_PURCHASE_SERVICE_CALL_EXCEPTION, "Got exception trying to get purchases try to reconnect", e3);
            }
        }
    }

    private final void zzbu(BillingResult billingResult, zzjn zzjnVar, int i) {
        zzjk zzjkVar = null;
        zzjg zzjgVar = null;
        if (billingResult.getResponseCode() != 0) {
            int i2 = zzcy.zza;
            try {
                zzje zza = zzjg.zza();
                zzjl zza2 = zzjp.zza();
                zza2.zzp(billingResult.getResponseCode());
                zza2.zzb(billingResult.getDebugMessage());
                zza2.zze(zzjnVar);
                zza.zzb(zza2);
                zza.zzp(5);
                zzkf zza3 = zzki.zza();
                zza3.zza(i);
                zza.zzc((zzki) zza3.zzi());
                zzjgVar = (zzjg) zza.zzi();
            } catch (Exception e) {
                com.google.android.gms.internal.play_billing.zzc.zzp("BillingLogger", "Unable to create logging payload", e);
            }
            zzbf(zzjgVar);
            return;
        }
        int i3 = zzcy.zza;
        try {
            zzji zza4 = zzjk.zza();
            zza4.zze(5);
            zzkf zza5 = zzki.zza();
            zza5.zza(i);
            zza4.zzb((zzki) zza5.zzi());
            zzjkVar = (zzjk) zza4.zzi();
        } catch (Exception e2) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingLogger", "Unable to create logging payload", e2);
        }
        zzbh(zzjkVar);
    }

    public void zzbv(zzjn zzjnVar, int i, BillingResult billingResult) {
        try {
            int i2 = zzcy.zza;
            zzbf(zzcy.zzb(zzjnVar, i, billingResult, null, zzju.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Unable to log.", th);
        }
    }

    private final void zzbw(zzjn zzjnVar, int i, BillingResult billingResult, long j) {
        try {
            int i2 = zzcy.zza;
            try {
                this.zzh.zzc(zzcy.zzb(zzjnVar, 2, billingResult, null, zzju.BROADCAST_ACTION_UNSPECIFIED), this.zzm, j);
            } catch (Throwable th) {
                com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Unable to log.", th2);
        }
    }

    private final void zzbx(zzjn zzjnVar, int i, BillingResult billingResult, String str) {
        try {
            int i2 = zzcy.zza;
            zzbf(zzcy.zzb(zzjnVar, i, billingResult, str, zzju.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Unable to log.", th);
        }
    }

    private final void zzby(zzjn zzjnVar, int i, BillingResult billingResult, long j, boolean z) {
        try {
            int i2 = zzcy.zza;
            zzbg(zzcy.zzb(zzjnVar, 2, billingResult, null, zzju.BROADCAST_ACTION_UNSPECIFIED), j, z);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Unable to log.", th);
        }
    }

    private final void zzbz(zzjn zzjnVar, int i, BillingResult billingResult, String str, long j, boolean z) {
        try {
            int i2 = zzcy.zza;
            zzbg(zzcy.zzb(zzjnVar, 2, billingResult, str, zzju.BROADCAST_ACTION_UNSPECIFIED), j, z);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Unable to log.", th);
        }
    }

    public static /* bridge */ /* synthetic */ ResultReceiver zzg(BillingClientImpl billingClientImpl, LaunchExternalLinkResponseListener launchExternalLinkResponseListener) {
        return new zzbt(billingClientImpl, billingClientImpl.zze, launchExternalLinkResponseListener);
    }

    public static /* bridge */ /* synthetic */ BillingResult zzn(Exception exc) {
        if (exc instanceof DeadObjectException) {
            return zzdc.zzj;
        }
        return zzdc.zzh;
    }

    public static /* synthetic */ Object zzu(BillingClientImpl billingClientImpl, int i, com.google.android.gms.internal.play_billing.zzp zzpVar) {
        billingClientImpl.zzbl(new zzbs(billingClientImpl, zzpVar), i);
        return "reconnectIfNeeded";
    }

    public static /* synthetic */ Object zzv(BillingClientImpl billingClientImpl, ConsumeResponseListener consumeResponseListener, ConsumeParams consumeParams) {
        if (!billingClientImpl.zzbo(zzdl.zzb())) {
            zzjn zzjnVar = zzjn.SERVICE_CONNECTION_NOT_READY;
            BillingResult billingResult = zzdc.zzj;
            billingClientImpl.zzbv(zzjnVar, 4, billingResult);
            consumeResponseListener.onConsumeResponse(billingResult, consumeParams.getPurchaseToken());
            return null;
        }
        billingClientImpl.zzaR(consumeParams, consumeResponseListener);
        return null;
    }

    public static /* synthetic */ Object zzw(BillingClientImpl billingClientImpl, ProductDetailsResponseListener productDetailsResponseListener, QueryProductDetailsParams queryProductDetailsParams) {
        if (!billingClientImpl.zzbo(zzdl.zzb())) {
            zzjn zzjnVar = zzjn.SERVICE_CONNECTION_NOT_READY;
            BillingResult billingResult = zzdc.zzj;
            billingClientImpl.zzbv(zzjnVar, 7, billingResult);
            productDetailsResponseListener.onProductDetailsResponse(billingResult, new QueryProductDetailsResult(com.google.android.gms.internal.play_billing.zzca.zzk(), com.google.android.gms.internal.play_billing.zzca.zzk()));
            return null;
        }
        if (!billingClientImpl.zzu) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Querying product details is not supported.");
            zzjn zzjnVar2 = zzjn.PRODUCT_DETAILS_NOT_SUPPORTED;
            BillingResult billingResult2 = zzdc.zzs;
            billingClientImpl.zzbv(zzjnVar2, 7, billingResult2);
            productDetailsResponseListener.onProductDetailsResponse(billingResult2, new QueryProductDetailsResult(com.google.android.gms.internal.play_billing.zzca.zzk(), com.google.android.gms.internal.play_billing.zzca.zzk()));
            return null;
        }
        zzch zzi = billingClientImpl.zzi(queryProductDetailsParams);
        productDetailsResponseListener.onProductDetailsResponse(zzdc.zza(zzi.zza(), zzi.zzb()), new QueryProductDetailsResult(zzi.zzc(), zzi.zzd()));
        return null;
    }

    public static /* synthetic */ Object zzx(BillingClientImpl billingClientImpl, AcknowledgePurchaseResponseListener acknowledgePurchaseResponseListener, AcknowledgePurchaseParams acknowledgePurchaseParams) {
        billingClientImpl.zzaE(acknowledgePurchaseResponseListener, acknowledgePurchaseParams);
        return null;
    }

    public static /* synthetic */ Object zzy(BillingClientImpl billingClientImpl, Bundle bundle, Activity activity, ResultReceiver resultReceiver) {
        billingClientImpl.zzaG(bundle, activity, resultReceiver);
        return null;
    }

    public static /* synthetic */ Object zzz(BillingClientImpl billingClientImpl, BillingConfigResponseListener billingConfigResponseListener) {
        billingClientImpl.zzaF(billingConfigResponseListener);
        return null;
    }

    @Override // com.android.billingclient.api.BillingClient
    public void acknowledgePurchase(final AcknowledgePurchaseParams acknowledgePurchaseParams, final AcknowledgePurchaseResponseListener acknowledgePurchaseResponseListener) {
        if (zzN(new Callable() { // from class: com.android.billingclient.api.zzal
            @Override // java.util.concurrent.Callable
            public final Object call() {
                BillingClientImpl.zzx(BillingClientImpl.this, acknowledgePurchaseResponseListener, acknowledgePurchaseParams);
                return null;
            }
        }, 30000L, new Runnable() { // from class: com.android.billingclient.api.zzan
            @Override // java.lang.Runnable
            public final void run() {
                BillingClientImpl.zzU(BillingClientImpl.this, acknowledgePurchaseResponseListener);
            }
        }, zzaz(), zzM()) == null) {
            BillingResult zzaC = zzaC();
            zzbv(zzjn.MISSING_RESULT_FROM_EXECUTE_ASYNC, 3, zzaC);
            acknowledgePurchaseResponseListener.onAcknowledgePurchaseResponse(zzaC);
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    public void consumeAsync(final ConsumeParams consumeParams, final ConsumeResponseListener consumeResponseListener) {
        if (zzN(new Callable() { // from class: com.android.billingclient.api.zzbc
            @Override // java.util.concurrent.Callable
            public final Object call() {
                BillingClientImpl.zzv(BillingClientImpl.this, consumeResponseListener, consumeParams);
                return null;
            }
        }, 30000L, new Runnable() { // from class: com.android.billingclient.api.zzbd
            @Override // java.lang.Runnable
            public final void run() {
                BillingClientImpl.zzO(BillingClientImpl.this, consumeResponseListener, consumeParams);
            }
        }, zzaz(), zzM()) == null) {
            BillingResult zzaC = zzaC();
            zzbv(zzjn.MISSING_RESULT_FROM_EXECUTE_ASYNC, 4, zzaC);
            consumeResponseListener.onConsumeResponse(zzaC, consumeParams.getPurchaseToken());
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    public void createAlternativeBillingOnlyReportingDetailsAsync(final AlternativeBillingOnlyReportingDetailsListener alternativeBillingOnlyReportingDetailsListener) {
        if (zzN(new Callable() { // from class: com.android.billingclient.api.zzax
            @Override // java.util.concurrent.Callable
            public final Object call() {
                BillingClientImpl.zzJ(BillingClientImpl.this, alternativeBillingOnlyReportingDetailsListener);
                return null;
            }
        }, 30000L, new Runnable() { // from class: com.android.billingclient.api.zzay
            @Override // java.lang.Runnable
            public final void run() {
                BillingClientImpl.this.zzaW(alternativeBillingOnlyReportingDetailsListener, zzdc.zzk, zzjn.EXECUTE_ASYNC_TIMEOUT, null);
            }
        }, zzaz(), zzM()) == null) {
            zzaW(alternativeBillingOnlyReportingDetailsListener, zzaC(), zzjn.MISSING_RESULT_FROM_EXECUTE_ASYNC, null);
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    public void createBillingProgramReportingDetailsAsync(final BillingProgramReportingDetailsParams billingProgramReportingDetailsParams, final BillingProgramReportingDetailsListener billingProgramReportingDetailsListener) {
        try {
            zzaQ(new Callable() { // from class: com.android.billingclient.api.zzaq
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    BillingClientImpl.zzK(BillingClientImpl.this, billingProgramReportingDetailsListener, billingProgramReportingDetailsParams);
                    return null;
                }
            }, 30000L, new Runnable() { // from class: com.android.billingclient.api.zzar
                @Override // java.lang.Runnable
                public final void run() {
                    BillingClientImpl.this.zzaX(billingProgramReportingDetailsListener, zzdc.zzk, zzjn.EXECUTE_ASYNC_TIMEOUT, null);
                }
            }, zzaz());
        } catch (Exception e) {
            zzaX(billingProgramReportingDetailsListener, zzaC(), zzjn.MISSING_RESULT_FROM_EXECUTE_ASYNC, e);
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    public void createExternalOfferReportingDetailsAsync(final ExternalOfferReportingDetailsListener externalOfferReportingDetailsListener) {
        if (zzN(new Callable() { // from class: com.android.billingclient.api.zzav
            @Override // java.util.concurrent.Callable
            public final Object call() {
                BillingClientImpl.zzH(BillingClientImpl.this, externalOfferReportingDetailsListener);
                return null;
            }
        }, 30000L, new Runnable() { // from class: com.android.billingclient.api.zzbe
            @Override // java.lang.Runnable
            public final void run() {
                BillingClientImpl.this.zzaY(externalOfferReportingDetailsListener, zzdc.zzk, zzjn.EXECUTE_ASYNC_TIMEOUT, null);
            }
        }, zzaz(), zzM()) == null) {
            zzaY(externalOfferReportingDetailsListener, zzaC(), zzjn.MISSING_RESULT_FROM_EXECUTE_ASYNC, null);
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    public void endConnection() {
        zzbA(12);
        synchronized (this.zza) {
            try {
                if (this.zzf != null) {
                    this.zzf.zzi();
                }
            } finally {
                com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Unbinding from service.");
                zzbm();
                zzbk();
                zzbj(3);
                this.zzJ = null;
            }
            try {
                com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Unbinding from service.");
                zzbm();
            } catch (Throwable th) {
                com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "There was an exception while unbinding from the service while ending connection!", th);
            }
            try {
                zzbk();
                zzbj(3);
            } catch (Throwable th2) {
                try {
                    com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "There was an exception while shutting down the executor service while ending connection!", th2);
                    zzbj(3);
                } catch (Throwable th3) {
                    zzbj(3);
                    this.zzJ = null;
                    throw th3;
                }
            }
            this.zzJ = null;
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    public void getBillingConfigAsync(GetBillingConfigParams getBillingConfigParams, final BillingConfigResponseListener billingConfigResponseListener) {
        if (zzN(new Callable() { // from class: com.android.billingclient.api.zzas
            @Override // java.util.concurrent.Callable
            public final Object call() {
                BillingClientImpl.zzz(BillingClientImpl.this, billingConfigResponseListener);
                return null;
            }
        }, 30000L, new Runnable() { // from class: com.android.billingclient.api.zzat
            @Override // java.lang.Runnable
            public final void run() {
                BillingClientImpl.zzQ(BillingClientImpl.this, billingConfigResponseListener);
            }
        }, zzaz(), zzM()) == null) {
            BillingResult zzaC = zzaC();
            zzbv(zzjn.MISSING_RESULT_FROM_EXECUTE_ASYNC, 13, zzaC);
            billingConfigResponseListener.onBillingConfigResponse(zzaC, null);
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    public final int getConnectionState() {
        int i;
        synchronized (this.zza) {
            i = this.zzb;
        }
        return i;
    }

    @Override // com.android.billingclient.api.BillingClient
    public void isAlternativeBillingOnlyAvailableAsync(final AlternativeBillingOnlyAvailabilityListener alternativeBillingOnlyAvailabilityListener) {
        if (zzN(new Callable() { // from class: com.android.billingclient.api.zzaz
            @Override // java.util.concurrent.Callable
            public final Object call() {
                BillingClientImpl.zzL(BillingClientImpl.this, alternativeBillingOnlyAvailabilityListener);
                return null;
            }
        }, 30000L, new Runnable() { // from class: com.android.billingclient.api.zzba
            @Override // java.lang.Runnable
            public final void run() {
                BillingClientImpl.this.zzaT(alternativeBillingOnlyAvailabilityListener, zzdc.zzk, zzjn.EXECUTE_ASYNC_TIMEOUT, null);
            }
        }, zzaz(), zzM()) == null) {
            zzaT(alternativeBillingOnlyAvailabilityListener, zzaC(), zzjn.MISSING_RESULT_FROM_EXECUTE_ASYNC, null);
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    public void isBillingProgramAvailableAsync(final int i, final BillingProgramAvailabilityListener billingProgramAvailabilityListener) {
        if (zzN(new Callable() { // from class: com.android.billingclient.api.zzao
            @Override // java.util.concurrent.Callable
            public final Object call() {
                BillingClientImpl.zzF(BillingClientImpl.this, billingProgramAvailabilityListener, i);
                return null;
            }
        }, 30000L, new Runnable() { // from class: com.android.billingclient.api.zzap
            @Override // java.lang.Runnable
            public final void run() {
                BillingClientImpl.this.zzaU(billingProgramAvailabilityListener, i, zzdc.zzk, zzjn.EXECUTE_ASYNC_TIMEOUT, null);
            }
        }, zzaz(), zzM()) == null) {
            zzaU(billingProgramAvailabilityListener, i, zzaC(), zzjn.MISSING_RESULT_FROM_EXECUTE_ASYNC, null);
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    public void isExternalOfferAvailableAsync(final ExternalOfferAvailabilityListener externalOfferAvailabilityListener) {
        if (zzN(new Callable() { // from class: com.android.billingclient.api.zzaf
            @Override // java.util.concurrent.Callable
            public final Object call() {
                BillingClientImpl.zzE(BillingClientImpl.this, externalOfferAvailabilityListener);
                return null;
            }
        }, 30000L, new Runnable() { // from class: com.android.billingclient.api.zzag
            @Override // java.lang.Runnable
            public final void run() {
                BillingClientImpl.this.zzaZ(externalOfferAvailabilityListener, zzdc.zzk, zzjn.EXECUTE_ASYNC_TIMEOUT, null);
            }
        }, zzaz(), zzM()) == null) {
            zzaZ(externalOfferAvailabilityListener, zzaC(), zzjn.MISSING_RESULT_FROM_EXECUTE_ASYNC, null);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.android.billingclient.api.BillingClient
    public final BillingResult isFeatureSupported(String str) {
        char c;
        if (!zzbn(zzdl.zzc())) {
            BillingResult billingResult = zzdc.zzj;
            zzjn zzjnVar = zzjn.SERVICE_CONNECTION_NOT_READY;
            if (billingResult.getResponseCode() != 0) {
                zzbv(zzjnVar, 5, billingResult);
            } else {
                zzbA(5);
            }
            return billingResult;
        }
        int i = zzdc.zzJ;
        switch (str.hashCode()) {
            case -422092961:
                if (str.equals(BillingClient.FeatureType.SUBSCRIPTIONS_UPDATE)) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 96321:
                if (str.equals("aaa")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 97314:
                if (str.equals(BillingClient.FeatureType.IN_APP_MESSAGING)) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 98307:
                if (str.equals("ccc")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case 99300:
                if (str.equals("ddd")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 100293:
                if (str.equals("eee")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case 101286:
                if (str.equals(BillingClient.FeatureType.PRODUCT_DETAILS)) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case 102279:
                if (str.equals(BillingClient.FeatureType.BILLING_CONFIG)) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case 103272:
                if (str.equals("hhh")) {
                    c = '\n';
                    break;
                }
                c = 65535;
                break;
            case 104265:
                if (str.equals("iii")) {
                    c = 11;
                    break;
                }
                c = 65535;
                break;
            case 105258:
                if (str.equals(BillingClient.FeatureType.ALTERNATIVE_BILLING_ONLY)) {
                    c = '\f';
                    break;
                }
                c = 65535;
                break;
            case 106251:
                if (str.equals(BillingClient.FeatureType.EXTERNAL_OFFER)) {
                    c = '\r';
                    break;
                }
                c = 65535;
                break;
            case 107244:
                if (str.equals("lll")) {
                    c = 14;
                    break;
                }
                c = 65535;
                break;
            case 108237:
                if (str.equals("mmm")) {
                    c = 15;
                    break;
                }
                c = 65535;
                break;
            case 109230:
                if (str.equals(BillingClient.FeatureType.INCLUDE_SUSPENDED_SUBSCRIPTIONS)) {
                    c = 16;
                    break;
                }
                c = 65535;
                break;
            case 110223:
                if (str.equals("ooo")) {
                    c = 17;
                    break;
                }
                c = 65535;
                break;
            case 207616302:
                if (str.equals(BillingClient.FeatureType.PRICE_CHANGE_CONFIRMATION)) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 1987365622:
                if (str.equals(BillingClient.FeatureType.SUBSCRIPTIONS)) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                BillingResult billingResult2 = this.zzk ? zzdc.zzi : zzdc.zzl;
                zzbu(billingResult2, zzjn.SUBSCRIPTIONS_NOT_SUPPORTED, 2);
                return billingResult2;
            case 1:
                BillingResult billingResult3 = this.zzl ? zzdc.zzi : zzdc.zzm;
                zzbu(billingResult3, zzjn.SUBSCRIPTIONS_UPDATE_NOT_SUPPORTED, 3);
                return billingResult3;
            case 2:
                BillingResult billingResult4 = this.zzo ? zzdc.zzi : zzdc.zzn;
                zzbu(billingResult4, zzjn.PRICE_CHANGE_CONFIRMATION_NOT_SUPPORTED, 4);
                return billingResult4;
            case 3:
                BillingResult billingResult5 = this.zzq ? zzdc.zzi : zzdc.zzt;
                zzbu(billingResult5, zzjn.IN_APP_MESSAGE_NOT_SUPPORTED, 5);
                return billingResult5;
            case 4:
                BillingResult billingResult6 = this.zzs ? zzdc.zzi : zzdc.zzo;
                zzbu(billingResult6, zzjn.CROSS_APP_NOT_SUPPORTED, 6);
                return billingResult6;
            case 5:
                BillingResult billingResult7 = this.zzr ? zzdc.zzi : zzdc.zzq;
                zzbu(billingResult7, zzjn.OFFER_ID_TOKEN_NOT_SUPPORTED, 7);
                return billingResult7;
            case 6:
                BillingResult billingResult8 = this.zzt ? zzdc.zzi : zzdc.zzp;
                zzbu(billingResult8, zzjn.MULTI_ITEM_NOT_SUPPORTED, 8);
                return billingResult8;
            case 7:
                BillingResult billingResult9 = this.zzt ? zzdc.zzi : zzdc.zzp;
                zzbu(billingResult9, zzjn.PBL_FOR_PAYMENTS_GATEWAY_BUYFLOW_NOT_SUPPORTED, 9);
                return billingResult9;
            case '\b':
                BillingResult billingResult10 = this.zzu ? zzdc.zzi : zzdc.zzs;
                zzbu(billingResult10, zzjn.PRODUCT_DETAILS_NOT_SUPPORTED, 10);
                return billingResult10;
            case '\t':
                BillingResult billingResult11 = this.zzv ? zzdc.zzi : zzdc.zzz;
                zzbu(billingResult11, zzjn.GET_BILLING_CONFIG_NOT_SUPPORTED, 11);
                return billingResult11;
            case '\n':
                BillingResult billingResult12 = this.zzv ? zzdc.zzi : zzdc.zzA;
                zzbu(billingResult12, zzjn.QUERY_PRODUCT_DETAILS_WITH_SERIALIZED_DOCID_NOT_SUPPORTED, 12);
                return billingResult12;
            case 11:
                BillingResult billingResult13 = this.zzx ? zzdc.zzi : zzdc.zzC;
                zzbu(billingResult13, zzjn.QUERY_PRODUCT_DETAILS_WITH_DEVELOPER_SPECIFIED_ACCOUNT_NOT_SUPPORTED, 13);
                return billingResult13;
            case '\f':
                BillingResult billingResult14 = this.zzy ? zzdc.zzi : zzdc.zzD;
                zzbu(billingResult14, zzjn.ALTERNATIVE_BILLING_ONLY_NOT_SUPPORTED, 14);
                return billingResult14;
            case '\r':
                BillingResult billingResult15 = this.zzB ? zzdc.zzi : zzdc.zzu;
                zzbu(billingResult15, zzjn.EXTERNAL_OFFER_NOT_SUPPORTED, 18);
                return billingResult15;
            case 14:
                BillingResult billingResult16 = this.zzA ? zzdc.zzi : zzdc.zzv;
                zzbu(billingResult16, zzjn.MULTI_ITEM_WITH_SEASON_PASS_NOT_SUPPORTED, 19);
                return billingResult16;
            case 15:
                BillingResult billingResult17 = this.zzB ? zzdc.zzi : zzdc.zzw;
                zzbu(billingResult17, zzjn.AUTO_PAY_NOT_SUPPORTED, 20);
                return billingResult17;
            case 16:
                BillingResult billingResult18 = this.zzC ? zzdc.zzi : zzdc.zzx;
                zzbu(billingResult18, zzjn.INCLUDE_SUSPENDED_SUBSCRIPTIONS_NOT_SUPPORTED, 21);
                return billingResult18;
            case 17:
                BillingResult billingResult19 = this.zzE ? zzdc.zzi : zzdc.zzr;
                zzbu(billingResult19, zzjn.GIFT_CODE_PURCHASE_NOT_SUPPORTED, 22);
                return billingResult19;
            default:
                com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Unsupported feature: ".concat(String.valueOf(str)));
                BillingResult billingResult20 = zzdc.zzy;
                zzbu(billingResult20, zzjn.UNKNOWN_FEATURE, 1);
                return billingResult20;
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    public final boolean isReady() {
        if (this.zzG) {
            return true;
        }
        return zzbp();
    }

    @Override // com.android.billingclient.api.BillingClient
    public BillingResult launchBillingFlow(Activity activity, final BillingFlowParams billingFlowParams) {
        boolean zzg;
        String str;
        long j;
        boolean z;
        Future zzN;
        boolean z2;
        zzjn zzjnVar;
        String string;
        String str2;
        String str3;
        String str4;
        boolean z3;
        int i;
        long nextLong = new Random().nextLong();
        if (this.zzf != null && this.zzf.zzf() != null) {
            if (billingFlowParams.getDeveloperBillingOptionParams() != null && this.zzf.zzd() == null) {
                zzjn zzjnVar2 = zzjn.MISSING_DEVELOPER_PROVIDED_BILLING_LISTENER;
                BillingResult billingResult = zzdc.zzI;
                zzbw(zzjnVar2, 2, billingResult, nextLong);
                return billingResult;
            }
            if (!zzbn(zzdl.zzc())) {
                zzjn zzjnVar3 = zzjn.SERVICE_CONNECTION_NOT_READY;
                BillingResult billingResult2 = zzdc.zzj;
                zzbw(zzjnVar3, 2, billingResult2, nextLong);
                zzo(billingResult2);
                return billingResult2;
            }
            synchronized (this.zza) {
                zzg = this.zzj != null ? this.zzj.zzg() : false;
            }
            ArrayList zzj = billingFlowParams.zzj();
            List zzk = billingFlowParams.zzk();
            zzen zzenVar = (zzen) com.google.android.gms.internal.play_billing.zzcg.zza(zzj, null);
            BillingFlowParams.ProductDetailsParams productDetailsParams = (BillingFlowParams.ProductDetailsParams) com.google.android.gms.internal.play_billing.zzcg.zza(zzk, null);
            if (zzenVar != null) {
                throw null;
            }
            final String productId = productDetailsParams.zza().getProductId();
            final String productType = productDetailsParams.zza().getProductType();
            if (!productType.equals(BillingClient.ProductType.SUBS) || this.zzk) {
                if (billingFlowParams.zzu() && !this.zzn) {
                    com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Current client doesn't support extra params for buy intent.");
                    zzjn zzjnVar4 = zzjn.EXTRA_PARAMS_NOT_SUPPORTED;
                    BillingResult billingResult3 = zzdc.zzf;
                    zzby(zzjnVar4, 2, billingResult3, nextLong, zzg);
                    zzo(billingResult3);
                    return billingResult3;
                }
                if (zzj.size() > 1 && !this.zzt) {
                    com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Current client doesn't support multi-item purchases.");
                    zzjn zzjnVar5 = zzjn.MULTI_ITEM_NOT_SUPPORTED;
                    BillingResult billingResult4 = zzdc.zzp;
                    zzby(zzjnVar5, 2, billingResult4, nextLong, zzg);
                    zzo(billingResult4);
                    return billingResult4;
                }
                if (!zzk.isEmpty() && !this.zzu) {
                    com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Current client doesn't support purchases with ProductDetails.");
                    zzjn zzjnVar6 = zzjn.PRODUCT_DETAILS_NOT_SUPPORTED;
                    BillingResult billingResult5 = zzdc.zzs;
                    zzby(zzjnVar6, 2, billingResult5, nextLong, zzg);
                    zzo(billingResult5);
                    return billingResult5;
                }
                Iterator it = zzk.iterator();
                while (it.hasNext()) {
                    String zzb = ((BillingFlowParams.ProductDetailsParams) it.next()).zzb();
                    if (zzb != null && zzb.contains(":") && !this.zzE) {
                        com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Current Play Store version doesn't support gift code purchase.");
                        zzjn zzjnVar7 = zzjn.GIFT_CODE_PURCHASE_NOT_SUPPORTED;
                        BillingResult billingResult6 = zzdc.zzr;
                        zzby(zzjnVar7, 2, billingResult6, nextLong, zzg);
                        zzo(billingResult6);
                        return billingResult6;
                    }
                }
                BillingResult zzd = billingFlowParams.zzd();
                if (zzd != zzdc.zzi) {
                    zzby(zzjn.INVALID_BILLING_FLOW_PARAMS, 2, zzd, nextLong, zzg);
                    zzo(zzd);
                    return zzd;
                }
                if (this.zzn) {
                    z = zzg;
                    final Bundle zzf = com.google.android.gms.internal.play_billing.zzc.zzf(billingFlowParams, this.zzp, this.zzw, this.zzF.isEnabledForOneTimeProducts(), this.zzF.isEnabledForPrepaidPlans(), this.zzH, this.zzc, this.zzd, this.zzL.longValue(), this.zzg.getPackageName(), nextLong);
                    if (!zzj.isEmpty()) {
                        ArrayList<String> arrayList = new ArrayList<>();
                        new ArrayList();
                        new ArrayList();
                        new ArrayList();
                        new ArrayList();
                        Iterator it2 = zzj.iterator();
                        if (it2.hasNext()) {
                            throw null;
                        }
                        if (!arrayList.isEmpty()) {
                            zzf.putStringArrayList("skuDetailsTokens", arrayList);
                        }
                        if (zzj.size() > 1) {
                            ArrayList<String> arrayList2 = new ArrayList<>(zzj.size() - 1);
                            ArrayList<String> arrayList3 = new ArrayList<>(zzj.size() - 1);
                            if (zzj.size() > 1) {
                                throw null;
                            }
                            zzf.putStringArrayList("additionalSkus", arrayList2);
                            zzf.putStringArrayList("additionalSkuTypes", arrayList3);
                        }
                        str2 = productId;
                    } else {
                        ArrayList<String> arrayList4 = new ArrayList<>(zzk.size() - 1);
                        ArrayList<String> arrayList5 = new ArrayList<>(zzk.size() - 1);
                        ArrayList<String> arrayList6 = new ArrayList<>();
                        ArrayList<String> arrayList7 = new ArrayList<>();
                        ArrayList<String> arrayList8 = new ArrayList<>();
                        ArrayList<Integer> arrayList9 = new ArrayList<>();
                        int i2 = 0;
                        while (i2 < zzk.size()) {
                            BillingFlowParams.ProductDetailsParams productDetailsParams2 = (BillingFlowParams.ProductDetailsParams) zzk.get(i2);
                            ProductDetails zza = productDetailsParams2.zza();
                            if (zza.zzb().isEmpty()) {
                                str3 = productId;
                            } else {
                                str3 = productId;
                                arrayList6.add(zza.zzb());
                            }
                            String zzb2 = productDetailsParams2.zzb();
                            arrayList7.add(zzb2);
                            String zzc = zza.zzc(zzb2);
                            if (!TextUtils.isEmpty(zzc)) {
                                arrayList8.add(zzc);
                            }
                            if (i2 > 0) {
                                arrayList4.add(((BillingFlowParams.ProductDetailsParams) zzk.get(i2)).zza().getProductId());
                                arrayList5.add(((BillingFlowParams.ProductDetailsParams) zzk.get(i2)).zza().getProductType());
                            }
                            i2++;
                            productId = str3;
                        }
                        str2 = productId;
                        zzf.putStringArrayList("SKU_OFFER_ID_TOKEN_LIST", arrayList7);
                        if (!arrayList9.isEmpty()) {
                            zzf.putIntegerArrayList("autoPayBalanceThresholdList", arrayList9);
                        }
                        if (!arrayList6.isEmpty()) {
                            zzf.putStringArrayList("skuDetailsTokens", arrayList6);
                        }
                        if (!arrayList8.isEmpty()) {
                            zzf.putStringArrayList("SKU_SERIALIZED_DOCID_LIST", arrayList8);
                        }
                        if (!arrayList4.isEmpty()) {
                            zzf.putStringArrayList("additionalSkus", arrayList4);
                            zzf.putStringArrayList("additionalSkuTypes", arrayList5);
                        }
                    }
                    if (zzf.containsKey("SKU_OFFER_ID_TOKEN_LIST") && !this.zzr) {
                        zzjn zzjnVar8 = zzjn.OFFER_ID_TOKEN_NOT_SUPPORTED;
                        BillingResult billingResult7 = zzdc.zzq;
                        zzby(zzjnVar8, 2, billingResult7, nextLong, z);
                        zzo(billingResult7);
                        return billingResult7;
                    }
                    if (productDetailsParams == null || TextUtils.isEmpty(productDetailsParams.zza().zza())) {
                        str4 = null;
                        z3 = false;
                    } else {
                        zzf.putString("skuPackageName", productDetailsParams.zza().zza());
                        str4 = null;
                        z3 = true;
                    }
                    if (!TextUtils.isEmpty(str4)) {
                        zzf.putString("accountName", str4);
                    }
                    Intent intent = activity.getIntent();
                    if (intent == null) {
                        com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Activity's intent is null.");
                    } else if (!TextUtils.isEmpty(intent.getStringExtra("PROXY_PACKAGE"))) {
                        String stringExtra = intent.getStringExtra("PROXY_PACKAGE");
                        zzf.putString("proxyPackage", stringExtra);
                        try {
                            zzf.putString("proxyPackageVersion", this.zzg.getPackageManager().getPackageInfo(stringExtra, 0).versionName);
                        } catch (PackageManager.NameNotFoundException unused) {
                            zzf.putString("proxyPackageVersion", "package not found");
                        }
                    }
                    if (this.zzE) {
                        i = 28;
                    } else {
                        i = (!this.zzu || zzk.isEmpty()) ? (this.zzs && z3) ? 15 : this.zzp ? 9 : 6 : 17;
                    }
                    final int i3 = i;
                    final String str5 = str2;
                    str = str4;
                    j = nextLong;
                    zzN = zzN(new Callable() { // from class: com.android.billingclient.api.zzah
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            Bundle zzax;
                            zzax = BillingClientImpl.this.zzax(i3, str5, productType, billingFlowParams, zzf);
                            return zzax;
                        }
                    }, 5000L, null, this.zze, zzM());
                } else {
                    str = null;
                    j = nextLong;
                    z = zzg;
                    zzN = zzN(new Callable() { // from class: com.android.billingclient.api.zzai
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            Bundle zzay;
                            zzay = BillingClientImpl.this.zzay(productId, productType);
                            return zzay;
                        }
                    }, 5000L, null, this.zze, zzM());
                }
                try {
                    if (zzN == null) {
                        zzjn zzjnVar9 = zzjn.MISSING_RESULT_FROM_EXECUTE_ASYNC;
                        BillingResult billingResult8 = zzdc.zzc;
                        zzby(zzjnVar9, 2, billingResult8, j, z);
                        zzo(billingResult8);
                        return billingResult8;
                    }
                    Bundle bundle = (Bundle) zzN.get(5000L, TimeUnit.MILLISECONDS);
                    int zzb3 = com.google.android.gms.internal.play_billing.zzc.zzb(bundle, "BillingClient");
                    String zzk2 = com.google.android.gms.internal.play_billing.zzc.zzk(bundle, "BillingClient");
                    if (zzb3 != 0) {
                        com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Unable to buy item, Error response code: " + zzb3);
                        BillingResult zza2 = zzdc.zza(zzb3, zzk2);
                        try {
                            if (bundle == null) {
                                zzjnVar = zzjn.REASON_UNSPECIFIED;
                            } else {
                                Object obj = bundle.get("LOG_REASON");
                                if (obj == null) {
                                    zzjnVar = zzjn.REASON_UNSPECIFIED;
                                } else if (obj instanceof Integer) {
                                    zzjnVar = zzjn.zzb(((Integer) obj).intValue());
                                } else {
                                    com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Unexpected type for bundle log reason: " + obj.getClass().getName());
                                    zzjnVar = zzjn.REASON_UNSPECIFIED;
                                }
                            }
                        } catch (Throwable th) {
                            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Failed to get log reason from bundle: ".concat(String.valueOf(th.getMessage())));
                            zzjnVar = zzjn.REASON_UNSPECIFIED;
                        }
                        if (zzjnVar == zzjn.REASON_UNSPECIFIED) {
                            zzjnVar = zzjn.BILLING_RESULT_RECEIVED_FROM_PHONESKY;
                        }
                        zzjn zzjnVar10 = zzjnVar;
                        if (bundle != null) {
                            try {
                                string = bundle.getString("ADDITIONAL_LOG_DETAILS");
                            } catch (Throwable th2) {
                                com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Failed to get additional log details from bundle: ".concat(String.valueOf(th2.getMessage())));
                            }
                            zzbz(zzjnVar10, 2, zza2, string, j, z);
                            zzo(zza2);
                            return zza2;
                        }
                        string = str;
                        zzbz(zzjnVar10, 2, zza2, string, j, z);
                        zzo(zza2);
                        return zza2;
                    }
                    Intent intent2 = new Intent(activity, (Class<?>) ProxyBillingActivity.class);
                    intent2.putExtra("BUY_INTENT", (PendingIntent) bundle.getParcelable("BUY_INTENT"));
                    intent2.putExtra("billingClientTransactionId", j);
                    z2 = z;
                    try {
                        intent2.putExtra("wasServiceAutoReconnected", z2);
                        activity.startActivity(intent2);
                        return zzdc.zzi;
                    } catch (CancellationException e) {
                        e = e;
                        com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                        zzjn zzjnVar11 = zzjn.LAUNCH_BILLING_FLOW_TIMEOUT;
                        BillingResult billingResult9 = zzdc.zzk;
                        zzbz(zzjnVar11, 2, billingResult9, zzcy.zza(e), j, z2);
                        zzo(billingResult9);
                        return billingResult9;
                    } catch (TimeoutException e2) {
                        e = e2;
                        com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                        zzjn zzjnVar112 = zzjn.LAUNCH_BILLING_FLOW_TIMEOUT;
                        BillingResult billingResult92 = zzdc.zzk;
                        zzbz(zzjnVar112, 2, billingResult92, zzcy.zza(e), j, z2);
                        zzo(billingResult92);
                        return billingResult92;
                    } catch (Exception e3) {
                        e = e3;
                        com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                        zzjn zzjnVar12 = zzjn.LAUNCH_BILLING_FLOW_EXCEPTION;
                        BillingResult billingResult10 = zzdc.zzj;
                        zzbz(zzjnVar12, 2, billingResult10, zzcy.zza(e), j, z2);
                        zzo(billingResult10);
                        return billingResult10;
                    }
                } catch (CancellationException e4) {
                    e = e4;
                    z2 = z;
                    com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                    zzjn zzjnVar1122 = zzjn.LAUNCH_BILLING_FLOW_TIMEOUT;
                    BillingResult billingResult922 = zzdc.zzk;
                    zzbz(zzjnVar1122, 2, billingResult922, zzcy.zza(e), j, z2);
                    zzo(billingResult922);
                    return billingResult922;
                } catch (TimeoutException e5) {
                    e = e5;
                    z2 = z;
                    com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                    zzjn zzjnVar11222 = zzjn.LAUNCH_BILLING_FLOW_TIMEOUT;
                    BillingResult billingResult9222 = zzdc.zzk;
                    zzbz(zzjnVar11222, 2, billingResult9222, zzcy.zza(e), j, z2);
                    zzo(billingResult9222);
                    return billingResult9222;
                } catch (Exception e6) {
                    e = e6;
                    z2 = z;
                    com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                    zzjn zzjnVar122 = zzjn.LAUNCH_BILLING_FLOW_EXCEPTION;
                    BillingResult billingResult102 = zzdc.zzj;
                    zzbz(zzjnVar122, 2, billingResult102, zzcy.zza(e), j, z2);
                    zzo(billingResult102);
                    return billingResult102;
                }
            }
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Current client doesn't support subscriptions.");
            zzjn zzjnVar13 = zzjn.SUBSCRIPTIONS_NOT_SUPPORTED;
            BillingResult billingResult11 = zzdc.zzl;
            zzby(zzjnVar13, 2, billingResult11, nextLong, zzg);
            zzo(billingResult11);
            return billingResult11;
        }
        zzjn zzjnVar14 = zzjn.MISSING_LISTENER;
        BillingResult billingResult12 = zzdc.zzE;
        zzbw(zzjnVar14, 2, billingResult12, nextLong);
        return billingResult12;
    }

    @Override // com.android.billingclient.api.BillingClient
    public void launchExternalLink(final Activity activity, final LaunchExternalLinkParams launchExternalLinkParams, final LaunchExternalLinkResponseListener launchExternalLinkResponseListener) {
        if (activity != null) {
            try {
                zzaQ(new Callable() { // from class: com.android.billingclient.api.zzau
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        BillingClientImpl.zzG(BillingClientImpl.this, launchExternalLinkResponseListener, launchExternalLinkParams, activity);
                        return null;
                    }
                }, 30000L, new Runnable() { // from class: com.android.billingclient.api.zzaw
                    @Override // java.lang.Runnable
                    public final void run() {
                        BillingClientImpl.this.zzbc(launchExternalLinkResponseListener, zzdc.zzk, zzjn.EXECUTE_ASYNC_TIMEOUT, null);
                    }
                }, zzaz());
                return;
            } catch (Exception e) {
                zzbc(launchExternalLinkResponseListener, zzaC(), zzjn.SERVICE_CALL_EXCEPTION, e);
                return;
            }
        }
        throw new IllegalArgumentException("Please provide a valid activity.");
    }

    @Override // com.android.billingclient.api.BillingClient
    public void queryProductDetailsAsync(final QueryProductDetailsParams queryProductDetailsParams, final ProductDetailsResponseListener productDetailsResponseListener) {
        if (zzN(new Callable() { // from class: com.android.billingclient.api.zzbh
            @Override // java.util.concurrent.Callable
            public final Object call() {
                BillingClientImpl.zzw(BillingClientImpl.this, productDetailsResponseListener, queryProductDetailsParams);
                return null;
            }
        }, 30000L, new Runnable() { // from class: com.android.billingclient.api.zzbi
            @Override // java.lang.Runnable
            public final void run() {
                BillingClientImpl.zzW(BillingClientImpl.this, productDetailsResponseListener);
            }
        }, zzaz(), zzM()) == null) {
            BillingResult zzaC = zzaC();
            zzbv(zzjn.MISSING_RESULT_FROM_EXECUTE_ASYNC, 7, zzaC);
            productDetailsResponseListener.onProductDetailsResponse(zzaC, new QueryProductDetailsResult(com.google.android.gms.internal.play_billing.zzca.zzk(), com.google.android.gms.internal.play_billing.zzca.zzk()));
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    public final void queryPurchasesAsync(QueryPurchasesParams queryPurchasesParams, final PurchasesResponseListener purchasesResponseListener) {
        if (zzN(new zzbm(this, purchasesResponseListener, queryPurchasesParams.zza(), queryPurchasesParams.getIncludeSuspendedSubscriptions()), 30000L, new Runnable() { // from class: com.android.billingclient.api.zzae
            @Override // java.lang.Runnable
            public final void run() {
                BillingClientImpl.zzP(BillingClientImpl.this, purchasesResponseListener);
            }
        }, zzaz(), zzM()) == null) {
            BillingResult zzaC = zzaC();
            zzbv(zzjn.MISSING_RESULT_FROM_EXECUTE_ASYNC, 9, zzaC);
            purchasesResponseListener.onQueryPurchasesResponse(zzaC, com.google.android.gms.internal.play_billing.zzca.zzk());
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    public BillingResult showAlternativeBillingOnlyInformationDialog(final Activity activity, final AlternativeBillingOnlyInformationDialogListener alternativeBillingOnlyInformationDialogListener) {
        if (activity == null) {
            throw new IllegalArgumentException("Please provide a valid activity.");
        }
        if (!zzbn(zzdl.zzc())) {
            zzjn zzjnVar = zzjn.SERVICE_CONNECTION_NOT_READY;
            BillingResult billingResult = zzdc.zzj;
            zzbv(zzjnVar, 16, billingResult);
            return billingResult;
        }
        if (!this.zzy) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Current Play Store version doesn't support alternative billing only.");
            zzjn zzjnVar2 = zzjn.ALTERNATIVE_BILLING_ONLY_NOT_SUPPORTED;
            BillingResult billingResult2 = zzdc.zzD;
            zzbv(zzjnVar2, 16, billingResult2);
            return billingResult2;
        }
        Handler handler = this.zze;
        final zzbo zzboVar = new zzbo(this, handler, alternativeBillingOnlyInformationDialogListener);
        if (zzN(new Callable() { // from class: com.android.billingclient.api.zzaj
            @Override // java.util.concurrent.Callable
            public final Object call() {
                BillingClientImpl.zzD(BillingClientImpl.this, alternativeBillingOnlyInformationDialogListener, activity, zzboVar);
                return null;
            }
        }, 30000L, new Runnable() { // from class: com.android.billingclient.api.zzak
            @Override // java.lang.Runnable
            public final void run() {
                BillingClientImpl.this.zzbd(alternativeBillingOnlyInformationDialogListener, zzdc.zzk, zzjn.EXECUTE_ASYNC_TIMEOUT, null);
            }
        }, handler, zzM()) == null) {
            BillingResult zzaC = zzaC();
            zzbv(zzjn.MISSING_RESULT_FROM_EXECUTE_ASYNC, 16, zzaC);
            return zzaC;
        }
        return zzdc.zzi;
    }

    @Override // com.android.billingclient.api.BillingClient
    public BillingResult showExternalOfferInformationDialog(final Activity activity, final ExternalOfferInformationDialogListener externalOfferInformationDialogListener) {
        if (activity == null) {
            throw new IllegalArgumentException("Please provide a valid activity.");
        }
        if (!zzbn(zzdl.zzc())) {
            zzjn zzjnVar = zzjn.SERVICE_CONNECTION_NOT_READY;
            BillingResult billingResult = zzdc.zzj;
            zzbv(zzjnVar, 25, billingResult);
            return billingResult;
        }
        if (!this.zzz) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Current Play Store version doesn't support external offer.");
            zzjn zzjnVar2 = zzjn.EXTERNAL_OFFER_NOT_SUPPORTED;
            BillingResult billingResult2 = zzdc.zzu;
            zzbv(zzjnVar2, 25, billingResult2);
            return billingResult2;
        }
        Handler handler = this.zze;
        final zzbp zzbpVar = new zzbp(this, handler, externalOfferInformationDialogListener);
        if (zzN(new Callable() { // from class: com.android.billingclient.api.zzbf
            @Override // java.util.concurrent.Callable
            public final Object call() {
                BillingClientImpl.zzI(BillingClientImpl.this, externalOfferInformationDialogListener, activity, zzbpVar);
                return null;
            }
        }, 30000L, new Runnable() { // from class: com.android.billingclient.api.zzbg
            @Override // java.lang.Runnable
            public final void run() {
                BillingClientImpl.this.zzba(externalOfferInformationDialogListener, zzdc.zzk, zzjn.EXECUTE_ASYNC_TIMEOUT, null);
            }
        }, handler, zzM()) == null) {
            BillingResult zzaC = zzaC();
            zzbv(zzjn.MISSING_RESULT_FROM_EXECUTE_ASYNC, 25, zzaC);
            return zzaC;
        }
        return zzdc.zzi;
    }

    @Override // com.android.billingclient.api.BillingClient
    public final BillingResult showInAppMessages(final Activity activity, InAppMessageParams inAppMessageParams, InAppMessageResponseListener inAppMessageResponseListener) {
        if (!zzbn(zzdl.zzc())) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Service disconnected.");
            return zzdc.zzj;
        }
        if (!this.zzq) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Current client doesn't support showing in-app messages.");
            return zzdc.zzt;
        }
        View findViewById = activity.findViewById(R.id.content);
        IBinder windowToken = findViewById.getWindowToken();
        if (windowToken == null) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Could not retrieve the window token from the activity instance.");
        }
        Rect rect = new Rect();
        findViewById.getGlobalVisibleRect(rect);
        final Bundle bundle = new Bundle();
        BundleCompat.putBinder(bundle, "KEY_WINDOW_TOKEN", windowToken);
        bundle.putInt("KEY_DIMEN_LEFT", rect.left);
        bundle.putInt("KEY_DIMEN_TOP", rect.top);
        bundle.putInt("KEY_DIMEN_RIGHT", rect.right);
        bundle.putInt("KEY_DIMEN_BOTTOM", rect.bottom);
        bundle.putString("playBillingLibraryVersion", this.zzc);
        String str = this.zzd;
        if (str != null) {
            bundle.putString("playBillingLibraryWrapperVersion", str);
        }
        bundle.putIntegerArrayList("KEY_CATEGORY_IDS", inAppMessageParams.zza());
        Handler handler = this.zze;
        final zzbn zzbnVar = new zzbn(this, handler, inAppMessageResponseListener);
        zzN(new Callable() { // from class: com.android.billingclient.api.zzbj
            @Override // java.util.concurrent.Callable
            public final Object call() {
                BillingClientImpl.zzy(BillingClientImpl.this, bundle, activity, zzbnVar);
                return null;
            }
        }, 5000L, null, handler, zzM());
        return zzdc.zzi;
    }

    @Override // com.android.billingclient.api.BillingClient
    public void startConnection(BillingClientStateListener billingClientStateListener) {
        zzbl(billingClientStateListener, 0);
    }

    public final synchronized ExecutorService zzM() {
        if (this.zzK == null) {
            this.zzK = Executors.newFixedThreadPool(com.google.android.gms.internal.play_billing.zzc.zza, new zzbl(this));
        }
        return this.zzK;
    }

    public final void zzas(Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        } else {
            this.zze.post(runnable);
        }
    }

    final zzch zzi(QueryProductDetailsParams queryProductDetailsParams) throws JSONException {
        com.google.android.gms.internal.play_billing.zzar zzarVar;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        String zzb = queryProductDetailsParams.zzb();
        com.google.android.gms.internal.play_billing.zzca zza = queryProductDetailsParams.zza();
        int size = zza.size();
        int i = 0;
        while (i < size) {
            int i2 = i + 20;
            ArrayList<QueryProductDetailsParams.Product> arrayList3 = new ArrayList(zza.subList(i, i2 > size ? size : i2));
            ArrayList<String> arrayList4 = new ArrayList<>();
            int size2 = arrayList3.size();
            for (int i3 = 0; i3 < size2; i3++) {
                arrayList4.add(((QueryProductDetailsParams.Product) arrayList3.get(i3)).zza());
            }
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("ITEM_ID_LIST", arrayList4);
            String str = this.zzc;
            bundle.putString("playBillingLibraryVersion", str);
            try {
                synchronized (this.zza) {
                    zzarVar = this.zzi;
                }
                if (zzarVar != null) {
                    boolean z = this.zzw && this.zzF.isEnabledForPrepaidPlans();
                    zzaH(queryProductDetailsParams);
                    zzaH(queryProductDetailsParams);
                    zzaH(queryProductDetailsParams);
                    zzaH(queryProductDetailsParams);
                    Bundle zzj = zzarVar.zzj(true != this.zzx ? 17 : 20, this.zzg.getPackageName(), zzb, bundle, com.google.android.gms.internal.play_billing.zzc.zzg(str, this.zzd, arrayList3, null, null, com.google.android.gms.internal.play_billing.zza.zza(z, true, true, true, false, true), this.zzL.longValue()));
                    if (zzj != null) {
                        if (zzj.containsKey("DETAILS_LIST")) {
                            ArrayList<String> stringArrayList = zzj.getStringArrayList("DETAILS_LIST");
                            if (stringArrayList != null) {
                                ArrayList arrayList5 = new ArrayList();
                                int size3 = stringArrayList.size();
                                for (int i4 = 0; i4 < size3; i4++) {
                                    try {
                                        ProductDetails productDetails = new ProductDetails(stringArrayList.get(i4));
                                        com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Got product details: ".concat(productDetails.toString()));
                                        arrayList5.add(productDetails);
                                    } catch (JSONException e) {
                                        return zzaA(zzdc.zza(6, "Error trying to decode SkuDetails."), zzjn.ERROR_DECODING_SKU_DETAILS, "Got a JSON exception trying to decode ProductDetails. \n Exception: ", e);
                                    }
                                }
                                ArrayList<String> stringArrayList2 = zzj.getStringArrayList("UNFETCHED_PRODUCT_LIST");
                                new ArrayList();
                                try {
                                    ArrayList arrayList6 = new ArrayList();
                                    if (stringArrayList2 != null) {
                                        Iterator<String> it = stringArrayList2.iterator();
                                        while (it.hasNext()) {
                                            UnfetchedProduct unfetchedProduct = new UnfetchedProduct(it.next());
                                            com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Got unfetchedProduct: ".concat(unfetchedProduct.toString()));
                                            arrayList6.add(unfetchedProduct);
                                        }
                                    } else {
                                        for (QueryProductDetailsParams.Product product : arrayList3) {
                                            Iterator it2 = arrayList5.iterator();
                                            while (true) {
                                                if (it2.hasNext()) {
                                                    ProductDetails productDetails2 = (ProductDetails) it2.next();
                                                    if (!product.zza().equals(productDetails2.getProductId()) || !product.zzb().equals(productDetails2.getProductType())) {
                                                    }
                                                } else {
                                                    arrayList6.add(new UnfetchedProduct(new JSONObject().put("productId", product.zza()).put("type", product.zzb()).put("statusCode", 0).toString()));
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                    arrayList.addAll(arrayList5);
                                    arrayList2.addAll(arrayList6);
                                    i = i2;
                                } catch (JSONException e2) {
                                    return zzaA(zzdc.zza(6, "Error trying to decode SkuDetails."), zzjn.ERROR_DECODING_SKU_DETAILS, "Got a JSON exception trying to decode UnfetchedProduct. \n Exception: ", e2);
                                }
                            } else {
                                return zzaA(zzdc.zzB, zzjn.NULL_DETAILS_LIST_IN_GET_SKU_DETAILS_RESPONSE, "queryProductDetailsAsync got null response list", null);
                            }
                        } else {
                            int zzb2 = com.google.android.gms.internal.play_billing.zzc.zzb(zzj, "BillingClient");
                            String zzk = com.google.android.gms.internal.play_billing.zzc.zzk(zzj, "BillingClient");
                            if (zzb2 != 0) {
                                return zzaA(zzdc.zza(zzb2, zzk), zzjn.BILLING_RESULT_RECEIVED_FROM_PHONESKY, "getSkuDetails() failed for queryProductDetailsAsync. Response code: " + zzb2, null);
                            }
                            return zzaA(zzdc.zza(6, zzk), zzjn.MISSING_DETAILS_LIST_IN_GET_SKU_DETAILS_RESPONSE, "getSkuDetails() returned a bundle with neither an error nor a product detail list for queryProductDetailsAsync.", null);
                        }
                    } else {
                        return zzaA(zzdc.zzB, zzjn.NULL_BUNDLE_FROM_GET_SKU_DETAILS_SERVICE_CALL, "queryProductDetailsAsync got empty product details response.", null);
                    }
                } else {
                    return zzaA(zzdc.zzj, zzjn.SERVICE_RESET_TO_NULL, "Service has been reset to null.", null);
                }
            } catch (DeadObjectException e3) {
                return zzaA(zzdc.zzj, zzjn.GET_SKU_DETAILS_SERVICE_CALL_EXCEPTION, "queryProductDetailsAsync got a remote exception (try to reconnect).", e3);
            } catch (Exception e4) {
                return zzaA(zzdc.zzh, zzjn.GET_SKU_DETAILS_SERVICE_CALL_EXCEPTION, "queryProductDetailsAsync got a remote exception (try to reconnect).", e4);
            }
        }
        return new zzch(0, "", arrayList, arrayList2);
    }

    public final zzcz zzl() {
        return this.zzh;
    }

    public final BillingResult zzo(final BillingResult billingResult) {
        if (Thread.interrupted()) {
            return billingResult;
        }
        this.zze.post(new Runnable() { // from class: com.android.billingclient.api.zzam
            @Override // java.lang.Runnable
            public final void run() {
                BillingClientImpl.zzY(BillingClientImpl.this, billingResult);
            }
        });
        return billingResult;
    }

    private void initialize(Context context, PurchasesUpdatedListener purchasesUpdatedListener, PendingPurchasesParams pendingPurchasesParams, UserChoiceBillingListener userChoiceBillingListener, DeveloperProvidedBillingListener developerProvidedBillingListener, String str, zzcz zzczVar, BillingClient.Builder builder) {
        this.zzg = context.getApplicationContext();
        zzjz zza = zzkb.zza();
        zza.zzx(str);
        String str2 = this.zzd;
        if (str2 != null) {
            zza.zzy(str2);
        }
        zza.zzq(this.zzg.getPackageName());
        zza.zzd(this.zzL.longValue());
        zza.zzw(builder.zza);
        zza.zza(Build.VERSION.SDK_INT);
        zza.zzp(912213584L);
        zzbr(zza, context);
        try {
            zza.zzb(this.zzg.getPackageManager().getPackageInfo(this.zzg.getPackageName(), 0).versionCode);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Error getting app version code.", th);
        }
        if (zzczVar != null) {
            this.zzh = zzczVar;
        } else {
            this.zzh = new zzdm(this.zzg, (zzkb) zza.zzi());
        }
        if (purchasesUpdatedListener == null) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.zzf = new zzab(this.zzg, purchasesUpdatedListener, null, null, userChoiceBillingListener, developerProvidedBillingListener, this.zzh);
        this.zzF = pendingPurchasesParams;
        this.zzH = userChoiceBillingListener != null;
        com.google.android.gms.internal.play_billing.zzbq zzbqVar = builder.zzb;
        this.zzG = builder.zza;
    }

    public BillingClientImpl(String str, PendingPurchasesParams pendingPurchasesParams, Context context, zzdp zzdpVar, zzcz zzczVar, ExecutorService executorService, BillingClient.Builder builder) {
        this.zza = new Object();
        this.zzb = 0;
        this.zze = new Handler(Looper.getMainLooper());
        this.zzm = 0;
        this.zzI = com.google.android.gms.internal.play_billing.zzcf.zzk();
        Long valueOf = Long.valueOf(new Random().nextLong());
        this.zzL = valueOf;
        this.zzM = com.google.android.gms.internal.play_billing.zzbf.zza();
        this.zzc = BuildConfig.VERSION_NAME;
        String zzaI = zzaI();
        this.zzd = zzaI;
        this.zzg = context.getApplicationContext();
        zzjz zza = zzkb.zza();
        zza.zzx(BuildConfig.VERSION_NAME);
        if (zzaI != null) {
            zza.zzy(zzaI);
        }
        zza.zzq(this.zzg.getPackageName());
        zza.zzd(valueOf.longValue());
        zza.zzw(builder.zza);
        zza.zza(Build.VERSION.SDK_INT);
        zza.zzp(912213584L);
        zzbr(zza, context);
        try {
            zza.zzb(this.zzg.getPackageManager().getPackageInfo(this.zzg.getPackageName(), 0).versionCode);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Error getting app version code.", th);
        }
        this.zzh = new zzdm(this.zzg, (zzkb) zza.zzi());
        com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Billing client should have a valid listener but the provided is null.");
        this.zzf = new zzab(this.zzg, null, null, null, null, null, this.zzh);
        this.zzF = pendingPurchasesParams;
        this.zzg.getPackageName();
        com.google.android.gms.internal.play_billing.zzbq zzbqVar = builder.zzb;
        this.zzG = builder.zza;
    }

    public BillingClientImpl(String str, PendingPurchasesParams pendingPurchasesParams, Context context, PurchasesUpdatedListener purchasesUpdatedListener, zzb zzbVar, zzcz zzczVar, ExecutorService executorService, BillingClient.Builder builder) {
        this.zza = new Object();
        this.zzb = 0;
        this.zze = new Handler(Looper.getMainLooper());
        this.zzm = 0;
        this.zzI = com.google.android.gms.internal.play_billing.zzcf.zzk();
        this.zzL = Long.valueOf(new Random().nextLong());
        this.zzM = com.google.android.gms.internal.play_billing.zzbf.zza();
        this.zzc = BuildConfig.VERSION_NAME;
        this.zzd = zzaI();
        initialize(context, purchasesUpdatedListener, pendingPurchasesParams, null, BuildConfig.VERSION_NAME, null, builder);
    }

    public BillingClientImpl(String str, PendingPurchasesParams pendingPurchasesParams, Context context, PurchasesUpdatedListener purchasesUpdatedListener, UserChoiceBillingListener userChoiceBillingListener, DeveloperProvidedBillingListener developerProvidedBillingListener, zzcz zzczVar, ExecutorService executorService, BillingClient.Builder builder) {
        this.zza = new Object();
        this.zzb = 0;
        this.zze = new Handler(Looper.getMainLooper());
        this.zzm = 0;
        this.zzI = com.google.android.gms.internal.play_billing.zzcf.zzk();
        this.zzL = Long.valueOf(new Random().nextLong());
        this.zzM = com.google.android.gms.internal.play_billing.zzbf.zza();
        this.zzc = BuildConfig.VERSION_NAME;
        this.zzd = zzaI();
        initialize(context, purchasesUpdatedListener, pendingPurchasesParams, userChoiceBillingListener, developerProvidedBillingListener, BuildConfig.VERSION_NAME, null, builder);
    }
}
