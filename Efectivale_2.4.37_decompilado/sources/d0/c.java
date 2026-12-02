package d0;

import android.database.AbstractWindowedCursor;
import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteQuery;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class c {
    public static void a(SupportSQLiteDatabase supportSQLiteDatabase) {
        int i6;
        ArrayList arrayList = new ArrayList();
        Cursor J = supportSQLiteDatabase.J("SELECT name FROM sqlite_master WHERE type = 'trigger'");
        while (true) {
            try {
                i6 = 0;
                if (!J.moveToNext()) {
                    break;
                } else {
                    arrayList.add(J.getString(0));
                }
            } catch (Throwable th) {
                J.close();
                throw th;
            }
        }
        J.close();
        int size = arrayList.size();
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            String str = (String) obj;
            if (str.startsWith("room_fts_content_sync_")) {
                supportSQLiteDatabase.k("DROP TRIGGER IF EXISTS " + str);
            }
        }
    }

    public static Cursor b(androidx.room.f fVar, SupportSQLiteQuery supportSQLiteQuery, boolean z6, CancellationSignal cancellationSignal) {
        int i6;
        Cursor q6 = fVar.q(supportSQLiteQuery, cancellationSignal);
        if (z6 && (q6 instanceof AbstractWindowedCursor)) {
            AbstractWindowedCursor abstractWindowedCursor = (AbstractWindowedCursor) q6;
            int count = abstractWindowedCursor.getCount();
            if (abstractWindowedCursor.hasWindow()) {
                i6 = abstractWindowedCursor.getWindow().getNumRows();
            } else {
                i6 = count;
            }
            if (i6 < count) {
                return b.a(abstractWindowedCursor);
            }
            return q6;
        }
        return q6;
    }

    public static int c(File file) {
        Throwable th;
        ByteBuffer allocate;
        FileChannel channel;
        FileChannel fileChannel = null;
        try {
            allocate = ByteBuffer.allocate(4);
            channel = new FileInputStream(file).getChannel();
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            channel.tryLock(60L, 4L, true);
            channel.position(60L);
            if (channel.read(allocate) == 4) {
                allocate.rewind();
                int i6 = allocate.getInt();
                channel.close();
                return i6;
            }
            throw new IOException("Bad database header, unable to read 4 bytes at offset 60");
        } catch (Throwable th3) {
            th = th3;
            fileChannel = channel;
            if (fileChannel != null) {
                fileChannel.close();
                throw th;
            }
            throw th;
        }
    }
}
