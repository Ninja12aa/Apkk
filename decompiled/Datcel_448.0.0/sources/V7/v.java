package V7;

import android.os.Process;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import g0.C0748u;
import g0.InterfaceC0741n;
import java.util.IllegalFormatException;
import java.util.Locale;
import u7.AbstractC1330t;

/* loaded from: classes.dex */
public final class v implements com.google.gson.internal.k, InterfaceC0741n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7154a;

    /* renamed from: b, reason: collision with root package name */
    public final String f7155b;

    public /* synthetic */ v(String str, int i9) {
        this.f7154a = i9;
        this.f7155b = str;
    }

    public static String e(String str, String str2, Object... objArr) {
        if (objArr.length > 0) {
            try {
                str2 = String.format(Locale.US, str2, objArr);
            } catch (IllegalFormatException e9) {
                Log.e("PlayCore", "Unable to format ".concat(str2), e9);
                str2 = str2 + " [" + TextUtils.join(", ", objArr) + "]";
            }
        }
        return AbstractC1330t.d(str, " : ", str2);
    }

    public void b(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 3)) {
            Log.d("PlayCore", e(this.f7155b, str, objArr));
        }
    }

    public void c(RemoteException remoteException, String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 6)) {
            Log.e("PlayCore", e(this.f7155b, str, objArr), remoteException);
        }
    }

    public void d(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 4)) {
            Log.i("PlayCore", e(this.f7155b, str, objArr));
        }
    }

    @Override // com.google.gson.internal.k
    public Object k() {
        switch (this.f7154a) {
            case 1:
                throw new com.google.gson.f(this.f7155b);
            default:
                throw new com.google.gson.f(this.f7155b);
        }
    }

    @Override // g0.InterfaceC0741n
    public boolean l(CharSequence charSequence, int i9, int i10, C0748u c0748u) {
        if (!TextUtils.equals(charSequence.subSequence(i9, i10), this.f7155b)) {
            return true;
        }
        c0748u.f12090c = (c0748u.f12090c & 3) | 4;
        return false;
    }

    public String toString() {
        switch (this.f7154a) {
            case 0:
                return "<" + this.f7155b + '>';
            default:
                return super.toString();
        }
    }

    public v(String str) {
        this.f7154a = 4;
        this.f7155b = AbstractC1330t.b("UID: [", Process.myUid(), "]  PID: [", Process.myPid(), "] ").concat(str);
    }

    @Override // g0.InterfaceC0741n
    public Object a() {
        return this;
    }
}
