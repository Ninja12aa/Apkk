package G0;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.util.Log;
import io.sentry.Breadcrumb;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: f, reason: collision with root package name */
    public static final Object f1039f = new Object();

    /* renamed from: g, reason: collision with root package name */
    public static c f1040g;

    /* renamed from: a, reason: collision with root package name */
    public final Context f1041a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f1042b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f1043c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f1044d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public final a f1045e;

    public c(Context context) {
        this.f1041a = context;
        this.f1045e = new a(this, context.getMainLooper());
    }

    public static c a(Context context) {
        c cVar;
        synchronized (f1039f) {
            try {
                if (f1040g == null) {
                    f1040g = new c(context.getApplicationContext());
                }
                cVar = f1040g;
            } catch (Throwable th) {
                throw th;
            }
        }
        return cVar;
    }

    public final void b(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        synchronized (this.f1042b) {
            try {
                b bVar = new b(broadcastReceiver, intentFilter);
                ArrayList arrayList = (ArrayList) this.f1042b.get(broadcastReceiver);
                if (arrayList == null) {
                    arrayList = new ArrayList(1);
                    this.f1042b.put(broadcastReceiver, arrayList);
                }
                arrayList.add(bVar);
                for (int i6 = 0; i6 < intentFilter.countActions(); i6++) {
                    String action = intentFilter.getAction(i6);
                    ArrayList arrayList2 = (ArrayList) this.f1043c.get(action);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList(1);
                        this.f1043c.put(action, arrayList2);
                    }
                    arrayList2.add(bVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(Intent intent) {
        boolean z3;
        ArrayList arrayList;
        String str;
        synchronized (this.f1042b) {
            try {
                String action = intent.getAction();
                String resolveTypeIfNeeded = intent.resolveTypeIfNeeded(this.f1041a.getContentResolver());
                Uri data = intent.getData();
                String scheme = intent.getScheme();
                Set<String> categories = intent.getCategories();
                if ((intent.getFlags() & 8) != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    Log.v("LocalBroadcastManager", "Resolving type " + resolveTypeIfNeeded + " scheme " + scheme + " of intent " + intent);
                }
                ArrayList arrayList2 = (ArrayList) this.f1043c.get(intent.getAction());
                if (arrayList2 != null) {
                    if (z3) {
                        Log.v("LocalBroadcastManager", "Action list: " + arrayList2);
                    }
                    ArrayList arrayList3 = null;
                    int i6 = 0;
                    while (i6 < arrayList2.size()) {
                        b bVar = (b) arrayList2.get(i6);
                        if (z3) {
                            Log.v("LocalBroadcastManager", "Matching against filter " + bVar.f1035a);
                        }
                        if (bVar.f1037c) {
                            if (z3) {
                                Log.v("LocalBroadcastManager", "  Filter's target already added");
                            }
                            arrayList = arrayList2;
                        } else {
                            int match = bVar.f1035a.match(action, resolveTypeIfNeeded, scheme, data, categories, "LocalBroadcastManager");
                            if (match >= 0) {
                                if (z3) {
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
                                arrayList3.add(bVar);
                                bVar.f1037c = true;
                            } else {
                                arrayList = arrayList2;
                                if (z3) {
                                    if (match != -4) {
                                        if (match != -3) {
                                            if (match != -2) {
                                                if (match != -1) {
                                                    str = "unknown reason";
                                                } else {
                                                    str = "type";
                                                }
                                            } else {
                                                str = "data";
                                            }
                                        } else {
                                            str = "action";
                                        }
                                    } else {
                                        str = Breadcrumb.JsonKeys.CATEGORY;
                                    }
                                    Log.v("LocalBroadcastManager", "  Filter did not match: " + str);
                                }
                            }
                        }
                        i6++;
                        arrayList2 = arrayList;
                    }
                    if (arrayList3 != null) {
                        for (int i7 = 0; i7 < arrayList3.size(); i7++) {
                            ((b) arrayList3.get(i7)).f1037c = false;
                        }
                        this.f1044d.add(new io.sentry.internal.debugmeta.b(intent, 6, arrayList3));
                        if (!this.f1045e.hasMessages(1)) {
                            this.f1045e.sendEmptyMessage(1);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d(BroadcastReceiver broadcastReceiver) {
        synchronized (this.f1042b) {
            try {
                ArrayList arrayList = (ArrayList) this.f1042b.remove(broadcastReceiver);
                if (arrayList == null) {
                    return;
                }
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    b bVar = (b) arrayList.get(size);
                    bVar.f1038d = true;
                    for (int i6 = 0; i6 < bVar.f1035a.countActions(); i6++) {
                        String action = bVar.f1035a.getAction(i6);
                        ArrayList arrayList2 = (ArrayList) this.f1043c.get(action);
                        if (arrayList2 != null) {
                            for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                                b bVar2 = (b) arrayList2.get(size2);
                                if (bVar2.f1036b == broadcastReceiver) {
                                    bVar2.f1038d = true;
                                    arrayList2.remove(size2);
                                }
                            }
                            if (arrayList2.size() <= 0) {
                                this.f1043c.remove(action);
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
