package E0;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: E0.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MenuProvider.java */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0595p {
    boolean a(@NonNull MenuItem menuItem);

    default void b(@NonNull Menu menu) {
    }

    void c(@NonNull Menu menu, @NonNull MenuInflater menuInflater);

    default void d(@NonNull Menu menu) {
    }
}
