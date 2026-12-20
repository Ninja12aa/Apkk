package l6;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

/* loaded from: classes.dex */
public interface i {
    String a(String str);

    Date b(String str);

    Date c(Object obj, int i10, String str);

    String d(Date date);

    boolean e(Date date, boolean z10);

    Date f(boolean z10, boolean z11);

    String g(Object obj, int i10, String str);

    Date h(Date date, TimeZone timeZone);

    String i(SimpleDateFormat simpleDateFormat, Object obj, int i10, String str);

    Object j(Class cls, String str);

    Date k(Object obj, int i10, String str);

    String l(SimpleDateFormat simpleDateFormat, Object obj, int i10, Object obj2);

    void m(String str);

    Date n(Date date, TimeZone timeZone);

    Date o(Object obj, int i10, Object obj2);

    String p(String str);

    Date q(Object obj, int i10, Object obj2, boolean z10);
}
