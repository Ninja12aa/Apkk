package com.onesignal.shortcutbadger.impl;

import android.content.ComponentName;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import j7.a;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes3.dex */
public class EverythingMeHomeBadger implements a {
    @Override // j7.a
    public List a() {
        return Arrays.asList("me.everything.launcher");
    }

    @Override // j7.a
    public void b(Context context, ComponentName componentName, int i10) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("package_name", componentName.getPackageName());
        contentValues.put("activity_name", componentName.getClassName());
        contentValues.put("count", Integer.valueOf(i10));
        context.getContentResolver().insert(Uri.parse("content://me.everything.badger/apps"), contentValues);
    }
}
