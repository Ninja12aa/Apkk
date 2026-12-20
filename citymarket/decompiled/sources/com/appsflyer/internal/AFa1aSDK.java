package com.appsflyer.internal;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;

/* loaded from: classes.dex */
final class AFa1aSDK extends AFb1cSDK<String> {
    AFa1aSDK(Context context, AFb1aSDK aFb1aSDK) {
        super(context, aFb1aSDK, "com.facebook.katana.provider.AttributionIdProvider", "E3F9E1E0CF99D0E56A055BA65E241B3399F7CEA524326B0CDD6EC1327ED0FDC1");
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.appsflyer.internal.AFb1cSDK
    /* renamed from: values, reason: merged with bridge method [inline-methods] */
    public String AFInAppEventType() {
        Cursor cursor;
        Throwable th;
        try {
            ContentResolver contentResolver = this.values.getContentResolver();
            StringBuilder sb2 = new StringBuilder("content://");
            sb2.append(this.AFKeystoreWrapper);
            cursor = contentResolver.query(Uri.parse(sb2.toString()), new String[]{"aid"}, null, null, null);
            if (cursor != null) {
                try {
                    if (cursor.moveToFirst()) {
                        String string = cursor.getString(cursor.getColumnIndex("aid"));
                        cursor.close();
                        return string;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            }
            if (cursor != null) {
                cursor.close();
            }
            return null;
        } catch (Throwable th3) {
            cursor = null;
            th = th3;
        }
    }

    @Override // com.appsflyer.internal.AFb1cSDK
    public final /* synthetic */ String AFInAppEventParameterName() {
        this.AFInAppEventType.AFKeystoreWrapper().execute(this.valueOf);
        return (String) super.AFInAppEventParameterName();
    }

    public final String valueOf() {
        this.AFInAppEventType.AFKeystoreWrapper().execute(this.valueOf);
        return (String) super.AFInAppEventParameterName();
    }
}
