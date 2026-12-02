package com.google.android.gms.measurement.internal;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.internal.measurement.zzfr;
import com.google.android.gms.internal.measurement.zzfs;
import com.google.android.gms.internal.measurement.zzfw;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class la {

    /* renamed from: a, reason: collision with root package name */
    private zzfs f8420a;

    /* renamed from: b, reason: collision with root package name */
    private Long f8421b;

    /* renamed from: c, reason: collision with root package name */
    private long f8422c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ b f8423d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ la(b bVar, ka kaVar) {
        this.f8423d = bVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00fb, code lost:
    
        if (r12 == null) goto L22;
     */
    /* JADX WARN: Not initialized variable reg: 12, insn: 0x00e4: MOVE (r5 I:??[OBJECT, ARRAY]) = (r12 I:??[OBJECT, ARRAY]) (LINE:229), block:B:70:0x00e4 */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zzfs a(String str, zzfs zzfsVar) {
        Cursor cursor;
        Cursor cursor2;
        Pair pair;
        Object obj;
        String zzh = zzfsVar.zzh();
        List zzi = zzfsVar.zzi();
        this.f8423d.f8317b.g0();
        Long l6 = (Long) x9.o(zzfsVar, "_eid");
        if (l6 != null) {
            if (zzh.equals("_ep")) {
                t1.e.m(l6);
                this.f8423d.f8317b.g0();
                String str2 = (String) x9.o(zzfsVar, "_en");
                Cursor cursor3 = null;
                if (TextUtils.isEmpty(str2)) {
                    this.f8423d.f8546a.b().t().b("Extra parameter without an event name. eventId", l6);
                    return null;
                }
                if (this.f8420a == null || this.f8421b == null || l6.longValue() != this.f8421b.longValue()) {
                    l W = this.f8423d.f8317b.W();
                    W.h();
                    W.i();
                    try {
                        try {
                            cursor = W.P().rawQuery("select main_event, children_to_process from main_event_params where app_id=? and event_id=?", new String[]{str, l6.toString()});
                            try {
                            } catch (SQLiteException e6) {
                                e = e6;
                                W.f8546a.b().r().b("Error selecting main event", e);
                            }
                        } catch (Throwable th) {
                            th = th;
                            cursor3 = cursor2;
                            if (cursor3 != null) {
                                cursor3.close();
                            }
                            throw th;
                        }
                    } catch (SQLiteException e7) {
                        e = e7;
                        cursor = null;
                    } catch (Throwable th2) {
                        th = th2;
                        if (cursor3 != null) {
                        }
                        throw th;
                    }
                    if (!cursor.moveToFirst()) {
                        W.f8546a.b().v().a("Main event not found");
                    } else {
                        try {
                            pair = Pair.create((zzfs) ((zzfr) x9.C(zzfs.zze(), cursor.getBlob(0))).zzaE(), Long.valueOf(cursor.getLong(1)));
                            cursor.close();
                        } catch (IOException e8) {
                            W.f8546a.b().r().d("Failed to merge main event. appId, eventId", m3.z(str), l6, e8);
                        }
                        if (pair == null && (obj = pair.first) != null) {
                            this.f8420a = (zzfs) obj;
                            this.f8422c = ((Long) pair.second).longValue();
                            this.f8423d.f8317b.g0();
                            this.f8421b = (Long) x9.o(this.f8420a, "_eid");
                        } else {
                            this.f8423d.f8546a.b().t().c("Extra parameter without existing main event. eventName, eventId", str2, l6);
                            return null;
                        }
                    }
                    cursor.close();
                    pair = null;
                    if (pair == null) {
                    }
                    this.f8423d.f8546a.b().t().c("Extra parameter without existing main event. eventName, eventId", str2, l6);
                    return null;
                }
                long j6 = this.f8422c - 1;
                this.f8422c = j6;
                if (j6 <= 0) {
                    l W2 = this.f8423d.f8317b.W();
                    W2.h();
                    W2.f8546a.b().v().b("Clearing complex main event info. appId", str);
                    try {
                        W2.P().execSQL("delete from main_event_params where app_id=?", new String[]{str});
                    } catch (SQLiteException e9) {
                        W2.f8546a.b().r().b("Error clearing complex main event", e9);
                    }
                } else {
                    this.f8423d.f8317b.W().v(str, l6, this.f8422c, this.f8420a);
                }
                ArrayList arrayList = new ArrayList();
                for (zzfw zzfwVar : this.f8420a.zzi()) {
                    this.f8423d.f8317b.g0();
                    if (x9.n(zzfsVar, zzfwVar.zzg()) == null) {
                        arrayList.add(zzfwVar);
                    }
                }
                if (!arrayList.isEmpty()) {
                    arrayList.addAll(zzi);
                    zzi = arrayList;
                } else {
                    this.f8423d.f8546a.b().t().b("No unique parameters in main event. eventName", str2);
                }
                zzh = str2;
            } else {
                this.f8421b = l6;
                this.f8420a = zzfsVar;
                this.f8423d.f8317b.g0();
                Object obj2 = 0L;
                Object o6 = x9.o(zzfsVar, "_epc");
                if (o6 != null) {
                    obj2 = o6;
                }
                long longValue = ((Long) obj2).longValue();
                this.f8422c = longValue;
                if (longValue <= 0) {
                    this.f8423d.f8546a.b().t().b("Complex event with zero extra param count. eventName", zzh);
                } else {
                    this.f8423d.f8317b.W().v(str, (Long) t1.e.m(l6), this.f8422c, zzfsVar);
                }
            }
        }
        zzfr zzfrVar = (zzfr) zzfsVar.zzby();
        zzfrVar.zzi(zzh);
        zzfrVar.zzg();
        zzfrVar.zzd(zzi);
        return (zzfs) zzfrVar.zzaE();
    }
}
