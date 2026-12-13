package com.google.firebase.storage;

import android.net.Uri;
import com.google.android.gms.common.internal.D;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import o4.AbstractC1032b;

/* loaded from: classes.dex */
public final class n implements Comparable {

    /* renamed from: a, reason: collision with root package name */
    public final Uri f11046a;

    /* renamed from: b, reason: collision with root package name */
    public final f f11047b;

    public n(Uri uri, f fVar) {
        D.a("storageUri cannot be null", uri != null);
        D.a("FirebaseApp cannot be null", fVar != null);
        this.f11046a = uri;
        this.f11047b = fVar;
    }

    public final String a() {
        String path = this.f11046a.getPath();
        int lastIndexOf = path.lastIndexOf(47);
        return lastIndexOf != -1 ? path.substring(lastIndexOf + 1) : path;
    }

    public final s3.k b() {
        return new s3.k(this.f11046a, this.f11047b.f11016h);
    }

    public final Task c(Integer num, String str) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        AbstractC1032b.f14624b.execute(new i(this, num, str, taskCompletionSource));
        return taskCompletionSource.getTask();
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f11046a.compareTo(((n) obj).f11046a);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof n) {
            return ((n) obj).toString().equals(toString());
        }
        return false;
    }

    public final int hashCode() {
        return toString().hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("gs://");
        Uri uri = this.f11046a;
        sb.append(uri.getAuthority());
        sb.append(uri.getEncodedPath());
        return sb.toString();
    }
}
