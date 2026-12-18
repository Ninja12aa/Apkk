package com.android.billingclient.api;

import android.app.Activity;
import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.IntentSender;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.ResultReceiver;
import androidx.core.content.ContextCompat;
import com.android.billingclient.BuildConfig;
import com.android.billingclient.api.BillingResult;
import com.google.android.gms.internal.play_billing.zzjn;
import com.google.android.gms.internal.play_billing.zzju;
import com.google.android.gms.internal.play_billing.zzjz;
import com.google.android.gms.internal.play_billing.zzkb;
import com.google.android.gms.internal.play_billing.zzkv;
import com.google.android.gms.internal.play_billing.zzky;

/* compiled from: com.android.billingclient:billing@@9.0.0 */
/* loaded from: classes.dex */
public class ProxyBillingActivity extends Activity {
    static final String EXTERNAL_BROADCAST_PERMISSION = "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST";
    private static final String KEY_ACTIVITY_CODE = "activity_code";
    static final String KEY_IN_APP_MESSAGE_RESULT_RECEIVER = "in_app_message_result_receiver";
    private static final String KEY_SEND_CANCELLED_BROADCAST_IF_FINISHED = "send_cancelled_broadcast_if_finished";
    private static final int REQUEST_CODE_FIRST_PARTY_PURCHASE_FLOW = 110;
    private static final int REQUEST_CODE_IN_APP_MESSAGE_FLOW = 101;
    private static final int REQUEST_CODE_LAUNCH_ACTIVITY = 100;
    static final int RESULT_CODE_PLAY_CANCELED_WITH_ON_CREATE_RUNTIME_EXCEPTION = 5;
    static final int RESULT_CODE_PLAY_CANCELLED = 3;
    static final int RESULT_CODE_PLAY_CANCELLED_WITHOUT_COMPLETE_ACTION = 4;
    private static final String TAG = "ProxyBillingActivity";
    private int activityCode;
    private long billingClientTransactionId;
    zzcz billingLogger;
    private ResultReceiver inAppMessageResultReceiver;
    private boolean isFlowFromFirstPartyClient;
    zzec proxyBillingBroadcastReceiver;
    private boolean sendCancelledBroadcastIfFinished;
    private boolean wasServiceAutoReconnected;

    private zzjn getLoggingErrorReason(int i, Intent intent) {
        return intent == null ? i != -1 ? i != 0 ? i != 3 ? i != 4 ? zzjn.NULL_DATA_WITH_OTHER_RESULT_CODE_IN_PROXY_BILLING_ACTIVITY_RESULT : zzjn.NULL_DATA_WITH_PLAY_CANCELED_WITHOUT_COMPLETE_ACTION_RESULT_CODE : zzjn.NULL_DATA_WITH_PLAY_CANCELED_RESULT_CODE : zzjn.NULL_DATA_WITH_CANCELLED_RESULT_CODE_IN_PROXY_BILLING_ACTIVITY_RESULT : zzjn.NULL_DATA_WITH_OK_RESULT_CODE_IN_PROXY_BILLING_ACTIVITY_RESULT : intent.getExtras() == null ? zzjn.NULL_BUNDLE_IN_ACTIVITY_RESULT : i == 5 ? zzjn.PLAY_STORE_ON_CREATE_RUNTIME_EXCEPTION : zzjn.REASON_UNSPECIFIED;
    }

    private boolean isInAppMessageFlow(Bundle bundle) {
        if (bundle == null) {
            if (getIntent() == null) {
                return false;
            }
            return getIntent().hasExtra("IN_APP_MESSAGE_INTENT");
        }
        return bundle.containsKey(KEY_IN_APP_MESSAGE_RESULT_RECEIVER);
    }

    private boolean isKnownError(int i, Intent intent) {
        return !getLoggingErrorReason(i, intent).equals(zzjn.REASON_UNSPECIFIED);
    }

    private boolean isProxyBillingBroadcastReceiverRegistered() {
        return this.proxyBillingBroadcastReceiver != null;
    }

    private Intent makeAlternativeBillingIntent(String str) {
        Intent intent = new Intent("com.android.vending.billing.ALTERNATIVE_BILLING");
        intent.setPackage(getApplicationContext().getPackageName());
        intent.putExtra("ALTERNATIVE_BILLING_USER_CHOICE_DATA", str);
        return intent;
    }

    private Intent makePurchaseUpdatedIntentWithResponseCodeAndReason(zzjn zzjnVar, long j, boolean z) {
        Intent makePurchasesUpdatedIntent = makePurchasesUpdatedIntent();
        if (z) {
            if (isProxyBillingBroadcastReceiverRegistered() && this.proxyBillingBroadcastReceiver.zza() != null) {
                BillingResult zza = this.proxyBillingBroadcastReceiver.zza();
                makePurchasesUpdatedIntent.putExtra("RESPONSE_CODE", zza.getResponseCode());
                makePurchasesUpdatedIntent.putExtra("DEBUG_MESSAGE", zza.getDebugMessage());
            } else if (isProxyBillingBroadcastReceiverRegistered() && !this.proxyBillingBroadcastReceiver.zzc()) {
                makePurchasesUpdatedIntent.putExtra("RESPONSE_CODE", 3);
                makePurchasesUpdatedIntent.putExtra("DEBUG_MESSAGE", "Play Store is blocked.");
                BillingResult.Builder newBuilder = BillingResult.newBuilder();
                newBuilder.setResponseCode(3);
                newBuilder.setDebugMessage("Play Store is blocked.");
                BillingResult build = newBuilder.build();
                zzjn zzjnVar2 = zzjn.PLAY_STORE_APP_BLOCKED;
                int i = zzcy.zza;
                makePurchasesUpdatedIntent.putExtra("FAILURE_LOGGING_PAYLOAD", zzcy.zzb(zzjnVar2, 2, build, null, zzju.BROADCAST_ACTION_UNSPECIFIED).zzQ());
            }
            makePurchasesUpdatedIntent.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
            makePurchasesUpdatedIntent.putExtra("billingClientTransactionId", j);
            makePurchasesUpdatedIntent.putExtra("wasServiceAutoReconnected", this.wasServiceAutoReconnected);
            return makePurchasesUpdatedIntent;
        }
        makePurchasesUpdatedIntent.putExtra("RESPONSE_CODE", 6);
        makePurchasesUpdatedIntent.putExtra("DEBUG_MESSAGE", "An internal error occurred.");
        BillingResult.Builder newBuilder2 = BillingResult.newBuilder();
        newBuilder2.setResponseCode(6);
        newBuilder2.setDebugMessage("An internal error occurred.");
        BillingResult build2 = newBuilder2.build();
        int i2 = zzcy.zza;
        makePurchasesUpdatedIntent.putExtra("FAILURE_LOGGING_PAYLOAD", zzcy.zzb(zzjnVar, 2, build2, null, zzju.BROADCAST_ACTION_UNSPECIFIED).zzQ());
        makePurchasesUpdatedIntent.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
        makePurchasesUpdatedIntent.putExtra("billingClientTransactionId", j);
        makePurchasesUpdatedIntent.putExtra("wasServiceAutoReconnected", this.wasServiceAutoReconnected);
        return makePurchasesUpdatedIntent;
    }

    private Intent makePurchasesUpdatedIntent() {
        Intent intent = new Intent("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
        intent.setPackage(getApplicationContext().getPackageName());
        return intent;
    }

    private synchronized void registerProxyBillingBroadcastReceiver() {
        try {
            this.proxyBillingBroadcastReceiver = new zzec(this.billingLogger);
            IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.IN_APP_BILLING_RESULT_UPDATE_ACTION");
            intentFilter.addAction("com.android.vending.billing.PLAY_BILLING_ACTIVITY_CREATED_ACTION");
            ContextCompat.registerReceiver(this, this.proxyBillingBroadcastReceiver, intentFilter, EXTERNAL_BROADCAST_PERMISSION, null, 2);
        } catch (NoSuchMethodError | RuntimeException e) {
            this.proxyBillingBroadcastReceiver = null;
            if (e instanceof NoSuchMethodError) {
                zzcz zzczVar = this.billingLogger;
                zzkv zza = zzky.zza();
                zza.zza(2);
                zzczVar.zzl((zzky) zza.zzi());
            } else {
                zzcz zzczVar2 = this.billingLogger;
                zzkv zza2 = zzky.zza();
                zza2.zza(1);
                zzczVar2.zzl((zzky) zza2.zzi());
            }
            com.google.android.gms.internal.play_billing.zzc.zzp(TAG, "Failed to register receiver.", e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0045, code lost:
    
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0043, code lost:
    
        if (r11 == null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x000f, code lost:
    
        if (r11 == null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0047, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0089  */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void onActivityResult(int i, int i2, Intent intent) {
        boolean z;
        Intent makePurchasesUpdatedIntent;
        super.onActivityResult(i, i2, intent);
        if (i != 100) {
            if (i != REQUEST_CODE_FIRST_PARTY_PURCHASE_FLOW) {
                if (i == 101) {
                    int zza = com.google.android.gms.internal.play_billing.zzc.zza(intent, TAG);
                    ResultReceiver resultReceiver = this.inAppMessageResultReceiver;
                    if (resultReceiver != null) {
                        resultReceiver.send(zza, intent == null ? null : intent.getExtras());
                    }
                } else {
                    com.google.android.gms.internal.play_billing.zzc.zzo(TAG, "Got onActivityResult with wrong requestCode: " + i + "; skipping...");
                }
                this.sendCancelledBroadcastIfFinished = false;
                if (isProxyBillingBroadcastReceiverRegistered()) {
                    this.proxyBillingBroadcastReceiver.zzb();
                }
                finish();
            }
        }
        int responseCode = com.google.android.gms.internal.play_billing.zzc.zzi(intent, TAG).getResponseCode();
        int i3 = -1;
        if (i2 == -1) {
            if (responseCode != 0) {
                i2 = -1;
            }
            if (true == z) {
                com.google.android.gms.internal.play_billing.zzc.zzo(TAG, "Got null data with resultCode " + i3 + "!");
            } else if (intent.getExtras() == null) {
                com.google.android.gms.internal.play_billing.zzc.zzo(TAG, "Got null bundle!");
            }
            if (!isKnownError(i3, intent)) {
                makePurchasesUpdatedIntent = makePurchaseUpdatedIntentWithResponseCodeAndReason(getLoggingErrorReason(i3, intent), this.billingClientTransactionId, intent == null);
            } else {
                String string = intent.getExtras().getString("ALTERNATIVE_BILLING_USER_CHOICE_DATA");
                if (string != null) {
                    makePurchasesUpdatedIntent = makeAlternativeBillingIntent(string);
                    makePurchasesUpdatedIntent.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
                } else {
                    makePurchasesUpdatedIntent = makePurchasesUpdatedIntent();
                    makePurchasesUpdatedIntent.putExtras(intent.getExtras());
                    makePurchasesUpdatedIntent.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
                }
                makePurchasesUpdatedIntent.putExtra("billingClientTransactionId", this.billingClientTransactionId);
                makePurchasesUpdatedIntent.putExtra("wasServiceAutoReconnected", this.wasServiceAutoReconnected);
            }
            if (i == REQUEST_CODE_FIRST_PARTY_PURCHASE_FLOW) {
                makePurchasesUpdatedIntent.putExtra("IS_FIRST_PARTY_PURCHASE", true);
            }
            sendBroadcast(makePurchasesUpdatedIntent);
            this.sendCancelledBroadcastIfFinished = false;
            if (isProxyBillingBroadcastReceiverRegistered()) {
            }
            finish();
        }
        com.google.android.gms.internal.play_billing.zzc.zzo(TAG, "Activity finished with resultCode " + i2 + " and billing's responseCode: " + responseCode);
        i3 = i2;
        if (true == z) {
        }
        if (!isKnownError(i3, intent)) {
        }
        if (i == REQUEST_CODE_FIRST_PARTY_PURCHASE_FLOW) {
        }
        sendBroadcast(makePurchasesUpdatedIntent);
        this.sendCancelledBroadcastIfFinished = false;
        if (isProxyBillingBroadcastReceiverRegistered()) {
        }
        finish();
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        int i;
        PendingIntent pendingIntent;
        Bundle bundle2;
        ActivityOptions pendingIntentBackgroundActivityStartMode;
        Bundle bundle3;
        ActivityOptions pendingIntentBackgroundActivityStartMode2;
        super.onCreate(bundle);
        if (!isInAppMessageFlow(bundle)) {
            try {
                i = getPackageManager().getPackageInfo(getPackageName(), 0).versionCode;
            } catch (PackageManager.NameNotFoundException e) {
                com.google.android.gms.internal.play_billing.zzc.zzp(TAG, "Failed to get package info for current package.", e);
                i = -1;
            }
            if (this.billingLogger == null) {
                Context applicationContext = getApplicationContext();
                zzjz zza = zzkb.zza();
                zza.zzq(getPackageName());
                zza.zzx(BuildConfig.VERSION_NAME);
                zza.zzb(i);
                zza.zza(Build.VERSION.SDK_INT);
                zza.zzp(912213584L);
                this.billingLogger = new zzdm(applicationContext, (zzkb) zza.zzi());
            }
            registerProxyBillingBroadcastReceiver();
        }
        if (bundle == null) {
            com.google.android.gms.internal.play_billing.zzc.zzn(TAG, "Launching Play Store billing flow");
            this.activityCode = 100;
            if (getIntent().hasExtra("BUY_INTENT")) {
                pendingIntent = (PendingIntent) getIntent().getParcelableExtra("BUY_INTENT");
                if (getIntent().hasExtra("IS_FLOW_FROM_FIRST_PARTY_CLIENT") && getIntent().getBooleanExtra("IS_FLOW_FROM_FIRST_PARTY_CLIENT", false)) {
                    this.isFlowFromFirstPartyClient = true;
                    this.activityCode = REQUEST_CODE_FIRST_PARTY_PURCHASE_FLOW;
                }
            } else if (getIntent().hasExtra("IN_APP_MESSAGE_INTENT")) {
                pendingIntent = (PendingIntent) getIntent().getParcelableExtra("IN_APP_MESSAGE_INTENT");
                this.inAppMessageResultReceiver = (ResultReceiver) getIntent().getParcelableExtra(KEY_IN_APP_MESSAGE_RESULT_RECEIVER);
                this.activityCode = 101;
            } else {
                pendingIntent = null;
            }
            if (getIntent().hasExtra("billingClientTransactionId")) {
                this.billingClientTransactionId = getIntent().getLongExtra("billingClientTransactionId", 0L);
            }
            if (getIntent().hasExtra("wasServiceAutoReconnected")) {
                this.wasServiceAutoReconnected = getIntent().getBooleanExtra("wasServiceAutoReconnected", false);
            }
            try {
                this.sendCancelledBroadcastIfFinished = true;
                if (Build.VERSION.SDK_INT >= 36) {
                    pendingIntentBackgroundActivityStartMode2 = ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(3);
                    bundle3 = pendingIntentBackgroundActivityStartMode2.toBundle();
                } else if (Build.VERSION.SDK_INT >= 34) {
                    pendingIntentBackgroundActivityStartMode = ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1);
                    bundle3 = pendingIntentBackgroundActivityStartMode.toBundle();
                } else {
                    bundle2 = null;
                    startIntentSenderForResult(pendingIntent.getIntentSender(), this.activityCode, new Intent(), 0, 0, 0, bundle2);
                    return;
                }
                bundle2 = bundle3;
                startIntentSenderForResult(pendingIntent.getIntentSender(), this.activityCode, new Intent(), 0, 0, 0, bundle2);
                return;
            } catch (IntentSender.SendIntentException e2) {
                com.google.android.gms.internal.play_billing.zzc.zzp(TAG, "Got exception while trying to start a purchase flow.", e2);
                ResultReceiver resultReceiver = this.inAppMessageResultReceiver;
                if (resultReceiver != null) {
                    resultReceiver.send(0, null);
                } else {
                    Intent makePurchaseUpdatedIntentWithResponseCodeAndReason = makePurchaseUpdatedIntentWithResponseCodeAndReason(zzjn.INTENT_SENDER_EXCEPTION, this.billingClientTransactionId, false);
                    if (this.isFlowFromFirstPartyClient) {
                        makePurchaseUpdatedIntentWithResponseCodeAndReason.putExtra("IS_FIRST_PARTY_PURCHASE", true);
                    }
                    sendBroadcast(makePurchaseUpdatedIntentWithResponseCodeAndReason);
                }
                this.sendCancelledBroadcastIfFinished = false;
                finish();
                return;
            }
        }
        com.google.android.gms.internal.play_billing.zzc.zzn(TAG, "Launching Play Store billing flow from savedInstanceState");
        this.sendCancelledBroadcastIfFinished = bundle.getBoolean(KEY_SEND_CANCELLED_BROADCAST_IF_FINISHED, false);
        if (bundle.containsKey(KEY_IN_APP_MESSAGE_RESULT_RECEIVER)) {
            this.inAppMessageResultReceiver = (ResultReceiver) bundle.getParcelable(KEY_IN_APP_MESSAGE_RESULT_RECEIVER);
        }
        this.isFlowFromFirstPartyClient = bundle.getBoolean("IS_FLOW_FROM_FIRST_PARTY_CLIENT", false);
        this.activityCode = bundle.getInt(KEY_ACTIVITY_CODE, 100);
        if (bundle.containsKey("billingClientTransactionId")) {
            this.billingClientTransactionId = bundle.getLong("billingClientTransactionId");
        }
        if (bundle.containsKey("wasServiceAutoReconnected")) {
            this.wasServiceAutoReconnected = bundle.getBoolean("wasServiceAutoReconnected");
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        BillingResult billingResult;
        super.onDestroy();
        if (isProxyBillingBroadcastReceiverRegistered()) {
            billingResult = this.proxyBillingBroadcastReceiver.zza();
            try {
                unregisterReceiver(this.proxyBillingBroadcastReceiver);
            } catch (RuntimeException e) {
                com.google.android.gms.internal.play_billing.zzc.zzp(TAG, "Failed to unregister receiver.", e);
            }
        } else {
            billingResult = null;
        }
        if (isFinishing() && this.sendCancelledBroadcastIfFinished) {
            Intent makePurchasesUpdatedIntent = makePurchasesUpdatedIntent();
            if (billingResult != null) {
                makePurchasesUpdatedIntent.putExtra("RESPONSE_CODE", billingResult.getResponseCode());
                makePurchasesUpdatedIntent.putExtra("DEBUG_MESSAGE", billingResult.getDebugMessage());
            } else {
                makePurchasesUpdatedIntent.putExtra("RESPONSE_CODE", 1);
                makePurchasesUpdatedIntent.putExtra("DEBUG_MESSAGE", "Billing dialog closed.");
            }
            if (this.isFlowFromFirstPartyClient) {
                makePurchasesUpdatedIntent.putExtra("IS_FIRST_PARTY_PURCHASE", true);
            }
            int i = this.activityCode;
            if (i == REQUEST_CODE_FIRST_PARTY_PURCHASE_FLOW || i == 100) {
                makePurchasesUpdatedIntent.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
                makePurchasesUpdatedIntent.putExtra("billingClientTransactionId", this.billingClientTransactionId);
            }
            sendBroadcast(makePurchasesUpdatedIntent);
        }
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        ResultReceiver resultReceiver = this.inAppMessageResultReceiver;
        if (resultReceiver != null) {
            bundle.putParcelable(KEY_IN_APP_MESSAGE_RESULT_RECEIVER, resultReceiver);
        }
        bundle.putBoolean(KEY_SEND_CANCELLED_BROADCAST_IF_FINISHED, this.sendCancelledBroadcastIfFinished);
        bundle.putBoolean("IS_FLOW_FROM_FIRST_PARTY_CLIENT", this.isFlowFromFirstPartyClient);
        bundle.putInt(KEY_ACTIVITY_CODE, this.activityCode);
        bundle.putLong("billingClientTransactionId", this.billingClientTransactionId);
        bundle.putBoolean("wasServiceAutoReconnected", this.wasServiceAutoReconnected);
    }
}
