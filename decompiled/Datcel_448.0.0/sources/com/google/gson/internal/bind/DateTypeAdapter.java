package com.google.gson.internal.bind;

import com.google.gson.k;
import com.google.gson.l;
import com.google.gson.m;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;

/* loaded from: classes.dex */
public final class DateTypeAdapter extends l {

    /* renamed from: b, reason: collision with root package name */
    public static final m f11127b = new m() { // from class: com.google.gson.internal.bind.DateTypeAdapter.1
        @Override // com.google.gson.m
        public final l create(com.google.gson.a aVar, T5.a aVar2) {
            if (aVar2.f() == Date.class) {
                return new DateTypeAdapter();
            }
            return null;
        }
    };

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f11128a;

    public DateTypeAdapter() {
        ArrayList arrayList = new ArrayList();
        this.f11128a = arrayList;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(2, 2, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(2, 2));
        }
        if (com.google.gson.internal.e.f11228a >= 9) {
            arrayList.add(new SimpleDateFormat("MMM d, yyyy h:mm:ss a", locale));
        }
    }

    @Override // com.google.gson.l
    public final Object b(U5.b bVar) {
        if (bVar.x() == 9) {
            bVar.t();
            return null;
        }
        String v9 = bVar.v();
        synchronized (this.f11128a) {
            try {
                Iterator it = this.f11128a.iterator();
                while (it.hasNext()) {
                    try {
                        return ((DateFormat) it.next()).parse(v9);
                    } catch (ParseException unused) {
                    }
                }
                try {
                    return R5.a.b(v9, new ParsePosition(0));
                } catch (ParseException e9) {
                    StringBuilder l = h.e.l("Failed parsing '", v9, "' as Date; at path ");
                    l.append(bVar.j());
                    throw new k(l.toString(), e9);
                }
            } finally {
            }
        }
    }

    @Override // com.google.gson.l
    public final void c(U5.c cVar, Object obj) {
        String format;
        Date date = (Date) obj;
        if (date == null) {
            cVar.i();
            return;
        }
        DateFormat dateFormat = (DateFormat) this.f11128a.get(0);
        synchronized (this.f11128a) {
            format = dateFormat.format(date);
        }
        cVar.p(format);
    }
}
