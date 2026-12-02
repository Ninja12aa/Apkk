package B0;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import androidx.lifecycle.C0724w;
import androidx.lifecycle.EnumC0716n;
import androidx.lifecycle.EnumC0717o;
import c0.InterfaceC0752a;
import f.C0927a;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.concurrent.CopyOnWriteArraySet;
import m0.InterfaceC1392a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class H extends e.l implements InterfaceC0752a {

    /* renamed from: n0, reason: collision with root package name */
    public boolean f406n0;

    /* renamed from: o0, reason: collision with root package name */
    public boolean f407o0;

    /* renamed from: l0, reason: collision with root package name */
    public final A.j f404l0 = new A.j(4, new G(this));

    /* renamed from: m0, reason: collision with root package name */
    public final C0724w f405m0 = new C0724w(this);

    /* renamed from: p0, reason: collision with root package name */
    public boolean f408p0 = true;

    public H() {
        ((M0.e) this.f7217Q.f237M).c("android:support:lifecycle", new D(this, 0));
        final int i6 = 0;
        d(new InterfaceC1392a(this) { // from class: B0.E

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ H f396b;

            {
                this.f396b = this;
            }

            @Override // m0.InterfaceC1392a
            public final void accept(Object obj) {
                switch (i6) {
                    case 0:
                        this.f396b.f404l0.W();
                        return;
                    default:
                        this.f396b.f404l0.W();
                        return;
                }
            }
        });
        final int i7 = 1;
        this.f7224d0.add(new InterfaceC1392a(this) { // from class: B0.E

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ H f396b;

            {
                this.f396b = this;
            }

            @Override // m0.InterfaceC1392a
            public final void accept(Object obj) {
                switch (i7) {
                    case 0:
                        this.f396b.f404l0.W();
                        return;
                    default:
                        this.f396b.f404l0.W();
                        return;
                }
            }
        });
        F f2 = new F(this, 0);
        C0927a c0927a = this.f7215L;
        c0927a.getClass();
        e.l lVar = (e.l) c0927a.f7363a;
        if (lVar != null) {
            f2.a(lVar);
        }
        ((CopyOnWriteArraySet) c0927a.f7364b).add(f2);
    }

    public static boolean k(Y y2, EnumC0717o enumC0717o) {
        H h6;
        boolean z3 = false;
        for (C c6 : y2.f457c.u()) {
            if (c6 != null) {
                G g6 = c6.f380m0;
                if (g6 == null) {
                    h6 = null;
                } else {
                    h6 = g6.f403Z;
                }
                if (h6 != null) {
                    z3 |= k(c6.m(), enumC0717o);
                }
                h0 h0Var = c6.f357I0;
                if (h0Var != null) {
                    h0Var.e();
                    if (h0Var.f576Q.f6056c.a(EnumC0717o.STARTED)) {
                        c6.f357I0.f576Q.g(enumC0717o);
                        z3 = true;
                    }
                }
                if (c6.f356H0.f6056c.a(EnumC0717o.STARTED)) {
                    c6.f356H0.g(enumC0717o);
                    z3 = true;
                }
            }
        }
        return z3;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003a, code lost:
    
        if (r0.equals("--list-dumpables") == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004a, code lost:
    
        if (android.os.Build.VERSION.SDK_INT < 33) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0043, code lost:
    
        if (r0.equals("--dump-dumpable") == false) goto L37;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x0010. Please report as an issue. */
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
                        return;
                    }
                    break;
                case 100470631:
                    break;
                case 472614934:
                    break;
                case 1159329357:
                    if (str2.equals("--contentcapture") && Build.VERSION.SDK_INT >= 29) {
                        return;
                    }
                    break;
                case 1455016274:
                    if (str2.equals("--autofill") && Build.VERSION.SDK_INT >= 26) {
                        return;
                    }
                    break;
            }
        }
        printWriter.print(str);
        printWriter.print("Local FragmentActivity ");
        printWriter.print(Integer.toHexString(System.identityHashCode(this)));
        printWriter.println(" State:");
        String str3 = str + "  ";
        printWriter.print(str3);
        printWriter.print("mCreated=");
        printWriter.print(this.f406n0);
        printWriter.print(" mResumed=");
        printWriter.print(this.f407o0);
        printWriter.print(" mStopped=");
        printWriter.print(this.f408p0);
        if (getApplication() != null) {
            new io.sentry.internal.debugmeta.b(this, g()).x(str3, printWriter);
        }
        ((G) this.f404l0.f24L).f402Y.w(str, fileDescriptor, printWriter, strArr);
    }

    public final Y j() {
        return ((G) this.f404l0.f24L).f402Y;
    }

    @Override // e.l, android.app.Activity
    public void onActivityResult(int i6, int i7, Intent intent) {
        this.f404l0.W();
        super.onActivityResult(i6, i7, intent);
    }

    @Override // e.l, c0.AbstractActivityC0754c, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f405m0.e(EnumC0716n.ON_CREATE);
        Y y2 = ((G) this.f404l0.f24L).f402Y;
        y2.f446G = false;
        y2.f447H = false;
        y2.f453N.f510i = false;
        y2.u(1);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View onCreateView = ((G) this.f404l0.f24L).f402Y.f460f.onCreateView(view, str, context, attributeSet);
        return onCreateView == null ? super.onCreateView(view, str, context, attributeSet) : onCreateView;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((G) this.f404l0.f24L).f402Y.l();
        this.f405m0.e(EnumC0716n.ON_DESTROY);
    }

    @Override // e.l, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i6, MenuItem menuItem) {
        if (super.onMenuItemSelected(i6, menuItem)) {
            return true;
        }
        if (i6 == 6) {
            return ((G) this.f404l0.f24L).f402Y.j();
        }
        return false;
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        this.f407o0 = false;
        ((G) this.f404l0.f24L).f402Y.u(5);
        this.f405m0.e(EnumC0716n.ON_PAUSE);
    }

    @Override // android.app.Activity
    public final void onPostResume() {
        super.onPostResume();
        this.f405m0.e(EnumC0716n.ON_RESUME);
        Y y2 = ((G) this.f404l0.f24L).f402Y;
        y2.f446G = false;
        y2.f447H = false;
        y2.f453N.f510i = false;
        y2.u(7);
    }

    @Override // e.l, android.app.Activity
    public final void onRequestPermissionsResult(int i6, String[] strArr, int[] iArr) {
        this.f404l0.W();
        super.onRequestPermissionsResult(i6, strArr, iArr);
    }

    @Override // android.app.Activity
    public final void onResume() {
        A.j jVar = this.f404l0;
        jVar.W();
        super.onResume();
        this.f407o0 = true;
        ((G) jVar.f24L).f402Y.A(true);
    }

    @Override // android.app.Activity
    public final void onStart() {
        A.j jVar = this.f404l0;
        jVar.W();
        G g6 = (G) jVar.f24L;
        super.onStart();
        this.f408p0 = false;
        if (!this.f406n0) {
            this.f406n0 = true;
            Y y2 = g6.f402Y;
            y2.f446G = false;
            y2.f447H = false;
            y2.f453N.f510i = false;
            y2.u(4);
        }
        g6.f402Y.A(true);
        this.f405m0.e(EnumC0716n.ON_START);
        Y y6 = g6.f402Y;
        y6.f446G = false;
        y6.f447H = false;
        y6.f453N.f510i = false;
        y6.u(5);
    }

    @Override // android.app.Activity
    public final void onStateNotSaved() {
        this.f404l0.W();
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        this.f408p0 = true;
        do {
        } while (k(j(), EnumC0717o.CREATED));
        Y y2 = ((G) this.f404l0.f24L).f402Y;
        y2.f447H = true;
        y2.f453N.f510i = true;
        y2.u(4);
        this.f405m0.e(EnumC0716n.ON_STOP);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View onCreateView = ((G) this.f404l0.f24L).f402Y.f460f.onCreateView(null, str, context, attributeSet);
        return onCreateView == null ? super.onCreateView(str, context, attributeSet) : onCreateView;
    }
}
