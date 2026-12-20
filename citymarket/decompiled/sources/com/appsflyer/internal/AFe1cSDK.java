package com.appsflyer.internal;

import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageItemInfo;
import android.database.Cursor;
import android.net.Uri;
import com.appsflyer.AFLogger;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class AFe1cSDK extends AFe1iSDK {
    private final AFb1aSDK values;

    public AFe1cSDK(Runnable runnable, AFb1aSDK aFb1aSDK) {
        super("store", "huawei", runnable);
        this.values = aFb1aSDK;
    }

    @Override // com.appsflyer.internal.AFe1dSDK
    public final void AFInAppEventType(Context context) {
        AFKeystoreWrapper(context, new AFb1cSDK<Map<String, Object>>(context, this.values, "com.huawei.appmarket.commondata", "FFE391E0EA186D0734ED601E4E70E3224B7309D48E2075BAC46D8C667EAE7212", "3BAF59A2E5331C30675FAB35FF5FFF0D116142D3D4664F1C3CB804068B40614F") { // from class: com.appsflyer.internal.AFe1cSDK.4
            /* JADX INFO: Access modifiers changed from: private */
            /* JADX WARN: Code restructure failed: missing block: B:13:0x00fd, code lost:
            
                if (r2 != null) goto L20;
             */
            /* JADX WARN: Code restructure failed: missing block: B:14:0x00ff, code lost:
            
                r2.close();
             */
            /* JADX WARN: Code restructure failed: missing block: B:15:0x0114, code lost:
            
                r11.AFInAppEventParameterName.values();
             */
            /* JADX WARN: Code restructure failed: missing block: B:16:0x011d, code lost:
            
                return r11.AFInAppEventParameterName.AFKeystoreWrapper;
             */
            /* JADX WARN: Code restructure failed: missing block: B:28:0x0111, code lost:
            
                if (0 == 0) goto L24;
             */
            @Override // com.appsflyer.internal.AFb1cSDK
            /* renamed from: values, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public Map<String, Object> AFInAppEventType() {
                String str = ((PackageItemInfo) this.values.getPackageManager().resolveContentProvider(this.AFKeystoreWrapper, 128)).packageName;
                AFe1cSDK.this.AFKeystoreWrapper.put("api_ver", Long.valueOf(AFb1wSDK.values(this.values, str)));
                AFe1cSDK.this.AFKeystoreWrapper.put("api_ver_name", AFb1wSDK.AFInAppEventType(this.values, str));
                Cursor cursor = null;
                try {
                    try {
                        ContentResolver contentResolver = this.values.getContentResolver();
                        StringBuilder sb2 = new StringBuilder("content://");
                        sb2.append(this.AFKeystoreWrapper);
                        sb2.append("/item/5");
                        cursor = contentResolver.query(Uri.parse(sb2.toString()), null, null, new String[]{this.values.getPackageName()}, null);
                        if (cursor == null) {
                            AFe1cSDK.this.AFKeystoreWrapper.put("response", "SERVICE_UNAVAILABLE");
                        } else if (cursor.moveToFirst()) {
                            AFe1cSDK.this.AFKeystoreWrapper.put("response", "OK");
                            AFe1cSDK.this.AFKeystoreWrapper.put("referrer", cursor.getString(0));
                            AFe1cSDK.this.AFKeystoreWrapper.put("click_ts", Long.valueOf(cursor.getLong(1)));
                            AFe1cSDK.this.AFKeystoreWrapper.put("install_end_ts", Long.valueOf(cursor.getLong(2)));
                            if (cursor.getColumnCount() > 3) {
                                AFe1cSDK.this.AFKeystoreWrapper.put("install_begin_ts", Long.valueOf(cursor.getLong(3)));
                                HashMap hashMap = new HashMap();
                                String string = cursor.getString(4);
                                if (string != null) {
                                    hashMap.put("track_id", string);
                                }
                                hashMap.put("referrer_ex", cursor.getString(5));
                                AFe1cSDK.this.AFKeystoreWrapper.put("huawei_custom", hashMap);
                            }
                        } else {
                            AFe1cSDK.this.AFKeystoreWrapper.put("response", "FEATURE_NOT_SUPPORTED");
                        }
                    } catch (Exception e10) {
                        AFe1cSDK.this.AFKeystoreWrapper.put("response", "FEATURE_NOT_SUPPORTED");
                        AFLogger.afErrorLog(e10.getMessage(), e10);
                    }
                } catch (Throwable th) {
                    if (0 != 0) {
                        cursor.close();
                    }
                    throw th;
                }
            }
        });
    }
}
