package com.google.firebase.datastorage;

import C0.C0042c;
import C0.InterfaceC0053j;
import E0.d;
import E0.e;
import F0.k;
import G0.b;
import G0.g;
import X2.AbstractC0300p;
import Y4.j;
import android.content.Context;
import android.os.Process;
import android.util.Log;
import c5.AbstractC0767v;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.c;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.v;

/* loaded from: classes.dex */
public final class JavaDataStorage {
    static final /* synthetic */ j[] $$delegatedProperties;
    private final Context context;
    private final InterfaceC0053j dataStore;
    private final U4.a dataStore$delegate;
    private final ThreadLocal<Boolean> editLock;
    private final String name;

    static {
        q qVar = new q(c.NO_RECEIVER, JavaDataStorage.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0);
        v.f10559a.getClass();
        $$delegatedProperties = new j[]{qVar};
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.google.firebase.datastorage.a] */
    public JavaDataStorage(Context context, String name) {
        l.f(context, "context");
        l.f(name, "name");
        this.context = context;
        this.name = name;
        this.editLock = new ThreadLocal<>();
        final int i5 = 0;
        D0.a aVar = new D0.a(new R4.l(this) { // from class: com.google.firebase.datastorage.a

            /* renamed from: T, reason: collision with root package name */
            public final /* synthetic */ JavaDataStorage f8130T;

            {
                this.f8130T = this;
            }

            @Override // R4.l
            public final Object invoke(Object obj) {
                g dataStore_delegate$lambda$0;
                List dataStore_delegate$lambda$1;
                switch (i5) {
                    case 0:
                        dataStore_delegate$lambda$0 = JavaDataStorage.dataStore_delegate$lambda$0(this.f8130T, (C0042c) obj);
                        return dataStore_delegate$lambda$0;
                    default:
                        dataStore_delegate$lambda$1 = JavaDataStorage.dataStore_delegate$lambda$1(this.f8130T, (Context) obj);
                        return dataStore_delegate$lambda$1;
                }
            }
        });
        final int i6 = 1;
        this.dataStore$delegate = AbstractC0300p.a(name, aVar, new R4.l(this) { // from class: com.google.firebase.datastorage.a

            /* renamed from: T, reason: collision with root package name */
            public final /* synthetic */ JavaDataStorage f8130T;

            {
                this.f8130T = this;
            }

            @Override // R4.l
            public final Object invoke(Object obj) {
                g dataStore_delegate$lambda$0;
                List dataStore_delegate$lambda$1;
                switch (i6) {
                    case 0:
                        dataStore_delegate$lambda$0 = JavaDataStorage.dataStore_delegate$lambda$0(this.f8130T, (C0042c) obj);
                        return dataStore_delegate$lambda$0;
                    default:
                        dataStore_delegate$lambda$1 = JavaDataStorage.dataStore_delegate$lambda$1(this.f8130T, (Context) obj);
                        return dataStore_delegate$lambda$1;
                }
            }
        }, 8);
        this.dataStore = getDataStore(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g dataStore_delegate$lambda$0(JavaDataStorage javaDataStorage, C0042c ex) {
        l.f(ex, "ex");
        Log.w(v.a(JavaDataStorage.class).b(), "CorruptionException in " + javaDataStorage.name + " DataStore running in process " + Process.myPid(), ex);
        return new b(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List dataStore_delegate$lambda$1(JavaDataStorage javaDataStorage, Context it) {
        l.f(it, "it");
        String sharedPreferencesName = javaDataStorage.name;
        LinkedHashSet keysToMigrate = F0.l.f1485a;
        l.f(sharedPreferencesName, "sharedPreferencesName");
        l.f(keysToMigrate, "keysToMigrate");
        return G4.l.e(new d(it, sharedPreferencesName, e.f1242a, new k(keysToMigrate, null), new F0.j(3, null)));
    }

    private final InterfaceC0053j getDataStore(Context context) {
        return ((F0.b) this.dataStore$delegate).a(context, $$delegatedProperties[0]);
    }

    public final <T> boolean contains(G0.e key) {
        l.f(key, "key");
        return ((Boolean) AbstractC0767v.o(new JavaDataStorage$contains$1(this, key, null))).booleanValue();
    }

    public final g editSync(R4.l transform) {
        l.f(transform, "transform");
        return (g) AbstractC0767v.o(new JavaDataStorage$editSync$1(this, transform, null));
    }

    public final Map<G0.e, Object> getAllSync() {
        return (Map) AbstractC0767v.o(new JavaDataStorage$getAllSync$1(this, null));
    }

    public final Context getContext() {
        return this.context;
    }

    public final String getName() {
        return this.name;
    }

    public final <T> T getSync(G0.e key, T t3) {
        l.f(key, "key");
        return (T) AbstractC0767v.o(new JavaDataStorage$getSync$1(this, key, t3, null));
    }

    public final <T> g putSync(G0.e key, T t3) {
        l.f(key, "key");
        return (g) AbstractC0767v.o(new JavaDataStorage$putSync$1(this, key, t3, null));
    }
}
