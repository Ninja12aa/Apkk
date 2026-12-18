package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.os.Parcel;
import android.os.SystemClock;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@21.3.0 */
/* loaded from: classes.dex */
public final class zzem extends zzf {
    private final zzel zza;
    private boolean zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzem(zzgd zzgdVar) {
        super(zzgdVar);
        Context zzaw = this.zzt.zzaw();
        this.zzt.zzf();
        this.zza = new zzel(this, zzaw, "google_app_measurement_local.db");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x015c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x015c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x015c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00fc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00db  */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r10v6, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean zzq(int i, byte[] bArr) {
        SQLiteDatabase sQLiteDatabase;
        boolean z;
        boolean z2;
        ?? r10;
        Cursor cursor;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        Cursor cursor2;
        boolean z7;
        Cursor cursor3;
        zzg();
        ?? r2 = 0;
        if (this.zzb) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("type", Integer.valueOf(i));
        contentValues.put("entry", bArr);
        this.zzt.zzf();
        int i2 = 0;
        int i3 = 5;
        for (int i4 = 5; i2 < i4; i4 = 5) {
            Cursor cursor4 = null;
            cursor4 = null;
            r8 = null;
            Cursor cursor5 = null;
            r8 = null;
            SQLiteDatabase sQLiteDatabase2 = null;
            try {
                sQLiteDatabase = zzh();
                if (sQLiteDatabase == null) {
                    this.zzb = true;
                    return r2;
                }
                try {
                    try {
                        sQLiteDatabase.beginTransaction();
                        r10 = sQLiteDatabase.rawQuery("select count(1) from messages", null);
                        long j = 0;
                        if (r10 != 0) {
                            try {
                                try {
                                    if (r10.moveToFirst()) {
                                        j = r10.getLong(r2);
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    cursor4 = r10;
                                    if (cursor4 != null) {
                                    }
                                    if (sQLiteDatabase != null) {
                                    }
                                    throw th;
                                }
                            } catch (SQLiteDatabaseLockedException unused) {
                                z5 = r2;
                                cursor5 = r10;
                                z = z5;
                                SystemClock.sleep(i3);
                                i3 += 20;
                                if (cursor5 != null) {
                                }
                                if (sQLiteDatabase == null) {
                                }
                                i2++;
                                r2 = z;
                            } catch (SQLiteFullException e) {
                                e = e;
                                z4 = r2;
                                cursor3 = r10;
                                z7 = z4;
                                sQLiteDatabase2 = sQLiteDatabase;
                                cursor = cursor3;
                                z = z7;
                                this.zzt.zzaA().zzd().zzb("Error writing entry; local database full", e);
                                this.zzb = true;
                                if (cursor != null) {
                                }
                                if (sQLiteDatabase2 == null) {
                                }
                                sQLiteDatabase2.close();
                                i2++;
                                r2 = z;
                            } catch (SQLiteException e2) {
                                e = e2;
                                z3 = r2;
                                z2 = true;
                                cursor2 = r10;
                                z6 = z3;
                                sQLiteDatabase2 = sQLiteDatabase;
                                r10 = cursor2;
                                z = z6;
                                if (sQLiteDatabase2 != null) {
                                }
                                this.zzt.zzaA().zzd().zzb("Error writing entry to local database", e);
                                this.zzb = z2;
                                if (r10 != 0) {
                                }
                                if (sQLiteDatabase2 == null) {
                                }
                                sQLiteDatabase2.close();
                                i2++;
                                r2 = z;
                            }
                        }
                        if (j >= 100000) {
                            this.zzt.zzaA().zzd().zza("Data loss, local db full");
                            long j2 = 100001 - j;
                            long delete = sQLiteDatabase.delete("messages", "rowid in (select rowid from messages order by rowid asc limit ?)", new String[]{Long.toString(j2)});
                            if (delete != j2) {
                                z5 = r2;
                                try {
                                    try {
                                        z2 = true;
                                    } catch (SQLiteDatabaseLockedException unused2) {
                                        cursor5 = r10;
                                        z = z5;
                                        SystemClock.sleep(i3);
                                        i3 += 20;
                                        if (cursor5 != null) {
                                            cursor5.close();
                                        }
                                        if (sQLiteDatabase == null) {
                                            sQLiteDatabase.close();
                                        }
                                        i2++;
                                        r2 = z;
                                    }
                                } catch (SQLiteFullException e3) {
                                    e = e3;
                                    z4 = z5;
                                    cursor3 = r10;
                                    z7 = z4;
                                    sQLiteDatabase2 = sQLiteDatabase;
                                    cursor = cursor3;
                                    z = z7;
                                    this.zzt.zzaA().zzd().zzb("Error writing entry; local database full", e);
                                    this.zzb = true;
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    if (sQLiteDatabase2 == null) {
                                        i2++;
                                        r2 = z;
                                    }
                                    sQLiteDatabase2.close();
                                    i2++;
                                    r2 = z;
                                } catch (SQLiteException e4) {
                                    e = e4;
                                    z3 = z5;
                                    z2 = true;
                                    cursor2 = r10;
                                    z6 = z3;
                                    sQLiteDatabase2 = sQLiteDatabase;
                                    r10 = cursor2;
                                    z = z6;
                                    if (sQLiteDatabase2 != null) {
                                        try {
                                            if (sQLiteDatabase2.inTransaction()) {
                                                sQLiteDatabase2.endTransaction();
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            sQLiteDatabase = sQLiteDatabase2;
                                            cursor4 = r10;
                                            if (cursor4 != null) {
                                                cursor4.close();
                                            }
                                            if (sQLiteDatabase != null) {
                                                sQLiteDatabase.close();
                                            }
                                            throw th;
                                        }
                                    }
                                    this.zzt.zzaA().zzd().zzb("Error writing entry to local database", e);
                                    this.zzb = z2;
                                    if (r10 != 0) {
                                        r10.close();
                                    }
                                    if (sQLiteDatabase2 == null) {
                                        i2++;
                                        r2 = z;
                                    }
                                    sQLiteDatabase2.close();
                                    i2++;
                                    r2 = z;
                                }
                                try {
                                    this.zzt.zzaA().zzd().zzd("Different delete count than expected in local db. expected, received, difference", Long.valueOf(j2), Long.valueOf(delete), Long.valueOf(j2 - delete));
                                    z5 = z5;
                                    sQLiteDatabase.insertOrThrow("messages", null, contentValues);
                                    sQLiteDatabase.setTransactionSuccessful();
                                    sQLiteDatabase.endTransaction();
                                    if (r10 != 0) {
                                        r10.close();
                                    }
                                    sQLiteDatabase.close();
                                    return z2;
                                } catch (SQLiteFullException e5) {
                                    e = e5;
                                    cursor3 = r10;
                                    z7 = z5;
                                    sQLiteDatabase2 = sQLiteDatabase;
                                    cursor = cursor3;
                                    z = z7;
                                    this.zzt.zzaA().zzd().zzb("Error writing entry; local database full", e);
                                    this.zzb = true;
                                    if (cursor != null) {
                                    }
                                    if (sQLiteDatabase2 == null) {
                                    }
                                    sQLiteDatabase2.close();
                                    i2++;
                                    r2 = z;
                                } catch (SQLiteException e6) {
                                    e = e6;
                                    cursor2 = r10;
                                    z6 = z5;
                                    sQLiteDatabase2 = sQLiteDatabase;
                                    r10 = cursor2;
                                    z = z6;
                                    if (sQLiteDatabase2 != null) {
                                    }
                                    this.zzt.zzaA().zzd().zzb("Error writing entry to local database", e);
                                    this.zzb = z2;
                                    if (r10 != 0) {
                                    }
                                    if (sQLiteDatabase2 == null) {
                                    }
                                    sQLiteDatabase2.close();
                                    i2++;
                                    r2 = z;
                                }
                            }
                        }
                        z5 = r2;
                        z2 = true;
                        sQLiteDatabase.insertOrThrow("messages", null, contentValues);
                        sQLiteDatabase.setTransactionSuccessful();
                        sQLiteDatabase.endTransaction();
                        if (r10 != 0) {
                        }
                        sQLiteDatabase.close();
                        return z2;
                    } catch (Throwable th3) {
                        th = th3;
                        if (cursor4 != null) {
                        }
                        if (sQLiteDatabase != null) {
                        }
                        throw th;
                    }
                } catch (SQLiteDatabaseLockedException unused3) {
                    z = r2;
                } catch (SQLiteFullException e7) {
                    e = e7;
                    z7 = r2;
                    cursor3 = null;
                } catch (SQLiteException e8) {
                    e = e8;
                    z6 = r2;
                    z2 = true;
                    cursor2 = null;
                }
            } catch (SQLiteDatabaseLockedException unused4) {
                z = r2;
                sQLiteDatabase = null;
            } catch (SQLiteFullException e9) {
                e = e9;
                z = r2;
                cursor = null;
            } catch (SQLiteException e10) {
                e = e10;
                z = r2;
                z2 = true;
                r10 = 0;
            } catch (Throwable th4) {
                th = th4;
                sQLiteDatabase = null;
            }
        }
        boolean z8 = r2;
        this.zzt.zzaA().zzj().zza("Failed to write entry to local database");
        return z8;
    }

    @Override // com.google.android.gms.measurement.internal.zzf
    protected final boolean zzf() {
        return false;
    }

    final SQLiteDatabase zzh() {
        if (this.zzb) {
            return null;
        }
        SQLiteDatabase writableDatabase = this.zza.getWritableDatabase();
        if (writableDatabase != null) {
            return writableDatabase;
        }
        this.zzb = true;
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0221  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List zzi(int i) {
        int i2;
        SQLiteDatabase sQLiteDatabase;
        Cursor cursor;
        Cursor cursor2;
        long j;
        String str;
        String[] strArr;
        Parcel obtain;
        zzlk zzlkVar;
        zzac zzacVar;
        zzg();
        Cursor cursor3 = null;
        if (this.zzb) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (!zzl()) {
            return arrayList;
        }
        int i3 = 5;
        for (0; i2 < 5; i2 + 1) {
            try {
                sQLiteDatabase = zzh();
                if (sQLiteDatabase == null) {
                    this.zzb = true;
                    return null;
                }
                try {
                    sQLiteDatabase.beginTransaction();
                    try {
                        cursor2 = sQLiteDatabase.query("messages", new String[]{"rowid"}, "type=?", new String[]{"3"}, null, null, "rowid desc", "1");
                        try {
                            long j2 = -1;
                            if (cursor2.moveToFirst()) {
                                j = cursor2.getLong(0);
                                cursor2.close();
                            } else {
                                cursor2.close();
                                j = -1;
                            }
                            if (j != -1) {
                                str = "rowid<?";
                                strArr = new String[]{String.valueOf(j)};
                            } else {
                                str = null;
                                strArr = null;
                            }
                            cursor = sQLiteDatabase.query("messages", new String[]{"rowid", "type", "entry"}, str, strArr, null, null, "rowid asc", Integer.toString(100));
                            while (cursor.moveToNext()) {
                                try {
                                    j2 = cursor.getLong(0);
                                    int i4 = cursor.getInt(1);
                                    byte[] blob = cursor.getBlob(2);
                                    if (i4 == 0) {
                                        obtain = Parcel.obtain();
                                        try {
                                            try {
                                                obtain.unmarshall(blob, 0, blob.length);
                                                obtain.setDataPosition(0);
                                                zzau createFromParcel = zzau.CREATOR.createFromParcel(obtain);
                                                if (createFromParcel != null) {
                                                    arrayList.add(createFromParcel);
                                                }
                                            } catch (SafeParcelReader.ParseException unused) {
                                                this.zzt.zzaA().zzd().zza("Failed to load event from local database");
                                                obtain.recycle();
                                            }
                                        } finally {
                                        }
                                    } else if (i4 == 1) {
                                        obtain = Parcel.obtain();
                                        try {
                                            try {
                                                obtain.unmarshall(blob, 0, blob.length);
                                                obtain.setDataPosition(0);
                                                zzlkVar = zzlk.CREATOR.createFromParcel(obtain);
                                            } catch (SafeParcelReader.ParseException unused2) {
                                                this.zzt.zzaA().zzd().zza("Failed to load user property from local database");
                                                obtain.recycle();
                                                zzlkVar = null;
                                            }
                                            if (zzlkVar != null) {
                                                arrayList.add(zzlkVar);
                                            }
                                        } finally {
                                        }
                                    } else if (i4 == 2) {
                                        obtain = Parcel.obtain();
                                        try {
                                            try {
                                                obtain.unmarshall(blob, 0, blob.length);
                                                obtain.setDataPosition(0);
                                                zzacVar = zzac.CREATOR.createFromParcel(obtain);
                                            } catch (SafeParcelReader.ParseException unused3) {
                                                this.zzt.zzaA().zzd().zza("Failed to load conditional user property from local database");
                                                obtain.recycle();
                                                zzacVar = null;
                                            }
                                            if (zzacVar != null) {
                                                arrayList.add(zzacVar);
                                            }
                                        } finally {
                                        }
                                    } else if (i4 == 3) {
                                        this.zzt.zzaA().zzk().zza("Skipping app launch break");
                                    } else {
                                        this.zzt.zzaA().zzd().zza("Unknown record type in local database");
                                    }
                                } catch (SQLiteDatabaseLockedException unused4) {
                                    SystemClock.sleep(i3);
                                    i3 += 20;
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    i2 = sQLiteDatabase == null ? i2 + 1 : 0;
                                    sQLiteDatabase.close();
                                } catch (SQLiteFullException e) {
                                    e = e;
                                    this.zzt.zzaA().zzd().zzb("Error reading entries from local database", e);
                                    this.zzb = true;
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    if (sQLiteDatabase == null) {
                                    }
                                    sQLiteDatabase.close();
                                } catch (SQLiteException e2) {
                                    e = e2;
                                    if (sQLiteDatabase != null) {
                                        try {
                                            if (sQLiteDatabase.inTransaction()) {
                                                sQLiteDatabase.endTransaction();
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                            cursor3 = cursor;
                                            if (cursor3 != null) {
                                                cursor3.close();
                                            }
                                            if (sQLiteDatabase != null) {
                                                sQLiteDatabase.close();
                                            }
                                            throw th;
                                        }
                                    }
                                    this.zzt.zzaA().zzd().zzb("Error reading entries from local database", e);
                                    this.zzb = true;
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    if (sQLiteDatabase == null) {
                                    }
                                    sQLiteDatabase.close();
                                }
                            }
                            if (sQLiteDatabase.delete("messages", "rowid <= ?", new String[]{Long.toString(j2)}) < arrayList.size()) {
                                this.zzt.zzaA().zzd().zza("Fewer entries removed from local database than expected");
                            }
                            sQLiteDatabase.setTransactionSuccessful();
                            sQLiteDatabase.endTransaction();
                            cursor.close();
                            sQLiteDatabase.close();
                            return arrayList;
                        } catch (Throwable th2) {
                            th = th2;
                            if (cursor2 != null) {
                                cursor2.close();
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        cursor2 = null;
                    }
                } catch (SQLiteDatabaseLockedException unused5) {
                    cursor = null;
                } catch (SQLiteFullException e3) {
                    e = e3;
                    cursor = null;
                } catch (SQLiteException e4) {
                    e = e4;
                    cursor = null;
                } catch (Throwable th4) {
                    th = th4;
                    if (cursor3 != null) {
                    }
                    if (sQLiteDatabase != null) {
                    }
                    throw th;
                }
            } catch (SQLiteDatabaseLockedException unused6) {
                sQLiteDatabase = null;
                cursor = null;
            } catch (SQLiteFullException e5) {
                e = e5;
                sQLiteDatabase = null;
                cursor = null;
            } catch (SQLiteException e6) {
                e = e6;
                sQLiteDatabase = null;
                cursor = null;
            } catch (Throwable th5) {
                th = th5;
                sQLiteDatabase = null;
            }
        }
        this.zzt.zzaA().zzk().zza("Failed to read events from database in reasonable time");
        return null;
    }

    public final void zzj() {
        int delete;
        zzg();
        try {
            SQLiteDatabase zzh = zzh();
            if (zzh == null || (delete = zzh.delete("messages", null, null)) <= 0) {
                return;
            }
            this.zzt.zzaA().zzj().zzb("Reset local analytics data. records", Integer.valueOf(delete));
        } catch (SQLiteException e) {
            this.zzt.zzaA().zzd().zzb("Error resetting local analytics data. error", e);
        }
    }

    public final boolean zzk() {
        return zzq(3, new byte[0]);
    }

    final boolean zzl() {
        Context zzaw = this.zzt.zzaw();
        this.zzt.zzf();
        return zzaw.getDatabasePath("google_app_measurement_local.db").exists();
    }

    public final boolean zzm() {
        int i;
        zzg();
        if (!this.zzb && zzl()) {
            int i2 = 5;
            for (0; i < 5; i + 1) {
                SQLiteDatabase sQLiteDatabase = null;
                try {
                    try {
                        SQLiteDatabase zzh = zzh();
                        if (zzh == null) {
                            this.zzb = true;
                            return false;
                        }
                        zzh.beginTransaction();
                        zzh.delete("messages", "type == ?", new String[]{Integer.toString(3)});
                        zzh.setTransactionSuccessful();
                        zzh.endTransaction();
                        zzh.close();
                        return true;
                    } catch (SQLiteDatabaseLockedException unused) {
                        SystemClock.sleep(i2);
                        i2 += 20;
                        i = 0 == 0 ? i + 1 : 0;
                        sQLiteDatabase.close();
                    }
                } catch (SQLiteFullException e) {
                    this.zzt.zzaA().zzd().zzb("Error deleting app launch break from local database", e);
                    this.zzb = true;
                    if (0 == 0) {
                    }
                    sQLiteDatabase.close();
                } catch (SQLiteException e2) {
                    if (0 != 0) {
                        try {
                            if (sQLiteDatabase.inTransaction()) {
                                sQLiteDatabase.endTransaction();
                            }
                        } catch (Throwable th) {
                            if (0 != 0) {
                                sQLiteDatabase.close();
                            }
                            throw th;
                        }
                    }
                    this.zzt.zzaA().zzd().zzb("Error deleting app launch break from local database", e2);
                    this.zzb = true;
                    if (0 != 0) {
                        sQLiteDatabase.close();
                    }
                }
            }
            this.zzt.zzaA().zzk().zza("Error deleting app launch break from local database in reasonable time");
        }
        return false;
    }

    public final boolean zzn(zzac zzacVar) {
        byte[] zzap = this.zzt.zzv().zzap(zzacVar);
        if (zzap.length > 131072) {
            this.zzt.zzaA().zzh().zza("Conditional user property too long for local database. Sending directly to service");
            return false;
        }
        return zzq(2, zzap);
    }

    public final boolean zzo(zzau zzauVar) {
        Parcel obtain = Parcel.obtain();
        zzav.zza(zzauVar, obtain, 0);
        byte[] marshall = obtain.marshall();
        obtain.recycle();
        if (marshall.length > 131072) {
            this.zzt.zzaA().zzh().zza("Event is too long for local database. Sending event directly to service");
            return false;
        }
        return zzq(0, marshall);
    }

    public final boolean zzp(zzlk zzlkVar) {
        Parcel obtain = Parcel.obtain();
        zzll.zza(zzlkVar, obtain, 0);
        byte[] marshall = obtain.marshall();
        obtain.recycle();
        if (marshall.length > 131072) {
            this.zzt.zzaA().zzh().zza("User property too long for local database. Sending directly to service");
            return false;
        }
        return zzq(1, marshall);
    }
}
