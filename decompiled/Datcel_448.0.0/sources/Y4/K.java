package Y4;

import android.util.Base64;
import android.util.Log;
import com.google.android.gms.internal.p002firebaseauthapi.zzahj;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.play.core.integrity.IntegrityManager;
import com.google.android.play.core.integrity.IntegrityTokenRequest;
import java.security.MessageDigest;

/* loaded from: classes.dex */
public final class K implements Continuation {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f7916a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ IntegrityManager f7917b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0340s f7918c;

    public K(C0340s c0340s, String str, IntegrityManager integrityManager) {
        this.f7916a = str;
        this.f7917b = integrityManager;
        this.f7918c = c0340s;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final /* synthetic */ Object then(Task task) {
        if (task.isSuccessful()) {
            this.f7918c.f8009b = ((zzahj) task.getResult()).zza();
            return this.f7917b.requestIntegrityToken(IntegrityTokenRequest.builder().setCloudProjectNumber(Long.parseLong(((zzahj) task.getResult()).zza())).setNonce(new String(Base64.encode(MessageDigest.getInstance("SHA-256").digest(this.f7916a.getBytes("UTF-8")), 11))).build());
        }
        Log.e("s", "Problem retrieving Play Integrity producer project:  " + task.getException().getMessage());
        return Tasks.forException(task.getException());
    }
}
