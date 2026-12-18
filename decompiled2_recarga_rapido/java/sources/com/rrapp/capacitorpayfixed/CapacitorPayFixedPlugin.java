package com.rrapp.capacitorpayfixed;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.facebook.internal.ServerProtocol;
import com.getcapacitor.JSObject;
import com.getcapacitor.Logger;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.wallet.AutoResolveHelper;
import com.google.android.gms.wallet.IsReadyToPayRequest;
import com.google.android.gms.wallet.PaymentData;
import com.google.android.gms.wallet.PaymentDataRequest;
import com.google.android.gms.wallet.PaymentsClient;
import com.google.android.gms.wallet.Wallet;
import com.twilio.voice.EventKeys;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@CapacitorPlugin(name = "Pay", requestCodes = {CapacitorPayFixedPlugin.LOAD_PAYMENT_DATA_REQUEST_CODE})
/* loaded from: classes3.dex */
public class CapacitorPayFixedPlugin extends Plugin {
    private static final int LOAD_PAYMENT_DATA_REQUEST_CODE = 8001;
    private PluginCall pendingPaymentCall;
    private final String pluginVersion = "8.0.2-fixed";

    @Override // com.getcapacitor.Plugin
    public void load() {
        super.load();
        Logger.debug("CapacitorPayFixed", "***** PLUGIN CUSTOM LOADED - VERSION: 8.0.2-fixed *****");
    }

    @PluginMethod
    public void isPayAvailable(final PluginCall pluginCall) {
        Logger.debug("CapacitorPayFixed", "isPayAvailable called");
        JSObject object = pluginCall.getObject("google");
        int parseEnvironment = parseEnvironment(object != null ? object.getString("environment", "test") : "test");
        try {
            JSONObject isReadyToPayRequest = getIsReadyToPayRequest(object);
            if (isReadyToPayRequest == null) {
                pluginCall.resolve(buildAvailabilityResult(false));
                return;
            }
            try {
                createPaymentsClient(parseEnvironment).isReadyToPay(IsReadyToPayRequest.fromJson(isReadyToPayRequest.toString())).addOnCompleteListener(new OnCompleteListener() { // from class: com.rrapp.capacitorpayfixed.CapacitorPayFixedPlugin$$ExternalSyntheticLambda0
                    @Override // com.google.android.gms.tasks.OnCompleteListener
                    public final void onComplete(Task task) {
                        CapacitorPayFixedPlugin.this.lambda$isPayAvailable$0(pluginCall, task);
                    }
                });
            } catch (Exception e) {
                Logger.error("CapacitorPayFixed", "Failed to check availability", e);
                pluginCall.reject("Failed to check Google Pay availability.", e);
            }
        } catch (JSONException e2) {
            Logger.error("CapacitorPayFixed", "Invalid isReadyToPayRequest", e2);
            pluginCall.reject("Invalid Google Pay `isReadyToPayRequest`.", e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$isPayAvailable$0(PluginCall pluginCall, Task task) {
        boolean z = false;
        if (task.isSuccessful()) {
            Boolean bool = (Boolean) task.getResult();
            if (bool != null && bool.booleanValue()) {
                z = true;
            }
        } else {
            Exception exception = task.getException();
            if (exception instanceof ApiException) {
                Logger.debug("CapacitorPayFixed", "Google Pay isReadyToPay ApiException: " + exception.getLocalizedMessage());
            } else if (exception != null) {
                Logger.debug("CapacitorPayFixed", "Google Pay isReadyToPay error: " + exception.getLocalizedMessage());
            }
        }
        Logger.debug("CapacitorPayFixed", "isReadyToPay result: " + z);
        pluginCall.resolve(buildAvailabilityResult(z));
    }

    @PluginMethod
    public void requestPayment(PluginCall pluginCall) {
        Logger.debug("CapacitorPayFixed", "requestPayment called");
        if (this.pendingPaymentCall != null) {
            Logger.warn("CapacitorPayFixed", "Another payment request is already in progress");
            pluginCall.reject("Another Google Pay request is already in progress.");
            return;
        }
        JSObject object = pluginCall.getObject("google");
        if (object == null) {
            Logger.debug("CapacitorPayFixed", "No Google Pay configuration provided");
            pluginCall.reject("Google Pay configuration is required on Android.");
            return;
        }
        JSObject jSObject = object.getJSObject("paymentDataRequest");
        if (jSObject == null || jSObject.length() == 0) {
            Logger.debug("CapacitorPayFixed", "paymentDataRequest is missing");
            pluginCall.reject("`paymentDataRequest` is required.");
            return;
        }
        int parseEnvironment = parseEnvironment(object.getString("environment", "test"));
        Logger.debug("CapacitorPayFixed", "Environment: " + parseEnvironment);
        PaymentsClient createPaymentsClient = createPaymentsClient(parseEnvironment);
        try {
            JSONObject jSONObject = new JSONObject(jSObject.toString());
            Logger.debug("CapacitorPayFixed", "Payment request JSON: " + jSONObject.toString());
            try {
                PaymentDataRequest fromJson = PaymentDataRequest.fromJson(jSONObject.toString());
                if (fromJson == null) {
                    Logger.debug("CapacitorPayFixed", "PaymentDataRequest is null");
                    pluginCall.reject("Invalid `paymentDataRequest`.");
                    return;
                }
                this.pendingPaymentCall = pluginCall;
                Logger.debug("CapacitorPayFixed", "Launching Google Pay sheet...");
                Task<PaymentData> loadPaymentData = createPaymentsClient.loadPaymentData(fromJson);
                AppCompatActivity activity = getActivity();
                if (activity == null) {
                    Logger.debug("CapacitorPayFixed", "No active activity");
                    this.pendingPaymentCall = null;
                    pluginCall.reject("No active activity to present Google Pay.");
                } else {
                    AutoResolveHelper.resolveTask(loadPaymentData, activity, LOAD_PAYMENT_DATA_REQUEST_CODE);
                    Logger.debug("CapacitorPayFixed", "Google Pay sheet launched successfully");
                }
            } catch (Exception e) {
                Logger.error("CapacitorPayFixed", "Failed to launch Google Pay", e);
                this.pendingPaymentCall = null;
                pluginCall.reject("Failed to launch Google Pay.", e);
            }
        } catch (JSONException e2) {
            Logger.error("CapacitorPayFixed", "Invalid paymentDataRequest JSON", e2);
            pluginCall.reject("Invalid `paymentDataRequest`.", e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.getcapacitor.Plugin
    public void handleOnActivityResult(int i, int i2, Intent intent) {
        String str;
        super.handleOnActivityResult(i, i2, intent);
        Logger.debug("CapacitorPayFixed", "handleOnActivityResult called - requestCode: " + i + ", resultCode: " + i2);
        if (i != LOAD_PAYMENT_DATA_REQUEST_CODE) {
            Logger.debug("CapacitorPayFixed", "Not our request code, ignoring");
            return;
        }
        PluginCall pluginCall = this.pendingPaymentCall;
        if (pluginCall == null) {
            Logger.warn("CapacitorPayFixed", "No pending payment call found!");
            return;
        }
        this.pendingPaymentCall = null;
        Logger.debug("CapacitorPayFixed", "Processing payment result...");
        if (i2 != -1) {
            if (i2 == 0) {
                Logger.debug("CapacitorPayFixed", "Payment canceled by user");
                pluginCall.reject("Payment canceled.");
                return;
            }
            if (i2 == 1) {
                Status statusFromIntent = AutoResolveHelper.getStatusFromIntent(intent);
                if (statusFromIntent != null && statusFromIntent.getStatusMessage() != null) {
                    str = statusFromIntent.getStatusMessage();
                } else {
                    str = "Google Pay returned an error.";
                }
                Logger.debug("CapacitorPayFixed", "Payment error: " + str);
                pluginCall.reject(str);
                return;
            }
            Logger.debug("CapacitorPayFixed", "Unexpected result code: " + i2);
            pluginCall.reject("Unexpected activity result: " + i2);
            return;
        }
        Logger.debug("CapacitorPayFixed", "Result OK");
        if (intent == null) {
            Logger.debug("CapacitorPayFixed", "Intent data is null");
            pluginCall.reject("Google Pay returned no data.");
            return;
        }
        PaymentData fromIntent = PaymentData.getFromIntent(intent);
        if (fromIntent == null) {
            Logger.debug("CapacitorPayFixed", "PaymentData is null");
            pluginCall.reject("Google Pay returned empty payment data.");
            return;
        }
        try {
            String json = fromIntent.toJson();
            Logger.debug("CapacitorPayFixed", "Payment data JSON: " + json);
            JSONObject jSONObject = json != null ? new JSONObject(json) : new JSONObject();
            JSObject jSObject = new JSObject();
            jSObject.put("paymentData", (Object) JSObject.fromJSONObject(jSONObject));
            JSObject jSObject2 = new JSObject();
            jSObject2.put(EventKeys.PLATFORM, "android");
            jSObject2.put("google", (Object) jSObject);
            Logger.debug("CapacitorPayFixed", "Payment successful! Resolving call...");
            pluginCall.resolve(jSObject2);
        } catch (JSONException e) {
            Logger.error("CapacitorPayFixed", "Failed to parse payment data", e);
            pluginCall.reject("Failed to parse Google Pay result.", e);
        }
    }

    private JSObject buildAvailabilityResult(boolean z) {
        JSObject jSObject = new JSObject();
        jSObject.put("isReady", z);
        JSObject jSObject2 = new JSObject();
        jSObject2.put("available", z);
        jSObject2.put(EventKeys.PLATFORM, "android");
        jSObject2.put("google", (Object) jSObject);
        return jSObject2;
    }

    private PaymentsClient createPaymentsClient(int i) {
        return Wallet.getPaymentsClient(getContext(), new Wallet.WalletOptions.Builder().setEnvironment(i).build());
    }

    private int parseEnvironment(String str) {
        return (str == null || !str.equalsIgnoreCase("production")) ? 3 : 1;
    }

    private JSONObject getIsReadyToPayRequest(JSObject jSObject) throws JSONException {
        JSObject jSObject2;
        if (jSObject != null && (jSObject2 = jSObject.getJSObject("isReadyToPayRequest")) != null && jSObject2.length() > 0) {
            return new JSONObject(jSObject2.toString());
        }
        return GooglePayRequestFactory.m663$$Nest$smdefaultIsReadyToPayRequest();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public static final class GooglePayRequestFactory {
        /* renamed from: -$$Nest$smdefaultIsReadyToPayRequest, reason: not valid java name */
        static /* bridge */ /* synthetic */ JSONObject m663$$Nest$smdefaultIsReadyToPayRequest() {
            return defaultIsReadyToPayRequest();
        }

        private GooglePayRequestFactory() {
        }

        private static JSONObject defaultIsReadyToPayRequest() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "CARD");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("allowedAuthMethods", new JSONArray().put("PAN_ONLY").put("CRYPTOGRAM_3DS"));
            jSONObject2.put("allowedCardNetworks", new JSONArray().put("AMEX").put("DISCOVER").put("MASTERCARD").put("VISA"));
            jSONObject.put("parameters", jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("allowedPaymentMethods", new JSONArray().put(jSONObject));
            return jSONObject3;
        }
    }

    @PluginMethod
    public void getPluginVersion(PluginCall pluginCall) {
        try {
            JSObject jSObject = new JSObject();
            jSObject.put(ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION, "8.0.2-fixed");
            pluginCall.resolve(jSObject);
        } catch (Exception e) {
            pluginCall.reject("Could not get plugin version", e);
        }
    }
}
