package p359w9;

import android.database.Cursor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DatabaseCursor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lw9/a;", "Lv9/a;", "Landroid/database/Cursor;", "_cursor", "<init>", "(Landroid/database/Cursor;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class a implements p343v9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Cursor f36872a;

    public a(@NotNull Cursor _cursor) {
        Intrinsics.checkNotNullParameter(_cursor, "_cursor");
        this.f36872a = _cursor;
    }

    @Override // p343v9.a
    @NotNull
    public final String a(@NotNull String column) {
        Intrinsics.checkNotNullParameter(column, "column");
        Cursor cursor = this.f36872a;
        String string = cursor.getString(cursor.getColumnIndex(column));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // p343v9.a
    @Nullable
    public final String b(@NotNull String column) {
        Intrinsics.checkNotNullParameter(column, "column");
        Cursor cursor = this.f36872a;
        int columnIndex = cursor.getColumnIndex(column);
        if (cursor.isNull(columnIndex)) {
            return null;
        }
        return cursor.getString(columnIndex);
    }

    @Override // p343v9.a
    public final long c(@NotNull String column) {
        Intrinsics.checkNotNullParameter(column, "column");
        Cursor cursor = this.f36872a;
        return cursor.getLong(cursor.getColumnIndex(column));
    }

    @Override // p343v9.a
    public final float d() {
        Intrinsics.checkNotNullParameter("weight", "column");
        Cursor cursor = this.f36872a;
        return cursor.getFloat(cursor.getColumnIndex("weight"));
    }

    @Override // p343v9.a
    public final int e(@NotNull String column) {
        Intrinsics.checkNotNullParameter(column, "column");
        Cursor cursor = this.f36872a;
        return cursor.getInt(cursor.getColumnIndex(column));
    }

    @Override // p343v9.a
    public final int getCount() {
        return this.f36872a.getCount();
    }

    @Override // p343v9.a
    public final boolean moveToFirst() {
        return this.f36872a.moveToFirst();
    }

    @Override // p343v9.a
    public final boolean moveToNext() {
        return this.f36872a.moveToNext();
    }
}
