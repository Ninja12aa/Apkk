package com.google.gson.internal.sql;

import U5.b;
import U5.c;
import com.google.gson.k;
import com.google.gson.l;
import com.google.gson.m;
import h.e;
import java.sql.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;

/* loaded from: classes.dex */
final class SqlDateTypeAdapter extends l {

    /* renamed from: b, reason: collision with root package name */
    public static final m f11261b = new m() { // from class: com.google.gson.internal.sql.SqlDateTypeAdapter.1
        @Override // com.google.gson.m
        public final l create(com.google.gson.a aVar, T5.a aVar2) {
            if (aVar2.f() == Date.class) {
                return new SqlDateTypeAdapter(0);
            }
            return null;
        }
    };

    /* renamed from: a, reason: collision with root package name */
    public final SimpleDateFormat f11262a;

    public /* synthetic */ SqlDateTypeAdapter(int i9) {
        this();
    }

    @Override // com.google.gson.l
    public final Object b(b bVar) {
        java.util.Date parse;
        if (bVar.x() == 9) {
            bVar.t();
            return null;
        }
        String v9 = bVar.v();
        try {
            synchronized (this) {
                parse = this.f11262a.parse(v9);
            }
            return new Date(parse.getTime());
        } catch (ParseException e9) {
            StringBuilder l = e.l("Failed parsing '", v9, "' as SQL Date; at path ");
            l.append(bVar.j());
            throw new k(l.toString(), e9);
        }
    }

    @Override // com.google.gson.l
    public final void c(c cVar, Object obj) {
        String format;
        Date date = (Date) obj;
        if (date == null) {
            cVar.i();
            return;
        }
        synchronized (this) {
            format = this.f11262a.format((java.util.Date) date);
        }
        cVar.p(format);
    }

    private SqlDateTypeAdapter() {
        this.f11262a = new SimpleDateFormat("MMM d, yyyy");
    }
}
