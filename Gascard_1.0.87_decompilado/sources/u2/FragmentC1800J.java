package u2;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: u2.J, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class FragmentC1800J extends Fragment implements InterfaceC1810i {

    /* renamed from: L, reason: collision with root package name */
    public static final WeakHashMap f13503L = new WeakHashMap();

    /* renamed from: H, reason: collision with root package name */
    public final M4.j f13504H = new M4.j(5, false);

    @Override // u2.InterfaceC1810i
    public final void d(r rVar) {
        this.f13504H.g(rVar);
    }

    @Override // android.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.f13504H.f2152b).values().iterator();
        while (it.hasNext()) {
            ((r) it.next()).getClass();
        }
    }

    @Override // u2.InterfaceC1810i
    public final r e() {
        return (r) r.class.cast(((Map) this.f13504H.f2152b).get("ConnectionlessLifecycleHelper"));
    }

    @Override // u2.InterfaceC1810i
    public final Activity h() {
        return getActivity();
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i6, int i7, Intent intent) {
        super.onActivityResult(i6, i7, intent);
        this.f13504H.j(i6, i7, intent);
    }

    @Override // android.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f13504H.h(bundle);
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        M4.j jVar = this.f13504H;
        jVar.f2151a = 5;
        Iterator it = ((Map) jVar.f2152b).values().iterator();
        while (it.hasNext()) {
            ((r) it.next()).getClass();
        }
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        M4.j jVar = this.f13504H;
        jVar.f2151a = 3;
        Iterator it = ((Map) jVar.f2152b).values().iterator();
        while (it.hasNext()) {
            ((r) it.next()).d();
        }
    }

    @Override // android.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.f13504H.k(bundle);
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        M4.j jVar = this.f13504H;
        jVar.f2151a = 2;
        for (r rVar : ((Map) jVar.f2152b).values()) {
            rVar.f13548L = true;
            rVar.d();
        }
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        M4.j jVar = this.f13504H;
        jVar.f2151a = 4;
        Iterator it = ((Map) jVar.f2152b).values().iterator();
        while (it.hasNext()) {
            ((r) it.next()).c();
        }
    }
}
