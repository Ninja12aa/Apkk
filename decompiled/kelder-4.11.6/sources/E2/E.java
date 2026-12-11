package E2;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.H;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class E extends H implements f {

    /* renamed from: T, reason: collision with root package name */
    public static final WeakHashMap f1319T = new WeakHashMap();

    /* renamed from: S, reason: collision with root package name */
    public final B4.a f1320S = new B4.a(1, (byte) 0);

    @Override // E2.f
    public final void a(k kVar) {
        this.f1320S.l(kVar);
    }

    @Override // E2.f
    public final k b() {
        return (k) k.class.cast(((Map) this.f1320S.f389c).get("ConnectionlessLifecycleHelper"));
    }

    @Override // androidx.fragment.app.H
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.f1320S.f389c).values().iterator();
        while (it.hasNext()) {
            ((k) it.next()).getClass();
        }
    }

    @Override // androidx.fragment.app.H
    public final void onActivityResult(int i5, int i6, Intent intent) {
        super.onActivityResult(i5, i6, intent);
        this.f1320S.o(i5, i6, intent);
    }

    @Override // androidx.fragment.app.H
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f1320S.m(bundle);
    }

    @Override // androidx.fragment.app.H
    public final void onDestroy() {
        super.onDestroy();
        B4.a aVar = this.f1320S;
        aVar.f388b = 5;
        Iterator it = ((Map) aVar.f389c).values().iterator();
        while (it.hasNext()) {
            ((k) it.next()).getClass();
        }
    }

    @Override // androidx.fragment.app.H
    public final void onResume() {
        super.onResume();
        B4.a aVar = this.f1320S;
        aVar.f388b = 3;
        Iterator it = ((Map) aVar.f389c).values().iterator();
        while (it.hasNext()) {
            ((k) it.next()).d();
        }
    }

    @Override // androidx.fragment.app.H
    public final void onSaveInstanceState(Bundle bundle) {
        this.f1320S.p(bundle);
    }

    @Override // androidx.fragment.app.H
    public final void onStart() {
        super.onStart();
        B4.a aVar = this.f1320S;
        aVar.f388b = 2;
        for (k kVar : ((Map) aVar.f389c).values()) {
            kVar.f1355T = true;
            kVar.d();
        }
    }

    @Override // androidx.fragment.app.H
    public final void onStop() {
        super.onStop();
        B4.a aVar = this.f1320S;
        aVar.f388b = 4;
        Iterator it = ((Map) aVar.f389c).values().iterator();
        while (it.hasNext()) {
            ((k) it.next()).c();
        }
    }
}
