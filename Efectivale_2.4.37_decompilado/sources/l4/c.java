package l4;

import com.google.gson.TypeAdapterFactory;
import j4.o;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class c extends o {

    /* renamed from: b, reason: collision with root package name */
    public static final TypeAdapterFactory f13546b = new a();

    /* renamed from: a, reason: collision with root package name */
    private final List f13547a;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements TypeAdapterFactory {
        a() {
        }

        @Override // com.google.gson.TypeAdapterFactory
        public o a(j4.c cVar, p4.a aVar) {
            if (aVar.c() == Date.class) {
                return new c();
            }
            return null;
        }
    }

    public c() {
        ArrayList arrayList = new ArrayList();
        this.f13547a = arrayList;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(2, 2, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(2, 2));
        }
        if (k4.e.e()) {
            arrayList.add(k4.i.c(2, 2));
        }
    }

    private synchronized Date e(String str) {
        Iterator it = this.f13547a.iterator();
        while (it.hasNext()) {
            try {
                return ((DateFormat) it.next()).parse(str);
            } catch (ParseException unused) {
            }
        }
        try {
            return m4.a.c(str, new ParsePosition(0));
        } catch (ParseException e6) {
            throw new j4.l(str, e6);
        }
    }

    @Override // j4.o
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public Date b(q4.a aVar) {
        if (aVar.B0() == q4.b.NULL) {
            aVar.x0();
            return null;
        }
        return e(aVar.z0());
    }

    @Override // j4.o
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public synchronized void d(q4.c cVar, Date date) {
        if (date == null) {
            cVar.f0();
        } else {
            cVar.E0(((DateFormat) this.f13547a.get(0)).format(date));
        }
    }
}
