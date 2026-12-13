package l0;

import I.InterfaceC0052a;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import androidx.lifecycle.C0410v;
import androidx.lifecycle.EnumC0402m;
import androidx.lifecycle.EnumC0403n;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* renamed from: l0.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractActivityC0918A extends f.l implements InterfaceC0052a {

    /* renamed from: H, reason: collision with root package name */
    public boolean f13734H;

    /* renamed from: I, reason: collision with root package name */
    public boolean f13735I;

    /* renamed from: F, reason: collision with root package name */
    public final Y6.f f13732F = new Y6.f(new C0967z(this), 19);

    /* renamed from: G, reason: collision with root package name */
    public final C0410v f13733G = new C0410v(this);

    /* renamed from: J, reason: collision with root package name */
    public boolean f13736J = true;

    public AbstractActivityC0918A() {
        ((O1.e) this.f11874d.f3032d).g("android:support:lifecycle", new f.g(this, 1));
        final int i9 = 0;
        d(new T.a(this) { // from class: l0.y

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ AbstractActivityC0918A f14012b;

            {
                this.f14012b = this;
            }

            @Override // T.a
            public final void accept(Object obj) {
                switch (i9) {
                    case 0:
                        this.f14012b.f13732F.s();
                        break;
                    default:
                        this.f14012b.f13732F.s();
                        break;
                }
            }
        });
        final int i10 = 1;
        this.f11881x.add(new T.a(this) { // from class: l0.y

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ AbstractActivityC0918A f14012b;

            {
                this.f14012b = this;
            }

            @Override // T.a
            public final void accept(Object obj) {
                switch (i10) {
                    case 0:
                        this.f14012b.f13732F.s();
                        break;
                    default:
                        this.f14012b.f13732F.s();
                        break;
                }
            }
        });
        m(new f.h(this, 1));
    }

    public static boolean q(C0930M c0930m) {
        boolean z8 = false;
        for (AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x : c0930m.f13772c.m()) {
            if (abstractComponentCallbacksC0965x != null) {
                C0967z c0967z = abstractComponentCallbacksC0965x.f13972H;
                if ((c0967z == null ? null : c0967z.f14017f) != null) {
                    z8 |= q(abstractComponentCallbacksC0965x.p());
                }
                C0940X c0940x = abstractComponentCallbacksC0965x.d0;
                EnumC0403n enumC0403n = EnumC0403n.f9107d;
                if (c0940x != null && c0940x.k().f9115c.compareTo(enumC0403n) >= 0) {
                    abstractComponentCallbacksC0965x.d0.f13848d.g();
                    z8 = true;
                }
                if (abstractComponentCallbacksC0965x.f13995c0.f9115c.compareTo(enumC0403n) >= 0) {
                    abstractComponentCallbacksC0965x.f13995c0.g();
                    z8 = true;
                }
            }
        }
        return z8;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003a, code lost:
    
        if (r0.equals("--list-dumpables") == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004a, code lost:
    
        if (android.os.Build.VERSION.SDK_INT < 33) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0043, code lost:
    
        if (r0.equals("--dump-dumpable") == false) goto L37;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (strArr != null && strArr.length != 0) {
            String str2 = strArr[0];
            switch (str2.hashCode()) {
                case -645125871:
                    if (str2.equals("--translation") && Build.VERSION.SDK_INT >= 31) {
                    }
                    break;
                case 100470631:
                    break;
                case 472614934:
                    break;
                case 1159329357:
                    if (str2.equals("--contentcapture") && Build.VERSION.SDK_INT >= 29) {
                    }
                    break;
                case 1455016274:
                    if (str2.equals("--autofill") && Build.VERSION.SDK_INT >= 26) {
                    }
                    break;
            }
            return;
        }
        printWriter.print(str);
        printWriter.print("Local FragmentActivity ");
        printWriter.print(Integer.toHexString(System.identityHashCode(this)));
        printWriter.println(" State:");
        String str3 = str + "  ";
        printWriter.print(str3);
        printWriter.print("mCreated=");
        printWriter.print(this.f13734H);
        printWriter.print(" mResumed=");
        printWriter.print(this.f13735I);
        printWriter.print(" mStopped=");
        printWriter.print(this.f13736J);
        if (getApplication() != null) {
            new l5.g(this, j()).d(str3, printWriter);
        }
        ((C0967z) this.f13732F.f8065b).f14016e.v(str, fileDescriptor, printWriter, strArr);
    }

    @Override // f.l, android.app.Activity
    public void onActivityResult(int i9, int i10, Intent intent) {
        this.f13732F.s();
        super.onActivityResult(i9, i10, intent);
    }

    @Override // f.l, I.AbstractActivityC0059h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f13733G.e(EnumC0402m.ON_CREATE);
        C0930M c0930m = ((C0967z) this.f13732F.f8065b).f14016e;
        c0930m.f13762H = false;
        c0930m.f13763I = false;
        c0930m.f13769O.f13809g = false;
        c0930m.u(1);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View onCreateView = ((C0967z) this.f13732F.f8065b).f14016e.f13775f.onCreateView(view, str, context, attributeSet);
        return onCreateView == null ? super.onCreateView(view, str, context, attributeSet) : onCreateView;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((C0967z) this.f13732F.f8065b).f14016e.l();
        this.f13733G.e(EnumC0402m.ON_DESTROY);
    }

    @Override // f.l, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i9, MenuItem menuItem) {
        if (super.onMenuItemSelected(i9, menuItem)) {
            return true;
        }
        if (i9 == 6) {
            return ((C0967z) this.f13732F.f8065b).f14016e.j();
        }
        return false;
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        this.f13735I = false;
        ((C0967z) this.f13732F.f8065b).f14016e.u(5);
        this.f13733G.e(EnumC0402m.ON_PAUSE);
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        this.f13733G.e(EnumC0402m.ON_RESUME);
        C0930M c0930m = ((C0967z) this.f13732F.f8065b).f14016e;
        c0930m.f13762H = false;
        c0930m.f13763I = false;
        c0930m.f13769O.f13809g = false;
        c0930m.u(7);
    }

    @Override // f.l, android.app.Activity
    public void onRequestPermissionsResult(int i9, String[] strArr, int[] iArr) {
        this.f13732F.s();
        super.onRequestPermissionsResult(i9, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        Y6.f fVar = this.f13732F;
        fVar.s();
        super.onResume();
        this.f13735I = true;
        ((C0967z) fVar.f8065b).f14016e.z(true);
    }

    @Override // android.app.Activity
    public void onStart() {
        Y6.f fVar = this.f13732F;
        fVar.s();
        super.onStart();
        this.f13736J = false;
        boolean z8 = this.f13734H;
        C0967z c0967z = (C0967z) fVar.f8065b;
        if (!z8) {
            this.f13734H = true;
            C0930M c0930m = c0967z.f14016e;
            c0930m.f13762H = false;
            c0930m.f13763I = false;
            c0930m.f13769O.f13809g = false;
            c0930m.u(4);
        }
        c0967z.f14016e.z(true);
        this.f13733G.e(EnumC0402m.ON_START);
        C0930M c0930m2 = c0967z.f14016e;
        c0930m2.f13762H = false;
        c0930m2.f13763I = false;
        c0930m2.f13769O.f13809g = false;
        c0930m2.u(5);
    }

    @Override // android.app.Activity
    public final void onStateNotSaved() {
        this.f13732F.s();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.f13736J = true;
        while (q(p())) {
        }
        C0930M c0930m = ((C0967z) this.f13732F.f8065b).f14016e;
        c0930m.f13763I = true;
        c0930m.f13769O.f13809g = true;
        c0930m.u(4);
        this.f13733G.e(EnumC0402m.ON_STOP);
    }

    public final C0930M p() {
        return ((C0967z) this.f13732F.f8065b).f14016e;
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View onCreateView = ((C0967z) this.f13732F.f8065b).f14016e.f13775f.onCreateView(null, str, context, attributeSet);
        return onCreateView == null ? super.onCreateView(str, context, attributeSet) : onCreateView;
    }
}
