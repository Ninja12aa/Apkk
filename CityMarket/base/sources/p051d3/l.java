package p051d3;

/* JADX INFO: compiled from: SystemUtils.java */
/* JADX INFO: loaded from: classes.dex */
public class l {
    public static String a() {
        return Thread.currentThread().getStackTrace()[3].getMethodName();
    }
}
