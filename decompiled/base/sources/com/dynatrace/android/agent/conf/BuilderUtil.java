package com.dynatrace.android.agent.conf;

import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public class BuilderUtil {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static String trimString(String str) {
        if (str == null) {
            return null;
        }
        String trim = str.trim();
        if (trim.length() > 0) {
            return trim;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String[] trimStrings(String[] strArr) {
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            if (str != null) {
                String trim = str.trim();
                if (trim.length() > 0) {
                    arrayList.add(trim);
                }
            }
        }
        if (arrayList.size() > 0) {
            return (String[]) arrayList.toArray(new String[arrayList.size()]);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String getVerifiedBeaconUrl(String str) {
        String trimString = trimString(str);
        if (trimString == null) {
            return null;
        }
        Matcher matcher = Pattern.compile("^(https?://)?([^\\s/$.?#](?::?[^\\s?]*\\@)?[^\\s/:?]*(?::[\\d]+)?)(?:/|$)([^\\s?]*)").matcher(trimString);
        matcher.find();
        if (!matcher.matches()) {
            return null;
        }
        String group = matcher.group(1);
        String group2 = matcher.group(2);
        String group3 = matcher.group(3);
        if (group2 == null || group2.isEmpty() || group3 == null || group3.isEmpty()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        if (group == null) {
            group = "https://";
        }
        sb.append(group);
        sb.append(group2);
        if (!group3.isEmpty()) {
            sb.append("/");
            if (group3.endsWith("/")) {
                sb.append((CharSequence) group3, 0, group3.length() - 1);
            } else {
                sb.append(group3);
            }
        }
        return sb.toString();
    }
}
