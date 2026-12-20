package Rb;

import p174kotlin.Metadata;

/* JADX INFO: compiled from: MigrationRecovery.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000B\u0007¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"LRb/a;", "<init>", "()V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class a implements M9.b {
    public abstract boolean a();

    public abstract void b();

    @Override // M9.b
    public final void start() {
        if (a()) {
            S9.a.i("Recovering missing push subscription ID in the config model store.", null);
            b();
        }
    }
}
