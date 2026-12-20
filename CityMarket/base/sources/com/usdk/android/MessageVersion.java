package com.usdk.android;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
enum MessageVersion implements e0 {
    V2_1_0("2.1.0"),
    V2_2_0("2.2.0"),
    V2_3_0("2.3.0");

    private static final String DELIMITER = ",";
    private String stringRepresentation;

    MessageVersion(String str) {
        this.stringRepresentation = str;
    }

    public static List<String> getSupportedVersions() {
        ArrayList arrayList = new ArrayList();
        for (MessageVersion messageVersion : values()) {
            arrayList.add(messageVersion.stringRepresentation);
        }
        return arrayList;
    }

    public static String getSupportedVersionsString() {
        StringBuilder sb2 = new StringBuilder();
        Iterator<String> it = getSupportedVersions().iterator();
        while (it.hasNext()) {
            sb2.append(it.next());
            if (it.hasNext()) {
                sb2.append(DELIMITER);
            }
        }
        return sb2.toString();
    }

    public static boolean isSupported(String str) {
        return r0.a(MessageVersion.class, str) != null;
    }

    @Override // com.usdk.android.e0
    public String getValue() {
        return this.stringRepresentation;
    }
}
