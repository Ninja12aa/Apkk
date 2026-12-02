package t2;

import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: t2.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1709e extends Exception {

    /* renamed from: H, reason: collision with root package name */
    public final Status f13020H;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1709e(Status status) {
        super(r4.toString());
        int i6 = status.f6536H;
        String str = status.f6537L;
        str = str == null ? "" : str;
        StringBuilder sb = new StringBuilder(String.valueOf(i6).length() + 2 + String.valueOf(str).length());
        sb.append(i6);
        sb.append(": ");
        sb.append(str);
        this.f13020H = status;
    }
}
