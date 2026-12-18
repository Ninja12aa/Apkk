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

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class c extends o {

    /* renamed from: b, reason: collision with root package name */
    public static final TypeAdapterFactory f13543b = new a();

    /* renamed from: a, reason: collision with root package name */
    private final List f13544a;

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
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
        this.f13544a = arrayList;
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
        Iterator it = this.f13544a.iterator();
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
            cVar.E0(((DateFormat) this.f13544a.get(0)).format(date));
        }
    }
}
