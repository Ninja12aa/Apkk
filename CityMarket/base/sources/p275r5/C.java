package p275r5;

import android.app.Activity;
import android.content.Intent;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C extends E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Intent f35472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Activity f35473b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f35474c;

    public C(Intent intent, Activity activity, int i10) {
        this.f35472a = intent;
        this.f35473b = activity;
        this.f35474c = i10;
    }

    @Override // p275r5.E
    public final void a() {
        Intent intent = this.f35472a;
        if (intent != null) {
            this.f35473b.startActivityForResult(intent, this.f35474c);
        }
    }
}
