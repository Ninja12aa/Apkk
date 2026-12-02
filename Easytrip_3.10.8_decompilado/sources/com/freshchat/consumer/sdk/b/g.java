package com.freshchat.consumer.sdk.b;

import java.util.regex.Pattern;

/* loaded from: classes3.dex */
public class g {
    Pattern dN;
    Pattern dO;
    Pattern dP;

    public g(String str) {
        this.dN = Pattern.compile("(?:" + Pattern.quote(str.trim()) + ")", 2);
        StringBuilder sb = new StringBuilder("^");
        sb.append(Pattern.quote(str.trim()));
        this.dO = Pattern.compile(sb.toString(), 2);
        this.dP = Pattern.compile("\\b(?:" + Pattern.quote(str.trim()) + ")\\b", 2);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [boolean, int] */
    public int a(String str, String str2) {
        ?? find = this.dN.matcher(str2).find();
        int i = find;
        if (this.dN.matcher(str).find()) {
            i = find + 2;
        }
        int i2 = i;
        if (this.dO.matcher(str2).find()) {
            i2 = i + 1;
        }
        int i3 = i2;
        if (this.dO.matcher(str).find()) {
            i3 = i2 + 2;
        }
        int i4 = i3;
        if (this.dP.matcher(str2).find()) {
            i4 = i3 + 1;
        }
        return this.dP.matcher(str).find() ? i4 + 2 : i4;
    }
}
