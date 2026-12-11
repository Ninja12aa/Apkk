package E2;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class D extends Fragment implements f {

    /* renamed from: T, reason: collision with root package name */
    public static final WeakHashMap f1317T = new WeakHashMap();

    /* renamed from: S, reason: collision with root package name */
    public final B4.a f1318S = new B4.a(1, (byte) 0);

    @Override // E2.f
    public final void a(k kVar) {
        this.f1318S.l(kVar);
    }

    @Override // E2.f
    public final k b() {
        return (k) k.class.cast(((Map) this.f1318S.f389c).get("ConnectionlessLifecycleHelper"));
    }

    @Override // E2.f
    public final Activity c() {
        return getActivity();
    }

    @Override // android.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.f1318S.f389c).values().iterator();
        while (it.hasNext()) {
            ((k) it.next()).getClass();
        }
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i5, int i6, Intent intent) {
        super.onActivityResult(i5, i6, intent);
        this.f1318S.o(i5, i6, intent);
    }

    @Override // android.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f1318S.m(bundle);
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        B4.a aVar = this.f1318S;
        aVar.f388b = 5;
        Iterator it = ((Map) aVar.f389c).values().iterator();
        while (it.hasNext()) {
            ((k) it.next()).getClass();
        }
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        B4.a aVar = this.f1318S;
        aVar.f388b = 3;
        Iterator it = ((Map) aVar.f389c).values().iterator();
        while (it.hasNext()) {
            ((k) it.next()).d();
        }
    }

    @Override // android.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.f1318S.p(bundle);
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        B4.a aVar = this.f1318S;
        aVar.f388b = 2;
        for (k kVar : ((Map) aVar.f389c).values()) {
            kVar.f1355T = true;
            kVar.d();
        }
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        B4.a aVar = this.f1318S;
        aVar.f388b = 4;
        Iterator it = ((Map) aVar.f389c).values().iterator();
        while (it.hasNext()) {
            ((k) it.next()).c();
        }
    }
}
