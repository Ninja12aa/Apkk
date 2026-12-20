package com.medallia.digital.mobilesdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.i2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2543i2 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f24851f = "LocalBroadcastManager";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final boolean f24852g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final int f24853h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Object f24854i = new Object();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static C2543i2 f24855j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f24856a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap<BroadcastReceiver, ArrayList<IntentFilter>> f24857b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap<String, ArrayList<c>> f24858c = new HashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ArrayList<b> f24859d = new ArrayList<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Handler f24860e;

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.i2$a */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 1) {
                C2543i2.this.a();
            } else {
                super.handleMessage(message);
            }
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.i2$b */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Intent f24862a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final ArrayList<c> f24863b;

        public b(Intent intent, ArrayList<c> arrayList) {
            this.f24862a = intent;
            this.f24863b = arrayList;
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.i2$c */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final IntentFilter f24864a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final BroadcastReceiver f24865b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f24866c;

        public c(IntentFilter intentFilter, BroadcastReceiver broadcastReceiver) {
            this.f24864a = intentFilter;
            this.f24865b = broadcastReceiver;
        }

        public String toString() {
            return "Receiver{" + this.f24865b + " filter=" + this.f24864a + "}";
        }
    }

    private C2543i2(Context context) {
        this.f24856a = context;
        this.f24860e = new a(context.getMainLooper());
    }

    public static C2543i2 a(Context context) {
        C2543i2 c2543i2;
        synchronized (f24854i) {
            if (f24855j != null || context == null) {
                c2543i2 = f24855j;
            } else {
                try {
                    Context applicationContext = context.getApplicationContext();
                    if (applicationContext != null) {
                        f24855j = new C2543i2(applicationContext);
                    }
                } catch (Exception e10) {
                    J1.c(e10.getMessage());
                }
                c2543i2 = f24855j;
            }
            throw th;
        }
        return c2543i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        int size;
        b[] bVarArr;
        while (true) {
            synchronized (this.f24857b) {
                try {
                    size = this.f24859d.size();
                    if (size <= 0) {
                        return;
                    }
                    bVarArr = new b[size];
                    this.f24859d.toArray(bVarArr);
                    this.f24859d.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
            for (int i10 = 0; i10 < size; i10++) {
                b bVar = bVarArr[i10];
                for (int i11 = 0; i11 < bVar.f24863b.size(); i11++) {
                    bVar.f24863b.get(i11).f24865b.onReceive(this.f24856a, bVar.f24862a);
                }
            }
        }
    }

    public void a(BroadcastReceiver broadcastReceiver) {
        synchronized (this.f24857b) {
            try {
                ArrayList<IntentFilter> arrayListRemove = this.f24857b.remove(broadcastReceiver);
                if (arrayListRemove == null) {
                    return;
                }
                for (int i10 = 0; i10 < arrayListRemove.size(); i10++) {
                    IntentFilter intentFilter = arrayListRemove.get(i10);
                    for (int i11 = 0; i11 < intentFilter.countActions(); i11++) {
                        String action = intentFilter.getAction(i11);
                        ArrayList<c> arrayList = this.f24858c.get(action);
                        if (arrayList != null) {
                            int i12 = 0;
                            while (i12 < arrayList.size()) {
                                if (arrayList.get(i12).f24865b == broadcastReceiver) {
                                    arrayList.remove(i12);
                                    i12--;
                                }
                                i12++;
                            }
                            if (arrayList.size() <= 0) {
                                this.f24858c.remove(action);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        synchronized (this.f24857b) {
            try {
                c cVar = new c(intentFilter, broadcastReceiver);
                ArrayList<IntentFilter> arrayList = this.f24857b.get(broadcastReceiver);
                if (arrayList == null) {
                    arrayList = new ArrayList<>(1);
                    this.f24857b.put(broadcastReceiver, arrayList);
                }
                arrayList.add(intentFilter);
                for (int i10 = 0; i10 < intentFilter.countActions(); i10++) {
                    String action = intentFilter.getAction(i10);
                    ArrayList<c> arrayList2 = this.f24858c.get(action);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList<>(1);
                        this.f24858c.put(action, arrayList2);
                    }
                    arrayList2.add(cVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean a(Intent intent) {
        boolean z10;
        ArrayList<c> arrayList;
        int i10;
        String str;
        boolean z11;
        String str2;
        synchronized (this.f24857b) {
            try {
                String action = intent.getAction();
                String strResolveTypeIfNeeded = intent.resolveTypeIfNeeded(this.f24856a.getContentResolver());
                Uri data = intent.getData();
                String scheme = intent.getScheme();
                Set<String> categories = intent.getCategories();
                boolean z12 = true;
                Object[] objArr = (intent.getFlags() & 8) != 0;
                if (objArr != false) {
                    Log.v(f24851f, "Resolving type " + strResolveTypeIfNeeded + " scheme " + scheme + " of intent " + intent);
                }
                ArrayList<c> arrayList2 = this.f24858c.get(intent.getAction());
                if (arrayList2 != null) {
                    if (objArr != false) {
                        Log.v(f24851f, "Action list: " + arrayList2);
                    }
                    ArrayList arrayList3 = null;
                    int i11 = 0;
                    while (i11 < arrayList2.size()) {
                        c cVar = arrayList2.get(i11);
                        if (objArr != false) {
                            Log.v(f24851f, "Matching against filter " + cVar.f24864a);
                        }
                        if (cVar.f24866c) {
                            if (objArr != false) {
                                Log.v(f24851f, "Filter's target already added");
                            }
                            arrayList = arrayList2;
                            i10 = i11;
                            str = action;
                            z11 = z12;
                        } else {
                            String str3 = action;
                            arrayList = arrayList2;
                            i10 = i11;
                            str = action;
                            z11 = z12;
                            int iMatch = cVar.f24864a.match(str3, strResolveTypeIfNeeded, scheme, data, categories, f24851f);
                            if (iMatch >= 0) {
                                if (objArr != false) {
                                    Log.v(f24851f, "Filter matched! match=0x" + Integer.toHexString(iMatch));
                                }
                                if (arrayList3 == null) {
                                    arrayList3 = new ArrayList();
                                }
                                arrayList3.add(cVar);
                                cVar.f24866c = z11;
                            } else if (objArr != false) {
                                if (iMatch == -4) {
                                    str2 = "category";
                                } else if (iMatch == -3) {
                                    str2 = "action";
                                } else if (iMatch != -2) {
                                    str2 = iMatch != -1 ? "unknown reason" : S0.f24292a;
                                } else {
                                    str2 = "data";
                                }
                                Log.v(f24851f, "Filter did not match: " + str2);
                            }
                        }
                        i11 = i10 + 1;
                        z12 = z11;
                        arrayList2 = arrayList;
                        action = str;
                    }
                    boolean z13 = z12;
                    if (arrayList3 != null) {
                        for (int i12 = 0; i12 < arrayList3.size(); i12++) {
                            ((c) arrayList3.get(i12)).f24866c = false;
                        }
                        this.f24859d.add(new b(intent, arrayList3));
                        if (!this.f24860e.hasMessages(z13 ? 1 : 0)) {
                            this.f24860e.sendEmptyMessage(z13 ? 1 : 0);
                        }
                        return z13;
                    }
                    z10 = false;
                } else {
                    z10 = false;
                }
                return z10;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void b(Intent intent) {
        if (a(intent)) {
            a();
        }
    }
}
