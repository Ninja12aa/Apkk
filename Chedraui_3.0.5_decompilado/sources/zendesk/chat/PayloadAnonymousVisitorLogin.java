package zendesk.chat;

import com.google.android.gms.common.internal.ImagesContract;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes3.dex */
final class PayloadAnonymousVisitorLogin implements LoginDetails {

    @SerializedName("accountKey")
    private final String accountKey;

    @SerializedName("app_id")
    private final String appId;

    @SerializedName("mID")
    private final String machineId;

    @SerializedName("ref")
    private final String ref;

    @SerializedName("source_ver")
    private final String sourceVersion;

    @SerializedName("title")
    private final String title;

    @SerializedName(ImagesContract.URL)
    private final String url;

    @SerializedName("ua")
    private final String userAgent;

    @SerializedName("__type")
    private final String type = "register";

    @SerializedName("dt")
    private final String dt = "mobile";

    @SerializedName("cookie_law")
    private final boolean cookieLaw = false;

    @SerializedName("source")
    private final String source = "android_sdk";

    String getDt() {
        return "mobile";
    }

    String getType() {
        return "register";
    }

    boolean isCookieLaw() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PayloadAnonymousVisitorLogin(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.accountKey = str;
        this.appId = str2;
        this.machineId = str3;
        this.userAgent = str4;
        this.sourceVersion = str5;
        this.ref = str6;
        this.title = str7;
        this.url = str8;
    }

    String getAccountKey() {
        return this.accountKey;
    }

    String getAppId() {
        return this.appId;
    }

    String getMachineId() {
        return this.machineId;
    }

    String getUserAgent() {
        return this.userAgent;
    }

    String getSource() {
        return this.source;
    }

    String getSourceVersion() {
        return this.sourceVersion;
    }

    String getRef() {
        return this.ref;
    }

    String getTitle() {
        return this.title;
    }

    String getUrl() {
        return this.url;
    }

    public String toString() {
        return "VisitorLoginDetail{type='register', accountKey='" + this.accountKey + "', app_id='" + this.appId + "', machineId='" + this.machineId + "', userAgent='" + this.userAgent + "', dt='mobile', cookieLaw=false', source=" + this.source + "', sourceVersion=" + this.sourceVersion + ", ref=" + this.ref + ", title=" + this.title + ", url=" + this.url + '}';
    }
}
