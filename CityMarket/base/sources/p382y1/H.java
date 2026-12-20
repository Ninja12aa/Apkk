package p382y1;

import android.view.View;
import android.view.WindowId;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: WindowIdApi18.java */
/* JADX INFO: loaded from: classes.dex */
public class H implements I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WindowId f37687a;

    public H(@NonNull View view) {
        this.f37687a = view.getWindowId();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof H) && ((H) obj).f37687a.equals(this.f37687a);
    }

    public final int hashCode() {
        return this.f37687a.hashCode();
    }
}
