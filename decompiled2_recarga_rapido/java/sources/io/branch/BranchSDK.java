package io.branch;

import android.R;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.util.Base64;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.twilio.voice.EventKeys;
import io.branch.indexing.BranchUniversalObject;
import io.branch.referral.Branch;
import io.branch.referral.BranchError;
import io.branch.referral.Defines;
import io.branch.referral.QRCode.BranchQRCode;
import io.branch.referral.ServerRequestGetLATD;
import io.branch.referral.SharingHelper;
import io.branch.referral.util.BRANCH_STANDARD_EVENT;
import io.branch.referral.util.BranchEvent;
import io.branch.referral.util.ContentMetadata;
import io.branch.referral.util.CurrencyType;
import io.branch.referral.util.LinkProperties;
import io.branch.referral.util.ShareSheetStyle;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaPlugin;
import org.apache.cordova.PluginResult;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class BranchSDK extends CordovaPlugin {
    private static final String BRANCH_PLUGIN_TYPE = "CordovaIonic";
    private static final String BRANCH_PLUGIN_VERSION = "%BRANCH_PLUGIN_VERSION%";
    private static final String LCAT = "CordovaBranchSDK";
    private String deepLinkUrl;
    private Activity activity = null;
    private Branch instance = null;
    private ArrayList<BranchUniversalObjectWrapper> branchObjectWrappers = new ArrayList<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public static class BranchLinkProperties extends LinkProperties {
        BranchLinkProperties() {
        }
    }

    @Override // org.apache.cordova.CordovaPlugin
    protected void pluginInitialize() {
        this.activity = this.cordova.getActivity();
        Branch.disableInstantDeepLinking(true);
        Branch.registerPlugin(BRANCH_PLUGIN_TYPE, BRANCH_PLUGIN_VERSION);
        if (this.instance == null) {
            this.instance = Branch.getAutoInstance(this.activity.getApplicationContext());
        }
    }

    @Override // org.apache.cordova.CordovaPlugin
    public void onNewIntent(Intent intent) {
        intent.putExtra("branch_force_new_session", true);
        this.activity.setIntent(intent);
    }

    @Override // org.apache.cordova.CordovaPlugin
    public boolean execute(String str, JSONArray jSONArray, CallbackContext callbackContext) throws JSONException {
        Log.d(LCAT, "Execute: " + str);
        RunnableThread runnableThread = new RunnableThread(str, jSONArray, callbackContext);
        if (str.equals("enableLogging")) {
            this.cordova.getActivity().runOnUiThread(runnableThread);
            return true;
        }
        if (str.equals("disableTracking")) {
            this.cordova.getActivity().runOnUiThread(runnableThread);
            return true;
        }
        if (str.equals("initSession")) {
            this.cordova.getActivity().runOnUiThread(runnableThread);
            return true;
        }
        if (str.equals("setRequestMetadata")) {
            this.cordova.getActivity().runOnUiThread(runnableThread);
            return true;
        }
        if (this.instance != null) {
            if (str.equals("setConsumerProtectionAttributionLevel")) {
                if (jSONArray.length() != 1) {
                    callbackContext.error("Parameter count mismatch");
                    return false;
                }
                this.cordova.getActivity().runOnUiThread(runnableThread);
                return true;
            }
            if (str.equals("setIdentity")) {
                this.cordova.getActivity().runOnUiThread(runnableThread);
                return true;
            }
            if (str.equals("sendBranchEvent")) {
                if (jSONArray.length() < 1 && jSONArray.length() > 2) {
                    callbackContext.error("Parameter count mismatch");
                    return false;
                }
                this.cordova.getActivity().runOnUiThread(runnableThread);
                return true;
            }
            if (str.equals("getFirstReferringParams")) {
                this.cordova.getActivity().runOnUiThread(runnableThread);
                return true;
            }
            if (str.equals("getLatestReferringParams")) {
                this.cordova.getActivity().runOnUiThread(runnableThread);
                return true;
            }
            if (str.equals("logout")) {
                this.cordova.getActivity().runOnUiThread(runnableThread);
                return true;
            }
            if (str.equals("createBranchUniversalObject")) {
                if (jSONArray.length() != 1) {
                    callbackContext.error("Parameter count mismatch");
                    return false;
                }
                this.cordova.getActivity().runOnUiThread(runnableThread);
                return true;
            }
            if (str.equals("lastAttributedTouchData")) {
                this.cordova.getActivity().runOnUiThread(runnableThread);
                return true;
            }
            if (str.equals("generateShortUrl")) {
                if (jSONArray.length() != 3) {
                    callbackContext.error("Parameter count mismatch");
                    return false;
                }
                this.cordova.getActivity().runOnUiThread(runnableThread);
                return true;
            }
            if (str.equals("registerView")) {
                if (jSONArray.length() != 1) {
                    callbackContext.error("Parameter count mismatch");
                    return false;
                }
                this.cordova.getActivity().runOnUiThread(runnableThread);
                return true;
            }
            if (str.equals("showShareSheet")) {
                if (jSONArray.length() < 3) {
                    callbackContext.error("Parameter count mismatch");
                    return false;
                }
                this.cordova.getActivity().runOnUiThread(runnableThread);
                return true;
            }
            if (str.equals("onShareLinkDialogLaunched")) {
                BranchUniversalObjectWrapper branchUniversalObjectWrapper = this.branchObjectWrappers.get(jSONArray.getInt(0));
                branchUniversalObjectWrapper.onShareLinkDialogLaunched = callbackContext;
                this.branchObjectWrappers.set(jSONArray.getInt(0), branchUniversalObjectWrapper);
            } else if (str.equals("onShareLinkDialogDismissed")) {
                BranchUniversalObjectWrapper branchUniversalObjectWrapper2 = this.branchObjectWrappers.get(jSONArray.getInt(0));
                branchUniversalObjectWrapper2.onShareLinkDialogDismissed = callbackContext;
                this.branchObjectWrappers.set(jSONArray.getInt(0), branchUniversalObjectWrapper2);
            } else if (str.equals("onLinkShareResponse")) {
                BranchUniversalObjectWrapper branchUniversalObjectWrapper3 = this.branchObjectWrappers.get(jSONArray.getInt(0));
                branchUniversalObjectWrapper3.onLinkShareResponse = callbackContext;
                this.branchObjectWrappers.set(jSONArray.getInt(0), branchUniversalObjectWrapper3);
            } else if (str.equals("onChannelSelected")) {
                BranchUniversalObjectWrapper branchUniversalObjectWrapper4 = this.branchObjectWrappers.get(jSONArray.getInt(0));
                branchUniversalObjectWrapper4.onChannelSelected = callbackContext;
                this.branchObjectWrappers.set(jSONArray.getInt(0), branchUniversalObjectWrapper4);
            } else {
                if (str.equals("getBranchQRCode")) {
                    if (jSONArray.length() != 4) {
                        callbackContext.error("Parameter count mismatch");
                        return false;
                    }
                    this.cordova.getActivity().runOnUiThread(runnableThread);
                    return true;
                }
                if (str.equals("setDMAParamsForEEA")) {
                    if (jSONArray.length() != 3) {
                        callbackContext.error("Parameter count mismatch");
                        return false;
                    }
                    this.cordova.getActivity().runOnUiThread(runnableThread);
                }
            }
            return true;
        }
        callbackContext.error("Branch instance not set. Please execute initSession() first.");
        return false;
    }

    public void lastAttributedTouchData(CallbackContext callbackContext) {
        this.instance.getLastAttributedTouchData(new BranchLATDListener(callbackContext), 30);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initSession(CallbackContext callbackContext) {
        AppCompatActivity activity = this.cordova.getActivity();
        this.activity = activity;
        Uri data = activity.getIntent().getData();
        if (data != null && data.isHierarchical()) {
            this.deepLinkUrl = data.toString();
        }
        Branch.sessionBuilder(this.activity).withData(data).withCallback(new SessionListener(callbackContext)).init();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void logout(CallbackContext callbackContext) {
        this.instance.logout(new LogoutStatusListener(callbackContext));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getLatestReferringParams(CallbackContext callbackContext) {
        JSONObject latestReferringParams = this.instance.getLatestReferringParams();
        if (latestReferringParams == null || latestReferringParams.length() == 0) {
            callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.OK, false));
        } else {
            Log.d(LCAT, latestReferringParams.toString());
            callbackContext.success(latestReferringParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getFirstReferringParams(CallbackContext callbackContext) {
        JSONObject firstReferringParams = this.instance.getFirstReferringParams();
        if (firstReferringParams == null || firstReferringParams.length() == 0) {
            callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.OK, false));
        } else {
            Log.d(LCAT, firstReferringParams.toString());
            callbackContext.success(firstReferringParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void createBranchUniversalObject(JSONObject jSONObject, CallbackContext callbackContext) throws JSONException {
        BranchUniversalObject branchUniversalObject = new BranchUniversalObject();
        if (jSONObject.has("canonicalIdentifier")) {
            branchUniversalObject.setCanonicalIdentifier(jSONObject.getString("canonicalIdentifier"));
        }
        if (jSONObject.has("title")) {
            branchUniversalObject.setTitle(jSONObject.getString("title"));
        }
        if (jSONObject.has("contentDescription")) {
            branchUniversalObject.setContentDescription(jSONObject.getString("contentDescription"));
        }
        if (jSONObject.has("contentImageUrl")) {
            branchUniversalObject.setContentImageUrl(jSONObject.getString("contentImageUrl"));
        }
        if (jSONObject.has("contentType")) {
            branchUniversalObject.setContentType(jSONObject.getString("contentType"));
        }
        if (jSONObject.has("contentIndexingMode")) {
            if (jSONObject.getString("contentIndexingMode").equals(EventKeys.PRIVATE)) {
                branchUniversalObject.setContentIndexingMode(BranchUniversalObject.CONTENT_INDEX_MODE.PRIVATE);
            } else {
                branchUniversalObject.setContentIndexingMode(BranchUniversalObject.CONTENT_INDEX_MODE.PUBLIC);
            }
        }
        if (jSONObject.has("contentMetadata")) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("contentMetadata");
            Iterator<String> keys = jSONObject2.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                String optString = jSONObject2.optString(next);
                Log.d(LCAT, jSONObject2.getString(next));
                branchUniversalObject.addContentMetadata(next, optString);
            }
        }
        this.branchObjectWrappers.add(new BranchUniversalObjectWrapper(branchUniversalObject));
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("message", "Success");
        jSONObject3.put("branchUniversalObjectId", this.branchObjectWrappers.size() - 1);
        callbackContext.success(jSONObject3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showShareSheet(int i, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) throws JSONException {
        ShareSheetStyle sharingTitle = new ShareSheetStyle(this.activity, jSONObject3.getString("shareTitle"), jSONObject3.getString("shareText")).setCopyUrlStyle(this.activity.getResources().getDrawable(R.drawable.ic_menu_send), jSONObject3.getString("copyToClipboard"), jSONObject3.getString("clipboardSuccess")).setMoreOptionStyle(this.activity.getResources().getDrawable(R.drawable.ic_menu_search), jSONObject3.getString("more")).addPreferredSharingOption(SharingHelper.SHARE_WITH.FACEBOOK).addPreferredSharingOption(SharingHelper.SHARE_WITH.EMAIL).addPreferredSharingOption(SharingHelper.SHARE_WITH.MESSAGE).addPreferredSharingOption(SharingHelper.SHARE_WITH.TWITTER).setAsFullWidthStyle(true).setSharingTitle(jSONObject3.getString("shareWith"));
        BranchUniversalObjectWrapper branchUniversalObjectWrapper = this.branchObjectWrappers.get(i);
        branchUniversalObjectWrapper.branchUniversalObj.showShareSheet(this.activity, createLinkProperties(jSONObject, jSONObject2), sharingTitle, new ShowShareSheetListener(branchUniversalObjectWrapper.onShareLinkDialogLaunched, branchUniversalObjectWrapper.onShareLinkDialogDismissed, branchUniversalObjectWrapper.onLinkShareResponse, branchUniversalObjectWrapper.onChannelSelected));
    }

    private BranchLinkProperties createLinkProperties(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        JSONArray jSONArray;
        Log.d(LCAT, "Creating link properties");
        BranchLinkProperties branchLinkProperties = new BranchLinkProperties();
        if (jSONObject.has("feature")) {
            branchLinkProperties.setFeature(jSONObject.getString("feature"));
        }
        if (jSONObject.has("alias")) {
            branchLinkProperties.setAlias(jSONObject.getString("alias"));
        }
        if (jSONObject.has("channel")) {
            branchLinkProperties.setChannel(jSONObject.getString("channel"));
        }
        if (jSONObject.has("stage")) {
            branchLinkProperties.setStage(jSONObject.getString("stage"));
        }
        if (jSONObject.has("campaign")) {
            branchLinkProperties.setCampaign(jSONObject.getString("campaign"));
        }
        if (jSONObject.has(TypedValues.TransitionType.S_DURATION)) {
            branchLinkProperties.setDuration(jSONObject.getInt(TypedValues.TransitionType.S_DURATION));
        }
        if (jSONObject.has("tags") && (jSONArray = (JSONArray) jSONObject.get("tags")) != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                branchLinkProperties.addTag(jSONArray.get(i).toString());
            }
        }
        Log.d(LCAT, "Adding control parameters:");
        Iterator<String> keys = jSONObject2.keys();
        while (keys.hasNext()) {
            String obj = keys.next().toString();
            Log.d(LCAT, String.format("key: %s", obj));
            branchLinkProperties.addControlParameter(obj, jSONObject2.getString(obj));
        }
        return branchLinkProperties;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void registerView(int i, CallbackContext callbackContext) {
        this.branchObjectWrappers.get(i).branchUniversalObj.registerView(new RegisterViewStatusListener(callbackContext));
        callbackContext.success("Success");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void generateShortUrl(int i, JSONObject jSONObject, JSONObject jSONObject2, CallbackContext callbackContext) throws JSONException {
        this.branchObjectWrappers.get(i).branchUniversalObj.generateShortUrl(this.activity, createLinkProperties(jSONObject, jSONObject2), new GenerateShortUrlListener(callbackContext));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getBranchQRCode(JSONObject jSONObject, int i, JSONObject jSONObject2, JSONObject jSONObject3, final CallbackContext callbackContext) throws JSONException {
        String string;
        BranchLinkProperties createLinkProperties = createLinkProperties(jSONObject2, jSONObject3);
        BranchUniversalObject branchUniversalObject = this.branchObjectWrappers.get(i).branchUniversalObj;
        BranchQRCode branchQRCode = new BranchQRCode();
        if (jSONObject.has("codeColor")) {
            branchQRCode.setCodeColor(jSONObject.getString("codeColor"));
        }
        if (jSONObject.has("backgroundColor")) {
            branchQRCode.setBackgroundColor(jSONObject.getString("backgroundColor"));
        }
        if (jSONObject.has("centerLogo")) {
            branchQRCode.setCenterLogo(jSONObject.getString("centerLogo"));
        }
        if (jSONObject.has(ViewHierarchyConstants.DIMENSION_WIDTH_KEY)) {
            branchQRCode.setWidth(Integer.valueOf(jSONObject.getInt(ViewHierarchyConstants.DIMENSION_WIDTH_KEY)));
        }
        if (jSONObject.has("margin")) {
            branchQRCode.setMargin(Integer.valueOf(jSONObject.getInt("margin")));
        }
        if (jSONObject.has("imageFormat") && (string = jSONObject.getString("imageFormat")) != null) {
            if (string.equals("JPEG")) {
                branchQRCode.setImageFormat(BranchQRCode.BranchImageFormat.JPEG);
            } else {
                branchQRCode.setImageFormat(BranchQRCode.BranchImageFormat.PNG);
            }
        }
        try {
            branchQRCode.getQRCodeAsData(this.activity, branchUniversalObject, createLinkProperties, new BranchQRCode.BranchQRCodeDataHandler() { // from class: io.branch.BranchSDK.1
                @Override // io.branch.referral.QRCode.BranchQRCode.BranchQRCodeDataHandler
                public void onSuccess(byte[] bArr) {
                    String encodeToString = Base64.encodeToString(bArr, 0);
                    Log.d(BranchSDK.LCAT, encodeToString);
                    callbackContext.success(encodeToString);
                }

                @Override // io.branch.referral.QRCode.BranchQRCode.BranchQRCodeDataHandler
                public void onFailure(Exception exc) {
                    Log.d(BranchSDK.LCAT, exc.getMessage());
                    callbackContext.error(exc.getMessage());
                }
            });
        } catch (IOException e) {
            e.printStackTrace();
            Log.d(LCAT, e.getMessage());
            callbackContext.error(e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void enableLogging(boolean z, CallbackContext callbackContext) {
        this.activity = this.cordova.getActivity();
        if (z) {
            Branch.enableLogging();
        } else {
            Branch.disableLogging();
        }
        callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.OK, z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void disableTracking(boolean z, CallbackContext callbackContext) {
        this.activity = this.cordova.getActivity();
        this.instance.disableTracking(z);
        callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.OK, z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIdentity(String str, CallbackContext callbackContext) {
        this.instance.setIdentity(str, new SetIdentityListener(callbackContext));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRequestMetadata(String str, String str2, CallbackContext callbackContext) {
        Branch.getInstance().setRequestMetadata(str, str2);
        callbackContext.success("Success");
    }

    public void sendBranchEvent(String str, CallbackContext callbackContext) throws JSONException {
        BranchEvent branchEvent;
        try {
            branchEvent = new BranchEvent(BRANCH_STANDARD_EVENT.valueOf(str));
        } catch (IllegalArgumentException unused) {
            branchEvent = new BranchEvent(str);
        }
        branchEvent.logEvent(this.activity);
    }

    public void sendBranchEvent(String str, JSONObject jSONObject, CallbackContext callbackContext) throws JSONException {
        BranchEvent branchEvent;
        try {
            branchEvent = new BranchEvent(BRANCH_STANDARD_EVENT.valueOf(str));
        } catch (IllegalArgumentException unused) {
            branchEvent = new BranchEvent(str);
        }
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            if (next.equals("revenue")) {
                branchEvent.setRevenue(Double.parseDouble(jSONObject.getString("revenue")));
            } else if (next.equals(FirebaseAnalytics.Param.CURRENCY)) {
                String string = jSONObject.getString(FirebaseAnalytics.Param.CURRENCY);
                CurrencyType value = CurrencyType.getValue(string);
                if (value != null) {
                    branchEvent.setCurrency(value);
                } else {
                    Log.d(LCAT, "Invalid currency " + string);
                }
            } else if (next.equals("transactionID")) {
                branchEvent.setTransactionID(jSONObject.getString("transactionID"));
            } else if (next.equals(FirebaseAnalytics.Param.COUPON)) {
                branchEvent.setCoupon(jSONObject.getString(FirebaseAnalytics.Param.COUPON));
            } else if (next.equals(FirebaseAnalytics.Param.SHIPPING)) {
                branchEvent.setShipping(Double.parseDouble(jSONObject.getString(FirebaseAnalytics.Param.SHIPPING)));
            } else if (next.equals(FirebaseAnalytics.Param.TAX)) {
                branchEvent.setTax(Double.parseDouble(jSONObject.getString(FirebaseAnalytics.Param.TAX)));
            } else if (next.equals(FirebaseAnalytics.Param.AFFILIATION)) {
                branchEvent.setAffiliation(jSONObject.getString(FirebaseAnalytics.Param.AFFILIATION));
            } else if (next.equals("description")) {
                branchEvent.setDescription(jSONObject.getString("description"));
            } else if (next.equals("searchQuery")) {
                branchEvent.setSearchQuery(jSONObject.getString("searchQuery"));
            } else if (next.equals("customerEventAlias")) {
                branchEvent.setCustomerEventAlias(jSONObject.getString("customerEventAlias"));
            } else if (next.equals("customData")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("customData");
                Iterator<String> keys2 = jSONObject2.keys();
                while (keys2.hasNext()) {
                    String next2 = keys2.next();
                    branchEvent.addCustomDataProperty(next2, jSONObject2.getString(next2));
                }
            } else if (next.equals("contentMetadata")) {
                JSONArray jSONArray = jSONObject.getJSONArray("contentMetadata");
                for (int i = 0; i < jSONArray.length(); i++) {
                    branchEvent.addContentItems(getContentItem(jSONArray.getJSONObject(i)));
                }
            }
        }
        branchEvent.logEvent(this.activity);
    }

    public void setDMAParamsForEEA(boolean z, boolean z2, boolean z3) {
        Branch.getInstance().setDMAParamsForEEA(z, z2, z3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setConsumerProtectionAttributionLevel(String str, CallbackContext callbackContext) {
        Defines.BranchAttributionLevel branchAttributionLevel;
        Branch branch = Branch.getInstance();
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case 2169487:
                if (str.equals("FULL")) {
                    c = 0;
                    break;
                }
                break;
            case 2402104:
                if (str.equals("NONE")) {
                    c = 1;
                    break;
                }
                break;
            case 1782520193:
                if (str.equals("MINIMAL")) {
                    c = 2;
                    break;
                }
                break;
            case 1801667486:
                if (str.equals("REDUCED")) {
                    c = 3;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                branchAttributionLevel = Defines.BranchAttributionLevel.FULL;
                break;
            case 1:
                branchAttributionLevel = Defines.BranchAttributionLevel.NONE;
                break;
            case 2:
                branchAttributionLevel = Defines.BranchAttributionLevel.MINIMAL;
                break;
            case 3:
                branchAttributionLevel = Defines.BranchAttributionLevel.REDUCED;
                break;
            default:
                Log.w(LCAT, "Invalid attribution level: " + str);
                callbackContext.error("Invalid attribution level: " + str);
                return;
        }
        branch.setConsumerProtectionAttributionLevel(branchAttributionLevel);
        callbackContext.success("Success");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0022. Please report as an issue. */
    private BranchUniversalObject getContentItem(JSONObject jSONObject) throws JSONException {
        BranchUniversalObject branchUniversalObject = new BranchUniversalObject();
        ContentMetadata contentMetadata = new ContentMetadata();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            next.hashCode();
            char c = 65535;
            switch (next.hashCode()) {
                case -1491817446:
                    if (next.equals("productName")) {
                        c = 0;
                        break;
                    }
                    break;
                case -1285004149:
                    if (next.equals(FirebaseAnalytics.Param.QUANTITY)) {
                        c = 1;
                        break;
                    }
                    break;
                case 113949:
                    if (next.equals("sku")) {
                        c = 2;
                        break;
                    }
                    break;
                case 106934601:
                    if (next.equals(FirebaseAnalytics.Param.PRICE)) {
                        c = 3;
                        break;
                    }
                    break;
                case 575402001:
                    if (next.equals(FirebaseAnalytics.Param.CURRENCY)) {
                        c = 4;
                        break;
                    }
                    break;
                case 987712472:
                    if (next.equals("productBrand")) {
                        c = 5;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    contentMetadata.setProductName(jSONObject.getString(next));
                    break;
                case 1:
                    contentMetadata.setQuantity(Double.valueOf(Double.parseDouble(jSONObject.getString(next))));
                    break;
                case 2:
                    contentMetadata.setSku(jSONObject.getString(next));
                    break;
                case 3:
                    contentMetadata.price = Double.valueOf(Double.parseDouble(jSONObject.getString(next)));
                    break;
                case 4:
                    CurrencyType value = CurrencyType.getValue(jSONObject.getString(next));
                    if (value == null) {
                        break;
                    } else {
                        contentMetadata.currencyType = value;
                        break;
                    }
                case 5:
                    contentMetadata.setProductBrand(jSONObject.getString(next));
                    break;
                default:
                    contentMetadata.addCustomMetadata(next, jSONObject.getString(next));
                    break;
            }
        }
        branchUniversalObject.setContentMetadata(contentMetadata);
        return branchUniversalObject;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes3.dex */
    public class BranchUniversalObjectWrapper {
        public BranchUniversalObject branchUniversalObj;
        public CallbackContext onShareLinkDialogDismissed = null;
        public CallbackContext onShareLinkDialogLaunched = null;
        public CallbackContext onLinkShareResponse = null;
        public CallbackContext onChannelSelected = null;

        public BranchUniversalObjectWrapper(BranchUniversalObject branchUniversalObject) {
            this.branchUniversalObj = branchUniversalObject;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes3.dex */
    public class BranchLATDListener implements ServerRequestGetLATD.BranchLastAttributedTouchDataListener {
        private CallbackContext _callbackContext;

        public BranchLATDListener(CallbackContext callbackContext) {
            this._callbackContext = callbackContext;
        }

        @Override // io.branch.referral.ServerRequestGetLATD.BranchLastAttributedTouchDataListener
        public void onDataFetched(JSONObject jSONObject, BranchError branchError) {
            if (branchError != null) {
                Log.d(BranchSDK.LCAT, "LATD unavailable");
                this._callbackContext.error("LATD unavailable");
            } else {
                Log.d(BranchSDK.LCAT, jSONObject.toString());
                this._callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.OK, jSONObject));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes3.dex */
    public class SessionListener implements Branch.BranchReferralInitListener {
        private CallbackContext _callbackContext;

        public SessionListener(CallbackContext callbackContext) {
            this._callbackContext = callbackContext;
        }

        @Override // io.branch.referral.Branch.BranchReferralInitListener
        public void onInitFinished(JSONObject jSONObject, BranchError branchError) {
            if (branchError == null && jSONObject != null) {
                CallbackContext callbackContext = this._callbackContext;
                if (callbackContext != null) {
                    callbackContext.success(jSONObject);
                    return;
                }
                return;
            }
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("error", branchError.getMessage());
            } catch (JSONException e) {
                e.printStackTrace();
            }
            CallbackContext callbackContext2 = this._callbackContext;
            if (callbackContext2 != null) {
                callbackContext2.error(jSONObject2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes3.dex */
    public class LogoutStatusListener implements Branch.LogoutStatusListener {
        private CallbackContext _callbackContext;

        public LogoutStatusListener(CallbackContext callbackContext) {
            this._callbackContext = callbackContext;
        }

        @Override // io.branch.referral.Branch.LogoutStatusListener
        public void onLogoutFinished(boolean z, BranchError branchError) {
            if (branchError == null) {
                BranchSDK.this.branchObjectWrappers = new ArrayList();
                this._callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.OK, z));
            } else {
                Log.d(BranchSDK.LCAT, "error on logout");
                this._callbackContext.error(branchError.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes3.dex */
    public class SetIdentityListener implements Branch.BranchReferralInitListener {
        private CallbackContext _callbackContext;

        public SetIdentityListener(CallbackContext callbackContext) {
            this._callbackContext = callbackContext;
        }

        @Override // io.branch.referral.Branch.BranchReferralInitListener
        public void onInitFinished(JSONObject jSONObject, BranchError branchError) {
            if (branchError == null) {
                this._callbackContext.success(jSONObject);
                return;
            }
            String message = branchError.getMessage();
            Log.d(BranchSDK.LCAT, message);
            this._callbackContext.error(message);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes3.dex */
    public class RegisterViewStatusListener implements BranchUniversalObject.RegisterViewStatusListener {
        private CallbackContext _callbackContext;

        public RegisterViewStatusListener(CallbackContext callbackContext) {
            this._callbackContext = callbackContext;
        }

        @Override // io.branch.indexing.BranchUniversalObject.RegisterViewStatusListener
        public void onRegisterViewFinished(boolean z, BranchError branchError) {
            if (branchError == null) {
                this._callbackContext.success("Success");
                return;
            }
            String message = branchError.getMessage();
            Log.d(BranchSDK.LCAT, message);
            this._callbackContext.error(message);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes3.dex */
    public class GenerateShortUrlListener implements Branch.BranchLinkCreateListener {
        private CallbackContext _callbackContext;

        public GenerateShortUrlListener(CallbackContext callbackContext) {
            this._callbackContext = callbackContext;
        }

        @Override // io.branch.referral.Branch.BranchLinkCreateListener
        public void onLinkCreate(String str, BranchError branchError) {
            JSONObject jSONObject = new JSONObject();
            if (branchError == null || str != null) {
                try {
                    jSONObject.put("url", str);
                    Log.d(BranchSDK.LCAT, jSONObject.toString());
                    this._callbackContext.success(jSONObject);
                    return;
                } catch (JSONException e) {
                    e.printStackTrace();
                    return;
                }
            }
            String message = branchError.getMessage();
            Log.d(BranchSDK.LCAT, message);
            try {
                jSONObject.put("error", message);
                Log.d(BranchSDK.LCAT, jSONObject.toString());
                this._callbackContext.error(jSONObject);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes3.dex */
    public class ShowShareSheetListener implements Branch.BranchLinkShareListener {
        private CallbackContext _onChannelSelected;
        private CallbackContext _onLinkShareResponse;
        private CallbackContext _onShareLinkDialogDismissed;
        private CallbackContext _onShareLinkDialogLaunched;

        public ShowShareSheetListener(CallbackContext callbackContext, CallbackContext callbackContext2, CallbackContext callbackContext3, CallbackContext callbackContext4) {
            this._onShareLinkDialogDismissed = callbackContext2;
            this._onShareLinkDialogLaunched = callbackContext;
            this._onLinkShareResponse = callbackContext3;
            this._onChannelSelected = callbackContext4;
        }

        @Override // io.branch.referral.Branch.BranchLinkShareListener
        public void onShareLinkDialogLaunched() {
            if (this._onShareLinkDialogLaunched == null) {
                return;
            }
            PluginResult pluginResult = new PluginResult(PluginResult.Status.OK);
            pluginResult.setKeepCallback(true);
            this._onShareLinkDialogLaunched.sendPluginResult(pluginResult);
        }

        @Override // io.branch.referral.Branch.BranchLinkShareListener
        public void onShareLinkDialogDismissed() {
            if (this._onShareLinkDialogDismissed == null) {
                return;
            }
            PluginResult pluginResult = new PluginResult(PluginResult.Status.OK);
            pluginResult.setKeepCallback(true);
            this._onShareLinkDialogDismissed.sendPluginResult(pluginResult);
        }

        @Override // io.branch.referral.Branch.BranchLinkShareListener
        public void onLinkShareResponse(String str, String str2, BranchError branchError) {
            if (this._onLinkShareResponse == null) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            if (branchError == null) {
                try {
                    jSONObject.put("sharedLink", str);
                    jSONObject.put("sharedChannel", str2);
                    Log.d(BranchSDK.LCAT, "sharedLink: " + str);
                    Log.d(BranchSDK.LCAT, "sharedChannel: " + str2);
                } catch (JSONException e) {
                    e.printStackTrace();
                    return;
                }
            } else {
                String message = branchError.getMessage();
                Log.d(BranchSDK.LCAT, message);
                try {
                    jSONObject.put("error", message);
                } catch (JSONException e2) {
                    e2.printStackTrace();
                    return;
                }
            }
            Log.d(BranchSDK.LCAT, jSONObject.toString());
            PluginResult pluginResult = new PluginResult(PluginResult.Status.OK, jSONObject);
            pluginResult.setKeepCallback(true);
            this._onLinkShareResponse.sendPluginResult(pluginResult);
        }

        @Override // io.branch.referral.Branch.BranchLinkShareListener
        public void onChannelSelected(String str) {
            if (this._onChannelSelected == null) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("channelName", str);
                Log.d(BranchSDK.LCAT, jSONObject.toString());
                PluginResult pluginResult = new PluginResult(PluginResult.Status.OK, jSONObject);
                pluginResult.setKeepCallback(true);
                this._onChannelSelected.sendPluginResult(pluginResult);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }

    /* loaded from: classes3.dex */
    protected class RunnableThread implements Runnable {
        private String action;
        private JSONArray args;
        private CallbackContext callbackContext;

        public RunnableThread(String str, JSONArray jSONArray, CallbackContext callbackContext) {
            this.callbackContext = callbackContext;
            this.action = str;
            this.args = jSONArray;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Log.d(BranchSDK.LCAT, "Runnable: " + this.action);
                if (this.action.equals("enableLogging")) {
                    BranchSDK.this.enableLogging(this.args.getBoolean(0), this.callbackContext);
                    return;
                }
                if (this.action.equals("disableTracking")) {
                    BranchSDK.this.disableTracking(this.args.getBoolean(0), this.callbackContext);
                    return;
                }
                if (this.action.equals("initSession")) {
                    BranchSDK.this.initSession(this.callbackContext);
                    return;
                }
                if (this.action.equals("setRequestMetadata")) {
                    BranchSDK.this.setRequestMetadata(this.args.getString(0), this.args.getString(1), this.callbackContext);
                    return;
                }
                if (this.action.equals("setIdentity")) {
                    BranchSDK.this.setIdentity(this.args.getString(0), this.callbackContext);
                    return;
                }
                if (this.action.equals("sendBranchEvent")) {
                    if (this.args.length() == 2) {
                        BranchSDK.this.sendBranchEvent(this.args.getString(0), this.args.getJSONObject(1), this.callbackContext);
                        return;
                    } else {
                        if (this.args.length() == 1) {
                            BranchSDK.this.sendBranchEvent(this.args.getString(0), this.callbackContext);
                            return;
                        }
                        return;
                    }
                }
                if (this.action.equals("getFirstReferringParams")) {
                    BranchSDK.this.getFirstReferringParams(this.callbackContext);
                    return;
                }
                if (this.action.equals("getLatestReferringParams")) {
                    BranchSDK.this.getLatestReferringParams(this.callbackContext);
                    return;
                }
                if (this.action.equals("logout")) {
                    BranchSDK.this.logout(this.callbackContext);
                    return;
                }
                if (this.action.equals("createBranchUniversalObject")) {
                    BranchSDK.this.createBranchUniversalObject(this.args.getJSONObject(0), this.callbackContext);
                    return;
                }
                if (this.action.equals("lastAttributedTouchData")) {
                    BranchSDK.this.lastAttributedTouchData(this.callbackContext);
                    return;
                }
                if (this.action.equals("generateShortUrl")) {
                    BranchSDK.this.generateShortUrl(this.args.getInt(0), this.args.getJSONObject(1), this.args.getJSONObject(2), this.callbackContext);
                    return;
                }
                if (this.action.equals("getBranchQRCode")) {
                    BranchSDK.this.getBranchQRCode(this.args.getJSONObject(0), this.args.getInt(1), this.args.getJSONObject(2), this.args.getJSONObject(3), this.callbackContext);
                    return;
                }
                if (this.action.equals("registerView")) {
                    BranchSDK.this.registerView(this.args.getInt(0), this.callbackContext);
                    return;
                }
                if (this.action.equals("showShareSheet")) {
                    Object opt = this.args.opt(3);
                    JSONObject jSONObject = new JSONObject();
                    if (opt != null && (opt instanceof JSONObject)) {
                        jSONObject = (JSONObject) opt;
                    } else {
                        jSONObject.put("shareText", this.args.getString(3) != null ? this.args.getString(3) : "This stuff is awesome: ");
                        jSONObject.put("shareTitle", "Check this out!");
                        jSONObject.put("copyToClipboard", "Copy");
                        jSONObject.put("clipboardSuccess", "Added to clipboard");
                        jSONObject.put("more", "Show More");
                        jSONObject.put("shareWith", "Share With");
                    }
                    BranchSDK.this.showShareSheet(this.args.getInt(0), this.args.getJSONObject(1), this.args.getJSONObject(2), jSONObject);
                    return;
                }
                if (this.action.equals("setDMAParamsForEEA")) {
                    BranchSDK.this.setDMAParamsForEEA(this.args.getBoolean(0), this.args.getBoolean(1), this.args.getBoolean(2));
                } else if (this.action.equals("setConsumerProtectionAttributionLevel")) {
                    BranchSDK.this.setConsumerProtectionAttributionLevel(this.args.getString(0), this.callbackContext);
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }
}
