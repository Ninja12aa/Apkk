package fe;

import java.text.SimpleDateFormat;
import java.util.Date;

/* loaded from: classes3.dex */
enum o {
    FULL("yyyy-MM-dd HH:mm:ss.S z"),
    LONG("yyyy-MM-dd HH:mm:ss z"),
    NORMAL("yyyy-MM-dd z"),
    SHORT("yyyy-MM-dd");


    /* renamed from: a, reason: collision with root package name */
    private a f28002a;

    private static class a {

        /* renamed from: a, reason: collision with root package name */
        private SimpleDateFormat f28003a;

        public a(String str) {
            this.f28003a = new SimpleDateFormat(str);
        }

        public synchronized Date a(String str) {
            return this.f28003a.parse(str);
        }
    }

    o(String str) {
        this.f28002a = new a(str);
    }

    public static Date a(String str) {
        return c(str).b().a(str);
    }

    private a b() {
        return this.f28002a;
    }

    public static o c(String str) {
        int length = str.length();
        return length > 23 ? FULL : length > 20 ? LONG : length > 11 ? NORMAL : SHORT;
    }
}
