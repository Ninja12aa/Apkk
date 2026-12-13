package com.google.gson.internal.sql;

import U5.b;
import U5.c;
import com.google.gson.l;
import com.google.gson.m;
import java.sql.Timestamp;
import java.util.Date;

/* loaded from: classes.dex */
class SqlTimestampTypeAdapter extends l {

    /* renamed from: b, reason: collision with root package name */
    public static final m f11265b = new m() { // from class: com.google.gson.internal.sql.SqlTimestampTypeAdapter.1
        @Override // com.google.gson.m
        public final l create(com.google.gson.a aVar, T5.a aVar2) {
            if (aVar2.f() != Timestamp.class) {
                return null;
            }
            aVar.getClass();
            return new SqlTimestampTypeAdapter(aVar.c(T5.a.b(Date.class)));
        }
    };

    /* renamed from: a, reason: collision with root package name */
    public final l f11266a;

    public SqlTimestampTypeAdapter(l lVar) {
        this.f11266a = lVar;
    }

    @Override // com.google.gson.l
    public final Object b(b bVar) {
        Date date = (Date) this.f11266a.b(bVar);
        if (date != null) {
            return new Timestamp(date.getTime());
        }
        return null;
    }

    @Override // com.google.gson.l
    public final void c(c cVar, Object obj) {
        this.f11266a.c(cVar, (Timestamp) obj);
    }
}
