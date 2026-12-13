package y1;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import x0.C1435b;

/* renamed from: y1.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1531d {

    /* renamed from: c, reason: collision with root package name */
    public static final F0.a f17777c = new F0.a(22);

    /* renamed from: a, reason: collision with root package name */
    public final C1435b f17778a;

    /* renamed from: b, reason: collision with root package name */
    public final int f17779b;

    public C1531d(SpannableStringBuilder spannableStringBuilder, Layout.Alignment alignment, float f9, int i9, float f10, int i10, boolean z8, int i11, int i12) {
        boolean z9;
        int i13;
        if (z8) {
            z9 = true;
            i13 = i11;
        } else {
            z9 = false;
            i13 = -16777216;
        }
        this.f17778a = new C1435b(spannableStringBuilder, alignment, null, null, f9, 0, i9, f10, i10, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, z9, i13, Integer.MIN_VALUE, 0.0f, 0);
        this.f17779b = i12;
    }
}
