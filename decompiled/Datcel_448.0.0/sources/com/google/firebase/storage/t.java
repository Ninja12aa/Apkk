package com.google.firebase.storage;

import H1.E;
import S0.f0;
import android.app.Activity;
import android.util.Log;
import com.google.android.gms.common.internal.D;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCanceledListener;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.RuntimeExecutionException;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.Executor;
import org.apache.tika.utils.StringUtils;

/* loaded from: classes.dex */
public abstract class t extends AbstractC0611b {

    /* renamed from: j, reason: collision with root package name */
    public static final HashMap f11060j;

    /* renamed from: k, reason: collision with root package name */
    public static final HashMap f11061k;

    /* renamed from: b, reason: collision with root package name */
    public final E f11063b;

    /* renamed from: c, reason: collision with root package name */
    public final E f11064c;

    /* renamed from: d, reason: collision with root package name */
    public final E f11065d;

    /* renamed from: e, reason: collision with root package name */
    public final E f11066e;

    /* renamed from: i, reason: collision with root package name */
    public s f11070i;

    /* renamed from: a, reason: collision with root package name */
    public final Object f11062a = new Object();

    /* renamed from: f, reason: collision with root package name */
    public final E f11067f = new E(this, -465, new f0(17));

    /* renamed from: g, reason: collision with root package name */
    public final E f11068g = new E(this, 16, new f0(18));

    /* renamed from: h, reason: collision with root package name */
    public volatile int f11069h = 1;

    static {
        HashMap hashMap = new HashMap();
        f11060j = hashMap;
        HashMap hashMap2 = new HashMap();
        f11061k = hashMap2;
        hashMap.put(1, new HashSet(Arrays.asList(16, 256)));
        hashMap.put(2, new HashSet(Arrays.asList(8, 32)));
        hashMap.put(4, new HashSet(Arrays.asList(8, 32)));
        hashMap.put(16, new HashSet(Arrays.asList(2, 256)));
        hashMap.put(64, new HashSet(Arrays.asList(2, 256)));
        hashMap2.put(1, new HashSet(Arrays.asList(2, 64)));
        hashMap2.put(2, new HashSet(Arrays.asList(4, 64, 128)));
        hashMap2.put(4, new HashSet(Arrays.asList(4, 64, 128)));
        hashMap2.put(8, new HashSet(Arrays.asList(16, 64, 128)));
        hashMap2.put(32, new HashSet(Arrays.asList(256, 64, 128)));
    }

    public t() {
        final int i9 = 0;
        this.f11063b = new E(this, 128, new A(this) { // from class: com.google.firebase.storage.o

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ t f11049b;

            {
                this.f11049b = this;
            }

            @Override // com.google.firebase.storage.A
            public final void c(Object obj, Object obj2) {
                switch (i9) {
                    case 0:
                        t tVar = this.f11049b;
                        tVar.getClass();
                        u.f11071c.a(tVar);
                        ((OnSuccessListener) obj).onSuccess((s) obj2);
                        break;
                    case 1:
                        t tVar2 = this.f11049b;
                        tVar2.getClass();
                        u.f11071c.a(tVar2);
                        ((OnFailureListener) obj).onFailure(((s) obj2).f11058a);
                        break;
                    case 2:
                        t tVar3 = this.f11049b;
                        tVar3.getClass();
                        u.f11071c.a(tVar3);
                        ((OnCompleteListener) obj).onComplete(tVar3);
                        break;
                    default:
                        t tVar4 = this.f11049b;
                        tVar4.getClass();
                        u.f11071c.a(tVar4);
                        ((OnCanceledListener) obj).onCanceled();
                        break;
                }
            }
        });
        final int i10 = 1;
        this.f11064c = new E(this, 64, new A(this) { // from class: com.google.firebase.storage.o

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ t f11049b;

            {
                this.f11049b = this;
            }

            @Override // com.google.firebase.storage.A
            public final void c(Object obj, Object obj2) {
                switch (i10) {
                    case 0:
                        t tVar = this.f11049b;
                        tVar.getClass();
                        u.f11071c.a(tVar);
                        ((OnSuccessListener) obj).onSuccess((s) obj2);
                        break;
                    case 1:
                        t tVar2 = this.f11049b;
                        tVar2.getClass();
                        u.f11071c.a(tVar2);
                        ((OnFailureListener) obj).onFailure(((s) obj2).f11058a);
                        break;
                    case 2:
                        t tVar3 = this.f11049b;
                        tVar3.getClass();
                        u.f11071c.a(tVar3);
                        ((OnCompleteListener) obj).onComplete(tVar3);
                        break;
                    default:
                        t tVar4 = this.f11049b;
                        tVar4.getClass();
                        u.f11071c.a(tVar4);
                        ((OnCanceledListener) obj).onCanceled();
                        break;
                }
            }
        });
        final int i11 = 2;
        this.f11065d = new E(this, 448, new A(this) { // from class: com.google.firebase.storage.o

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ t f11049b;

            {
                this.f11049b = this;
            }

            @Override // com.google.firebase.storage.A
            public final void c(Object obj, Object obj2) {
                switch (i11) {
                    case 0:
                        t tVar = this.f11049b;
                        tVar.getClass();
                        u.f11071c.a(tVar);
                        ((OnSuccessListener) obj).onSuccess((s) obj2);
                        break;
                    case 1:
                        t tVar2 = this.f11049b;
                        tVar2.getClass();
                        u.f11071c.a(tVar2);
                        ((OnFailureListener) obj).onFailure(((s) obj2).f11058a);
                        break;
                    case 2:
                        t tVar3 = this.f11049b;
                        tVar3.getClass();
                        u.f11071c.a(tVar3);
                        ((OnCompleteListener) obj).onComplete(tVar3);
                        break;
                    default:
                        t tVar4 = this.f11049b;
                        tVar4.getClass();
                        u.f11071c.a(tVar4);
                        ((OnCanceledListener) obj).onCanceled();
                        break;
                }
            }
        });
        final int i12 = 3;
        this.f11066e = new E(this, 256, new A(this) { // from class: com.google.firebase.storage.o

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ t f11049b;

            {
                this.f11049b = this;
            }

            @Override // com.google.firebase.storage.A
            public final void c(Object obj, Object obj2) {
                switch (i12) {
                    case 0:
                        t tVar = this.f11049b;
                        tVar.getClass();
                        u.f11071c.a(tVar);
                        ((OnSuccessListener) obj).onSuccess((s) obj2);
                        break;
                    case 1:
                        t tVar2 = this.f11049b;
                        tVar2.getClass();
                        u.f11071c.a(tVar2);
                        ((OnFailureListener) obj).onFailure(((s) obj2).f11058a);
                        break;
                    case 2:
                        t tVar3 = this.f11049b;
                        tVar3.getClass();
                        u.f11071c.a(tVar3);
                        ((OnCompleteListener) obj).onComplete(tVar3);
                        break;
                    default:
                        t tVar4 = this.f11049b;
                        tVar4.getClass();
                        u.f11071c.a(tVar4);
                        ((OnCanceledListener) obj).onCanceled();
                        break;
                }
            }
        });
    }

    public static String c(int i9) {
        return i9 != 1 ? i9 != 2 ? i9 != 4 ? i9 != 8 ? i9 != 16 ? i9 != 32 ? i9 != 64 ? i9 != 128 ? i9 != 256 ? "Unknown Internal State!" : "INTERNAL_STATE_CANCELED" : "INTERNAL_STATE_SUCCESS" : "INTERNAL_STATE_FAILURE" : "INTERNAL_STATE_CANCELING" : "INTERNAL_STATE_PAUSED" : "INTERNAL_STATE_PAUSING" : "INTERNAL_STATE_IN_PROGRESS" : "INTERNAL_STATE_QUEUED" : "INTERNAL_STATE_NOT_STARTED";
    }

    public final void a() {
        if (isComplete() || (this.f11069h & 16) != 0 || this.f11069h == 2 || o(256, false)) {
            return;
        }
        o(64, false);
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task addOnCanceledListener(OnCanceledListener onCanceledListener) {
        D.g(onCanceledListener);
        this.f11066e.d(null, null, onCanceledListener);
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task addOnCompleteListener(OnCompleteListener onCompleteListener) {
        D.g(onCompleteListener);
        this.f11065d.d(null, null, onCompleteListener);
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task addOnFailureListener(OnFailureListener onFailureListener) {
        D.g(onFailureListener);
        this.f11064c.d(null, null, onFailureListener);
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task addOnSuccessListener(OnSuccessListener onSuccessListener) {
        D.g(onSuccessListener);
        this.f11063b.d(null, null, onSuccessListener);
        return this;
    }

    public final s b() {
        s sVar = this.f11070i;
        if (sVar != null) {
            return sVar;
        }
        if (!isComplete()) {
            return null;
        }
        if (this.f11070i == null) {
            this.f11070i = m();
        }
        return this.f11070i;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task continueWith(Continuation continuation) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f11065d.d(null, null, new H6.a(this, continuation, taskCompletionSource, 1));
        return taskCompletionSource.getTask();
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task continueWithTask(Continuation continuation) {
        CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource(cancellationTokenSource.getToken());
        this.f11065d.d(null, null, new q(this, continuation, taskCompletionSource, cancellationTokenSource));
        return taskCompletionSource.getTask();
    }

    public abstract n d();

    public abstract void e();

    public void f() {
    }

    public boolean g() {
        return p(new int[]{16, 8}, true);
    }

    @Override // com.google.android.gms.tasks.Task
    public final Exception getException() {
        if (b() == null) {
            return null;
        }
        return b().f11058a;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Object getResult() {
        if (b() == null) {
            throw new IllegalStateException();
        }
        j jVar = b().f11058a;
        if (jVar == null) {
            return b();
        }
        throw new RuntimeExecutionException(jVar);
    }

    public final void h() {
        if (o(2, false)) {
            l();
        }
    }

    public void i() {
    }

    @Override // com.google.android.gms.tasks.Task
    public final boolean isCanceled() {
        return this.f11069h == 256;
    }

    @Override // com.google.android.gms.tasks.Task
    public final boolean isComplete() {
        return (this.f11069h & 448) != 0;
    }

    @Override // com.google.android.gms.tasks.Task
    public final boolean isSuccessful() {
        return (this.f11069h & 128) != 0;
    }

    public boolean j() {
        if (!o(2, true)) {
            return false;
        }
        i();
        l();
        return true;
    }

    public abstract void k();

    public abstract void l();

    public final s m() {
        s n2;
        synchronized (this.f11062a) {
            n2 = n();
        }
        return n2;
    }

    public abstract s n();

    public final boolean o(int i9, boolean z8) {
        return p(new int[]{i9}, z8);
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task onSuccessTask(SuccessContinuation successContinuation) {
        CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource(cancellationTokenSource.getToken());
        this.f11063b.d(null, null, new r(successContinuation, taskCompletionSource, cancellationTokenSource));
        return taskCompletionSource.getTask();
    }

    public final boolean p(int[] iArr, boolean z8) {
        String substring;
        HashMap hashMap = z8 ? f11060j : f11061k;
        synchronized (this.f11062a) {
            try {
                for (int i9 : iArr) {
                    HashSet hashSet = (HashSet) hashMap.get(Integer.valueOf(this.f11069h));
                    if (hashSet != null && hashSet.contains(Integer.valueOf(i9))) {
                        this.f11069h = i9;
                        int i10 = this.f11069h;
                        if (i10 == 2) {
                            u uVar = u.f11071c;
                            synchronized (uVar.f11073b) {
                                uVar.f11072a.put(d().toString(), new WeakReference(this));
                            }
                        } else if (i10 == 4) {
                            f();
                        } else if (i10 != 16 && i10 != 64 && i10 != 128 && i10 == 256) {
                            e();
                        }
                        this.f11063b.j();
                        this.f11064c.j();
                        this.f11066e.j();
                        this.f11065d.j();
                        this.f11068g.j();
                        this.f11067f.j();
                        if (Log.isLoggable("StorageTask", 3)) {
                            Log.d("StorageTask", "changed internal state to: " + c(i9) + " isUser: " + z8 + " from state:" + c(this.f11069h));
                        }
                        return true;
                    }
                }
                StringBuilder sb = new StringBuilder();
                sb.append("unable to change internal state to: ");
                if (iArr.length == 0) {
                    substring = StringUtils.EMPTY;
                } else {
                    StringBuilder sb2 = new StringBuilder();
                    for (int i11 : iArr) {
                        sb2.append(c(i11));
                        sb2.append(", ");
                    }
                    substring = sb2.substring(0, sb2.length() - 2);
                }
                sb.append(substring);
                sb.append(" isUser: ");
                sb.append(z8);
                sb.append(" from state:");
                sb.append(c(this.f11069h));
                Log.w("StorageTask", sb.toString());
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task addOnCanceledListener(Executor executor, OnCanceledListener onCanceledListener) {
        D.g(onCanceledListener);
        D.g(executor);
        this.f11066e.d(null, executor, onCanceledListener);
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task addOnCompleteListener(Executor executor, OnCompleteListener onCompleteListener) {
        D.g(onCompleteListener);
        D.g(executor);
        this.f11065d.d(null, executor, onCompleteListener);
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task addOnFailureListener(Executor executor, OnFailureListener onFailureListener) {
        D.g(onFailureListener);
        D.g(executor);
        this.f11064c.d(null, executor, onFailureListener);
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task addOnSuccessListener(Executor executor, OnSuccessListener onSuccessListener) {
        D.g(executor);
        D.g(onSuccessListener);
        this.f11063b.d(null, executor, onSuccessListener);
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task continueWith(Executor executor, Continuation continuation) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f11065d.d(null, executor, new H6.a(this, continuation, taskCompletionSource, 1));
        return taskCompletionSource.getTask();
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task addOnCanceledListener(Activity activity, OnCanceledListener onCanceledListener) {
        D.g(onCanceledListener);
        D.g(activity);
        this.f11066e.d(activity, null, onCanceledListener);
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task addOnCompleteListener(Activity activity, OnCompleteListener onCompleteListener) {
        D.g(onCompleteListener);
        D.g(activity);
        this.f11065d.d(activity, null, onCompleteListener);
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task addOnFailureListener(Activity activity, OnFailureListener onFailureListener) {
        D.g(onFailureListener);
        D.g(activity);
        this.f11064c.d(activity, null, onFailureListener);
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task addOnSuccessListener(Activity activity, OnSuccessListener onSuccessListener) {
        D.g(activity);
        D.g(onSuccessListener);
        this.f11063b.d(activity, null, onSuccessListener);
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task continueWithTask(Executor executor, Continuation continuation) {
        CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource(cancellationTokenSource.getToken());
        this.f11065d.d(null, executor, new q(this, continuation, taskCompletionSource, cancellationTokenSource));
        return taskCompletionSource.getTask();
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task onSuccessTask(Executor executor, SuccessContinuation successContinuation) {
        CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource(cancellationTokenSource.getToken());
        this.f11063b.d(null, executor, new r(successContinuation, taskCompletionSource, cancellationTokenSource));
        return taskCompletionSource.getTask();
    }

    @Override // com.google.android.gms.tasks.Task
    public final Object getResult(Class cls) {
        if (b() != null) {
            if (!cls.isInstance(b().f11058a)) {
                j jVar = b().f11058a;
                if (jVar == null) {
                    return b();
                }
                throw new RuntimeExecutionException(jVar);
            }
            throw ((Throwable) cls.cast(b().f11058a));
        }
        throw new IllegalStateException();
    }
}
