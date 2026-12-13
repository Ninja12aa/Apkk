package A6;

import Q7.E;
import Q7.M;
import Z6.t;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import l0.AbstractActivityC0918A;
import org.apache.tika.utils.StringUtils;
import x7.C1496e;
import y7.s;

/* loaded from: classes.dex */
public final class c implements t {

    /* renamed from: w, reason: collision with root package name */
    public static final int f126w = (f.class.hashCode() + 43) & 65535;

    /* renamed from: x, reason: collision with root package name */
    public static final int f127x = (f.class.hashCode() + 83) & 65535;

    /* renamed from: a, reason: collision with root package name */
    public final AbstractActivityC0918A f128a;

    /* renamed from: b, reason: collision with root package name */
    public n f129b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f130c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f131d;

    /* renamed from: e, reason: collision with root package name */
    public String f132e;

    /* renamed from: f, reason: collision with root package name */
    public int f133f;

    /* renamed from: t, reason: collision with root package name */
    public ArrayList f134t;

    /* renamed from: u, reason: collision with root package name */
    public Z6.h f135u;

    /* renamed from: v, reason: collision with root package name */
    public byte[] f136v;

    public c(AbstractActivityC0918A activity) {
        kotlin.jvm.internal.k.f(activity, "activity");
        this.f128a = activity;
        this.f129b = null;
    }

    public final void a(boolean z8) {
        if (this.f135u == null || kotlin.jvm.internal.k.a(this.f132e, "dir")) {
            return;
        }
        new Handler(Looper.getMainLooper()).post(new b(this, z8, 0));
    }

    public final void b(String str, String str2) {
        a(false);
        n nVar = this.f129b;
        if (nVar != null) {
            nVar.a(null, str, str2);
        }
        this.f129b = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0012, code lost:
    
        if (r2 == 0) goto L11;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [A6.n] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Serializable serializable) {
        ?? r22;
        a(false);
        ?? r02 = this.f129b;
        if (r02 != 0) {
            if (serializable != null) {
                r22 = serializable instanceof String ? serializable : 0;
            }
            ArrayList arrayList = serializable instanceof ArrayList ? (ArrayList) serializable : null;
            if (arrayList != null) {
                r22 = new ArrayList();
                for (Object obj : arrayList) {
                    a aVar = obj instanceof a ? (a) obj : null;
                    HashMap C8 = aVar != null ? s.C(new C1496e("path", aVar.f118a), new C1496e("name", aVar.f119b), new C1496e("size", Long.valueOf(aVar.f121d)), new C1496e("bytes", aVar.f122e), new C1496e("identifier", String.valueOf(aVar.f120c))) : null;
                    if (C8 != null) {
                        r22.add(C8);
                    }
                }
            } else {
                r22 = 0;
            }
            r02.c(r22);
            this.f129b = null;
        }
    }

    @Override // Z6.t
    public final boolean onActivityResult(int i9, int i10, Intent intent) {
        int i11 = f127x;
        AbstractActivityC0918A activity = this.f128a;
        if (i9 == i11) {
            if (i10 == -1) {
                Uri data = intent != null ? intent.getData() : null;
                if (data != null) {
                    a(true);
                    try {
                        byte[] bArr = this.f136v;
                        kotlin.jvm.internal.k.f(activity, "context");
                        OutputStream openOutputStream = activity.getContentResolver().openOutputStream(data);
                        if (openOutputStream != null) {
                            if (bArr != null) {
                                try {
                                    openOutputStream.write(bArr);
                                } finally {
                                }
                            }
                            openOutputStream.close();
                        }
                        c(data.getPath());
                        return true;
                    } catch (IOException e9) {
                        Log.e("FilePickerDelegate", "Error while saving file", e9);
                        b("Error while saving file", e9.getMessage());
                    }
                }
                return false;
            }
            if (i10 == 0) {
                c(null);
                return false;
            }
        } else {
            if (i9 != f126w) {
                b("unknown_activity", "Unknown activity error, please file an issue.");
                return false;
            }
            if (i10 == -1) {
                a(true);
                int i12 = this.f133f;
                boolean z8 = this.f131d;
                String str = this.f132e;
                if (str == null) {
                    str = StringUtils.EMPTY;
                }
                kotlin.jvm.internal.k.f(activity, "activity");
                E.p(E.b(M.f5530b), new i(intent, this, activity, i12, z8, str, null));
                return true;
            }
            if (i10 == 0) {
                c(null);
                return true;
            }
        }
        return false;
    }
}
