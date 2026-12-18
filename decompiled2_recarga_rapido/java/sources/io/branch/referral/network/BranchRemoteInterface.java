package io.branch.referral.network;

import android.text.TextUtils;
import io.branch.referral.Branch;
import io.branch.referral.BranchError;
import io.branch.referral.BranchLogger;
import io.branch.referral.Defines;
import io.branch.referral.PrefHelper;
import io.branch.referral.ServerResponse;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class BranchRemoteInterface {
    public static final String RETRY_NUMBER = "retryNumber";

    public abstract BranchResponse doRestfulGet(String str) throws BranchRemoteException;

    public abstract BranchResponse doRestfulPost(String str, JSONObject jSONObject) throws BranchRemoteException;

    public final ServerResponse make_restful_get(String str, JSONObject jSONObject, String str2, String str3) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if (addCommonParams(jSONObject, str3)) {
            String str4 = str + convertJSONtoString(jSONObject);
            long currentTimeMillis = System.currentTimeMillis();
            BranchLogger.v("getting " + str4);
            try {
                try {
                    BranchResponse doRestfulGet = doRestfulGet(str4);
                    ServerResponse processEntityForJSON = processEntityForJSON(doRestfulGet, str2, doRestfulGet.requestId);
                    if (Branch.getInstance() != null) {
                        int currentTimeMillis2 = (int) (System.currentTimeMillis() - currentTimeMillis);
                        Branch.getInstance().requestQueue_.addExtraInstrumentationData(str2 + "-" + Defines.Jsonkey.Branch_Round_Trip_Time.getKey(), String.valueOf(currentTimeMillis2));
                    }
                    return processEntityForJSON;
                } catch (BranchRemoteException e) {
                    ServerResponse serverResponse = new ServerResponse(str2, e.branchErrorCode, "", e.branchErrorMessage);
                    if (Branch.getInstance() != null) {
                        int currentTimeMillis3 = (int) (System.currentTimeMillis() - currentTimeMillis);
                        Branch.getInstance().requestQueue_.addExtraInstrumentationData(str2 + "-" + Defines.Jsonkey.Branch_Round_Trip_Time.getKey(), String.valueOf(currentTimeMillis3));
                    }
                    return serverResponse;
                }
            } catch (Throwable th) {
                if (Branch.getInstance() != null) {
                    int currentTimeMillis4 = (int) (System.currentTimeMillis() - currentTimeMillis);
                    Branch.getInstance().requestQueue_.addExtraInstrumentationData(str2 + "-" + Defines.Jsonkey.Branch_Round_Trip_Time.getKey(), String.valueOf(currentTimeMillis4));
                }
                throw th;
            }
        }
        return new ServerResponse(str2, BranchError.ERR_BRANCH_KEY_INVALID, "", "Invalid key");
    }

    public final ServerResponse make_restful_post(JSONObject jSONObject, String str, String str2, String str3) {
        long currentTimeMillis = System.currentTimeMillis();
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if (!addCommonParams(jSONObject, str3)) {
            return new ServerResponse(str2, BranchError.ERR_BRANCH_KEY_INVALID, "", "Failed to set common parameters, body: " + jSONObject + " key: " + str3);
        }
        BranchLogger.v("posting to " + str);
        BranchLogger.v("Post value = " + jSONObject.toString());
        try {
            try {
                BranchResponse doRestfulPost = doRestfulPost(str, jSONObject);
                ServerResponse processEntityForJSON = processEntityForJSON(doRestfulPost, str2, doRestfulPost.requestId);
                if (Branch.getInstance() != null) {
                    int currentTimeMillis2 = (int) (System.currentTimeMillis() - currentTimeMillis);
                    Branch.getInstance().requestQueue_.addExtraInstrumentationData(str2 + "-" + Defines.Jsonkey.Branch_Round_Trip_Time.getKey(), String.valueOf(currentTimeMillis2));
                }
                return processEntityForJSON;
            } catch (BranchRemoteException e) {
                ServerResponse serverResponse = new ServerResponse(str2, e.branchErrorCode, "", "Failed network request. " + e.branchErrorMessage);
                if (Branch.getInstance() != null) {
                    int currentTimeMillis3 = (int) (System.currentTimeMillis() - currentTimeMillis);
                    Branch.getInstance().requestQueue_.addExtraInstrumentationData(str2 + "-" + Defines.Jsonkey.Branch_Round_Trip_Time.getKey(), String.valueOf(currentTimeMillis3));
                }
                return serverResponse;
            }
        } catch (Throwable th) {
            if (Branch.getInstance() != null) {
                int currentTimeMillis4 = (int) (System.currentTimeMillis() - currentTimeMillis);
                Branch.getInstance().requestQueue_.addExtraInstrumentationData(str2 + "-" + Defines.Jsonkey.Branch_Round_Trip_Time.getKey(), String.valueOf(currentTimeMillis4));
            }
            throw th;
        }
    }

    private ServerResponse processEntityForJSON(BranchResponse branchResponse, String str, String str2) {
        String str3 = branchResponse.responseData;
        int i = branchResponse.responseCode;
        ServerResponse serverResponse = new ServerResponse(str, i, str2, "");
        if (TextUtils.isEmpty(str2)) {
            BranchLogger.v(String.format("returned %s", str3));
        } else {
            BranchLogger.v(String.format(Locale.getDefault(), "Server returned: [%s] Status: [%d]; Data: %s", str2, Integer.valueOf(i), str3));
        }
        if (str3 != null) {
            try {
                try {
                    serverResponse.setPost(new JSONObject(str3));
                } catch (JSONException e) {
                    if (str.contains(Defines.Jsonkey.QRCodeTag.getKey())) {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put(Defines.Jsonkey.QRCodeResponseString.getKey(), str3);
                            serverResponse.setPost(jSONObject);
                        } catch (JSONException e2) {
                            BranchLogger.w("Caught JSONException " + e2.getMessage());
                        }
                    } else {
                        BranchLogger.w("Caught JSONException " + e.getMessage());
                    }
                }
            } catch (JSONException unused) {
                serverResponse.setPost(new JSONArray(str3));
            }
        }
        return serverResponse;
    }

    private boolean addCommonParams(JSONObject jSONObject, String str) {
        BranchLogger.v("addCommonParams post: " + jSONObject + " key: " + str);
        try {
            if (!jSONObject.has(Defines.Jsonkey.UserData.getKey())) {
                jSONObject.put(Defines.Jsonkey.SDK.getKey(), "android" + Branch.getSdkVersionNumber());
            }
            if (str.equals(PrefHelper.NO_STRING_VALUE)) {
                return false;
            }
            jSONObject.put(Defines.Jsonkey.BranchKey.getKey(), str);
            return true;
        } catch (JSONException e) {
            BranchLogger.w("Caught JSONException " + e.getMessage());
            return false;
        }
    }

    private String convertJSONtoString(JSONObject jSONObject) {
        JSONArray names;
        StringBuilder sb = new StringBuilder();
        if (jSONObject != null && (names = jSONObject.names()) != null) {
            int length = names.length();
            boolean z = true;
            for (int i = 0; i < length; i++) {
                try {
                    String string = names.getString(i);
                    if (z) {
                        sb.append("?");
                        z = false;
                    } else {
                        sb.append("&");
                    }
                    String string2 = jSONObject.getString(string);
                    sb.append(string);
                    sb.append("=");
                    sb.append(string2);
                } catch (JSONException e) {
                    BranchLogger.w("Caught JSONException " + e.getMessage());
                    return null;
                }
            }
        }
        return sb.toString();
    }

    /* loaded from: classes3.dex */
    public static class BranchResponse {
        String requestId;
        private final int responseCode;
        private final String responseData;

        public BranchResponse(String str, int i) {
            this.responseData = str;
            this.responseCode = i;
        }
    }

    /* loaded from: classes3.dex */
    public static class BranchRemoteException extends Exception {
        private int branchErrorCode;
        private String branchErrorMessage;

        public BranchRemoteException(int i) {
            this.branchErrorCode = i;
        }

        public BranchRemoteException(int i, String str) {
            this.branchErrorCode = i;
            this.branchErrorMessage = str;
        }
    }
}
