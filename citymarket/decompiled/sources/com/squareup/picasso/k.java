package com.squareup.picasso;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.provider.MediaStore;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.squareup.picasso.p;
import com.squareup.picasso.t;

/* loaded from: classes3.dex */
class k extends e {

    /* renamed from: b, reason: collision with root package name */
    private static final String[] f25891b = {"orientation"};

    enum a {
        MICRO(3, 96, 96),
        MINI(1, 512, 384),
        FULL(2, -1, -1);


        /* renamed from: a, reason: collision with root package name */
        final int f25896a;

        /* renamed from: b, reason: collision with root package name */
        final int f25897b;

        /* renamed from: c, reason: collision with root package name */
        final int f25898c;

        a(int i10, int i11, int i12) {
            this.f25896a = i10;
            this.f25897b = i11;
            this.f25898c = i12;
        }
    }

    k(Context context) {
        super(context);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0024, code lost:
    
        r1.close();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static int k(ContentResolver contentResolver, Uri uri) {
        Cursor cursor = null;
        try {
            cursor = contentResolver.query(uri, f25891b, null, null, null);
            if (cursor != null && cursor.moveToFirst()) {
                int i10 = cursor.getInt(0);
                cursor.close();
                return i10;
            }
            return 0;
        } catch (RuntimeException unused) {
            if (cursor != null) {
                cursor.close();
            }
            return 0;
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    static a l(int i10, int i11) {
        a aVar = a.MICRO;
        if (i10 <= aVar.f25897b && i11 <= aVar.f25898c) {
            return aVar;
        }
        a aVar2 = a.MINI;
        return (i10 > aVar2.f25897b || i11 > aVar2.f25898c) ? a.FULL : aVar2;
    }

    @Override // com.squareup.picasso.e, com.squareup.picasso.t
    public boolean c(r rVar) {
        Uri uri = rVar.f25959d;
        return FirebaseAnalytics.Param.CONTENT.equals(uri.getScheme()) && "media".equals(uri.getAuthority());
    }

    @Override // com.squareup.picasso.e, com.squareup.picasso.t
    public t.a f(r rVar, int i10) {
        Bitmap thumbnail;
        ContentResolver contentResolver = this.f25859a.getContentResolver();
        int k10 = k(contentResolver, rVar.f25959d);
        String type = contentResolver.getType(rVar.f25959d);
        boolean z10 = type != null && type.startsWith("video/");
        if (rVar.c()) {
            a l10 = l(rVar.f25963h, rVar.f25964i);
            if (!z10 && l10 == a.FULL) {
                return new t.a(null, kb.q.k(j(rVar)), p.e.DISK, k10);
            }
            long parseId = ContentUris.parseId(rVar.f25959d);
            BitmapFactory.Options d10 = t.d(rVar);
            d10.inJustDecodeBounds = true;
            t.a(rVar.f25963h, rVar.f25964i, l10.f25897b, l10.f25898c, d10, rVar);
            if (z10) {
                thumbnail = MediaStore.Video.Thumbnails.getThumbnail(contentResolver, parseId, l10 == a.FULL ? 1 : l10.f25896a, d10);
            } else {
                thumbnail = MediaStore.Images.Thumbnails.getThumbnail(contentResolver, parseId, l10.f25896a, d10);
            }
            if (thumbnail != null) {
                return new t.a(thumbnail, null, p.e.DISK, k10);
            }
        }
        return new t.a(null, kb.q.k(j(rVar)), p.e.DISK, k10);
    }
}
