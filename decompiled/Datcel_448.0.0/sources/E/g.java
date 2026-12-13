package E;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import org.apache.tika.fork.ForkServer;
import u1.InterfaceC1280c;
import v0.C1372o;
import y0.AbstractC1506a;
import y0.AbstractC1527v;
import y0.C1521p;

/* loaded from: classes.dex */
public final class g implements InterfaceC1280c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1681a;

    /* renamed from: b, reason: collision with root package name */
    public int f1682b;

    /* renamed from: c, reason: collision with root package name */
    public int f1683c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f1684d;

    public g(Context context) {
        this.f1681a = 3;
        this.f1683c = 0;
        this.f1684d = context;
    }

    @Override // u1.InterfaceC1280c
    public int a() {
        return this.f1682b;
    }

    @Override // u1.InterfaceC1280c
    public int b() {
        return this.f1683c;
    }

    @Override // u1.InterfaceC1280c
    public int c() {
        int i9 = this.f1682b;
        return i9 == -1 ? ((C1521p) this.f1684d).B() : i9;
    }

    public int d() {
        return ((((byte[]) this.f1684d).length - this.f1682b) * 8) - this.f1683c;
    }

    public byte e(int i9, int i10) {
        return ((byte[][]) this.f1684d)[i10][i9];
    }

    public int f(int i9) {
        if (i9 <= 0 || i9 > 32 || i9 > d()) {
            throw new IllegalArgumentException(String.valueOf(i9));
        }
        int i10 = this.f1683c;
        int i11 = 0;
        byte[] bArr = (byte[]) this.f1684d;
        if (i10 > 0) {
            int i12 = 8 - i10;
            int i13 = i9 < i12 ? i9 : i12;
            int i14 = i12 - i13;
            int i15 = this.f1682b;
            int i16 = (((255 >> (8 - i13)) << i14) & bArr[i15]) >> i14;
            i9 -= i13;
            int i17 = i10 + i13;
            this.f1683c = i17;
            if (i17 == 8) {
                this.f1683c = 0;
                this.f1682b = i15 + 1;
            }
            i11 = i16;
        }
        if (i9 > 0) {
            while (i9 >= 8) {
                int i18 = i11 << 8;
                int i19 = this.f1682b;
                int i20 = i18 | (bArr[i19] & ForkServer.ERROR);
                this.f1682b = i19 + 1;
                i9 -= 8;
                i11 = i20;
            }
            if (i9 > 0) {
                int i21 = 8 - i9;
                int i22 = ((bArr[this.f1682b] & ((255 >> i21) << i21)) >> i21) | (i11 << i9);
                this.f1683c += i9;
                return i22;
            }
        }
        return i11;
    }

    public void g(int i9, int i10, int i11) {
        ((byte[][]) this.f1684d)[i10][i9] = (byte) i11;
    }

    public void h(int i9, int i10, boolean z8) {
        ((byte[][]) this.f1684d)[i10][i9] = z8 ? (byte) 1 : (byte) 0;
    }

    public synchronized int i() {
        PackageInfo packageInfo;
        if (this.f1682b == 0) {
            try {
                packageInfo = D3.d.a((Context) this.f1684d).f(0, "com.google.android.gms");
            } catch (PackageManager.NameNotFoundException e9) {
                Log.w("Metadata", "Failed to find package ".concat(e9.toString()));
                packageInfo = null;
            }
            if (packageInfo != null) {
                this.f1682b = packageInfo.versionCode;
            }
        }
        return this.f1682b;
    }

    public synchronized int j() {
        int i9 = this.f1683c;
        if (i9 != 0) {
            return i9;
        }
        Context context = (Context) this.f1684d;
        PackageManager packageManager = context.getPackageManager();
        if (D3.d.a(context).f16552a.getPackageManager().checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
            Log.e("Metadata", "Google Play services missing or without correct permission.");
            return 0;
        }
        int i10 = 1;
        if (!B3.b.d()) {
            Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
            intent.setPackage("com.google.android.gms");
            List<ResolveInfo> queryIntentServices = packageManager.queryIntentServices(intent, 0);
            if (queryIntentServices != null && !queryIntentServices.isEmpty()) {
                this.f1683c = i10;
                return i10;
            }
        }
        Intent intent2 = new Intent("com.google.iid.TOKEN_REQUEST");
        intent2.setPackage("com.google.android.gms");
        List<ResolveInfo> queryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent2, 0);
        if (queryBroadcastReceivers != null && !queryBroadcastReceivers.isEmpty()) {
            i10 = 2;
            this.f1683c = i10;
            return i10;
        }
        Log.w("Metadata", "Failed to resolve IID implementation package, falling back");
        if (true == B3.b.d()) {
            i10 = 2;
        }
        this.f1683c = i10;
        return i10;
    }

    public String toString() {
        switch (this.f1681a) {
            case 2:
                int i9 = this.f1682b;
                int i10 = this.f1683c;
                StringBuilder sb = new StringBuilder((i9 * 2 * i10) + 2);
                for (int i11 = 0; i11 < i10; i11++) {
                    byte[] bArr = ((byte[][]) this.f1684d)[i11];
                    for (int i12 = 0; i12 < i9; i12++) {
                        byte b9 = bArr[i12];
                        if (b9 == 0) {
                            sb.append(" 0");
                        } else if (b9 != 1) {
                            sb.append("  ");
                        } else {
                            sb.append(" 1");
                        }
                    }
                    sb.append('\n');
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public g(int i9, int i10) {
        this.f1681a = 2;
        this.f1684d = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i10, i9);
        this.f1682b = i9;
        this.f1683c = i10;
    }

    public g(byte[] bArr) {
        this.f1681a = 1;
        this.f1684d = bArr;
    }

    public g(Context context, XmlResourceParser xmlResourceParser) {
        this.f1681a = 0;
        this.f1684d = new ArrayList();
        this.f1683c = -1;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), r.f1785g);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i9 = 0; i9 < indexCount; i9++) {
            int index = obtainStyledAttributes.getIndex(i9);
            if (index == 0) {
                this.f1682b = obtainStyledAttributes.getResourceId(index, this.f1682b);
            } else if (index == 1) {
                int resourceId = obtainStyledAttributes.getResourceId(index, this.f1683c);
                this.f1683c = resourceId;
                String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                context.getResources().getResourceName(resourceId);
                if ("layout".equals(resourceTypeName)) {
                    new n().b((ConstraintLayout) LayoutInflater.from(context).inflate(resourceId, (ViewGroup) null));
                }
            }
        }
        obtainStyledAttributes.recycle();
    }

    public g(int i9, int i10, SparseArray sparseArray) {
        this.f1681a = 5;
        this.f1682b = i9;
        this.f1683c = i10;
        this.f1684d = sparseArray;
    }

    public g(z0.d dVar, C1372o c1372o) {
        this.f1681a = 4;
        C1521p c1521p = dVar.f17908c;
        this.f1684d = c1521p;
        c1521p.J(12);
        int B8 = c1521p.B();
        if ("audio/raw".equals(c1372o.f16970n)) {
            int r9 = AbstractC1527v.r(c1372o.f16951H) * c1372o.f16949F;
            if (B8 == 0 || B8 % r9 != 0) {
                AbstractC1506a.A("BoxParsers", "Audio sample size mismatch. stsd sample size: " + r9 + ", stsz sample size: " + B8);
                B8 = r9;
            }
        }
        this.f1682b = B8 == 0 ? -1 : B8;
        this.f1683c = c1521p.B();
    }
}
