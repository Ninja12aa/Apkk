package i7;

import Z6.v;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.HashMap;

/* renamed from: i7.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0824g implements v {

    /* renamed from: a, reason: collision with root package name */
    public D0.b f12622a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f12623b;

    @Override // Z6.v
    public final boolean onRequestPermissionsResult(int i9, String[] strArr, int[] iArr) {
        D0.b bVar;
        int i10 = 0;
        if (!this.f12623b || i9 != 240 || (bVar = this.f12622a) == null) {
            return false;
        }
        this.f12623b = false;
        if (iArr.length > 0 && iArr[0] == 0) {
            i10 = 1;
        }
        Integer valueOf = Integer.valueOf(i10);
        HashMap hashMap = (HashMap) bVar.f1249b;
        hashMap.put("authorizationStatus", valueOf);
        ((TaskCompletionSource) bVar.f1250c).setResult(hashMap);
        return true;
    }
}
