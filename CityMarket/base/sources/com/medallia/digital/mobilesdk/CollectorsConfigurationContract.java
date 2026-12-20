package com.medallia.digital.mobilesdk;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
class CollectorsConfigurationContract extends D {
    private CollectorContract accountIdCollector;
    private CollectorContract appIdCollector;
    private CollectorContract appNameCollector;
    private CollectorContract appRatingLastAcceptedTimestampCollector;
    private CollectorContract appRatingLastDeclineTimestampCollector;
    private CollectorContract appRatingLastTriggerTimestampCollector;
    private CollectorContract appVersionCollector;
    private CollectorContract csatCollector;
    private CollectorContract customParametersCollector;
    private CollectorContract deviceFreeMemoryCollector;
    private CollectorContract deviceIdCollector;
    private CollectorContract deviceModelCollector;
    private CollectorContract deviceResolutionCollector;
    private CollectorContract deviceUsedMemoryCollector;
    private CollectorContract deviceVendorCollector;
    private CollectorContract interceptDisabledCollector;
    private CollectorContract interceptEnabledCollector;
    private CollectorContract invitationDisplayedCollector;
    private CollectorContract ipCollector;
    private CollectorContract isOCQRulesValidCollector;
    private CollectorContract isOCQUserSetCollector;
    private CollectorContract isSessionSampledEventsCollector;
    private CollectorContract languageCollector;
    private CollectorContract lastDeclineTimestampCollector;
    private CollectorContract lastSubmitTimestampCollector;
    private CollectorContract localNotificationsEnabledCollector;
    private CollectorContract networkCarrierCollector;
    private CollectorContract networkProviderCollector;
    private CollectorContract networkSpeedCollector;
    private CollectorContract networkTypeCollector;
    private CollectorContract npsCollector;
    private CollectorContract orientationCollector;
    private CollectorContract osNameCollector;
    private CollectorContract osVersionCollector;
    private CollectorContract promptDisplayedCollector;
    private CollectorContract propertyIdCollector;
    private CollectorContract sdkFrameworkCollector;
    private CollectorContract sdkVersionCollector;
    private CollectorContract sessionCalculatedPercentageCollector;
    private CollectorContract sessionIdCollector;
    private CollectorContract sessionNumberCollector;
    private CollectorContract sessionPercentageSampledEventsCollector;
    private CollectorContract timeInBackgroundCollector;
    private CollectorContract timeInCurrentForegroundCollector;
    private CollectorContract timeInForegroundCollector;
    private CollectorContract timezoneCollector;
    private CollectorContract userEmailCollector;
    private CollectorContract userIdCollector;
    private CollectorContract userNameCollector;

    public CollectorsConfigurationContract() {
        this.deviceModelCollector = U.a.f24355b;
        this.deviceVendorCollector = U.a.f24358e;
        this.deviceResolutionCollector = U.a.f24356c;
        this.deviceUsedMemoryCollector = U.a.f24357d;
        this.deviceFreeMemoryCollector = U.a.f24354a;
        this.osNameCollector = U.a.f24359f;
        this.osVersionCollector = U.a.f24360g;
        this.networkProviderCollector = U.a.f24361h;
        this.networkCarrierCollector = U.a.f24362i;
        this.languageCollector = U.a.f24363j;
        this.timezoneCollector = U.a.f24364k;
        this.ipCollector = U.a.f24365l;
        this.networkSpeedCollector = U.a.f24366m;
        this.deviceIdCollector = U.a.f24367n;
        this.appNameCollector = U.a.f24368o;
        this.appIdCollector = U.a.f24369p;
        this.appVersionCollector = U.a.f24370q;
        this.sdkVersionCollector = U.a.f24371r;
        this.sessionCalculatedPercentageCollector = U.a.f24372s;
        this.sessionNumberCollector = U.a.f24373t;
        this.networkTypeCollector = U.a.f24375v;
        this.orientationCollector = U.a.f24378y;
        this.lastDeclineTimestampCollector = U.a.f24379z;
        this.lastSubmitTimestampCollector = U.a.f24331A;
        this.invitationDisplayedCollector = U.a.f24336F;
        this.npsCollector = U.a.f24341K;
        this.csatCollector = U.a.f24342L;
        this.appRatingLastDeclineTimestampCollector = U.a.f24343M;
        this.promptDisplayedCollector = U.a.f24344N;
        this.appRatingLastAcceptedTimestampCollector = U.a.f24345O;
        this.appRatingLastTriggerTimestampCollector = U.a.f24347Q;
        this.localNotificationsEnabledCollector = U.a.f24348R;
        this.timeInBackgroundCollector = U.a.f24337G;
        this.timeInForegroundCollector = U.a.f24338H;
        this.timeInCurrentForegroundCollector = U.a.f24349S;
        this.isOCQUserSetCollector = U.a.f24350T;
        this.isOCQRulesValidCollector = U.a.f24351U;
        this.isSessionSampledEventsCollector = U.a.f24352V;
        this.sessionPercentageSampledEventsCollector = U.a.f24353W;
        this.sdkFrameworkCollector = U.a.f24346P;
        this.userIdCollector = U.a.f24332B;
        this.userEmailCollector = U.a.f24333C;
        this.userNameCollector = U.a.f24334D;
        this.customParametersCollector = U.a.f24335E;
        this.interceptEnabledCollector = U.a.f24339I;
        this.interceptDisabledCollector = U.a.f24340J;
    }

    public CollectorsConfigurationContract(JSONObject jSONObject) {
        try {
            if (jSONObject.has("deviceModelCollector") && !jSONObject.isNull("deviceModelCollector")) {
                this.deviceModelCollector = new CollectorContract(jSONObject.getJSONObject("deviceModelCollector"));
            }
            if (jSONObject.has("deviceVendorCollector") && !jSONObject.isNull("deviceVendorCollector")) {
                this.deviceVendorCollector = new CollectorContract(jSONObject.getJSONObject("deviceVendorCollector"));
            }
            if (jSONObject.has("deviceResolutionCollector") && !jSONObject.isNull("deviceResolutionCollector")) {
                this.deviceResolutionCollector = new CollectorContract(jSONObject.getJSONObject("deviceResolutionCollector"));
            }
            if (jSONObject.has("deviceUsedMemoryCollector") && !jSONObject.isNull("deviceUsedMemoryCollector")) {
                this.deviceUsedMemoryCollector = new CollectorContract(jSONObject.getJSONObject("deviceUsedMemoryCollector"));
            }
            if (jSONObject.has("deviceFreeMemoryCollector") && !jSONObject.isNull("deviceFreeMemoryCollector")) {
                this.deviceFreeMemoryCollector = new CollectorContract(jSONObject.getJSONObject("deviceFreeMemoryCollector"));
            }
            if (jSONObject.has("osNameCollector") && !jSONObject.isNull("osNameCollector")) {
                this.osNameCollector = new CollectorContract(jSONObject.getJSONObject("osNameCollector"));
            }
            if (jSONObject.has("osVersionCollector") && !jSONObject.isNull("osVersionCollector")) {
                this.osVersionCollector = new CollectorContract(jSONObject.getJSONObject("osVersionCollector"));
            }
            if (jSONObject.has("networkProviderCollector") && !jSONObject.isNull("networkProviderCollector")) {
                this.networkProviderCollector = new CollectorContract(jSONObject.getJSONObject("networkProviderCollector"));
            }
            if (jSONObject.has("networkCarrierCollector") && !jSONObject.isNull("networkCarrierCollector")) {
                this.networkCarrierCollector = new CollectorContract(jSONObject.getJSONObject("networkCarrierCollector"));
            }
            if (jSONObject.has("languageCollector") && !jSONObject.isNull("languageCollector")) {
                this.languageCollector = new CollectorContract(jSONObject.getJSONObject("languageCollector"));
            }
            if (jSONObject.has("timezoneCollector") && !jSONObject.isNull("timezoneCollector")) {
                this.timezoneCollector = new CollectorContract(jSONObject.getJSONObject("timezoneCollector"));
            }
            if (jSONObject.has("ipCollector") && !jSONObject.isNull("ipCollector")) {
                this.ipCollector = new CollectorContract(jSONObject.getJSONObject("ipCollector"));
            }
            if (jSONObject.has("networkSpeedCollector") && !jSONObject.isNull("networkSpeedCollector")) {
                this.networkSpeedCollector = new CollectorContract(jSONObject.getJSONObject("networkSpeedCollector"));
            }
            if (jSONObject.has("deviceIdCollector") && !jSONObject.isNull("deviceIdCollector")) {
                this.deviceIdCollector = new CollectorContract(jSONObject.getJSONObject("deviceIdCollector"));
            }
            if (jSONObject.has("appNameCollector") && !jSONObject.isNull("appNameCollector")) {
                this.appNameCollector = new CollectorContract(jSONObject.getJSONObject("appNameCollector"));
            }
            if (jSONObject.has("appIdCollector") && !jSONObject.isNull("appIdCollector")) {
                this.appIdCollector = new CollectorContract(jSONObject.getJSONObject("appIdCollector"));
            }
            if (jSONObject.has("appVersionCollector") && !jSONObject.isNull("appVersionCollector")) {
                this.appVersionCollector = new CollectorContract(jSONObject.getJSONObject("appVersionCollector"));
            }
            if (jSONObject.has("sdkVersionCollector") && !jSONObject.isNull("sdkVersionCollector")) {
                this.sdkVersionCollector = new CollectorContract(jSONObject.getJSONObject("sdkVersionCollector"));
            }
            if (jSONObject.has("sessionNumberCollector") && !jSONObject.isNull("sessionNumberCollector")) {
                this.sessionNumberCollector = new CollectorContract(jSONObject.getJSONObject("sessionNumberCollector"));
            }
            if (jSONObject.has("sessionIdCollector") && !jSONObject.isNull("sessionIdCollector")) {
                this.sessionIdCollector = new CollectorContract(jSONObject.getJSONObject("sessionIdCollector"));
            }
            if (jSONObject.has("sessionCalculatedPercentageCollector") && !jSONObject.isNull("sessionCalculatedPercentageCollector")) {
                this.sessionCalculatedPercentageCollector = new CollectorContract(jSONObject.getJSONObject("sessionCalculatedPercentageCollector"));
            }
            if (jSONObject.has("networkTypeCollector") && !jSONObject.isNull("networkTypeCollector")) {
                this.networkTypeCollector = new CollectorContract(jSONObject.getJSONObject("networkTypeCollector"));
            }
            if (jSONObject.has("orientationCollector") && !jSONObject.isNull("orientationCollector")) {
                this.orientationCollector = new CollectorContract(jSONObject.getJSONObject("orientationCollector"));
            }
            if (jSONObject.has("lastDeclineTimestampCollector") && !jSONObject.isNull("lastDeclineTimestampCollector")) {
                this.lastDeclineTimestampCollector = new CollectorContract(jSONObject.getJSONObject("lastDeclineTimestampCollector"));
            }
            if (jSONObject.has("lastSubmitTimestampCollector") && !jSONObject.isNull("lastSubmitTimestampCollector")) {
                this.lastSubmitTimestampCollector = new CollectorContract(jSONObject.getJSONObject("lastSubmitTimestampCollector"));
            }
            if (jSONObject.has("invitationDisplayedCollector") && !jSONObject.isNull("invitationDisplayedCollector")) {
                this.invitationDisplayedCollector = new CollectorContract(jSONObject.getJSONObject("invitationDisplayedCollector"));
            }
            if (jSONObject.has("propertyIdCollector") && !jSONObject.isNull("propertyIdCollector")) {
                this.propertyIdCollector = new CollectorContract(jSONObject.getJSONObject("propertyIdCollector"));
            }
            if (jSONObject.has("accountIdCollector") && !jSONObject.isNull("accountIdCollector")) {
                this.accountIdCollector = new CollectorContract(jSONObject.getJSONObject("accountIdCollector"));
            }
            if (jSONObject.has("npsCollector") && !jSONObject.isNull("npsCollector")) {
                this.npsCollector = new CollectorContract(jSONObject.getJSONObject("npsCollector"));
            }
            if (jSONObject.has("csatCollector") && !jSONObject.isNull("csatCollector")) {
                this.csatCollector = new CollectorContract(jSONObject.getJSONObject("csatCollector"));
            }
            if (jSONObject.has("appRatingLastDeclineTimestampCollector") && !jSONObject.isNull("appRatingLastDeclineTimestampCollector")) {
                this.appRatingLastDeclineTimestampCollector = new CollectorContract(jSONObject.getJSONObject("appRatingLastDeclineTimestampCollector"));
            }
            if (jSONObject.has("promptDisplayedCollector") && !jSONObject.isNull("promptDisplayedCollector")) {
                this.promptDisplayedCollector = new CollectorContract(jSONObject.getJSONObject("promptDisplayedCollector"));
            }
            if (jSONObject.has("appRatingLastAcceptedTimestampCollector") && !jSONObject.isNull("appRatingLastAcceptedTimestampCollector")) {
                this.appRatingLastAcceptedTimestampCollector = new CollectorContract(jSONObject.getJSONObject("appRatingLastAcceptedTimestampCollector"));
            }
            if (jSONObject.has("appRatingLastTriggerTimestampCollector") && !jSONObject.isNull("appRatingLastTriggerTimestampCollector")) {
                this.appRatingLastTriggerTimestampCollector = new CollectorContract(jSONObject.getJSONObject("appRatingLastTriggerTimestampCollector"));
            }
            if (jSONObject.has("localNotificationsEnabledCollector") && !jSONObject.isNull("localNotificationsEnabledCollector")) {
                this.localNotificationsEnabledCollector = new CollectorContract(jSONObject.getJSONObject("localNotificationsEnabledCollector"));
            }
            if (jSONObject.has("timeInBackgroundCollector") && !jSONObject.isNull("timeInBackgroundCollector")) {
                this.timeInBackgroundCollector = new CollectorContract(jSONObject.getJSONObject("timeInBackgroundCollector"));
            }
            if (jSONObject.has("timeInForegroundCollector") && !jSONObject.isNull("timeInForegroundCollector")) {
                this.timeInForegroundCollector = new CollectorContract(jSONObject.getJSONObject("timeInForegroundCollector"));
            }
            if (jSONObject.has("timeInCurrentForegroundCollector") && !jSONObject.isNull("timeInCurrentForegroundCollector")) {
                this.timeInCurrentForegroundCollector = new CollectorContract(jSONObject.getJSONObject("timeInCurrentForegroundCollector"));
            }
            if (jSONObject.has("isOCQUserSetCollector") && !jSONObject.isNull("isOCQUserSetCollector")) {
                this.isOCQUserSetCollector = new CollectorContract(jSONObject.getJSONObject("isOCQUserSetCollector"));
            }
            if (jSONObject.has("isOCQRulesValidCollector") && !jSONObject.isNull("isOCQRulesValidCollector")) {
                this.isOCQRulesValidCollector = new CollectorContract(jSONObject.getJSONObject("isOCQRulesValidCollector"));
            }
            if (jSONObject.has("isSessionSampledEventsCollector") && !jSONObject.isNull("isSessionSampledEventsCollector")) {
                this.isSessionSampledEventsCollector = new CollectorContract(jSONObject.getJSONObject("isSessionSampledEventsCollector"));
            }
            if (jSONObject.has("sessionPercentageSampledEventsCollector") && !jSONObject.isNull("sessionPercentageSampledEventsCollector")) {
                this.sessionPercentageSampledEventsCollector = new CollectorContract(jSONObject.getJSONObject("sessionPercentageSampledEventsCollector"));
            }
            if (jSONObject.has("sdkFrameworkCollector") && !jSONObject.isNull("sdkFrameworkCollector")) {
                this.sdkFrameworkCollector = new CollectorContract(jSONObject.getJSONObject("sdkFrameworkCollector"));
            }
            if (jSONObject.has("userIdCollector") && !jSONObject.isNull("userIdCollector")) {
                this.userIdCollector = new CollectorContract(jSONObject.getJSONObject("userIdCollector"));
            }
            if (jSONObject.has("userEmailCollector") && !jSONObject.isNull("userEmailCollector")) {
                this.userEmailCollector = new CollectorContract(jSONObject.getJSONObject("userEmailCollector"));
            }
            if (jSONObject.has("userNameCollector") && !jSONObject.isNull("userNameCollector")) {
                this.userNameCollector = new CollectorContract(jSONObject.getJSONObject("userNameCollector"));
            }
            if (jSONObject.has("customParametersCollector") && !jSONObject.isNull("customParametersCollector")) {
                this.customParametersCollector = new CollectorContract(jSONObject.getJSONObject("customParametersCollector"));
            }
            if (jSONObject.has("interceptEnabledCollector") && !jSONObject.isNull("interceptEnabledCollector")) {
                this.interceptEnabledCollector = new CollectorContract(jSONObject.getJSONObject("interceptEnabledCollector"));
            }
            if (!jSONObject.has("interceptDisabledCollector") || jSONObject.isNull("interceptDisabledCollector")) {
                return;
            }
            this.interceptDisabledCollector = new CollectorContract(jSONObject.getJSONObject("interceptDisabledCollector"));
        } catch (JSONException e10) {
            J1.c(e10.getMessage());
        }
    }

    private String collectorToJSonString(CollectorContract collectorContract) {
        return collectorContract == null ? "null" : collectorContract.toJsonString();
    }

    public CollectorContract getAccountIdCollector() {
        return this.accountIdCollector;
    }

    public CollectorContract getAppIdCollector() {
        return this.appIdCollector;
    }

    public CollectorContract getAppNameCollector() {
        return this.appNameCollector;
    }

    public CollectorContract getAppRatingLastAcceptedTimestampCollector() {
        return this.appRatingLastAcceptedTimestampCollector;
    }

    public CollectorContract getAppRatingLastDeclineTimestampCollector() {
        return this.appRatingLastDeclineTimestampCollector;
    }

    public CollectorContract getAppRatingLastTriggerTimestampCollector() {
        return this.appRatingLastTriggerTimestampCollector;
    }

    public CollectorContract getAppVersionCollector() {
        return this.appVersionCollector;
    }

    public CollectorContract getCsatCollector() {
        return this.csatCollector;
    }

    public CollectorContract getCustomParametersCollector() {
        return this.customParametersCollector;
    }

    public CollectorContract getDeviceFreeMemoryCollector() {
        return this.deviceFreeMemoryCollector;
    }

    public CollectorContract getDeviceIdCollector() {
        return this.deviceIdCollector;
    }

    public CollectorContract getDeviceModelCollector() {
        return this.deviceModelCollector;
    }

    public CollectorContract getDeviceResolutionCollector() {
        return this.deviceResolutionCollector;
    }

    public CollectorContract getDeviceUsedMemoryCollector() {
        return this.deviceUsedMemoryCollector;
    }

    public CollectorContract getDeviceVendorCollector() {
        return this.deviceVendorCollector;
    }

    public CollectorContract getInterceptDisabledCollector() {
        return this.interceptDisabledCollector;
    }

    public CollectorContract getInterceptEnabledCollector() {
        return this.interceptEnabledCollector;
    }

    public CollectorContract getInvitationDisplayedCollector() {
        return this.invitationDisplayedCollector;
    }

    public CollectorContract getIpCollector() {
        return this.ipCollector;
    }

    public CollectorContract getIsOCQRulesValidCollector() {
        return this.isOCQRulesValidCollector;
    }

    public CollectorContract getIsOCQUserSetCollector() {
        return this.isOCQUserSetCollector;
    }

    public CollectorContract getIsSessionSampledEventsCollector() {
        return this.isSessionSampledEventsCollector;
    }

    public CollectorContract getLanguageCollector() {
        return this.languageCollector;
    }

    public CollectorContract getLastDeclineTimestampCollector() {
        return this.lastDeclineTimestampCollector;
    }

    public CollectorContract getLastSubmitTimestampCollector() {
        return this.lastSubmitTimestampCollector;
    }

    public CollectorContract getLocalNotificationsEnabledCollector() {
        return this.localNotificationsEnabledCollector;
    }

    public CollectorContract getNetworkCarrierCollector() {
        return this.networkCarrierCollector;
    }

    public CollectorContract getNetworkProviderCollector() {
        return this.networkProviderCollector;
    }

    public CollectorContract getNetworkSpeedCollector() {
        return this.networkSpeedCollector;
    }

    public CollectorContract getNetworkTypeCollector() {
        return this.networkTypeCollector;
    }

    public CollectorContract getNpsCollector() {
        return this.npsCollector;
    }

    public CollectorContract getOrientationCollector() {
        return this.orientationCollector;
    }

    public CollectorContract getOsNameCollector() {
        return this.osNameCollector;
    }

    public CollectorContract getOsVersionCollector() {
        return this.osVersionCollector;
    }

    public CollectorContract getPromptDisplayedCollector() {
        return this.promptDisplayedCollector;
    }

    public CollectorContract getPropertyIdCollector() {
        return this.propertyIdCollector;
    }

    public CollectorContract getSdkFrameworkCollector() {
        return this.sdkFrameworkCollector;
    }

    public CollectorContract getSdkVersionCollector() {
        return this.sdkVersionCollector;
    }

    public CollectorContract getSessionCalculatedPercentageCollector() {
        return this.sessionCalculatedPercentageCollector;
    }

    public CollectorContract getSessionIdCollector() {
        return this.sessionIdCollector;
    }

    public CollectorContract getSessionNumberCollector() {
        return this.sessionNumberCollector;
    }

    public CollectorContract getSessionPercentageSampledEventsCollector() {
        return this.sessionPercentageSampledEventsCollector;
    }

    public CollectorContract getTimeInBackgroundCollector() {
        return this.timeInBackgroundCollector;
    }

    public CollectorContract getTimeInCurrentForegroundCollector() {
        return this.timeInCurrentForegroundCollector;
    }

    public CollectorContract getTimeInForegroundCollector() {
        return this.timeInForegroundCollector;
    }

    public CollectorContract getTimezoneCollector() {
        return this.timezoneCollector;
    }

    public CollectorContract getUserEmailCollector() {
        return this.userEmailCollector;
    }

    public CollectorContract getUserIdCollector() {
        return this.userIdCollector;
    }

    public CollectorContract getUserNameCollector() {
        return this.userNameCollector;
    }

    public String toJsonString() {
        try {
            return "{\"deviceModelCollector\":" + collectorToJSonString(this.deviceModelCollector) + ",\"deviceVendorCollector\":" + collectorToJSonString(this.deviceVendorCollector) + ",\"deviceResolutionCollector\":" + collectorToJSonString(this.deviceResolutionCollector) + ",\"deviceUsedMemoryCollector\":" + collectorToJSonString(this.deviceUsedMemoryCollector) + ",\"deviceFreeMemoryCollector\":" + collectorToJSonString(this.deviceFreeMemoryCollector) + ",\"osNameCollector\":" + collectorToJSonString(this.osNameCollector) + ",\"osVersionCollector\":" + collectorToJSonString(this.osVersionCollector) + ",\"networkProviderCollector\":" + collectorToJSonString(this.networkProviderCollector) + ",\"networkCarrierCollector\":" + collectorToJSonString(this.networkCarrierCollector) + ",\"languageCollector\":" + collectorToJSonString(this.languageCollector) + ",\"timezoneCollector\":" + collectorToJSonString(this.timezoneCollector) + ",\"ipCollector\":" + collectorToJSonString(this.ipCollector) + ",\"networkSpeedCollector\":" + collectorToJSonString(this.networkSpeedCollector) + ",\"deviceIdCollector\":" + collectorToJSonString(this.deviceIdCollector) + ",\"appNameCollector\":" + collectorToJSonString(this.appNameCollector) + ",\"appIdCollector\":" + collectorToJSonString(this.appIdCollector) + ",\"appVersionCollector\":" + collectorToJSonString(this.appVersionCollector) + ",\"sdkVersionCollector\":" + collectorToJSonString(this.sdkVersionCollector) + ",\"sessionCalculatedPercentageCollector\":" + collectorToJSonString(this.sessionCalculatedPercentageCollector) + ",\"sessionNumberCollector\":" + collectorToJSonString(this.sessionNumberCollector) + ",\"sessionIdCollector\":" + collectorToJSonString(this.sessionIdCollector) + ",\"networkTypeCollector\":" + collectorToJSonString(this.networkTypeCollector) + ",\"orientationCollector\":" + collectorToJSonString(this.orientationCollector) + ",\"lastDeclineTimestampCollector\":" + collectorToJSonString(this.lastDeclineTimestampCollector) + ",\"lastSubmitTimestampCollector\":" + collectorToJSonString(this.lastSubmitTimestampCollector) + ",\"invitationDisplayedCollector\":" + collectorToJSonString(this.invitationDisplayedCollector) + ",\"propertyIdCollector\":" + collectorToJSonString(this.propertyIdCollector) + ",\"accountIdCollector\":" + collectorToJSonString(this.accountIdCollector) + ",\"npsCollector\":" + collectorToJSonString(this.npsCollector) + ",\"csatCollector\":" + collectorToJSonString(this.csatCollector) + ",\"appRatingLastDeclineTimestampCollector\":" + collectorToJSonString(this.appRatingLastDeclineTimestampCollector) + ",\"promptDisplayedCollector\":" + collectorToJSonString(this.promptDisplayedCollector) + ",\"appRatingLastAcceptedTimestampCollector\":" + collectorToJSonString(this.appRatingLastAcceptedTimestampCollector) + ",\"appRatingLastTriggerTimestampCollector\":" + collectorToJSonString(this.appRatingLastTriggerTimestampCollector) + ",\"localNotificationsEnabledCollector\":" + collectorToJSonString(this.localNotificationsEnabledCollector) + ",\"timeInBackgroundCollector\":" + collectorToJSonString(this.timeInBackgroundCollector) + ",\"timeInForegroundCollector\":" + collectorToJSonString(this.timeInForegroundCollector) + ",\"timeInCurrentForegroundCollector\":" + collectorToJSonString(this.timeInCurrentForegroundCollector) + ",\"isOCQUserSetCollector\":" + collectorToJSonString(this.isOCQUserSetCollector) + ",\"isOCQRulesValidCollector\":" + collectorToJSonString(this.isOCQRulesValidCollector) + ",\"isSessionSampledEventsCollector\":" + collectorToJSonString(this.isSessionSampledEventsCollector) + ",\"sessionPercentageSampledEventsCollector\":" + collectorToJSonString(this.sessionPercentageSampledEventsCollector) + ",\"sdkFrameworkCollector\":" + collectorToJSonString(this.sdkFrameworkCollector) + ",\"userIdCollector\":" + collectorToJSonString(this.userIdCollector) + ",\"userEmailCollector\":" + collectorToJSonString(this.userEmailCollector) + ",\"userNameCollector\":" + collectorToJSonString(this.userNameCollector) + ",\"customParametersCollector\":" + collectorToJSonString(this.customParametersCollector) + ",\"interceptEnabledCollector\":" + collectorToJSonString(this.interceptEnabledCollector) + ",\"interceptDisabledCollector\":" + collectorToJSonString(this.interceptDisabledCollector) + "}";
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return "";
        }
    }
}
