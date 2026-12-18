package com.twilio.voice;

import android.util.Base64;
import java.util.HashMap;

/* loaded from: classes3.dex */
class AccessTokenParser {
    private static final Logger logger = Logger.getLogger(AccessTokenParser.class);
    final String twilioVoiceHomeRegionSpecifier = "twr";
    final int numberOfSegmentsInAccessToken = 3;
    final int numberOfSegmentsInridgeToken = 5;
    String rawToken = null;
    String homeRegion = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AccessTokenParser(String str) throws AccessTokenParseException {
        parse(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String getHomeRegion() {
        return this.homeRegion;
    }

    void parse(String str) throws AccessTokenParseException {
        this.rawToken = str;
        if (str != null) {
            String[] split = str.trim().split("\\.");
            if (split.length != 3 && split.length != 5) {
                throw new AccessTokenParseException("Access token must have 3 or 5 segments");
            }
            for (int i = 0; i < split.length; i++) {
                split[i] = new String(Base64.decode(split[i].getBytes(), 8));
            }
            extractHeader(split[0]);
        }
    }

    void extractHeader(String str) {
        logger.i("JWT token HEADER: " + str);
        String[] split = str.replace("{", "").replace("}", "").split(",");
        HashMap hashMap = new HashMap();
        for (String str2 : split) {
            String[] split2 = str2.split(":");
            hashMap.put(split2[0].replace("\"", ""), split2[1].replace("\"", ""));
        }
        String str3 = (String) hashMap.get("twr");
        this.homeRegion = str3;
        if (str3 == null || !str3.equalsIgnoreCase("null")) {
            return;
        }
        this.homeRegion = null;
    }
}
