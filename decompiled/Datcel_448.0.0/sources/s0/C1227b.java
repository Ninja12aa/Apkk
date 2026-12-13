package s0;

import J2.F;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;
import l5.g;

/* renamed from: s0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1227b {

    /* renamed from: f, reason: collision with root package name */
    public static final Object f15847f = new Object();

    /* renamed from: g, reason: collision with root package name */
    public static C1227b f15848g;

    /* renamed from: a, reason: collision with root package name */
    public final Context f15849a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f15850b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f15851c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f15852d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public final F f15853e;

    public C1227b(Context context) {
        this.f15849a = context;
        this.f15853e = new F(this, context.getMainLooper(), 3);
    }

    public static C1227b a(Context context) {
        C1227b c1227b;
        synchronized (f15847f) {
            try {
                if (f15848g == null) {
                    f15848g = new C1227b(context.getApplicationContext());
                }
                c1227b = f15848g;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c1227b;
    }

    public final void b(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        synchronized (this.f15850b) {
            try {
                C1226a c1226a = new C1226a(broadcastReceiver, intentFilter);
                ArrayList arrayList = (ArrayList) this.f15850b.get(broadcastReceiver);
                if (arrayList == null) {
                    arrayList = new ArrayList(1);
                    this.f15850b.put(broadcastReceiver, arrayList);
                }
                arrayList.add(c1226a);
                for (int i9 = 0; i9 < intentFilter.countActions(); i9++) {
                    String action = intentFilter.getAction(i9);
                    ArrayList arrayList2 = (ArrayList) this.f15851c.get(action);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList(1);
                        this.f15851c.put(action, arrayList2);
                    }
                    arrayList2.add(c1226a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean c(Intent intent) {
        ArrayList arrayList;
        synchronized (this.f15850b) {
            try {
                String action = intent.getAction();
                String resolveTypeIfNeeded = intent.resolveTypeIfNeeded(this.f15849a.getContentResolver());
                Uri data = intent.getData();
                String scheme = intent.getScheme();
                Set<String> categories = intent.getCategories();
                boolean z8 = (intent.getFlags() & 8) != 0;
                if (z8) {
                    Log.v("LocalBroadcastManager", "Resolving type " + resolveTypeIfNeeded + " scheme " + scheme + " of intent " + intent);
                }
                ArrayList arrayList2 = (ArrayList) this.f15851c.get(intent.getAction());
                if (arrayList2 != null) {
                    if (z8) {
                        Log.v("LocalBroadcastManager", "Action list: " + arrayList2);
                    }
                    ArrayList arrayList3 = null;
                    int i9 = 0;
                    while (i9 < arrayList2.size()) {
                        C1226a c1226a = (C1226a) arrayList2.get(i9);
                        if (z8) {
                            Log.v("LocalBroadcastManager", "Matching against filter " + c1226a.f15843a);
                        }
                        if (c1226a.f15845c) {
                            if (z8) {
                                Log.v("LocalBroadcastManager", "  Filter's target already added");
                            }
                            arrayList = arrayList2;
                        } else {
                            int match = c1226a.f15843a.match(action, resolveTypeIfNeeded, scheme, data, categories, "LocalBroadcastManager");
                            if (match >= 0) {
                                if (z8) {
                                    StringBuilder sb = new StringBuilder();
                                    arrayList = arrayList2;
                                    sb.append("  Filter matched!  match=0x");
                                    sb.append(Integer.toHexString(match));
                                    Log.v("LocalBroadcastManager", sb.toString());
                                } else {
                                    arrayList = arrayList2;
                                }
                                if (arrayList3 == null) {
                                    arrayList3 = new ArrayList();
                                }
                                arrayList3.add(c1226a);
                                c1226a.f15845c = true;
                            } else {
                                arrayList = arrayList2;
                                if (z8) {
                                    Log.v("LocalBroadcastManager", "  Filter did not match: " + (match != -4 ? match != -3 ? match != -2 ? match != -1 ? "unknown reason" : "type" : "data" : "action" : "category"));
                                }
                            }
                        }
                        i9++;
                        arrayList2 = arrayList;
                    }
                    if (arrayList3 != null) {
                        for (int i10 = 0; i10 < arrayList3.size(); i10++) {
                            ((C1226a) arrayList3.get(i10)).f15845c = false;
                        }
                        this.f15852d.add(new g(11, intent, arrayList3));
                        if (!this.f15853e.hasMessages(1)) {
                            this.f15853e.sendEmptyMessage(1);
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

    public final void d(BroadcastReceiver broadcastReceiver) {
        synchronized (this.f15850b) {
            try {
                ArrayList arrayList = (ArrayList) this.f15850b.remove(broadcastReceiver);
                if (arrayList == null) {
                    return;
                }
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    C1226a c1226a = (C1226a) arrayList.get(size);
                    c1226a.f15846d = true;
                    for (int i9 = 0; i9 < c1226a.f15843a.countActions(); i9++) {
                        String action = c1226a.f15843a.getAction(i9);
                        ArrayList arrayList2 = (ArrayList) this.f15851c.get(action);
                        if (arrayList2 != null) {
                            for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                                C1226a c1226a2 = (C1226a) arrayList2.get(size2);
                                if (c1226a2.f15844b == broadcastReceiver) {
                                    c1226a2.f15846d = true;
                                    arrayList2.remove(size2);
                                }
                            }
                            if (arrayList2.size() <= 0) {
                                this.f15851c.remove(action);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
