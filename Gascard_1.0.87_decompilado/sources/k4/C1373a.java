package k4;

import v2.v;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: k4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1373a extends Exception {

    /* renamed from: H, reason: collision with root package name */
    public final int f11424H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1373a(String str, int i6) {
        super(str);
        v.e(str, "Provided message must not be empty.");
        this.f11424H = i6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1373a(String str, Exception exc) {
        super(str, exc);
        v.e(str, "Provided message must not be empty.");
        this.f11424H = 13;
    }
}
