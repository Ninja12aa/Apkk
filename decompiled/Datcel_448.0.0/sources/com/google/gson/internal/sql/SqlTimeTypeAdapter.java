package com.google.gson.internal.sql;

import U5.b;
import U5.c;
import com.google.gson.k;
import com.google.gson.l;
import com.google.gson.m;
import h.e;
import java.sql.Time;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/* loaded from: classes.dex */
final class SqlTimeTypeAdapter extends l {

    /* renamed from: b, reason: collision with root package name */
    public static final m f11263b = new m() { // from class: com.google.gson.internal.sql.SqlTimeTypeAdapter.1
        @Override // com.google.gson.m
        public final l create(com.google.gson.a aVar, T5.a aVar2) {
            if (aVar2.f() == Time.class) {
                return new SqlTimeTypeAdapter(0);
            }
            return null;
        }
    };

    /* renamed from: a, reason: collision with root package name */
    public final SimpleDateFormat f11264a;

    public /* synthetic */ SqlTimeTypeAdapter(int i9) {
        this();
    }

    @Override // com.google.gson.l
    public final Object b(b bVar) {
        Time time;
        if (bVar.x() == 9) {
            bVar.t();
            return null;
        }
        String v9 = bVar.v();
        try {
            synchronized (this) {
                time = new Time(this.f11264a.parse(v9).getTime());
            }
            return time;
        } catch (ParseException e9) {
            StringBuilder l = e.l("Failed parsing '", v9, "' as SQL Time; at path ");
            l.append(bVar.j());
            throw new k(l.toString(), e9);
        }
    }

    @Override // com.google.gson.l
    public final void c(c cVar, Object obj) {
        String format;
        Time time = (Time) obj;
        if (time == null) {
            cVar.i();
            return;
        }
        synchronized (this) {
            format = this.f11264a.format((Date) time);
        }
        cVar.p(format);
    }

    private SqlTimeTypeAdapter() {
        this.f11264a = new SimpleDateFormat("hh:mm:ss a");
    }
}
