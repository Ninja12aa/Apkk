package e2;

import android.os.Parcel;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    private static final ClassLoader f11699a = c.class.getClassLoader();

    public static void a(Parcel parcel, boolean z6) {
        parcel.writeInt(1);
    }

    public static boolean b(Parcel parcel) {
        if (parcel.readInt() != 0) {
            return true;
        }
        return false;
    }
}
