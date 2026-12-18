package com.android.billingclient.api;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import com.android.billingclient.api.BillingResult;
import com.google.android.gms.internal.play_billing.zzjg;
import com.google.android.gms.internal.play_billing.zzjn;
import com.google.android.gms.internal.play_billing.zzju;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.android.billingclient:billing@@9.0.0 */
/* loaded from: classes.dex */
public final class zzaa extends BroadcastReceiver {
    final /* synthetic */ zzab zza;
    private boolean zzb;
    private final boolean zzc;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzaa(zzab zzabVar, boolean z) {
        Objects.requireNonNull(zzabVar);
        this.zza = zzabVar;
        this.zzc = z;
    }

    private final void zzd(Bundle bundle, BillingResult billingResult, int i, zzju zzjuVar, long j, boolean z) {
        zzcz zzczVar;
        zzcz zzczVar2;
        try {
            if (bundle.getByteArray("FAILURE_LOGGING_PAYLOAD") != null) {
                zzczVar2 = this.zza.zzf;
                zzczVar2.zzd(zzjg.zzc(bundle.getByteArray("FAILURE_LOGGING_PAYLOAD")), j, z);
            } else {
                zzczVar = this.zza.zzf;
                zzczVar.zzd(zzcy.zzb(zzjn.BILLING_RESULT_RECEIVED_FROM_PHONESKY, i, billingResult, null, zzjuVar), j, z);
            }
        } catch (Throwable unused) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        char c;
        BillingResult zzi;
        com.google.android.gms.internal.play_billing.zzcf zzcfVar;
        PurchasesUpdatedListener purchasesUpdatedListener;
        zzcz zzczVar;
        zzb zzbVar;
        zzcz zzczVar2;
        PurchasesUpdatedListener purchasesUpdatedListener2;
        UserChoiceBillingListener userChoiceBillingListener;
        DeveloperProvidedBillingListener developerProvidedBillingListener;
        zzb zzbVar2;
        DeveloperProvidedBillingListener developerProvidedBillingListener2;
        zzcz zzczVar3;
        UserChoiceBillingListener userChoiceBillingListener2;
        zzcz zzczVar4;
        PurchasesUpdatedListener purchasesUpdatedListener3;
        UserChoiceBillingListener userChoiceBillingListener3;
        DeveloperProvidedBillingListener developerProvidedBillingListener3;
        zzcz zzczVar5;
        PurchasesUpdatedListener purchasesUpdatedListener4;
        PurchasesUpdatedListener purchasesUpdatedListener5;
        int intValue;
        zzcz zzczVar6;
        PurchasesUpdatedListener purchasesUpdatedListener6;
        PurchasesUpdatedListener purchasesUpdatedListener7;
        String action = intent.getAction();
        int hashCode = action.hashCode();
        if (hashCode == -1484087650) {
            if (action.equals("com.android.vending.billing.PURCHASES_UPDATED")) {
                c = 0;
            }
            c = 65535;
        } else if (hashCode != -337612916) {
            if (hashCode == 345207161 && action.equals("com.android.vending.billing.ALTERNATIVE_BILLING")) {
                c = 2;
            }
            c = 65535;
        } else {
            if (action.equals("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED")) {
                c = 1;
            }
            c = 65535;
        }
        zzju zzjuVar = c != 0 ? c != 1 ? c != 2 ? zzju.BROADCAST_ACTION_UNSPECIFIED : zzju.ALTERNATIVE_BILLING_ACTION : zzju.LOCAL_PURCHASES_UPDATED_ACTION : zzju.PURCHASES_UPDATED_ACTION;
        zzju zzjuVar2 = zzju.LOCAL_PURCHASES_UPDATED_ACTION;
        int i = (zzjuVar.equals(zzjuVar2) || zzjuVar.equals(zzju.ALTERNATIVE_BILLING_ACTION)) ? 2 : zzjuVar.equals(zzju.PURCHASES_UPDATED_ACTION) ? 32 : 1;
        Bundle extras = intent.getExtras();
        if (extras == null) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingBroadcastManager", "Bundle is null.");
            zzab zzabVar = this.zza;
            zzczVar6 = zzabVar.zzf;
            zzjn zzjnVar = zzjn.NULL_BUNDLE_IN_BROADCAST_RECEIVER;
            BillingResult billingResult = zzdc.zzh;
            zzczVar6.zza(zzcy.zzb(zzjnVar, i, billingResult, null, zzjuVar));
            purchasesUpdatedListener6 = zzabVar.zzb;
            if (purchasesUpdatedListener6 != null) {
                purchasesUpdatedListener7 = zzabVar.zzb;
                purchasesUpdatedListener7.onPurchasesUpdated(billingResult, null);
                return;
            }
            return;
        }
        if (i == 2) {
            int i2 = com.google.android.gms.internal.play_billing.zzc.zza;
            if (intent == null) {
                com.google.android.gms.internal.play_billing.zzc.zzo("BillingHelper", "Got null intent!");
                BillingResult.Builder newBuilder = BillingResult.newBuilder();
                newBuilder.setResponseCode(6);
                newBuilder.setOnPurchasesUpdatedSubResponseCode(0);
                newBuilder.setDebugMessage("An internal error occurred.");
                zzi = newBuilder.build();
            } else {
                BillingResult.Builder newBuilder2 = BillingResult.newBuilder();
                newBuilder2.setResponseCode(com.google.android.gms.internal.play_billing.zzc.zzb(intent.getExtras(), "BillingBroadcastManager"));
                Bundle extras2 = intent.getExtras();
                if (extras2 == null) {
                    com.google.android.gms.internal.play_billing.zzc.zzo("BillingBroadcastManager", "Unexpected null bundle received!");
                } else {
                    Object obj = extras2.get("SUB_RESPONSE_CODE");
                    if (obj == null) {
                        com.google.android.gms.internal.play_billing.zzc.zzn("BillingBroadcastManager", "getOnPurchasesUpdatedSubResponseCodeFromBundle() got null response code, assuming OK");
                    } else if (obj instanceof Integer) {
                        intValue = ((Integer) obj).intValue();
                        newBuilder2.setOnPurchasesUpdatedSubResponseCode(intValue);
                        newBuilder2.setDebugMessage(com.google.android.gms.internal.play_billing.zzc.zzk(intent.getExtras(), "BillingBroadcastManager"));
                        zzi = newBuilder2.build();
                    } else {
                        com.google.android.gms.internal.play_billing.zzc.zzo("BillingBroadcastManager", "Unexpected type for bundle sub response code: ".concat(String.valueOf(obj.getClass().getName())));
                    }
                }
                intValue = 0;
                newBuilder2.setOnPurchasesUpdatedSubResponseCode(intValue);
                newBuilder2.setDebugMessage(com.google.android.gms.internal.play_billing.zzc.zzk(intent.getExtras(), "BillingBroadcastManager"));
                zzi = newBuilder2.build();
            }
        } else {
            zzi = com.google.android.gms.internal.play_billing.zzc.zzi(intent, "BillingBroadcastManager");
        }
        BillingResult billingResult2 = zzi;
        long j = extras.getLong("billingClientTransactionId", 0L);
        boolean z = extras.getBoolean("wasServiceAutoReconnected", false);
        if (zzjuVar.equals(zzju.PURCHASES_UPDATED_ACTION) || zzjuVar.equals(zzjuVar2)) {
            zzab zzabVar2 = this.zza;
            zzcfVar = zzabVar2.zzj;
            List<Purchase> zzm = com.google.android.gms.internal.play_billing.zzc.zzm(extras, zzcfVar);
            if (billingResult2.getResponseCode() == 0) {
                zzczVar = zzabVar2.zzf;
                zzczVar.zzh(zzcy.zzc(i, zzjuVar), j, z);
            } else {
                zzd(extras, billingResult2, i, zzjuVar, j, z);
            }
            purchasesUpdatedListener = zzabVar2.zzb;
            purchasesUpdatedListener.onPurchasesUpdated(billingResult2, zzm);
            return;
        }
        if (zzjuVar.equals(zzju.ALTERNATIVE_BILLING_ACTION)) {
            if (billingResult2.getResponseCode() != 0) {
                zzd(extras, billingResult2, i, zzjuVar, j, z);
                purchasesUpdatedListener5 = this.zza.zzb;
                purchasesUpdatedListener5.onPurchasesUpdated(billingResult2, com.google.android.gms.internal.play_billing.zzca.zzk());
                return;
            }
            zzab zzabVar3 = this.zza;
            zzbVar = zzabVar3.zzc;
            if (zzbVar == null) {
                userChoiceBillingListener3 = zzabVar3.zzd;
                if (userChoiceBillingListener3 == null) {
                    developerProvidedBillingListener3 = zzabVar3.zze;
                    if (developerProvidedBillingListener3 == null) {
                        com.google.android.gms.internal.play_billing.zzc.zzo("BillingBroadcastManager", "No valid alternative billing listener is registered.");
                        zzczVar5 = zzabVar3.zzf;
                        zzjn zzjnVar2 = zzjn.NULL_DEVELOPER_MANAGED_BILLING_LISTENER;
                        BillingResult billingResult3 = zzdc.zzh;
                        zzczVar5.zzd(zzcy.zzb(zzjnVar2, i, billingResult3, null, zzjuVar), j, z);
                        purchasesUpdatedListener4 = zzabVar3.zzb;
                        purchasesUpdatedListener4.onPurchasesUpdated(billingResult3, com.google.android.gms.internal.play_billing.zzca.zzk());
                        return;
                    }
                }
            }
            String string = extras.getString("ALTERNATIVE_BILLING_USER_CHOICE_DATA");
            if (string == null) {
                com.google.android.gms.internal.play_billing.zzc.zzo("BillingBroadcastManager", "Couldn't find alternative billing user choice data in bundle.");
                zzczVar4 = zzabVar3.zzf;
                zzjn zzjnVar3 = zzjn.MISSING_ALTERNATIVE_BILLING_USER_CHOICE_DATA;
                BillingResult billingResult4 = zzdc.zzh;
                zzczVar4.zzd(zzcy.zzb(zzjnVar3, i, billingResult4, null, zzjuVar), j, z);
                purchasesUpdatedListener3 = zzabVar3.zzb;
                purchasesUpdatedListener3.onPurchasesUpdated(billingResult4, com.google.android.gms.internal.play_billing.zzca.zzk());
                return;
            }
            try {
                userChoiceBillingListener = zzabVar3.zzd;
                if (userChoiceBillingListener != null) {
                    UserChoiceDetails userChoiceDetails = new UserChoiceDetails(string);
                    userChoiceBillingListener2 = zzabVar3.zzd;
                    userChoiceBillingListener2.userSelectedAlternativeBilling(userChoiceDetails);
                } else {
                    developerProvidedBillingListener = zzabVar3.zze;
                    if (developerProvidedBillingListener != null) {
                        DeveloperProvidedBillingDetails developerProvidedBillingDetails = new DeveloperProvidedBillingDetails(string);
                        developerProvidedBillingListener2 = zzabVar3.zze;
                        developerProvidedBillingListener2.onUserSelectedDeveloperBilling(developerProvidedBillingDetails);
                    } else {
                        JSONArray optJSONArray = new JSONObject(string).optJSONArray("products");
                        ArrayList arrayList = new ArrayList();
                        if (optJSONArray != null) {
                            for (int i3 = 0; i3 < optJSONArray.length(); i3++) {
                                JSONObject optJSONObject = optJSONArray.optJSONObject(i3);
                                if (optJSONObject != null) {
                                    arrayList.add(new zzc(optJSONObject, null));
                                }
                            }
                        }
                        zzbVar2 = zzabVar3.zzc;
                        zzbVar2.zza();
                    }
                }
                zzczVar3 = this.zza.zzf;
                zzczVar3.zzh(zzcy.zzc(i, zzjuVar), j, z);
            } catch (JSONException unused) {
                com.google.android.gms.internal.play_billing.zzc.zzo("BillingBroadcastManager", String.format("Error when parsing invalid user choice data: [%s]", string));
                zzab zzabVar4 = this.zza;
                zzczVar2 = zzabVar4.zzf;
                zzjn zzjnVar4 = zzjn.INVALID_ALTERNATIVE_BILLING_USER_CHOICE_DATA;
                BillingResult billingResult5 = zzdc.zzh;
                zzczVar2.zzd(zzcy.zzb(zzjnVar4, i, billingResult5, null, zzjuVar), j, z);
                purchasesUpdatedListener2 = zzabVar4.zzb;
                purchasesUpdatedListener2.onPurchasesUpdated(billingResult5, com.google.android.gms.internal.play_billing.zzca.zzk());
            }
        }
    }

    public final synchronized void zza(Context context, IntentFilter intentFilter) {
        if (this.zzb) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            context.registerReceiver(this, intentFilter, true != this.zzc ? 4 : 2);
        } else {
            context.registerReceiver(this, intentFilter);
        }
        this.zzb = true;
    }

    public final synchronized void zzb(Context context, IntentFilter intentFilter, String str) {
        if (this.zzb) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            context.registerReceiver(this, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, true != this.zzc ? 4 : 2);
        } else {
            context.registerReceiver(this, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
        }
        this.zzb = true;
    }

    public final synchronized void zzc(Context context) {
        if (!this.zzb) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingBroadcastManager", "Receiver is not registered.");
        } else {
            context.unregisterReceiver(this);
            this.zzb = false;
        }
    }
}
