package J2;

import android.content.DialogInterface;
import android.content.Intent;
import android.media.MediaCodec;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import s0.C1226a;
import s0.C1227b;

/* loaded from: classes.dex */
public final class F extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3483a;

    /* renamed from: b, reason: collision with root package name */
    public Object f3484b;

    public /* synthetic */ F() {
        this.f3483a = 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0144 A[ORIG_RETURN, RETURN] */
    @Override // android.os.Handler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void handleMessage(Message message) {
        L0.e eVar;
        int size;
        l5.g[] gVarArr;
        switch (this.f3483a) {
            case 0:
                if (O2.a.b(this)) {
                    return;
                }
                try {
                    kotlin.jvm.internal.k.f(message, "message");
                    H h9 = (H) this.f3484b;
                    h9.getClass();
                    if (message.what == h9.f3491t) {
                        Bundle data = message.getData();
                        if (data.getString("com.facebook.platform.status.ERROR_TYPE") != null) {
                            h9.a(null);
                        } else {
                            h9.a(data);
                        }
                        try {
                            h9.f3485a.unbindService(h9);
                            return;
                        } catch (IllegalArgumentException unused) {
                            return;
                        }
                    }
                    return;
                } catch (Throwable th) {
                    O2.a.a(th, this);
                    return;
                }
            case 1:
                L0.f fVar = (L0.f) this.f3484b;
                fVar.getClass();
                int i9 = message.what;
                L0.e eVar2 = null;
                if (i9 == 1) {
                    eVar = (L0.e) message.obj;
                    try {
                        fVar.f4160a.queueInputBuffer(eVar.f4153a, 0, eVar.f4154b, eVar.f4156d, eVar.f4157e);
                    } catch (RuntimeException e9) {
                        AtomicReference atomicReference = fVar.f4163d;
                        while (!atomicReference.compareAndSet(null, e9) && atomicReference.get() == null) {
                        }
                    }
                } else {
                    if (i9 != 2) {
                        if (i9 == 3) {
                            fVar.f4164e.c();
                        } else if (i9 != 4) {
                            AtomicReference atomicReference2 = fVar.f4163d;
                            IllegalStateException illegalStateException = new IllegalStateException(String.valueOf(message.what));
                            while (!atomicReference2.compareAndSet(null, illegalStateException) && atomicReference2.get() == null) {
                            }
                        } else {
                            try {
                                fVar.f4160a.setParameters((Bundle) message.obj);
                            } catch (RuntimeException e10) {
                                AtomicReference atomicReference3 = fVar.f4163d;
                                while (!atomicReference3.compareAndSet(null, e10) && atomicReference3.get() == null) {
                                }
                            }
                        }
                        if (eVar2 == null) {
                            ArrayDeque arrayDeque = L0.f.f4158g;
                            synchronized (arrayDeque) {
                                arrayDeque.add(eVar2);
                            }
                            return;
                        }
                        return;
                    }
                    eVar = (L0.e) message.obj;
                    int i10 = eVar.f4153a;
                    MediaCodec.CryptoInfo cryptoInfo = eVar.f4155c;
                    long j9 = eVar.f4156d;
                    int i11 = eVar.f4157e;
                    try {
                        synchronized (L0.f.f4159h) {
                            fVar.f4160a.queueSecureInputBuffer(i10, 0, cryptoInfo, j9, i11);
                        }
                    } catch (RuntimeException e11) {
                        AtomicReference atomicReference4 = fVar.f4163d;
                        while (!atomicReference4.compareAndSet(null, e11) && atomicReference4.get() == null) {
                        }
                    }
                }
                eVar2 = eVar;
                if (eVar2 == null) {
                }
            case 2:
                int i12 = message.what;
                if (i12 == -3 || i12 == -2 || i12 == -1) {
                    ((DialogInterface.OnClickListener) message.obj).onClick((DialogInterface) ((WeakReference) this.f3484b).get(), message.what);
                    return;
                } else {
                    if (i12 != 1) {
                        return;
                    }
                    ((DialogInterface) message.obj).dismiss();
                    return;
                }
            default:
                if (message.what != 1) {
                    super.handleMessage(message);
                    return;
                }
                C1227b c1227b = (C1227b) this.f3484b;
                while (true) {
                    synchronized (c1227b.f15850b) {
                        try {
                            size = c1227b.f15852d.size();
                            if (size <= 0) {
                                return;
                            }
                            gVarArr = new l5.g[size];
                            c1227b.f15852d.toArray(gVarArr);
                            c1227b.f15852d.clear();
                        } finally {
                        }
                    }
                    for (int i13 = 0; i13 < size; i13++) {
                        l5.g gVar = gVarArr[i13];
                        int size2 = ((ArrayList) gVar.f14179c).size();
                        for (int i14 = 0; i14 < size2; i14++) {
                            C1226a c1226a = (C1226a) ((ArrayList) gVar.f14179c).get(i14);
                            if (!c1226a.f15846d) {
                                c1226a.f15844b.onReceive(c1227b.f15849a, (Intent) gVar.f14178b);
                            }
                        }
                    }
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ F(Object obj, Looper looper, int i9) {
        super(looper);
        this.f3483a = i9;
        this.f3484b = obj;
    }

    public F(H h9) {
        this.f3483a = 0;
        this.f3484b = h9;
    }
}
