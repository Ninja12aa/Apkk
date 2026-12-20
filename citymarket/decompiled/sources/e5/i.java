package e5;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.Pair;
import android.view.KeyEvent;
import android.view.MenuItem;
import java.util.List;
import s4.p;

/* loaded from: classes.dex */
public interface i {
    boolean a(MenuItem menuItem);

    boolean b(String str);

    void c(p pVar);

    List d();

    Pair e(Bundle bundle, z2.b bVar);

    void f(Bundle bundle);

    boolean g(String str);

    boolean h(z2.b bVar, p pVar);

    boolean i(s4.j jVar, CharSequence charSequence);

    j j(l lVar, Intent intent);

    void k();

    boolean l();

    e3.f m(String str);

    boolean n(String str);

    void onConfigurationChanged(Configuration configuration);

    void onCreate(Bundle bundle);

    boolean onKeyUp(int i10, KeyEvent keyEvent);

    void onPause();

    void onResume();

    void onSaveInstanceState(Bundle bundle);

    void onStart();

    void onStop();
}
