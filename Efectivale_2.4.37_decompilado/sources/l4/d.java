package l4;

import com.google.gson.TypeAdapterFactory;
import j4.o;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class d extends o {

    /* renamed from: a, reason: collision with root package name */
    private final b f13548a;

    /* renamed from: b, reason: collision with root package name */
    private final List f13549b;

    private Date e(String str) {
        synchronized (this.f13549b) {
            try {
                Iterator it = this.f13549b.iterator();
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
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // j4.o
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public Date b(q4.a aVar) {
        if (aVar.B0() == q4.b.NULL) {
            aVar.x0();
            return null;
        }
        return this.f13548a.d(e(aVar.z0()));
    }

    @Override // j4.o
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public void d(q4.c cVar, Date date) {
        if (date == null) {
            cVar.f0();
            return;
        }
        synchronized (this.f13549b) {
            cVar.E0(((DateFormat) this.f13549b.get(0)).format(date));
        }
    }

    public String toString() {
        DateFormat dateFormat = (DateFormat) this.f13549b.get(0);
        if (dateFormat instanceof SimpleDateFormat) {
            return "DefaultDateTypeAdapter(" + ((SimpleDateFormat) dateFormat).toPattern() + ')';
        }
        return "DefaultDateTypeAdapter(" + dateFormat.getClass().getSimpleName() + ')';
    }

    private d(b bVar, String str) {
        ArrayList arrayList = new ArrayList();
        this.f13549b = arrayList;
        this.f13548a = (b) k4.a.b(bVar);
        Locale locale = Locale.US;
        arrayList.add(new SimpleDateFormat(str, locale));
        if (Locale.getDefault().equals(locale)) {
            return;
        }
        arrayList.add(new SimpleDateFormat(str));
    }

    private d(b bVar, int i6, int i7) {
        ArrayList arrayList = new ArrayList();
        this.f13549b = arrayList;
        this.f13548a = (b) k4.a.b(bVar);
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(i6, i7, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(i6, i7));
        }
        if (k4.e.e()) {
            arrayList.add(k4.i.c(i6, i7));
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static abstract class b {

        /* renamed from: b, reason: collision with root package name */
        public static final b f13550b = new a(Date.class);

        /* renamed from: a, reason: collision with root package name */
        private final Class f13551a;

        /* JADX INFO: Access modifiers changed from: protected */
        public b(Class cls) {
            this.f13551a = cls;
        }

        private final TypeAdapterFactory c(d dVar) {
            return m.a(this.f13551a, dVar);
        }

        public final TypeAdapterFactory a(int i6, int i7) {
            return c(new d(this, i6, i7));
        }

        public final TypeAdapterFactory b(String str) {
            return c(new d(this, str));
        }

        protected abstract Date d(Date date);

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        class a extends b {
            a(Class cls) {
                super(cls);
            }

            @Override // l4.d.b
            protected Date d(Date date) {
                return date;
            }
        }
    }
}
