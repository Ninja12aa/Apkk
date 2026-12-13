package s3;

import android.os.IInterface;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;

/* loaded from: classes.dex */
public interface l extends IInterface {
    void b(Status status);

    void i(Status status);

    void j(GoogleSignInAccount googleSignInAccount, Status status);
}
