package com.onesignal.notifications.internal.badges.impl.shortcutbadger.impl;

import Ra.a;
import Ra.b;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class SamsungHomeBadger implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f25912b = {"_id", Constants.CLASS};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DefaultBadger f25913a = new DefaultBadger();

    public static ContentValues c(ComponentName componentName, int i10, boolean z10) {
        ContentValues contentValues = new ContentValues();
        if (z10) {
            contentValues.put("package", componentName.getPackageName());
            contentValues.put(Constants.CLASS, componentName.getClassName());
        }
        contentValues.put("badgecount", Integer.valueOf(i10));
        return contentValues;
    }

    @Override // Ra.a
    public final List<String> a() {
        return Arrays.asList("com.sec.android.app.launcher", "com.sec.android.app.twlauncher");
    }

    @Override // Ra.a
    public final void b(Context context, ComponentName componentName, int i10) throws b {
        DefaultBadger defaultBadger = this.f25913a;
        if (defaultBadger != null && Ta.a.a(context, new Intent("android.intent.action.BADGE_COUNT_UPDATE"))) {
            defaultBadger.b(context, componentName, i10);
            return;
        }
        Uri uri = Uri.parse("content://com.sec.badge/apps?notify=true");
        ContentResolver contentResolver = context.getContentResolver();
        Cursor cursorQuery = null;
        try {
            cursorQuery = contentResolver.query(uri, f25912b, "package=?", new String[]{componentName.getPackageName()}, null);
            if (cursorQuery != null) {
                String className = componentName.getClassName();
                boolean z10 = false;
                while (cursorQuery.moveToNext()) {
                    contentResolver.update(uri, c(componentName, i10, false), "_id=?", new String[]{String.valueOf(cursorQuery.getInt(0))});
                    if (className.equals(cursorQuery.getString(cursorQuery.getColumnIndex(Constants.CLASS)))) {
                        z10 = true;
                    }
                }
                if (!z10) {
                    contentResolver.insert(uri, c(componentName, i10, true));
                }
            }
        } finally {
            if (cursorQuery != null && !cursorQuery.isClosed()) {
                cursorQuery.close();
            }
        }
    }
}
