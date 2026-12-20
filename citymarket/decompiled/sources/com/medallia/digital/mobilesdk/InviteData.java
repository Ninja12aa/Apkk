package com.medallia.digital.mobilesdk;

import java.io.Serializable;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class InviteData implements Serializable {
    private static final int HASH_CODE_MULT = 31;
    private BannerData bannerData;
    private a1 customInterceptData;
    private String declineButtonText;
    private String doSkipInvitation;
    private String invitationHeadline;
    private String invitationText;
    private String laterButtonText;
    private s3 localNotificationData;
    private String mobileInvitationType;
    private String provideButtonText;

    public enum a {
        ALERT,
        BANNER,
        CUSTOM,
        PUSH_NOTIFICATION,
        LOCAL_NOTIFICATION;

        static a a(String str) {
            if (str != null) {
                a aVar = BANNER;
                if (str.equals(aVar.toString())) {
                    return aVar;
                }
                a aVar2 = PUSH_NOTIFICATION;
                if (str.equals(aVar2.toString())) {
                    return aVar2;
                }
                a aVar3 = CUSTOM;
                if (str.equals(aVar3.toString())) {
                    return aVar3;
                }
                a aVar4 = LOCAL_NOTIFICATION;
                if (str.equals(aVar4.toString())) {
                    return aVar4;
                }
            }
            return ALERT;
        }
    }

    public InviteData() {
    }

    protected InviteData(String str, String str2, String str3, String str4, String str5, String str6, String str7, BannerData bannerData, a1 a1Var) {
        this.invitationHeadline = str;
        this.invitationText = str2;
        this.provideButtonText = str3;
        this.laterButtonText = str4;
        this.declineButtonText = str5;
        this.doSkipInvitation = str6;
        this.mobileInvitationType = str7;
        this.bannerData = bannerData;
        this.customInterceptData = a1Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        InviteData inviteData = (InviteData) obj;
        String str = this.invitationHeadline;
        if (str == null ? inviteData.invitationHeadline != null : !str.equals(inviteData.invitationHeadline)) {
            return false;
        }
        String str2 = this.invitationText;
        if (str2 == null ? inviteData.invitationText != null : !str2.equals(inviteData.invitationText)) {
            return false;
        }
        String str3 = this.provideButtonText;
        if (str3 == null ? inviteData.provideButtonText != null : !str3.equals(inviteData.provideButtonText)) {
            return false;
        }
        String str4 = this.laterButtonText;
        if (str4 == null ? inviteData.laterButtonText != null : !str4.equals(inviteData.laterButtonText)) {
            return false;
        }
        String str5 = this.declineButtonText;
        if (str5 == null ? inviteData.declineButtonText != null : !str5.equals(inviteData.declineButtonText)) {
            return false;
        }
        String str6 = this.doSkipInvitation;
        if (str6 == null ? inviteData.doSkipInvitation != null : !str6.equals(inviteData.doSkipInvitation)) {
            return false;
        }
        String str7 = this.mobileInvitationType;
        if (str7 == null ? inviteData.mobileInvitationType != null : !str7.equals(inviteData.mobileInvitationType)) {
            return false;
        }
        a1 a1Var = this.customInterceptData;
        if (a1Var == null ? inviteData.customInterceptData != null : !a1Var.equals(inviteData.customInterceptData)) {
            return false;
        }
        s3 s3Var = this.localNotificationData;
        if (s3Var == null ? inviteData.localNotificationData != null : !s3Var.equals(inviteData.localNotificationData)) {
            return false;
        }
        BannerData bannerData = this.bannerData;
        BannerData bannerData2 = inviteData.bannerData;
        return bannerData != null ? bannerData.equals(bannerData2) : bannerData2 == null;
    }

    public BannerData getBannerData() {
        return this.bannerData;
    }

    protected a1 getCustomInterceptData() {
        return this.customInterceptData;
    }

    protected String getDeclineButtonText() {
        return this.declineButtonText;
    }

    protected String getDoSkipInvitation() {
        return this.doSkipInvitation;
    }

    protected String getInvitationHeadline() {
        return this.invitationHeadline;
    }

    protected String getInvitationText() {
        return this.invitationText;
    }

    protected String getLaterButtonText() {
        return this.laterButtonText;
    }

    protected s3 getLocalNotificationData() {
        return this.localNotificationData;
    }

    protected String getProvideButtonText() {
        return this.provideButtonText;
    }

    public a getType() {
        return a.a(this.mobileInvitationType);
    }

    public int hashCode() {
        String str = this.invitationHeadline;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.invitationText;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.provideButtonText;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.laterButtonText;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.declineButtonText;
        int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.doSkipInvitation;
        int hashCode6 = (hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.mobileInvitationType;
        int hashCode7 = (hashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
        BannerData bannerData = this.bannerData;
        int hashCode8 = (hashCode7 + (bannerData != null ? bannerData.hashCode() : 0)) * 31;
        a1 a1Var = this.customInterceptData;
        int hashCode9 = (hashCode8 + (a1Var != null ? a1Var.hashCode() : 0)) * 31;
        s3 s3Var = this.localNotificationData;
        return hashCode9 + (s3Var != null ? s3Var.hashCode() : 0);
    }

    protected void setLocalNotificationData(s3 s3Var) {
        this.localNotificationData = s3Var;
    }

    protected String toJsonString() {
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("{\"invitationHeadline\":");
            sb2.append(j3.d(this.invitationHeadline));
            sb2.append(",\"invitationText\":");
            sb2.append(j3.d(this.invitationText));
            sb2.append(",\"provideButtonText\":");
            sb2.append(j3.c(this.provideButtonText));
            sb2.append(",\"laterButtonText\":");
            sb2.append(j3.c(this.laterButtonText));
            sb2.append(",\"declineButtonText\":");
            sb2.append(j3.c(this.declineButtonText));
            sb2.append(",\"doSkipInvitation\":");
            sb2.append(j3.c(this.doSkipInvitation));
            sb2.append(",\"mobileInvitationType\":");
            sb2.append(j3.c(this.mobileInvitationType));
            sb2.append(",\"customBanner\":");
            BannerData bannerData = this.bannerData;
            String str = null;
            sb2.append(bannerData == null ? null : bannerData.toJsonString());
            sb2.append(",\"customIntercept\":");
            a1 a1Var = this.customInterceptData;
            sb2.append(a1Var == null ? null : a1Var.f());
            sb2.append(",\"customLocalNotification\":");
            s3 s3Var = this.localNotificationData;
            if (s3Var != null) {
                str = s3Var.toJsonString();
            }
            sb2.append(str);
            sb2.append("}");
            return sb2.toString();
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return "";
        }
    }

    public InviteData(JSONObject jSONObject) {
        try {
            if (jSONObject.has("invitationHeadline") && !jSONObject.isNull("invitationHeadline")) {
                this.invitationHeadline = jSONObject.getString("invitationHeadline");
            }
            if (jSONObject.has("invitationText") && !jSONObject.isNull("invitationText")) {
                this.invitationText = jSONObject.getString("invitationText");
            }
            if (jSONObject.has("provideButtonText") && !jSONObject.isNull("provideButtonText")) {
                this.provideButtonText = jSONObject.getString("provideButtonText");
            }
            if (jSONObject.has("laterButtonText") && !jSONObject.isNull("laterButtonText")) {
                this.laterButtonText = jSONObject.getString("laterButtonText");
            }
            if (jSONObject.has("declineButtonText") && !jSONObject.isNull("declineButtonText")) {
                this.declineButtonText = jSONObject.getString("declineButtonText");
            }
            if (jSONObject.has("doSkipInvitation") && !jSONObject.isNull("doSkipInvitation")) {
                this.doSkipInvitation = jSONObject.getString("doSkipInvitation");
            }
            if (jSONObject.has("mobileInvitationType") && !jSONObject.isNull("mobileInvitationType")) {
                this.mobileInvitationType = jSONObject.getString("mobileInvitationType");
            }
            if (jSONObject.has("customBanner") && !jSONObject.isNull("customBanner")) {
                this.bannerData = new BannerData(jSONObject.getJSONObject("customBanner"));
            }
            if (jSONObject.has("customIntercept") && !jSONObject.isNull("customIntercept")) {
                this.customInterceptData = new a1(jSONObject.getJSONObject("customIntercept"));
            }
            if (!jSONObject.has("customLocalNotification") || jSONObject.isNull("customLocalNotification")) {
                return;
            }
            this.localNotificationData = new s3(jSONObject.getJSONObject("customLocalNotification"));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }
}
