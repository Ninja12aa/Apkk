package C5;

import android.text.TextUtils;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1120a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f1121b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f1122c;

    public /* synthetic */ c(e eVar, boolean z8, int i9) {
        this.f1120a = i9;
        this.f1121b = eVar;
        this.f1122c = z8;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        D5.b i9;
        switch (this.f1120a) {
            case 0:
                this.f1121b.a(this.f1122c);
                return;
            default:
                e eVar = this.f1121b;
                boolean z8 = this.f1122c;
                D5.b d4 = eVar.d();
                try {
                    int i10 = d4.f1519b;
                    if (!(i10 == 5)) {
                        if (!(i10 == 3)) {
                            if (!z8 && !eVar.f1128d.a(d4)) {
                                return;
                            }
                            i9 = eVar.b(d4);
                            eVar.f(i9);
                            synchronized (eVar) {
                                if (eVar.f1135k.size() != 0 && !TextUtils.equals(d4.f1518a, i9.f1518a)) {
                                    Iterator it = eVar.f1135k.iterator();
                                    while (it.hasNext()) {
                                        h7.c cVar = (h7.c) it.next();
                                        String str = i9.f1518a;
                                        cVar.getClass();
                                        HashMap hashMap = new HashMap();
                                        hashMap.put("token", str);
                                        cVar.f12398a.b(hashMap);
                                    }
                                }
                            }
                            if (i9.f1519b == 4) {
                                String str2 = i9.f1518a;
                                synchronized (eVar) {
                                    eVar.f1134j = str2;
                                }
                            }
                            int i11 = i9.f1519b;
                            if (i11 == 5) {
                                eVar.j(new g());
                                return;
                            } else if (i11 == 2 || i11 == 1) {
                                eVar.j(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
                                return;
                            } else {
                                eVar.k(i9);
                                return;
                            }
                        }
                    }
                    i9 = eVar.i(d4);
                    eVar.f(i9);
                    synchronized (eVar) {
                    }
                } catch (g e9) {
                    eVar.j(e9);
                    return;
                }
                break;
        }
    }
}
