package com.usdk.android;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public final class T {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f26107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SharedPreferences f26108b;

    public T(Context context) {
        this.f26107a = context;
        this.f26108b = context.getSharedPreferences(a0.f26127a, 0);
    }

    public final String a() {
        SharedPreferences sharedPreferences = this.f26108b;
        Context context = this.f26107a;
        try {
            String str = "SdkAppId-" + context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
            String string = sharedPreferences.getString(str, null);
            if (string != null) {
                return string;
            }
            String string2 = UUID.randomUUID().toString();
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putString(str, string2);
            editorEdit.apply();
            return string2;
        } catch (PackageManager.NameNotFoundException e10) {
            Error error = Error.GENERIC_SDK_ERROR;
            throw new Se.d(error.getDescription(), error.getCode(), e10);
        }
    }
}
