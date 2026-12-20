package com.appsflyer.internal;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.appsflyer.AFLogger;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class AFe1eSDK extends AFe1iSDK {
    private final AFb1aSDK AFInAppEventType;

    public AFe1eSDK(Runnable runnable, AFb1aSDK aFb1aSDK) {
        super("store", "samsung", runnable);
        this.AFInAppEventType = aFb1aSDK;
    }

    @Override // com.appsflyer.internal.AFe1dSDK
    public final void AFInAppEventType(Context context) {
        AFKeystoreWrapper(context, new AFb1cSDK<Map<String, Object>>(context, this.AFInAppEventType, "com.sec.android.app.samsungapps.referrer", "FBA3AF4E7757D9016E953FB3EE4671CA2BD9AF725F9A53D52ED4A38EAAA08901") { // from class: com.appsflyer.internal.AFe1eSDK.1
            /* JADX INFO: Access modifiers changed from: private */
            /* JADX WARN: Code restructure failed: missing block: B:15:0x00c3, code lost:
            
                if (r2 != null) goto L22;
             */
            /* JADX WARN: Code restructure failed: missing block: B:16:0x00c5, code lost:
            
                r2.close();
             */
            /* JADX WARN: Code restructure failed: missing block: B:17:0x00da, code lost:
            
                r0 = ((android.content.pm.PackageItemInfo) r10.values.getPackageManager().resolveContentProvider(r10.AFKeystoreWrapper, 128)).packageName;
                r10.AFInAppEventParameterName.AFKeystoreWrapper.put("api_ver", java.lang.Long.valueOf(com.appsflyer.internal.AFb1wSDK.values(r10.values, r0)));
                r10.AFInAppEventParameterName.AFKeystoreWrapper.put("api_ver_name", com.appsflyer.internal.AFb1wSDK.AFInAppEventType(r10.values, r0));
                r10.AFInAppEventParameterName.values();
             */
            /* JADX WARN: Code restructure failed: missing block: B:18:0x0115, code lost:
            
                return r10.AFInAppEventParameterName.AFKeystoreWrapper;
             */
            /* JADX WARN: Code restructure failed: missing block: B:30:0x00d7, code lost:
            
                if (0 == 0) goto L26;
             */
            @Override // com.appsflyer.internal.AFb1cSDK
            /* renamed from: valueOf, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public Map<String, Object> AFInAppEventType() {
                String string;
                Cursor cursor = null;
                try {
                    try {
                        ContentResolver contentResolver = this.values.getContentResolver();
                        StringBuilder sb2 = new StringBuilder("content://");
                        sb2.append(this.AFKeystoreWrapper);
                        cursor = contentResolver.query(Uri.parse(sb2.toString()), null, null, null, null);
                        if (cursor == null) {
                            AFe1eSDK.this.AFKeystoreWrapper.put("response", "SERVICE_UNAVAILABLE");
                        } else if (cursor.moveToFirst()) {
                            AFe1eSDK.this.AFKeystoreWrapper.put("response", "OK");
                            AFInAppEventType("referrer", AFe1eSDK.this.AFKeystoreWrapper, cursor);
                            valueOf("click_ts", AFe1eSDK.this.AFKeystoreWrapper, cursor);
                            valueOf("install_begin_ts", AFe1eSDK.this.AFKeystoreWrapper, cursor);
                            valueOf("install_end_ts", AFe1eSDK.this.AFKeystoreWrapper, cursor);
                            AFInAppEventType("organic_keywords", AFe1eSDK.this.AFKeystoreWrapper, cursor);
                            AFInAppEventType("attr_type", AFe1eSDK.this.AFKeystoreWrapper, cursor);
                            HashMap hashMap = new HashMap();
                            int columnIndex = cursor.getColumnIndex("instant");
                            if (columnIndex != -1 && (string = cursor.getString(columnIndex)) != null) {
                                hashMap.put("instant", Boolean.valueOf(Boolean.parseBoolean(string)));
                            }
                            valueOf("click_server_ts", hashMap, cursor);
                            valueOf("install_begin_server_ts", hashMap, cursor);
                            AFInAppEventType("install_version", hashMap, cursor);
                            if (!hashMap.isEmpty()) {
                                AFe1eSDK.this.AFKeystoreWrapper.put("custom", hashMap);
                            }
                        } else {
                            AFe1eSDK.this.AFKeystoreWrapper.put("response", "FEATURE_NOT_SUPPORTED");
                        }
                    } catch (Exception e10) {
                        AFe1eSDK.this.AFKeystoreWrapper.put("response", "FEATURE_NOT_SUPPORTED");
                        AFLogger.afErrorLog(e10.getMessage(), e10);
                    }
                } catch (Throwable th) {
                    if (0 != 0) {
                        cursor.close();
                    }
                    throw th;
                }
            }

            private static void AFInAppEventType(String str, Map<String, Object> map, Cursor cursor) {
                String string;
                int columnIndex = cursor.getColumnIndex(str);
                if (columnIndex == -1 || (string = cursor.getString(columnIndex)) == null) {
                    return;
                }
                map.put(str, string);
            }

            private static void valueOf(String str, Map<String, Object> map, Cursor cursor) {
                int columnIndex = cursor.getColumnIndex(str);
                if (columnIndex == -1) {
                    return;
                }
                long j10 = cursor.getLong(columnIndex);
                if (j10 == 0) {
                    return;
                }
                map.put(str, Long.valueOf(j10));
            }
        });
    }
}
