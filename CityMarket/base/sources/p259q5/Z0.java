package p259q5;

import W5.C1246k;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Z0 implements OnCompleteListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1246k f35057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3224w f35058b;

    public Z0(C3224w c3224w, C1246k c1246k) {
        this.f35057a = c1246k;
        Objects.requireNonNull(c3224w);
        this.f35058b = c3224w;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(@NonNull Task task) {
        this.f35058b.f35189b.remove(this.f35057a);
    }
}
