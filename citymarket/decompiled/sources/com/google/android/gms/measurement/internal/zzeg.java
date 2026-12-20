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
import com.genexus.android.websockets.WebSocketClient;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class zzeg extends zzf {
    private final zzef zza;
    private boolean zzb;

    zzeg(zzfp zzfpVar) {
        super(zzfpVar);
        Context zzax = this.zzs.zzax();
        this.zzs.zzc();
        this.zza = new zzef(this, zzax, "google_app_measurement_local.db");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0135  */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v10, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean zzq(int i10, byte[] bArr) {
        SQLiteDatabase sQLiteDatabase;
        ?? r10;
        Cursor cursor;
        zzg();
        ?? r22 = 0;
        if (this.zzb) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("type", Integer.valueOf(i10));
        contentValues.put("entry", bArr);
        this.zzs.zzc();
        int i11 = 0;
        int i12 = 5;
        for (int i13 = 5; i11 < i13; i13 = 5) {
            Cursor cursor2 = null;
            cursor2 = null;
            cursor2 = null;
            r8 = null;
            SQLiteDatabase sQLiteDatabase2 = null;
            try {
                sQLiteDatabase = zzo();
                try {
                    if (sQLiteDatabase == null) {
                        this.zzb = true;
                        return r22;
                    }
                    sQLiteDatabase.beginTransaction();
                    r10 = sQLiteDatabase.rawQuery("select count(1) from messages", null);
                    long j10 = 0;
                    if (r10 != 0) {
                        try {
                            if (r10.moveToFirst()) {
                                j10 = r10.getLong(r22);
                            }
                        } catch (SQLiteDatabaseLockedException unused) {
                            cursor2 = r10;
                            try {
                                SystemClock.sleep(i12);
                                i12 += 20;
                                if (cursor2 != null) {
                                    cursor2.close();
                                }
                                if (sQLiteDatabase != null) {
                                    sQLiteDatabase.close();
                                }
                                i11++;
                                r22 = 0;
                            } catch (Throwable th) {
                                th = th;
                                if (cursor2 != null) {
                                    cursor2.close();
                                }
                                if (sQLiteDatabase != null) {
                                    sQLiteDatabase.close();
                                }
                                throw th;
                            }
                        } catch (SQLiteFullException e10) {
                            e = e10;
                            sQLiteDatabase2 = sQLiteDatabase;
                            cursor = r10;
                            this.zzs.zzau().zzb().zzb("Error writing entry; local database full", e);
                            this.zzb = true;
                            if (cursor != null) {
                                cursor.close();
                            }
                            if (sQLiteDatabase2 == null) {
                                i11++;
                                r22 = 0;
                            }
                            sQLiteDatabase2.close();
                            i11++;
                            r22 = 0;
                        } catch (SQLiteException e11) {
                            e = e11;
                            sQLiteDatabase2 = sQLiteDatabase;
                            r10 = r10;
                            if (sQLiteDatabase2 != null) {
                                try {
                                    if (sQLiteDatabase2.inTransaction()) {
                                        sQLiteDatabase2.endTransaction();
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    sQLiteDatabase = sQLiteDatabase2;
                                    cursor2 = r10;
                                    if (cursor2 != null) {
                                    }
                                    if (sQLiteDatabase != null) {
                                    }
                                    throw th;
                                }
                            }
                            this.zzs.zzau().zzb().zzb("Error writing entry to local database", e);
                            this.zzb = true;
                            if (r10 != 0) {
                                r10.close();
                            }
                            if (sQLiteDatabase2 == null) {
                                i11++;
                                r22 = 0;
                            }
                            sQLiteDatabase2.close();
                            i11++;
                            r22 = 0;
                        } catch (Throwable th3) {
                            th = th3;
                            cursor2 = r10;
                            if (cursor2 != null) {
                            }
                            if (sQLiteDatabase != null) {
                            }
                            throw th;
                        }
                    }
                    if (j10 >= 100000) {
                        this.zzs.zzau().zzb().zza("Data loss, local db full");
                        long j11 = 100001 - j10;
                        String[] strArr = new String[1];
                        strArr[r22] = Long.toString(j11);
                        long delete = sQLiteDatabase.delete("messages", "rowid in (select rowid from messages order by rowid asc limit ?)", strArr);
                        if (delete != j11) {
                            this.zzs.zzau().zzb().zzd("Different delete count than expected in local db. expected, received, difference", Long.valueOf(j11), Long.valueOf(delete), Long.valueOf(j11 - delete));
                        }
                    }
                    sQLiteDatabase.insertOrThrow("messages", null, contentValues);
                    sQLiteDatabase.setTransactionSuccessful();
                    sQLiteDatabase.endTransaction();
                    if (r10 != 0) {
                        r10.close();
                    }
                    sQLiteDatabase.close();
                    return true;
                } catch (SQLiteDatabaseLockedException unused2) {
                } catch (SQLiteFullException e12) {
                    e = e12;
                    r10 = 0;
                } catch (SQLiteException e13) {
                    e = e13;
                    r10 = 0;
                }
            } catch (SQLiteDatabaseLockedException unused3) {
                sQLiteDatabase = null;
            } catch (SQLiteFullException e14) {
                e = e14;
                cursor = null;
            } catch (SQLiteException e15) {
                e = e15;
                r10 = 0;
            } catch (Throwable th4) {
                th = th4;
                sQLiteDatabase = null;
                if (cursor2 != null) {
                }
                if (sQLiteDatabase != null) {
                }
                throw th;
            }
        }
        this.zzs.zzau().zzk().zza("Failed to write entry to local database");
        return false;
    }

    @Override // com.google.android.gms.measurement.internal.zzf
    protected final boolean zze() {
        return false;
    }

    public final void zzh() {
        int delete;
        zzg();
        try {
            SQLiteDatabase zzo = zzo();
            if (zzo == null || (delete = zzo.delete("messages", null, null)) <= 0) {
                return;
            }
            this.zzs.zzau().zzk().zzb("Reset local analytics data. records", Integer.valueOf(delete));
        } catch (SQLiteException e10) {
            this.zzs.zzau().zzb().zzb("Error resetting local analytics data. error", e10);
        }
    }

    public final boolean zzi(zzas zzasVar) {
        Parcel obtain = Parcel.obtain();
        zzat.zza(zzasVar, obtain, 0);
        byte[] marshall = obtain.marshall();
        obtain.recycle();
        if (marshall.length <= 131072) {
            return zzq(0, marshall);
        }
        this.zzs.zzau().zzc().zza("Event is too long for local database. Sending event directly to service");
        return false;
    }

    public final boolean zzj(zzkl zzklVar) {
        Parcel obtain = Parcel.obtain();
        zzkm.zza(zzklVar, obtain, 0);
        byte[] marshall = obtain.marshall();
        obtain.recycle();
        if (marshall.length <= 131072) {
            return zzq(1, marshall);
        }
        this.zzs.zzau().zzc().zza("User property too long for local database. Sending directly to service");
        return false;
    }

    public final boolean zzk(zzaa zzaaVar) {
        byte[] zzX = this.zzs.zzl().zzX(zzaaVar);
        if (zzX.length <= 131072) {
            return zzq(2, zzX);
        }
        this.zzs.zzau().zzc().zza("Conditional user property too long for local database. Sending directly to service");
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:198:0x01fe A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x026a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x026a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x026a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0218 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0276  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<AbstractSafeParcelable> zzl(int i10) {
        SQLiteDatabase sQLiteDatabase;
        Cursor cursor;
        SQLiteDatabase sQLiteDatabase2;
        Cursor cursor2;
        long j10;
        String str;
        String[] strArr;
        Parcel obtain;
        SafeParcelable safeParcelable;
        zzek zzb;
        String str2;
        zzg();
        Cursor cursor3 = null;
        if (this.zzb) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (!zzp()) {
            return arrayList;
        }
        int i11 = 0;
        int i12 = 5;
        for (int i13 = 5; i11 < i13; i13 = 5) {
            try {
                SQLiteDatabase zzo = zzo();
                if (zzo == null) {
                    this.zzb = true;
                    return null;
                }
                try {
                    zzo.beginTransaction();
                    try {
                        try {
                            cursor2 = zzo.query("messages", new String[]{"rowid"}, "type=?", new String[]{"3"}, null, null, "rowid desc", WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
                        } catch (Throwable th) {
                            th = th;
                            sQLiteDatabase2 = zzo;
                            cursor2 = null;
                            if (cursor2 != null) {
                                try {
                                    cursor2.close();
                                } catch (SQLiteDatabaseLockedException unused) {
                                    cursor = null;
                                    sQLiteDatabase = sQLiteDatabase2;
                                    SystemClock.sleep(i12);
                                    i12 += 20;
                                    if (cursor != null) {
                                    }
                                    if (sQLiteDatabase == null) {
                                    }
                                    sQLiteDatabase.close();
                                    i11++;
                                } catch (SQLiteFullException e10) {
                                    e = e10;
                                    cursor = null;
                                    sQLiteDatabase = sQLiteDatabase2;
                                    this.zzs.zzau().zzb().zzb("Error reading entries from local database", e);
                                    this.zzb = true;
                                    if (cursor != null) {
                                    }
                                    if (sQLiteDatabase == null) {
                                    }
                                    sQLiteDatabase.close();
                                    i11++;
                                } catch (SQLiteException e11) {
                                    e = e11;
                                    cursor = null;
                                    sQLiteDatabase = sQLiteDatabase2;
                                    if (sQLiteDatabase != null) {
                                    }
                                    this.zzs.zzau().zzb().zzb("Error reading entries from local database", e);
                                    this.zzb = true;
                                    if (cursor != null) {
                                    }
                                    if (sQLiteDatabase == null) {
                                    }
                                    sQLiteDatabase.close();
                                    i11++;
                                } catch (Throwable th2) {
                                    th = th2;
                                    sQLiteDatabase = sQLiteDatabase2;
                                    if (cursor3 != null) {
                                    }
                                    if (sQLiteDatabase != null) {
                                    }
                                    throw th;
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        sQLiteDatabase2 = zzo;
                    }
                    try {
                        long j11 = -1;
                        if (cursor2.moveToFirst()) {
                            j10 = cursor2.getLong(0);
                            try {
                                cursor2.close();
                            } catch (SQLiteDatabaseLockedException unused2) {
                                sQLiteDatabase2 = zzo;
                                cursor = null;
                                sQLiteDatabase = sQLiteDatabase2;
                                SystemClock.sleep(i12);
                                i12 += 20;
                                if (cursor != null) {
                                }
                                if (sQLiteDatabase == null) {
                                }
                                sQLiteDatabase.close();
                                i11++;
                            } catch (SQLiteFullException e12) {
                                e = e12;
                                sQLiteDatabase2 = zzo;
                                cursor = null;
                                sQLiteDatabase = sQLiteDatabase2;
                                this.zzs.zzau().zzb().zzb("Error reading entries from local database", e);
                                this.zzb = true;
                                if (cursor != null) {
                                }
                                if (sQLiteDatabase == null) {
                                }
                                sQLiteDatabase.close();
                                i11++;
                            } catch (SQLiteException e13) {
                                e = e13;
                                sQLiteDatabase2 = zzo;
                                cursor = null;
                                sQLiteDatabase = sQLiteDatabase2;
                                if (sQLiteDatabase != null) {
                                }
                                this.zzs.zzau().zzb().zzb("Error reading entries from local database", e);
                                this.zzb = true;
                                if (cursor != null) {
                                }
                                if (sQLiteDatabase == null) {
                                }
                                sQLiteDatabase.close();
                                i11++;
                            } catch (Throwable th4) {
                                th = th4;
                                sQLiteDatabase2 = zzo;
                                sQLiteDatabase = sQLiteDatabase2;
                                if (cursor3 != null) {
                                }
                                if (sQLiteDatabase != null) {
                                }
                                throw th;
                            }
                        } else {
                            cursor2.close();
                            j10 = -1;
                        }
                        if (j10 != -1) {
                            str = "rowid<?";
                            strArr = new String[]{String.valueOf(j10)};
                        } else {
                            str = null;
                            strArr = null;
                        }
                        cursor = zzo.query("messages", new String[]{"rowid", "type", "entry"}, str, strArr, null, null, "rowid asc", Integer.toString(100));
                        while (cursor.moveToNext()) {
                            try {
                                j11 = cursor.getLong(0);
                                int i14 = cursor.getInt(1);
                                byte[] blob = cursor.getBlob(2);
                                if (i14 == 0) {
                                    obtain = Parcel.obtain();
                                    try {
                                        try {
                                            obtain.unmarshall(blob, 0, blob.length);
                                            obtain.setDataPosition(0);
                                            safeParcelable = (zzas) zzas.CREATOR.createFromParcel(obtain);
                                        } catch (SafeParcelReader.ParseException unused3) {
                                            this.zzs.zzau().zzb().zza("Failed to load event from local database");
                                            obtain.recycle();
                                        }
                                        if (safeParcelable != null) {
                                        }
                                    } finally {
                                    }
                                } else if (i14 == 1) {
                                    obtain = Parcel.obtain();
                                    try {
                                        try {
                                            obtain.unmarshall(blob, 0, blob.length);
                                            obtain.setDataPosition(0);
                                            safeParcelable = (zzkl) zzkl.CREATOR.createFromParcel(obtain);
                                        } finally {
                                        }
                                    } catch (SafeParcelReader.ParseException unused4) {
                                        this.zzs.zzau().zzb().zza("Failed to load user property from local database");
                                        obtain.recycle();
                                        safeParcelable = null;
                                    }
                                    if (safeParcelable != null) {
                                    }
                                } else if (i14 == 2) {
                                    obtain = Parcel.obtain();
                                    try {
                                        try {
                                            obtain.unmarshall(blob, 0, blob.length);
                                            obtain.setDataPosition(0);
                                            safeParcelable = (zzaa) zzaa.CREATOR.createFromParcel(obtain);
                                        } finally {
                                        }
                                    } catch (SafeParcelReader.ParseException unused5) {
                                        this.zzs.zzau().zzb().zza("Failed to load conditional user property from local database");
                                        obtain.recycle();
                                        safeParcelable = null;
                                    }
                                    if (safeParcelable != null) {
                                    }
                                } else {
                                    if (i14 == 3) {
                                        zzb = this.zzs.zzau().zze();
                                        str2 = "Skipping app launch break";
                                    } else {
                                        zzb = this.zzs.zzau().zzb();
                                        str2 = "Unknown record type in local database";
                                    }
                                    zzb.zza(str2);
                                }
                                arrayList.add(safeParcelable);
                            } catch (SQLiteDatabaseLockedException unused6) {
                                sQLiteDatabase2 = zzo;
                            } catch (SQLiteFullException e14) {
                                e = e14;
                                sQLiteDatabase2 = zzo;
                            } catch (SQLiteException e15) {
                                e = e15;
                                sQLiteDatabase2 = zzo;
                            } catch (Throwable th5) {
                                th = th5;
                                sQLiteDatabase2 = zzo;
                            }
                        }
                        sQLiteDatabase2 = zzo;
                        try {
                            if (sQLiteDatabase2.delete("messages", "rowid <= ?", new String[]{Long.toString(j11)}) < arrayList.size()) {
                                this.zzs.zzau().zzb().zza("Fewer entries removed from local database than expected");
                            }
                            sQLiteDatabase2.setTransactionSuccessful();
                            sQLiteDatabase2.endTransaction();
                            cursor.close();
                            sQLiteDatabase2.close();
                            return arrayList;
                        } catch (SQLiteDatabaseLockedException unused7) {
                            sQLiteDatabase = sQLiteDatabase2;
                            SystemClock.sleep(i12);
                            i12 += 20;
                            if (cursor != null) {
                                cursor.close();
                            }
                            if (sQLiteDatabase == null) {
                                i11++;
                            }
                            sQLiteDatabase.close();
                            i11++;
                        } catch (SQLiteFullException e16) {
                            e = e16;
                            sQLiteDatabase = sQLiteDatabase2;
                            this.zzs.zzau().zzb().zzb("Error reading entries from local database", e);
                            this.zzb = true;
                            if (cursor != null) {
                                cursor.close();
                            }
                            if (sQLiteDatabase == null) {
                                i11++;
                            }
                            sQLiteDatabase.close();
                            i11++;
                        } catch (SQLiteException e17) {
                            e = e17;
                            sQLiteDatabase = sQLiteDatabase2;
                            if (sQLiteDatabase != null) {
                                try {
                                    if (sQLiteDatabase.inTransaction()) {
                                        sQLiteDatabase.endTransaction();
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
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
                            this.zzs.zzau().zzb().zzb("Error reading entries from local database", e);
                            this.zzb = true;
                            if (cursor != null) {
                                cursor.close();
                            }
                            if (sQLiteDatabase == null) {
                                i11++;
                            }
                            sQLiteDatabase.close();
                            i11++;
                        } catch (Throwable th7) {
                            th = th7;
                            cursor3 = cursor;
                            sQLiteDatabase = sQLiteDatabase2;
                            if (cursor3 != null) {
                            }
                            if (sQLiteDatabase != null) {
                            }
                            throw th;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        sQLiteDatabase2 = zzo;
                        if (cursor2 != null) {
                        }
                        throw th;
                    }
                } catch (SQLiteDatabaseLockedException unused8) {
                    sQLiteDatabase2 = zzo;
                } catch (SQLiteFullException e18) {
                    e = e18;
                    sQLiteDatabase2 = zzo;
                } catch (SQLiteException e19) {
                    e = e19;
                    sQLiteDatabase2 = zzo;
                } catch (Throwable th9) {
                    th = th9;
                    sQLiteDatabase2 = zzo;
                }
            } catch (SQLiteDatabaseLockedException unused9) {
                cursor = null;
                sQLiteDatabase = null;
            } catch (SQLiteFullException e20) {
                e = e20;
                cursor = null;
                sQLiteDatabase = null;
            } catch (SQLiteException e21) {
                e = e21;
                cursor = null;
                sQLiteDatabase = null;
            } catch (Throwable th10) {
                th = th10;
                sQLiteDatabase = null;
            }
        }
        this.zzs.zzau().zze().zza("Failed to read events from database in reasonable time");
        return null;
    }

    public final boolean zzm() {
        return zzq(3, new byte[0]);
    }

    public final boolean zzn() {
        int i10;
        zzg();
        if (!this.zzb && zzp()) {
            int i11 = 5;
            while (i10 < 5) {
                SQLiteDatabase sQLiteDatabase = null;
                try {
                    try {
                        try {
                            SQLiteDatabase zzo = zzo();
                            if (zzo == null) {
                                this.zzb = true;
                                return false;
                            }
                            zzo.beginTransaction();
                            zzo.delete("messages", "type == ?", new String[]{Integer.toString(3)});
                            zzo.setTransactionSuccessful();
                            zzo.endTransaction();
                            zzo.close();
                            return true;
                        } catch (SQLiteException e10) {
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
                            this.zzs.zzau().zzb().zzb("Error deleting app launch break from local database", e10);
                            this.zzb = true;
                            if (0 != 0) {
                                sQLiteDatabase.close();
                            }
                        }
                    } catch (SQLiteDatabaseLockedException unused) {
                        SystemClock.sleep(i11);
                        i11 += 20;
                        i10 = 0 == 0 ? i10 + 1 : 0;
                        sQLiteDatabase.close();
                    }
                } catch (SQLiteFullException e11) {
                    this.zzs.zzau().zzb().zzb("Error deleting app launch break from local database", e11);
                    this.zzb = true;
                    if (0 == 0) {
                    }
                    sQLiteDatabase.close();
                }
            }
            this.zzs.zzau().zze().zza("Error deleting app launch break from local database in reasonable time");
        }
        return false;
    }

    @VisibleForTesting
    final SQLiteDatabase zzo() {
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

    @VisibleForTesting
    final boolean zzp() {
        Context zzax = this.zzs.zzax();
        this.zzs.zzc();
        return zzax.getDatabasePath("google_app_measurement_local.db").exists();
    }
}
