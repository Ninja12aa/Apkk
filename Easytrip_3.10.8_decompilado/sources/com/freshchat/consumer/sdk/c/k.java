package com.freshchat.consumer.sdk.c;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import com.freshchat.consumer.sdk.beans.User;
import com.freshchat.consumer.sdk.j.ai;
import com.freshchat.consumer.sdk.j.as;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class k extends b {
    private static final String[] cR = new com.freshchat.consumer.sdk.c.a.m().cR();
    private final Context context;

    public k(Context context) {
        super(context);
        this.context = context;
    }

    private ContentValues b(String str, String str2, boolean z) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("meta_key", str);
        contentValues.put("meta_value", str2);
        contentValues.put("is_uploaded", (Integer) 0);
        contentValues.put("meta_type", Integer.valueOf(z ? 2 : 1));
        return contentValues;
    }

    private void b(String str, String str2) {
        if (as.a(str2)) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("is_uploaded", (Integer) 1);
            cs().update("user_meta", contentValues, "meta_key = ?", new String[]{str});
        }
    }

    private void bu(String str) {
        try {
            cs().delete("user_meta", "meta_key = ? ", new String[]{str});
        } catch (Exception e) {
            com.freshchat.consumer.sdk.j.q.a(e);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:2|(7:(1:69)(1:(1:72))|70|6|7|(3:9|(3:10|(1:12)(4:19|20|22|23)|13)|16)|62|63)|5|6|7|(0)|62|63) */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0014, code lost:
    
        r12 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0112, code lost:
    
        com.freshchat.consumer.sdk.j.q.a(r12);
     */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0035 A[Catch: all -> 0x0011, Exception -> 0x0014, TryCatch #1 {Exception -> 0x0014, blocks: (B:7:0x001d, B:9:0x0035, B:10:0x003e, B:12:0x0071, B:13:0x0108, B:16:0x010e, B:19:0x0076, B:20:0x007a, B:23:0x00d9, B:25:0x0103, B:26:0x00df, B:27:0x00e3, B:28:0x00e7, B:29:0x00eb, B:30:0x00ef, B:31:0x00f3, B:32:0x00f7, B:33:0x00fb, B:34:0x00ff, B:35:0x007e, B:38:0x0088, B:41:0x0092, B:44:0x009c, B:47:0x00a6, B:50:0x00b0, B:53:0x00b9, B:56:0x00c3, B:59:0x00ce), top: B:6:0x001d, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public User a(boolean z, boolean z2) {
        String str;
        String str2;
        User user = new User();
        Cursor cursor = null;
        try {
            if (!z || !z2) {
                if (!z) {
                    str = z2 ? "is_uploaded = 0" : "is_uploaded = 1";
                }
                str2 = str;
                cursor = cs().query("user_meta", cR, str2, null, null, null, null, null);
                if (b(cursor)) {
                    Map<String, Integer> a = a(cursor);
                    HashMap hashMap = new HashMap();
                    do {
                        String string = cursor.getString(a.get("meta_key").intValue());
                        String string2 = cursor.getString(a.get("meta_value").intValue());
                        char c = 2;
                        if (cursor.getInt(a.get("meta_type").intValue()) != 2) {
                            switch (string.hashCode()) {
                                case -1930861854:
                                    if (string.equals("fc_user_last_name")) {
                                        c = 1;
                                        break;
                                    }
                                    break;
                                case -1926820033:
                                    if (string.equals("fc_user_jwt_id_token")) {
                                        c = '\b';
                                        break;
                                    }
                                    break;
                                case -1625524743:
                                    if (string.equals("fc_user_ext_identifier")) {
                                        c = 5;
                                        break;
                                    }
                                    break;
                                case -1253034262:
                                    if (string.equals("fc_user_email")) {
                                        break;
                                    }
                                    break;
                                case -1243010884:
                                    if (string.equals("fc_user_phone")) {
                                        c = 3;
                                        break;
                                    }
                                    break;
                                case 12946636:
                                    if (string.equals("fc_user_locale")) {
                                        c = 7;
                                        break;
                                    }
                                    break;
                                case 371829523:
                                    if (string.equals("fc_user_phone_country")) {
                                        c = 4;
                                        break;
                                    }
                                    break;
                                case 915726814:
                                    if (string.equals("fc_user_restore_id")) {
                                        c = 6;
                                        break;
                                    }
                                    break;
                                case 2129560620:
                                    if (string.equals("fc_user_first_name")) {
                                        c = 0;
                                        break;
                                    }
                                    break;
                            }
                            c = 65535;
                            switch (c) {
                                case 0:
                                    user.setFirstName(string2);
                                    break;
                                case 1:
                                    user.setLastName(string2);
                                    break;
                                case 2:
                                    user.setEmail(string2);
                                    break;
                                case 3:
                                    user.setPhone(string2);
                                    break;
                                case 4:
                                    user.setPhoneCountry(string2);
                                    break;
                                case 5:
                                    user.setExternalId(string2);
                                    break;
                                case 6:
                                    user.setRestoreId(string2);
                                    break;
                                case 7:
                                    user.setLocale(string2);
                                    break;
                                case '\b':
                                    user.setJwtIdToken(string2);
                                    break;
                                default:
                                    ai.i("FRESHCHAT", "Unknown key from the user meta table");
                                    break;
                            }
                        } else {
                            hashMap.put(string, string2);
                        }
                    } while (cursor.moveToNext());
                    user.setMeta(hashMap);
                }
                c(cursor);
                return user;
            }
            str2 = null;
            cursor = cs().query("user_meta", cR, str2, null, null, null, null, null);
            if (b(cursor)) {
            }
            c(cursor);
            return user;
        } catch (Throwable th) {
            c(cursor);
            throw th;
        }
    }

    @Override // com.freshchat.consumer.sdk.c.b
    protected Map<String, Integer> a(Cursor cursor) {
        HashMap hashMap = new HashMap();
        if (d(cursor)) {
            hashMap.put("meta_key", Integer.valueOf(cursor.getColumnIndex("meta_key")));
            hashMap.put("meta_value", Integer.valueOf(cursor.getColumnIndex("meta_value")));
            hashMap.put("meta_type", Integer.valueOf(cursor.getColumnIndex("meta_type")));
        }
        return hashMap;
    }

    public void a(User user) {
        a("fc_user_first_name", user.getFirstName(), false);
        a("fc_user_last_name", user.getLastName(), false);
        a("fc_user_email", user.getEmail(), false);
        a("fc_user_phone", user.getPhone(), false);
        a("fc_user_phone_country", user.getPhoneCountry(), false);
        a("fc_user_ext_identifier", user.getExternalId(), false);
        a("fc_user_restore_id", user.getRestoreId(), false);
        a("fc_user_locale", user.getLocale(), false);
        a("fc_user_jwt_id_token", user.getJwtIdToken(), false);
        for (Map.Entry<String, String> entry : user.getMeta().entrySet()) {
            a(entry.getKey(), entry.getValue(), true);
        }
    }

    public void a(String str, String str2, boolean z) {
        if (as.a(str2)) {
            ContentValues b = b(str, str2, z);
            if (cs().update("user_meta", b, "meta_key= ? AND meta_value!= ?", new String[]{str, str2}) == 0) {
                Cursor query = cs().query("user_meta", null, "meta_key = ?", new String[]{str}, null, null, null);
                if (j(query)) {
                    cs().insert("user_meta", null, b);
                }
                c(query);
            }
        }
    }

    public void b(User user) {
        for (Map.Entry<String, String> entry : user.getMeta().entrySet()) {
            b(entry.getKey(), entry.getValue());
        }
        b("fc_user_first_name", user.getFirstName());
        b("fc_user_last_name", user.getLastName());
        b("fc_user_email", user.getEmail());
        b("fc_user_phone", user.getPhone());
        b("fc_user_phone_country", user.getPhoneCountry());
        b("fc_user_ext_identifier", user.getExternalId());
        b("fc_user_restore_id", user.getRestoreId());
        b("fc_user_locale", user.getLocale());
        b("fc_user_jwt_id_token", user.getJwtIdToken());
    }

    public boolean bV() {
        Cursor cursor = null;
        boolean z = false;
        try {
            try {
                cursor = cs().query("user_meta", cR, "is_uploaded = 0", null, null, null, null, null);
                if (cursor.getCount() == 0) {
                    z = true;
                }
            } catch (Exception e) {
                com.freshchat.consumer.sdk.j.q.a(e);
            }
            return z;
        } finally {
            c(cursor);
        }
    }

    public void iu() {
        bu("fc_user_restore_id");
    }
}
