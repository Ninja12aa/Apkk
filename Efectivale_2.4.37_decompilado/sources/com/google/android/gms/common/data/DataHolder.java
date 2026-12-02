package com.google.android.gms.common.data;

import android.database.CursorWindow;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@KeepForSdk
@KeepName
@SafeParcelable.Class
/* loaded from: classes.dex */
public final class DataHolder extends AbstractSafeParcelable implements Closeable {

    @NonNull
    @KeepForSdk
    public static final Parcelable.Creator<DataHolder> CREATOR = new c();

    /* renamed from: n, reason: collision with root package name */
    private static final a f7333n = new b(new String[0], null);

    /* renamed from: b, reason: collision with root package name */
    final int f7334b;

    /* renamed from: e, reason: collision with root package name */
    private final String[] f7335e;

    /* renamed from: f, reason: collision with root package name */
    Bundle f7336f;

    /* renamed from: g, reason: collision with root package name */
    private final CursorWindow[] f7337g;

    /* renamed from: h, reason: collision with root package name */
    private final int f7338h;

    /* renamed from: i, reason: collision with root package name */
    private final Bundle f7339i;

    /* renamed from: j, reason: collision with root package name */
    int[] f7340j;

    /* renamed from: k, reason: collision with root package name */
    int f7341k;

    /* renamed from: l, reason: collision with root package name */
    boolean f7342l = false;

    /* renamed from: m, reason: collision with root package name */
    private boolean f7343m = true;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private final String[] f7344a;

        /* renamed from: b, reason: collision with root package name */
        private final ArrayList f7345b = new ArrayList();

        /* renamed from: c, reason: collision with root package name */
        private final HashMap f7346c = new HashMap();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public DataHolder(int i6, String[] strArr, CursorWindow[] cursorWindowArr, int i7, Bundle bundle) {
        this.f7334b = i6;
        this.f7335e = strArr;
        this.f7337g = cursorWindowArr;
        this.f7338h = i7;
        this.f7339i = bundle;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this) {
            try {
                if (!this.f7342l) {
                    this.f7342l = true;
                    int i6 = 0;
                    while (true) {
                        CursorWindow[] cursorWindowArr = this.f7337g;
                        if (i6 >= cursorWindowArr.length) {
                            break;
                        }
                        cursorWindowArr[i6].close();
                        i6++;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected final void finalize() {
        try {
            if (this.f7343m && this.f7337g.length > 0 && !isClosed()) {
                close();
                Log.e("DataBuffer", "Internal data leak within a DataBuffer object detected!  Be sure to explicitly call release() on all DataBuffer extending objects when you are done with them. (internal object: " + toString() + ")");
            }
        } finally {
            super.finalize();
        }
    }

    public boolean isClosed() {
        boolean z6;
        synchronized (this) {
            z6 = this.f7342l;
        }
        return z6;
    }

    public Bundle t0() {
        return this.f7339i;
    }

    public int u0() {
        return this.f7338h;
    }

    public final void v0() {
        this.f7336f = new Bundle();
        int i6 = 0;
        int i7 = 0;
        while (true) {
            String[] strArr = this.f7335e;
            if (i7 >= strArr.length) {
                break;
            }
            this.f7336f.putInt(strArr[i7], i7);
            i7++;
        }
        this.f7340j = new int[this.f7337g.length];
        int i8 = 0;
        while (true) {
            CursorWindow[] cursorWindowArr = this.f7337g;
            if (i6 < cursorWindowArr.length) {
                this.f7340j[i6] = i8;
                i8 += this.f7337g[i6].getNumRows() - (i8 - cursorWindowArr[i6].getStartPosition());
                i6++;
            } else {
                this.f7341k = i8;
                return;
            }
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.w(parcel, 1, this.f7335e, false);
        u1.b.y(parcel, 2, this.f7337g, i6, false);
        u1.b.m(parcel, 3, u0());
        u1.b.e(parcel, 4, t0(), false);
        u1.b.m(parcel, 1000, this.f7334b);
        u1.b.b(parcel, a7);
        if ((i6 & 1) != 0) {
            close();
        }
    }
}
