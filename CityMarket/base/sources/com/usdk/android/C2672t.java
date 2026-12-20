package com.usdk.android;

import android.text.TextUtils;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

/* JADX INFO: renamed from: com.usdk.android.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2672t {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C2663j f26318d = new C2663j(C2672t.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public InputStreamReader f26319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public InputStreamReader f26320b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public OutputStreamWriter f26321c;

    public static String a(InputStreamReader inputStreamReader) throws IOException {
        int i10;
        StringBuilder sb2 = new StringBuilder();
        if (inputStreamReader.ready()) {
            char[] cArr = new char[500];
            do {
                i10 = inputStreamReader.read(cArr);
                sb2.append(new String(cArr, 0, i10));
            } while (i10 >= 500);
        }
        return sb2.toString();
    }

    public final String b(String str, String str2) {
        this.f26321c.write(str + " " + str2 + "\n");
        this.f26321c.flush();
        String string = "";
        while (TextUtils.isEmpty(string)) {
            StringBuilder sbN = android.support.v4.media.session.c.n(string);
            sbN.append(a(this.f26319a));
            StringBuilder sbN2 = android.support.v4.media.session.c.n(sbN.toString());
            sbN2.append(a(this.f26320b));
            string = sbN2.toString();
        }
        return string;
    }
}
