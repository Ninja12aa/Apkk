package com.google.android.gms.internal.measurement;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import io.flutter.plugins.firebase.analytics.Constants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class E6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f17380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f17381b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ G6 f17382c;

    public E6(G6 g10, String str) {
        Objects.requireNonNull(g10);
        this.f17382c = g10;
        C3247p.e(str);
        this.f17380a = str;
        this.f17381b = -1L;
    }

    public E6(G6 g10, String str, long j10) {
        Objects.requireNonNull(g10);
        this.f17382c = g10;
        C3247p.e(str);
        this.f17380a = str;
        this.f17381b = g10.C("select rowid from raw_events where app_id = ? and timestamp < ? order by rowid desc limit 1", new String[]{str, String.valueOf(j10)}, -1L);
    }

    public final List a() {
        List list;
        List listEmptyList;
        G6 g10 = this.f17382c;
        ArrayList arrayList = new ArrayList();
        String strValueOf = String.valueOf(this.f17381b);
        String str = this.f17380a;
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = g10.Z().query("raw_events", new String[]{"rowid", Constants.NAME, io.flutter.plugins.firebase.crashlytics.Constants.TIMESTAMP, "metadata_fingerprint", "data", "realtime", "elapsed_time"}, "app_id = ? and rowid > ?", new String[]{str, strValueOf}, null, null, "rowid", "1000");
                if (cursorQuery.moveToFirst()) {
                    do {
                        long j10 = cursorQuery.getLong(0);
                        long j11 = cursorQuery.getLong(3);
                        boolean z10 = cursorQuery.getLong(5) == 1;
                        long j12 = cursorQuery.getLong(6);
                        byte[] blob = cursorQuery.getBlob(4);
                        if (j10 > this.f17381b) {
                            this.f17381b = j10;
                        }
                        try {
                            E8 e10 = (E8) S5.t6.T(F8.P(), blob);
                            String string = cursorQuery.getString(1);
                            if (string == null) {
                                string = "";
                            }
                            e10.z(string);
                            long j13 = cursorQuery.getLong(2);
                            e10.m();
                            ((F8) e10.f17495b).W(j13);
                            e10.m();
                            ((F8) e10.f17495b).y(j12);
                            arrayList.add(new D6(j10, j11, z10, (F8) e10.p()));
                        } catch (IOException e11) {
                            g10.c().f6995f.c(S5.N2.p(str), e11, "Data loss. Failed to merge raw event. appId");
                        }
                    } while (cursorQuery.moveToNext());
                    list = arrayList;
                } else {
                    listEmptyList = Collections.emptyList();
                }
            } catch (SQLiteException e12) {
                g10.c().f6995f.c(S5.N2.p(str), e12, "Data loss. Error querying raw events batch. appId");
                list = arrayList;
            }
            list = listEmptyList;
            return list;
        } finally {
            if (0 != 0) {
                cursorQuery.close();
            }
        }
    }
}
