package com.onesignal.shortcutbadger.impl;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import j7.a;
import java.util.Arrays;
import java.util.List;
import k7.b;

/* loaded from: classes3.dex */
public class SamsungHomeBadger implements a {

    /* renamed from: b, reason: collision with root package name */
    private static final String[] f25591b = {"_id", "class"};

    /* renamed from: a, reason: collision with root package name */
    private DefaultBadger f25592a = new DefaultBadger();

    private ContentValues c(ComponentName componentName, int i10, boolean z10) {
        ContentValues contentValues = new ContentValues();
        if (z10) {
            contentValues.put("package", componentName.getPackageName());
            contentValues.put("class", componentName.getClassName());
        }
        contentValues.put("badgecount", Integer.valueOf(i10));
        return contentValues;
    }

    @Override // j7.a
    public List a() {
        return Arrays.asList("com.sec.android.app.launcher", "com.sec.android.app.twlauncher");
    }

    @Override // j7.a
    public void b(Context context, ComponentName componentName, int i10) {
        DefaultBadger defaultBadger = this.f25592a;
        if (defaultBadger != null && defaultBadger.c(context)) {
            this.f25592a.b(context, componentName, i10);
            return;
        }
        Uri parse = Uri.parse("content://com.sec.badge/apps?notify=true");
        ContentResolver contentResolver = context.getContentResolver();
        Cursor cursor = null;
        try {
            cursor = contentResolver.query(parse, f25591b, "package=?", new String[]{componentName.getPackageName()}, null);
            if (cursor != null) {
                String className = componentName.getClassName();
                boolean z10 = false;
                while (cursor.moveToNext()) {
                    contentResolver.update(parse, c(componentName, i10, false), "_id=?", new String[]{String.valueOf(cursor.getInt(0))});
                    if (className.equals(cursor.getString(cursor.getColumnIndex("class")))) {
                        z10 = true;
                    }
                }
                if (!z10) {
                    contentResolver.insert(parse, c(componentName, i10, true));
                }
            }
            b.a(cursor);
        } catch (Throwable th) {
            b.a(cursor);
            throw th;
        }
    }
}
