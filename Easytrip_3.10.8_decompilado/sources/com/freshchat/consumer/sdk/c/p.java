package com.freshchat.consumer.sdk.c;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.freshchat.consumer.sdk.beans.BHWeekDays;
import com.freshchat.consumer.sdk.beans.BHWorkingDays;
import com.freshchat.consumer.sdk.beans.BusinessHours;
import com.freshchat.consumer.sdk.beans.OperatingHoursResponse;
import com.freshchat.consumer.sdk.j.ab;
import com.freshchat.consumer.sdk.j.ai;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes3.dex */
public class p extends b {
    private static final String[] jJ = new com.freshchat.consumer.sdk.c.a.o().cR();

    public p(Context context) {
        super(context);
    }

    private ContentValues a(BusinessHours businessHours) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("_id", Long.valueOf(businessHours.getOperatingHoursId()));
        contentValues.put("name", businessHours.getName());
        contentValues.put("timezone", businessHours.getTimezone());
        if (businessHours.getWeekDaysBH() != null) {
            contentValues.put("days_bh", ab.in().toJson(businessHours.getWeekDaysBH()));
        }
        if (businessHours.getWorkingDays() != null) {
            contentValues.put("days_working", ab.in().toJson(businessHours.getWorkingDays()));
        }
        contentValues.put("enabled", Integer.valueOf(businessHours.isEnabled() ? 1 : 0));
        contentValues.put("default_bh", Integer.valueOf(businessHours.isDefaultBhr() ? 1 : 0));
        contentValues.put("bh_type", businessHours.getOperatingHoursType());
        return contentValues;
    }

    private BusinessHours m(Cursor cursor, Map<String, Integer> map) {
        if (!d(cursor)) {
            return null;
        }
        BusinessHours businessHours = new BusinessHours();
        businessHours.setOperatingHoursId(cursor.getLong(map.get("_id").intValue()));
        businessHours.setName(cursor.getString(map.get("name").intValue()));
        businessHours.setTimezone(cursor.getString(map.get("timezone").intValue()));
        businessHours.setWeekDaysBH((BHWeekDays) ab.in().fromJson(cursor.getString(map.get("days_bh").intValue()), BHWeekDays.class));
        businessHours.setWorkingDays((BHWorkingDays) ab.in().fromJson(cursor.getString(map.get("days_working").intValue()), BHWorkingDays.class));
        businessHours.setEnabled(cursor.getInt(map.get("enabled").intValue()) == 1);
        businessHours.setDefaultBhr(cursor.getInt(map.get("default_bh").intValue()) == 1);
        businessHours.setOperatingHoursType(cursor.getString(map.get("bh_type").intValue()));
        return businessHours;
    }

    public BusinessHours D(long j) {
        Cursor cursor;
        Cursor cursor2 = null;
        r0 = null;
        BusinessHours businessHours = null;
        try {
            cursor = cs().query("business_hours", jJ, "_id=? AND enabled=1", new String[]{Long.toString(j)}, null, null, null);
            try {
                try {
                    if (b(cursor)) {
                        businessHours = m(cursor, a(cursor));
                    }
                } catch (Exception e) {
                    e = e;
                    com.freshchat.consumer.sdk.j.q.a(e);
                    c(cursor);
                    return businessHours;
                }
            } catch (Throwable th) {
                th = th;
                cursor2 = cursor;
                c(cursor2);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            cursor = null;
        } catch (Throwable th2) {
            th = th2;
            c(cursor2);
            throw th;
        }
        c(cursor);
        return businessHours;
    }

    @Override // com.freshchat.consumer.sdk.c.b
    protected Map<String, Integer> a(Cursor cursor) {
        HashMap hashMap = new HashMap();
        if (d(cursor)) {
            hashMap.put("_id", Integer.valueOf(cursor.getColumnIndex("_id")));
            hashMap.put("name", Integer.valueOf(cursor.getColumnIndex("name")));
            hashMap.put("timezone", Integer.valueOf(cursor.getColumnIndex("timezone")));
            hashMap.put("days_bh", Integer.valueOf(cursor.getColumnIndex("days_bh")));
            hashMap.put("days_working", Integer.valueOf(cursor.getColumnIndex("days_working")));
            hashMap.put("enabled", Integer.valueOf(cursor.getColumnIndex("enabled")));
            hashMap.put("default_bh", Integer.valueOf(cursor.getColumnIndex("default_bh")));
            hashMap.put("bh_type", Integer.valueOf(cursor.getColumnIndex("bh_type")));
        }
        return hashMap;
    }

    public void a(OperatingHoursResponse operatingHoursResponse) {
        SQLiteDatabase cs = cs();
        cs.beginTransaction();
        try {
            try {
                cs.delete("business_hours", null, null);
                if (com.freshchat.consumer.sdk.j.k.a(operatingHoursResponse.getOperatingHours())) {
                    Iterator<BusinessHours> it = operatingHoursResponse.getOperatingHours().iterator();
                    while (it.hasNext()) {
                        cs.insert("business_hours", null, a(it.next()));
                    }
                }
                cs.setTransactionSuccessful();
            } catch (Exception unused) {
                ai.e("FRESHCHAT_WARNING", com.freshchat.consumer.sdk.b.c.BUSINESS_HOURS_UPDATE_FAILED.toString());
            }
        } finally {
            cs.endTransaction();
        }
    }

    public BusinessHours fm() {
        Cursor cursor;
        Throwable th;
        BusinessHours businessHours = null;
        try {
            try {
                cursor = cs().query("business_hours", jJ, "default_bh=1 AND enabled=1", null, null, null, null);
                try {
                    if (b(cursor)) {
                        businessHours = m(cursor, a(cursor));
                    }
                } catch (Exception e) {
                    e = e;
                    com.freshchat.consumer.sdk.j.q.a(e);
                    c(cursor);
                    return businessHours;
                }
            } catch (Throwable th2) {
                th = th2;
                c(cursor);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            cursor = null;
        } catch (Throwable th3) {
            cursor = null;
            th = th3;
            c(cursor);
            throw th;
        }
        c(cursor);
        return businessHours;
    }
}
