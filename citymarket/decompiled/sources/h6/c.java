package h6;

import aa.k;
import com.genexus.android.device.ClientInformation;
import com.google.gson.JsonObject;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f28706a = new c();

    private c() {
    }

    public final String a(String str, String str2, String str3) {
        k.f(str, "deviceToken");
        k.f(str3, "notificationPlatform");
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("DeviceToken", str);
        jsonObject.addProperty("DeviceId", ClientInformation.id());
        jsonObject.addProperty("DeviceType", (Number) 1);
        jsonObject.addProperty("NotificationPlatform", str3);
        if (str2 != null) {
            jsonObject.addProperty("NotificationPlatformId", str2);
        }
        String jsonElement = jsonObject.toString();
        k.e(jsonElement, "objectToSend.toString()");
        return jsonElement;
    }
}
