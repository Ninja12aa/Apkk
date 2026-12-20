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

/* loaded from: classes3.dex */
class o4 {

    /* renamed from: f, reason: collision with root package name */
    private static final String f23983f = "LocalBroadcastManager";

    /* renamed from: g, reason: collision with root package name */
    private static final boolean f23984g = false;

    /* renamed from: h, reason: collision with root package name */
    static final int f23985h = 1;

    /* renamed from: i, reason: collision with root package name */
    private static final Object f23986i = new Object();

    /* renamed from: j, reason: collision with root package name */
    private static o4 f23987j;

    /* renamed from: a, reason: collision with root package name */
    private final Context f23988a;

    /* renamed from: b, reason: collision with root package name */
    private final HashMap<BroadcastReceiver, ArrayList<IntentFilter>> f23989b = new HashMap<>();

    /* renamed from: c, reason: collision with root package name */
    private final HashMap<String, ArrayList<c>> f23990c = new HashMap<>();

    /* renamed from: d, reason: collision with root package name */
    private final ArrayList<b> f23991d = new ArrayList<>();

    /* renamed from: e, reason: collision with root package name */
    private final Handler f23992e;

    class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 1) {
                o4.this.a();
            } else {
                super.handleMessage(message);
            }
        }
    }

    private static class b {

        /* renamed from: a, reason: collision with root package name */
        final Intent f23994a;

        /* renamed from: b, reason: collision with root package name */
        final ArrayList<c> f23995b;

        b(Intent intent, ArrayList<c> arrayList) {
            this.f23994a = intent;
            this.f23995b = arrayList;
        }
    }

    private static class c {

        /* renamed from: a, reason: collision with root package name */
        final IntentFilter f23996a;

        /* renamed from: b, reason: collision with root package name */
        final BroadcastReceiver f23997b;

        /* renamed from: c, reason: collision with root package name */
        boolean f23998c;

        c(IntentFilter intentFilter, BroadcastReceiver broadcastReceiver) {
            this.f23996a = intentFilter;
            this.f23997b = broadcastReceiver;
        }

        public String toString() {
            return "Receiver{" + this.f23997b + " filter=" + this.f23996a + "}";
        }
    }

    private o4(Context context) {
        this.f23988a = context;
        this.f23992e = new a(context.getMainLooper());
    }

    public static o4 a(Context context) {
        o4 o4Var;
        synchronized (f23986i) {
            try {
                if (f23987j == null) {
                    f23987j = new o4(context.getApplicationContext());
                }
                o4Var = f23987j;
            } catch (Throwable th) {
                throw th;
            }
        }
        return o4Var;
    }

    public void b(Intent intent) {
        if (a(intent)) {
            a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        int size;
        b[] bVarArr;
        while (true) {
            synchronized (this.f23989b) {
                try {
                    size = this.f23991d.size();
                    if (size <= 0) {
                        return;
                    }
                    bVarArr = new b[size];
                    this.f23991d.toArray(bVarArr);
                    this.f23991d.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
            for (int i10 = 0; i10 < size; i10++) {
                b bVar = bVarArr[i10];
                for (int i11 = 0; i11 < bVar.f23995b.size(); i11++) {
                    bVar.f23995b.get(i11).f23997b.onReceive(this.f23988a, bVar.f23994a);
                }
            }
        }
    }

    public void a(BroadcastReceiver broadcastReceiver) {
        synchronized (this.f23989b) {
            try {
                ArrayList<IntentFilter> remove = this.f23989b.remove(broadcastReceiver);
                if (remove == null) {
                    return;
                }
                for (int i10 = 0; i10 < remove.size(); i10++) {
                    IntentFilter intentFilter = remove.get(i10);
                    for (int i11 = 0; i11 < intentFilter.countActions(); i11++) {
                        String action = intentFilter.getAction(i11);
                        ArrayList<c> arrayList = this.f23990c.get(action);
                        if (arrayList != null) {
                            int i12 = 0;
                            while (i12 < arrayList.size()) {
                                if (arrayList.get(i12).f23997b == broadcastReceiver) {
                                    arrayList.remove(i12);
                                    i12--;
                                }
                                i12++;
                            }
                            if (arrayList.size() <= 0) {
                                this.f23990c.remove(action);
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
        synchronized (this.f23989b) {
            try {
                c cVar = new c(intentFilter, broadcastReceiver);
                ArrayList<IntentFilter> arrayList = this.f23989b.get(broadcastReceiver);
                if (arrayList == null) {
                    arrayList = new ArrayList<>(1);
                    this.f23989b.put(broadcastReceiver, arrayList);
                }
                arrayList.add(intentFilter);
                for (int i10 = 0; i10 < intentFilter.countActions(); i10++) {
                    String action = intentFilter.getAction(i10);
                    ArrayList<c> arrayList2 = this.f23990c.get(action);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList<>(1);
                        this.f23990c.put(action, arrayList2);
                    }
                    arrayList2.add(cVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean a(Intent intent) {
        int i10;
        String str;
        ArrayList arrayList;
        ArrayList<c> arrayList2;
        String str2;
        synchronized (this.f23989b) {
            try {
                String action = intent.getAction();
                String resolveTypeIfNeeded = intent.resolveTypeIfNeeded(this.f23988a.getContentResolver());
                Uri data = intent.getData();
                String scheme = intent.getScheme();
                Set<String> categories = intent.getCategories();
                boolean z10 = (intent.getFlags() & 8) != 0;
                if (z10) {
                    Log.v(f23983f, "Resolving type " + resolveTypeIfNeeded + " scheme " + scheme + " of intent " + intent);
                }
                ArrayList<c> arrayList3 = this.f23990c.get(intent.getAction());
                if (arrayList3 != null) {
                    if (z10) {
                        Log.v(f23983f, "Action list: " + arrayList3);
                    }
                    ArrayList arrayList4 = null;
                    int i11 = 0;
                    while (i11 < arrayList3.size()) {
                        c cVar = arrayList3.get(i11);
                        if (z10) {
                            Log.v(f23983f, "Matching against filter " + cVar.f23996a);
                        }
                        if (cVar.f23998c) {
                            if (z10) {
                                Log.v(f23983f, "Filter's target already added");
                            }
                            i10 = i11;
                            arrayList2 = arrayList3;
                            str = action;
                            str2 = resolveTypeIfNeeded;
                            arrayList = arrayList4;
                        } else {
                            i10 = i11;
                            str = action;
                            arrayList = arrayList4;
                            arrayList2 = arrayList3;
                            str2 = resolveTypeIfNeeded;
                            int match = cVar.f23996a.match(action, resolveTypeIfNeeded, scheme, data, categories, f23983f);
                            if (match >= 0) {
                                if (z10) {
                                    Log.v(f23983f, "Filter matched! match=0x" + Integer.toHexString(match));
                                }
                                arrayList4 = arrayList == null ? new ArrayList() : arrayList;
                                arrayList4.add(cVar);
                                cVar.f23998c = true;
                                i11 = i10 + 1;
                                action = str;
                                arrayList3 = arrayList2;
                                resolveTypeIfNeeded = str2;
                            } else if (z10) {
                                Log.v(f23983f, "Filter did not match: " + (match != -4 ? match != -3 ? match != -2 ? match != -1 ? "unknown reason" : "type" : "data" : "action" : "category"));
                            }
                        }
                        arrayList4 = arrayList;
                        i11 = i10 + 1;
                        action = str;
                        arrayList3 = arrayList2;
                        resolveTypeIfNeeded = str2;
                    }
                    ArrayList arrayList5 = arrayList4;
                    if (arrayList5 != null) {
                        for (int i12 = 0; i12 < arrayList5.size(); i12++) {
                            ((c) arrayList5.get(i12)).f23998c = false;
                        }
                        this.f23991d.add(new b(intent, arrayList5));
                        if (!this.f23992e.hasMessages(1)) {
                            this.f23992e.sendEmptyMessage(1);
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
}
