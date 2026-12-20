package p259q5;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class a1 extends Fragment implements InterfaceC3199j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final WeakHashMap f35060b = new WeakHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c1 f35061a = new c1();

    @Override // p259q5.InterfaceC3199j
    public final C3197i a(Class cls, String str) {
        return (C3197i) cls.cast(this.f35061a.f35077a.get(str));
    }

    @Override // p259q5.InterfaceC3199j
    public final Activity b() {
        return getActivity();
    }

    @Override // p259q5.InterfaceC3199j
    public final void c(String str, @NonNull R0 r10) {
        this.f35061a.a(str, r10);
    }

    @Override // android.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        Iterator it = this.f35061a.f35077a.values().iterator();
        while (it.hasNext()) {
            ((C3197i) it.next()).a(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        Iterator it = this.f35061a.f35077a.values().iterator();
        while (it.hasNext()) {
            ((C3197i) it.next()).d(i10, i11, intent);
        }
    }

    @Override // android.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f35061a.b(bundle);
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        c1 c1Var = this.f35061a;
        c1Var.f35078b = 5;
        Iterator it = c1Var.f35077a.values().iterator();
        while (it.hasNext()) {
            ((C3197i) it.next()).getClass();
        }
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        c1 c1Var = this.f35061a;
        c1Var.f35078b = 3;
        Iterator it = c1Var.f35077a.values().iterator();
        while (it.hasNext()) {
            ((C3197i) it.next()).f();
        }
    }

    @Override // android.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.f35061a.c(bundle);
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        c1 c1Var = this.f35061a;
        c1Var.f35078b = 2;
        Iterator it = c1Var.f35077a.values().iterator();
        while (it.hasNext()) {
            ((C3197i) it.next()).h();
        }
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        c1 c1Var = this.f35061a;
        c1Var.f35078b = 4;
        Iterator it = c1Var.f35077a.values().iterator();
        while (it.hasNext()) {
            ((C3197i) it.next()).i();
        }
    }
}
