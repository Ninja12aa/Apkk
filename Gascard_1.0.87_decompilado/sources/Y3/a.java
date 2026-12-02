package Y3;

import B.AbstractC0025m0;
import S3.D;
import V3.C0623a;
import a4.C0673b;
import a4.C0675d;
import a4.EnumC0674c;
import java.sql.Time;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a extends D {

    /* renamed from: c, reason: collision with root package name */
    public static final C0623a f5284c = new C0623a(3);

    /* renamed from: d, reason: collision with root package name */
    public static final C0623a f5285d = new C0623a(4);

    /* renamed from: e, reason: collision with root package name */
    public static final C0623a f5286e = new C0623a(5);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5287a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f5288b;

    public a(int i6) {
        this.f5287a = i6;
        switch (i6) {
            case 1:
                this.f5288b = new SimpleDateFormat("hh:mm:ss a");
                return;
            default:
                this.f5288b = new SimpleDateFormat("MMM d, yyyy");
                return;
        }
    }

    @Override // S3.D
    public final Object a(C0673b c0673b) {
        Date parse;
        Time time;
        switch (this.f5287a) {
            case 0:
                if (c0673b.R() == EnumC0674c.NULL) {
                    c0673b.N();
                    return null;
                }
                String j = c0673b.j();
                try {
                    synchronized (this) {
                        parse = ((SimpleDateFormat) this.f5288b).parse(j);
                    }
                    return new java.sql.Date(parse.getTime());
                } catch (ParseException e5) {
                    StringBuilder q6 = AbstractC0025m0.q("Failed parsing '", j, "' as SQL Date; at path ");
                    q6.append(c0673b.t());
                    throw new RuntimeException(q6.toString(), e5);
                }
            case 1:
                if (c0673b.R() == EnumC0674c.NULL) {
                    c0673b.N();
                    return null;
                }
                String j6 = c0673b.j();
                try {
                    synchronized (this) {
                        time = new Time(((SimpleDateFormat) this.f5288b).parse(j6).getTime());
                    }
                    return time;
                } catch (ParseException e6) {
                    StringBuilder q7 = AbstractC0025m0.q("Failed parsing '", j6, "' as SQL Time; at path ");
                    q7.append(c0673b.t());
                    throw new RuntimeException(q7.toString(), e6);
                }
            default:
                Date date = (Date) ((D) this.f5288b).a(c0673b);
                if (date != null) {
                    return new Timestamp(date.getTime());
                }
                return null;
        }
    }

    @Override // S3.D
    public final void b(C0675d c0675d, Object obj) {
        String format;
        String format2;
        switch (this.f5287a) {
            case 0:
                java.sql.Date date = (java.sql.Date) obj;
                if (date == null) {
                    c0675d.q();
                    return;
                }
                synchronized (this) {
                    format = ((SimpleDateFormat) this.f5288b).format((Date) date);
                }
                c0675d.P(format);
                return;
            case 1:
                Time time = (Time) obj;
                if (time == null) {
                    c0675d.q();
                    return;
                }
                synchronized (this) {
                    format2 = ((SimpleDateFormat) this.f5288b).format((Date) time);
                }
                c0675d.P(format2);
                return;
            default:
                ((D) this.f5288b).b(c0675d, (Timestamp) obj);
                return;
        }
    }

    public a(D d6) {
        this.f5287a = 2;
        this.f5288b = d6;
    }
}
