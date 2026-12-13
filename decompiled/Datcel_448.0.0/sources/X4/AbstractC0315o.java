package X4;

import Y4.C0329g;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import java.util.ArrayList;
import v3.AbstractC1390a;

/* renamed from: X4.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0315o extends AbstractC1390a implements E {
    public abstract String h();

    public abstract boolean i();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X4.g, Y4.H] */
    public final Task j() {
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(Q4.i.g(((C0329g) this).f7967c));
        firebaseAuth.getClass();
        return firebaseAuth.f10926e.zza(firebaseAuth.f10922a, this, (Y4.H) new C0307g(firebaseAuth, 0));
    }

    public abstract C0329g k(ArrayList arrayList);

    public abstract void l(ArrayList arrayList);
}
