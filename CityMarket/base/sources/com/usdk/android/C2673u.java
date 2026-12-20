package com.usdk.android;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import com.google.gson.Gson;

/* JADX INFO: renamed from: com.usdk.android.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2673u {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Gson f26324c = a0.f26128b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f26326b;

    public C2673u(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            Log.d("O", "There was not passed card ID for SCA");
        } else {
            if (str.length() >= 6) {
                str = str.substring(0, 6) + str.substring(str.length() - 4);
            }
            this.f26325a = A.d(str);
            this.f26325a = this.f26325a.substring(0, 6);
        }
        this.f26326b = context;
    }

    public final ScaData a() {
        String str = this.f26325a;
        if (str == null) {
            Log.d("O", "There is not card ID for getting SCA data");
            return null;
        }
        SharedPreferences sharedPreferences = this.f26326b.getSharedPreferences(a0.f26127a, 0);
        String string = sharedPreferences.getString("bank_blacklist", null);
        ScaData scaData = (ScaData) f26324c.fromJson(sharedPreferences.getString("sca-data".concat(str), null), ScaData.class);
        if (scaData == null || scaData.getIssuerId() == null || (string != null && string.contains(scaData.getIssuerId()))) {
            return null;
        }
        return scaData;
    }
}
