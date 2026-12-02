package U3;

import android.text.TextUtils;
import w0.InterfaceC1867m;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class e implements p, InterfaceC1867m {

    /* renamed from: H, reason: collision with root package name */
    public final String f4440H;

    public /* synthetic */ e(String str) {
        this.f4440H = str;
    }

    @Override // w0.InterfaceC1867m
    public boolean f(CharSequence charSequence, int i6, int i7, w0.s sVar) {
        if (TextUtils.equals(charSequence.subSequence(i6, i7), this.f4440H)) {
            sVar.f13915c = (sVar.f13915c & 3) | 4;
            return false;
        }
        return true;
    }

    @Override // U3.p
    public Object n() {
        throw new RuntimeException(this.f4440H);
    }

    @Override // w0.InterfaceC1867m
    public Object e() {
        return this;
    }
}
