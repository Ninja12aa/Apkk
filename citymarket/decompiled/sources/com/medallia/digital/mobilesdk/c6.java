package com.medallia.digital.mobilesdk;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes3.dex */
public class c6 extends g1<f6> {

    /* renamed from: a, reason: collision with root package name */
    private static final String f23153a = "quarantineRules";

    class a extends HashMap<String, String> {
        a() {
            put("ruleId", "TEXT");
            put("expirationTime", "INTEGER");
            put("status", "INTEGER");
        }
    }

    static /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f23155a;

        static {
            int[] iArr = new int[d.values().length];
            f23155a = iArr;
            try {
                iArr[d.ASC_EXPIRATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    private static class c {

        /* renamed from: a, reason: collision with root package name */
        private static final String f23156a = "ruleId";

        /* renamed from: b, reason: collision with root package name */
        private static final String f23157b = "expirationTime";

        /* renamed from: c, reason: collision with root package name */
        private static final String f23158c = "status";

        private c() {
        }
    }

    enum d {
        ASC_EXPIRATION
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.g1
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ContentValues b(f6 f6Var) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("ruleId", f6Var.f23428a);
        contentValues.put("expirationTime", f6Var.f23429b);
        Boolean bool = f6Var.f23430c;
        contentValues.put("status", Integer.valueOf((bool == null || !bool.booleanValue()) ? 0 : 1));
        return contentValues;
    }

    @Override // com.medallia.digital.mobilesdk.g1
    protected long b() {
        try {
            return DatabaseUtils.queryNumEntries(e1.a().getWritableDatabase(), f23153a);
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return 0L;
        }
    }

    @Override // com.medallia.digital.mobilesdk.g1
    protected ArrayList<f6> c(Object... objArr) {
        ArrayList<f6> arrayList = new ArrayList<>();
        Cursor query = e1.a().getReadableDatabase().query(d(), null, null, null, null, null, null);
        if (query != null) {
            if (query.moveToFirst()) {
                do {
                    arrayList.add(new f6(query.getString(query.getColumnIndex("ruleId")), Long.valueOf(query.getLong(query.getColumnIndex("expirationTime"))), Boolean.valueOf(query.getInt(query.getColumnIndex("status")) == 1)));
                } while (query.moveToNext());
            }
            query.close();
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.g1
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public f6 b(Object... objArr) {
        Object obj;
        f6 f6Var = null;
        if (objArr != null && objArr.length > 0 && (obj = objArr[0]) != null && (obj instanceof d)) {
            Cursor query = b.f23155a[((d) obj).ordinal()] != 1 ? null : e1.a().getReadableDatabase().query(d(), null, null, null, null, null, "expirationTime ASC");
            if (query != null) {
                if (query.moveToFirst()) {
                    do {
                        f6Var = new f6(query.getString(query.getColumnIndex("ruleId")), Long.valueOf(query.getLong(query.getColumnIndex("expirationTime"))), Boolean.valueOf(query.getInt(query.getColumnIndex("status")) == 1));
                    } while (query.moveToNext());
                }
                query.close();
            }
        }
        return f6Var;
    }

    @Override // com.medallia.digital.mobilesdk.g1
    protected boolean a(Object... objArr) {
        return false;
    }

    @Override // com.medallia.digital.mobilesdk.g1
    protected HashMap<String, String> c() {
        return new a();
    }

    @Override // com.medallia.digital.mobilesdk.g1
    protected String d() {
        return f23153a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.g1
    /* renamed from: b, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public boolean d(f6 f6Var) {
        return e1.a().getWritableDatabase().update(d(), b(f6Var), "ruleId=?", new String[]{f6Var.b()}) > 0 || super.c((c6) f6Var);
    }
}
