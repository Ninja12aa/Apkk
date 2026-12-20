package com.huawei.hms.aaid;

import J8.f;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import com.huawei.hms.support.log.HMSLog;
import p278r8.a;

/* JADX INFO: loaded from: classes.dex */
public class InitProvider extends ContentProvider {
    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        boolean zA;
        Context context = getContext();
        try {
            f fVarE = f.e(context);
            SharedPreferences sharedPreferences = fVarE.f36693a;
            if (sharedPreferences != null && sharedPreferences.contains("push_kit_auto_init_enabled")) {
                zA = fVarE.a("push_kit_auto_init_enabled");
            } else {
                try {
                    zA = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getBoolean("push_kit_auto_init_enabled");
                } catch (PackageManager.NameNotFoundException | RuntimeException unused) {
                    zA = false;
                }
            }
            if (zA) {
                HMSLog.i("AutoInit", "Push init start");
                new Thread(new a(context)).start();
            }
        } catch (Exception e10) {
            HMSLog.e("AutoInit", "Push init failed", e10);
        }
        return false;
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
