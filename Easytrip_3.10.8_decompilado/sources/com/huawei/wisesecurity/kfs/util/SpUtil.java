package com.huawei.wisesecurity.kfs.util;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;

/* loaded from: classes5.dex */
public class SpUtil {
    private SharedPreferences.Editor editor;
    private SharedPreferences mSharedPreferences;

    public SpUtil(Context context, String str) {
        if (this.mSharedPreferences == null) {
            this.mSharedPreferences = (Build.VERSION.SDK_INT >= 24 ? context.createDeviceProtectedStorageContext() : context.getApplicationContext()).getSharedPreferences(str, 0);
            this.editor = this.mSharedPreferences.edit();
        }
    }

    public void clear() {
        this.editor.clear().apply();
    }

    public int getInt(String str, int i) {
        return this.mSharedPreferences.getInt(str, i);
    }

    public long getLong(String str, long j) {
        return this.mSharedPreferences.getLong(str, j);
    }

    public String getString(String str, String str2) {
        return this.mSharedPreferences.getString(str, str2);
    }

    public void putInt(String str, int i) {
        this.editor.putInt(str, i).apply();
    }

    public void putLong(String str, long j) {
        this.editor.putLong(str, j).apply();
    }

    public void putString(String str, String str2) {
        this.editor.putString(str, str2).apply();
    }

    public void remove(String str) {
        this.editor.remove(str).apply();
    }
}
