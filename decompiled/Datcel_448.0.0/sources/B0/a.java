package B0;

import org.apache.tika.utils.StringUtils;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f239a;

    /* renamed from: b, reason: collision with root package name */
    public int f240b;

    public static String k(int i9) {
        return StringUtils.EMPTY + ((char) ((i9 >> 24) & 255)) + ((char) ((i9 >> 16) & 255)) + ((char) ((i9 >> 8) & 255)) + ((char) (i9 & 255));
    }

    public void i(int i9) {
        this.f240b = i9 | this.f240b;
    }

    public boolean p(int i9) {
        return (this.f240b & i9) == i9;
    }

    public String toString() {
        switch (this.f239a) {
            case 3:
                return k(this.f240b);
            default:
                return super.toString();
        }
    }

    public abstract int v();

    public abstract int w();

    public abstract int x();

    public abstract int y();

    public abstract int z();

    public /* synthetic */ a(int i9, int i10) {
        this.f239a = i10;
        this.f240b = i9;
    }
}
