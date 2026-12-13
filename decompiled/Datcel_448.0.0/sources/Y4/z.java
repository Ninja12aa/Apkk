package Y4;

import X4.AbstractC0315o;
import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.p002firebaseauthapi.zzaj;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;

/* loaded from: classes.dex */
public final class z {

    /* renamed from: c, reason: collision with root package name */
    public static final zzaj f8023c = zzaj.zza("firebaseAppName", "firebaseUserUid", "operation", "tenantId", "verifyAssertionRequest", "statusCode", "statusMessage", "timestamp");

    /* renamed from: d, reason: collision with root package name */
    public static final z f8024d;

    /* renamed from: a, reason: collision with root package name */
    public Task f8025a;

    /* renamed from: b, reason: collision with root package name */
    public long f8026b;

    static {
        z zVar = new z();
        zVar.f8026b = 0L;
        f8024d = zVar;
    }

    public static void a(Context context, Status status) {
        SharedPreferences.Editor edit = context.getSharedPreferences("com.google.firebase.auth.internal.ProcessDeathHelper", 0).edit();
        edit.putInt("statusCode", status.f9979a);
        edit.putString("statusMessage", status.f9980b);
        edit.putLong("timestamp", System.currentTimeMillis());
        edit.commit();
    }

    public static void b(Context context, FirebaseAuth firebaseAuth) {
        com.google.android.gms.common.internal.D.g(context);
        com.google.android.gms.common.internal.D.g(firebaseAuth);
        SharedPreferences.Editor edit = context.getSharedPreferences("com.google.firebase.auth.internal.ProcessDeathHelper", 0).edit();
        Q4.i iVar = firebaseAuth.f10922a;
        iVar.b();
        edit.putString("firebaseAppName", iVar.f5449b);
        edit.commit();
    }

    public static void c(Context context, FirebaseAuth firebaseAuth, AbstractC0315o abstractC0315o) {
        com.google.android.gms.common.internal.D.g(context);
        SharedPreferences.Editor edit = context.getSharedPreferences("com.google.firebase.auth.internal.ProcessDeathHelper", 0).edit();
        Q4.i iVar = firebaseAuth.f10922a;
        iVar.b();
        edit.putString("firebaseAppName", iVar.f5449b);
        edit.putString("firebaseUserUid", ((C0329g) abstractC0315o).f7966b.f7952a);
        edit.commit();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void d(SharedPreferences sharedPreferences) {
        SharedPreferences.Editor edit = sharedPreferences.edit();
        zzaj zzajVar = f8023c;
        int size = zzajVar.size();
        int i9 = 0;
        while (i9 < size) {
            E e9 = zzajVar.get(i9);
            i9++;
            edit.remove((String) e9);
        }
        edit.commit();
    }
}
