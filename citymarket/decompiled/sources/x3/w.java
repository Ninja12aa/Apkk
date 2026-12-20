package x3;

/* loaded from: classes.dex */
public abstract class w {
    public static boolean a(long j10) {
        try {
            Thread.sleep(j10);
            return true;
        } catch (InterruptedException unused) {
            return false;
        }
    }
}
