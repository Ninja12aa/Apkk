package V3;

import B.AbstractC0025m0;
import a4.C0673b;
import a4.C0675d;
import a4.EnumC0674c;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: V3.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0626d extends S3.D {

    /* renamed from: b, reason: collision with root package name */
    public static final C0623a f4601b = new C0623a(1);

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f4602a;

    public C0626d() {
        ArrayList arrayList = new ArrayList();
        this.f4602a = arrayList;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(2, 2, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(2, 2));
        }
        if (U3.j.f4453a >= 9) {
            arrayList.add(new SimpleDateFormat("MMM d, yyyy h:mm:ss a", locale));
        }
    }

    @Override // S3.D
    public final Object a(C0673b c0673b) {
        if (c0673b.R() == EnumC0674c.NULL) {
            c0673b.N();
            return null;
        }
        String j = c0673b.j();
        synchronized (this.f4602a) {
            try {
                Iterator it = this.f4602a.iterator();
                while (it.hasNext()) {
                    try {
                        return ((DateFormat) it.next()).parse(j);
                    } catch (ParseException unused) {
                    }
                }
                try {
                    return W3.a.b(j, new ParsePosition(0));
                } catch (ParseException e5) {
                    StringBuilder q6 = AbstractC0025m0.q("Failed parsing '", j, "' as Date; at path ");
                    q6.append(c0673b.t());
                    throw new RuntimeException(q6.toString(), e5);
                }
            } finally {
            }
        }
    }

    @Override // S3.D
    public final void b(C0675d c0675d, Object obj) {
        String format;
        Date date = (Date) obj;
        if (date == null) {
            c0675d.q();
            return;
        }
        DateFormat dateFormat = (DateFormat) this.f4602a.get(0);
        synchronized (this.f4602a) {
            format = dateFormat.format(date);
        }
        c0675d.P(format);
    }
}
