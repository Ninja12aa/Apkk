package me.leolin.shortcutbadger.impl;

import android.content.ComponentName;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import com.medallia.digital.mobilesdk.o2;
import java.util.Arrays;
import java.util.List;
import sa.a;

/* loaded from: classes3.dex */
public class NovaHomeBadger implements a {
    @Override // sa.a
    public List a() {
        return Arrays.asList("com.teslacoilsw.launcher");
    }

    @Override // sa.a
    public void b(Context context, ComponentName componentName, int i10) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("tag", componentName.getPackageName() + o2.f23978c + componentName.getClassName());
        contentValues.put("count", Integer.valueOf(i10));
        context.getContentResolver().insert(Uri.parse("content://com.teslacoilsw.notifier/unread_count"), contentValues);
    }
}
