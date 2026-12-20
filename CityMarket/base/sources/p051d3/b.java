package p051d3;

import java.util.List;

/* JADX INFO: compiled from: Assert.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    private b() {
    }

    public static void a(String str, List list) {
        b(list, null);
        if (list.size() == 0) {
            throw new IllegalArgumentException(str);
        }
    }

    public static void b(Object obj, String str) {
        if (obj == null) {
            if (str == null) {
                str = "Argument must not be null!";
            }
            throw new IllegalArgumentException(str);
        }
    }
}
