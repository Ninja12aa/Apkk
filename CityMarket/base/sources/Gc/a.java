package Gc;

import Tc.f;
import Tc.i;
import java.util.ArrayList;

/* JADX INFO: compiled from: CompositeDisposable.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements b, Jc.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i<b> f2464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f2465b;

    public a() {
    }

    public a(Iterable<? extends b> iterable) {
        io.reactivex.internal.functions.a.b(iterable, "resources is null");
        this.f2464a = new i<>();
        for (b bVar : iterable) {
            io.reactivex.internal.functions.a.b(bVar, "Disposable item is null");
            this.f2464a.a(bVar);
        }
    }

    public a(b... bVarArr) {
        io.reactivex.internal.functions.a.b(bVarArr, "resources is null");
        this.f2464a = new i<>(bVarArr.length + 1);
        for (b bVar : bVarArr) {
            io.reactivex.internal.functions.a.b(bVar, "Disposable item is null");
            this.f2464a.a(bVar);
        }
    }

    @Override // Jc.b
    public final boolean a(b bVar) {
        io.reactivex.internal.functions.a.b(bVar, "d is null");
        if (!this.f2465b) {
            synchronized (this) {
                try {
                    if (!this.f2465b) {
                        i<b> iVar = this.f2464a;
                        if (iVar == null) {
                            iVar = new i<>();
                            this.f2464a = iVar;
                        }
                        iVar.a(bVar);
                        return true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        bVar.dispose();
        return false;
    }

    @Override // Jc.b
    public final boolean b(b bVar) {
        if (!c(bVar)) {
            return false;
        }
        bVar.dispose();
        return true;
    }

    @Override // Jc.b
    public final boolean c(b bVar) {
        b bVar2;
        io.reactivex.internal.functions.a.b(bVar, "Disposable item is null");
        if (this.f2465b) {
            return false;
        }
        synchronized (this) {
            try {
                if (this.f2465b) {
                    return false;
                }
                i<b> iVar = this.f2464a;
                if (iVar != null) {
                    b[] bVarArr = iVar.f8206e;
                    int i10 = iVar.f8203b;
                    int iHashCode = bVar.hashCode() * (-1640531527);
                    int i11 = (iHashCode ^ (iHashCode >>> 16)) & i10;
                    b bVar3 = bVarArr[i11];
                    if (bVar3 != null) {
                        if (bVar3.equals(bVar)) {
                            iVar.b(i11, i10, bVarArr);
                        } else {
                            do {
                                i11 = (i11 + 1) & i10;
                                bVar2 = bVarArr[i11];
                                if (bVar2 == null) {
                                }
                            } while (!bVar2.equals(bVar));
                            iVar.b(i11, i10, bVarArr);
                        }
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final int d() {
        if (this.f2465b) {
            return 0;
        }
        synchronized (this) {
            try {
                if (this.f2465b) {
                    return 0;
                }
                i<b> iVar = this.f2464a;
                return iVar != null ? iVar.f8204c : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // Gc.b
    public final void dispose() {
        if (this.f2465b) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f2465b) {
                    return;
                }
                this.f2465b = true;
                i<b> iVar = this.f2464a;
                ArrayList arrayList = null;
                this.f2464a = null;
                if (iVar == null) {
                    return;
                }
                for (b bVar : iVar.f8206e) {
                    if (bVar instanceof b) {
                        try {
                            bVar.dispose();
                        } catch (Throwable th) {
                            Hc.b.a(th);
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            arrayList.add(th);
                        }
                    }
                }
                if (arrayList != null) {
                    if (arrayList.size() != 1) {
                        throw new Hc.a(arrayList);
                    }
                    throw f.c((Throwable) arrayList.get(0));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
